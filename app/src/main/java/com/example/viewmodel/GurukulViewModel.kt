package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.cache.QuestionCacheStore
import com.example.data.firebase.GeminiQuestionRepository
import com.example.data.model.ChapterDef
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamMode
import com.example.data.model.ExamTier
import com.example.data.model.LocalizedStrings
import com.example.data.model.McqQuestion
import com.example.data.model.Medium
import com.example.data.model.ProgressAnalytics
import com.example.data.model.QuestionSource
import com.example.data.model.SubjectDef
import com.example.data.model.SubscriptionPlanConfig
import com.example.data.model.UserProfile
import com.example.data.model.WeakChapterInsight
import com.example.data.session.DeviceSessionManager
import com.example.data.syllabus.BoardPatternQuestionBank
import com.example.data.syllabus.MaharashtraSscSyllabus
import com.example.data.syllabus.SyllabusQuestionBank
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.round

private const val TAG = "GurukulViewModel"

enum class MainTab {
    HOME,
    PYQ_ARCHIVE,
    PROGRESS,
    SUPPORT,
    UPGRADE
}

sealed interface DataUiState<out T> {
    data object Loading : DataUiState<Nothing>
    data class Success<T>(val data: T) : DataUiState<T>
    data class Error(val message: String) : DataUiState<Nothing>
}

data class ActiveExamSession(
    val medium: Medium,
    val subject: SubjectDef,
    val chapter: ChapterDef?,
    val tier: ExamTier,
    val source: QuestionSource,
    val questions: List<McqQuestion>,
    val targetQuestionCount: Int,
    val isLoadingMore: Boolean = false,
    val backgroundError: String? = null,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val flaggedIndices: Set<Int> = emptySet(),
    val remainingSeconds: Int,
    val totalSeconds: Int
)

data class ExamResultSummary(
    val medium: Medium,
    val subject: SubjectDef,
    val chapter: ChapterDef?,
    val tier: ExamTier,
    val source: QuestionSource,
    val questions: List<McqQuestion>,
    val selectedAnswers: Map<Int, Int>,
    val correctCount: Int,
    val wrongCount: Int,
    val answeredCount: Int,
    val scoreObtained: Double,
    val maxMarks: Double,
    val accuracyPercent: Double,
    val durationSeconds: Int,
    val weakChapters: List<String>,
    val saveError: String? = null
)

sealed interface ExamFlowState {
    data object Idle : ExamFlowState
    data class Generating(
        val medium: Medium,
        val subject: SubjectDef,
        val chapter: ChapterDef?,
        val tier: ExamTier
    ) : ExamFlowState

    data class GenerationError(
        val medium: Medium,
        val subject: SubjectDef,
        val chapter: ChapterDef?,
        val tier: ExamTier,
        val message: String
    ) : ExamFlowState

    data class Active(val session: ActiveExamSession) : ExamFlowState
    data class Completed(val result: ExamResultSummary) : ExamFlowState
}

class GurukulViewModel(
    private val geminiRepository: GeminiQuestionRepository,
    private val questionCacheStore: QuestionCacheStore,
    private val deviceSessionManager: DeviceSessionManager,
    private val currentUserId: String,
    initialDisplayName: String,
    initialMedium: Medium = Medium.MARATHI
) : ViewModel() {

    private val _localSessionId = MutableStateFlow(deviceSessionManager.getOrCreateSessionId())
    val localSessionId: StateFlow<String> = _localSessionId.asStateFlow()

    private val _selectedTab = MutableStateFlow(MainTab.HOME)
    val selectedTab: StateFlow<MainTab> = _selectedTab.asStateFlow()

    private val _selectedMedium = MutableStateFlow(initialMedium)
    val selectedMedium: StateFlow<Medium> = _selectedMedium.asStateFlow()

    private val _selectedSubjectId = MutableStateFlow<String?>(null)
    val selectedSubjectId: StateFlow<String?> = _selectedSubjectId.asStateFlow()

    private val _showProRequiredDialog = MutableStateFlow(false)
    val showProRequiredDialog: StateFlow<Boolean> = _showProRequiredDialog.asStateFlow()

    private val _statusBannerMessage = MutableStateFlow<String?>(null)
    val statusBannerMessage: StateFlow<String?> = _statusBannerMessage.asStateFlow()

    private val _activationErrorMessage = MutableStateFlow<String?>(null)
    val activationErrorMessage: StateFlow<String?> = _activationErrorMessage.asStateFlow()

    private val _isUpdatingSubscription = MutableStateFlow(false)
    val isUpdatingSubscription: StateFlow<Boolean> = _isUpdatingSubscription.asStateFlow()

    private val _isAwaitingPaymentConfirmation = MutableStateFlow(false)
    val isAwaitingPaymentConfirmation: StateFlow<Boolean> = _isAwaitingPaymentConfirmation.asStateFlow()

    private val _examFlowState = MutableStateFlow<ExamFlowState>(ExamFlowState.Idle)
    val examFlowState: StateFlow<ExamFlowState> = _examFlowState.asStateFlow()

    private val _cachedPaperKeys = MutableStateFlow(questionCacheStore.getAllCachedKeys())
    val cachedPaperKeys: StateFlow<Set<String>> = _cachedPaperKeys.asStateFlow()

    private var timerJob: Job? = null
    private var silentEnrichmentJob: Job? = null
    private var hasSyncedProfileMedium = false

    private val _localProfileState = MutableStateFlow(
        deviceSessionManager.getActiveAuthenticatedSession()?.toUserProfile()
    )
    private val _localAttemptsState = MutableStateFlow(
        deviceSessionManager.getLocalExamAttempts(currentUserId)
    )

    val profileState: StateFlow<DataUiState<UserProfile?>> = _localProfileState
        .map<UserProfile?, DataUiState<UserProfile?>> { profile ->
            if (profile != null && !hasSyncedProfileMedium) {
                hasSyncedProfileMedium = true
                _selectedMedium.value = Medium.fromCode(profile.preferredMedium)
            }
            DataUiState.Success(profile)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = DataUiState.Success(_localProfileState.value)
        )

    val attemptsState: StateFlow<DataUiState<List<ExamAttempt>>> = _localAttemptsState
        .map<List<ExamAttempt>, DataUiState<List<ExamAttempt>>> { DataUiState.Success(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = DataUiState.Success(_localAttemptsState.value)
        )

    val analytics: StateFlow<ProgressAnalytics> = attemptsState
        .map { state ->
            when (state) {
                is DataUiState.Success -> computeAnalytics(state.data)
                else -> ProgressAnalytics()
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = ProgressAnalytics()
        )

    fun logoutFromDevice(onComplete: () -> Unit) {
        viewModelScope.launch {
            _localSessionId.value = deviceSessionManager.logoutDirect()
            _localProfileState.value = null
            onComplete()
        }
    }

    fun isProUnlocked(): Boolean {
        val current = profileState.value
        val profile = (current as? DataUiState.Success)?.data ?: return false
        return SubscriptionPlanConfig.isSubscriptionActive(
            proUnlocked = profile.proUnlocked,
            expiresAtMillis = profile.proExpiresAtMillis
        )
    }

    fun selectTab(tab: MainTab) {
        _selectedTab.value = tab
        if (tab != MainTab.HOME) {
            _selectedSubjectId.value = null
        }
    }

    fun openSubject(subjectId: String) {
        _selectedTab.value = MainTab.HOME
        _selectedSubjectId.value = subjectId
    }

    fun closeSubject() {
        _selectedSubjectId.value = null
    }

    fun selectMedium(medium: Medium) {
        _selectedMedium.value = medium
        hasSyncedProfileMedium = true
        deviceSessionManager.updateLocalMedium(currentUserId, medium)?.let { updated ->
            _localProfileState.value = updated.toUserProfile()
        }
    }

    fun openPyqArchive() {
        _selectedTab.value = MainTab.PYQ_ARCHIVE
        _selectedSubjectId.value = null
    }

    fun requestProUpgrade() {
        _activationErrorMessage.value = null
        _showProRequiredDialog.value = true
    }

    fun postStatusMessage(message: String) {
        _statusBannerMessage.value = message
    }

    fun dismissProDialog() {
        _activationErrorMessage.value = null
        _showProRequiredDialog.value = false
    }

    fun dismissStatusBanner() {
        _statusBannerMessage.value = null
    }

    fun clearActivationError() {
        _activationErrorMessage.value = null
    }

    /**
     * Marks that the student opened the Razorpay payment link. NEVER auto-unlocks Pro on click.
     */
    fun onPaymentPageOpened() {
        _isAwaitingPaymentConfirmation.value = true
    }

    /**
     * Verifies a 1-time Activation Code (either valid promo/VIP code or per-student hashed code)
     * and unlocks Pro for 180 Days (6 Months) signed with HMAC-SHA256.
     */
    fun redeemActivationCode(rawCode: String) {
        val strings = LocalizedStrings.forMedium(_selectedMedium.value)
        _isUpdatingSubscription.value = true
        when (val result = deviceSessionManager.redeemActivationCode(currentUserId, rawCode)) {
            is DeviceSessionManager.ActivationCodeRedemptionResult.Success -> {
                val updated = result.session
                _localProfileState.value = updated.toUserProfile()
                _activationErrorMessage.value = null
                _isAwaitingPaymentConfirmation.value = false
                _showProRequiredDialog.value = false
                if (_selectedTab.value == MainTab.UPGRADE) {
                    _selectedTab.value = MainTab.HOME
                }
                val expiryText = SubscriptionPlanConfig.formatExpiryDate(updated.proExpiresAtMillis)
                _statusBannerMessage.value = strings.proActiveValidTillFormat(expiryText)
            }
            is DeviceSessionManager.ActivationCodeRedemptionResult.Failure -> {
                _activationErrorMessage.value = when (result.reason) {
                    SubscriptionPlanConfig.ActivationFailureReason.EMPTY_CODE -> strings.activationCodeEmptyError
                    SubscriptionPlanConfig.ActivationFailureReason.ALREADY_USED -> strings.activationCodeAlreadyUsedError
                    SubscriptionPlanConfig.ActivationFailureReason.INVALID_CODE -> strings.activationCodeInvalidError
                }
            }
        }
        _isUpdatingSubscription.value = false
    }

    fun deleteAttempt(attemptId: String) {
        viewModelScope.launch {
            _localAttemptsState.value = deviceSessionManager.deleteLocalExamAttempt(currentUserId, attemptId)
        }
    }

    fun cacheKeyFor(
        subject: SubjectDef,
        tier: ExamTier,
        chapter: ChapterDef? = null,
        medium: Medium = _selectedMedium.value
    ): String = questionCacheStore.buildKey(medium, subject, chapter, tier)

    /**
     * Hybrid Instant-Load Exam Engine (0-Second Launch, Strict Exact Question Count, Silent AI Enrichment):
     * 1. Enforces exact question count BEFORE opening the exam screen (10, 20, 50, or 100 — never incomplete).
     * 2. Assembles the full paper in <50ms from silently pre-fetched Gemini AI pool + verified 2026-27
     *    Balbharati syllabus & parametric generators so there is ZERO spinner and ZERO error popups.
     * 3. Silently fetches 10 fresh board-level Gemini MCQs in the background inside a quiet try/catch
     *    and merges them into the persistent subject AI pool for future attempts & fresh papers.
     */
    fun startAiExam(
        subject: SubjectDef,
        tier: ExamTier,
        chapter: ChapterDef? = null,
        forceFresh: Boolean = false
    ) {
        if (tier.requiresPro && !isProUnlocked()) {
            _showProRequiredDialog.value = true
            return
        }
        val medium = _selectedMedium.value
        val cacheKey = questionCacheStore.buildKey(medium, subject, chapter, tier)
        stopAllExamJobs()

        val aiPool = questionCacheStore.getSubjectAiPool(medium, subject, chapter, tier.mode)
        var resolvedSource = if (aiPool.isNotEmpty()) QuestionSource.GEMINI_AI else QuestionSource.CACHED_AI

        val paper: List<McqQuestion> = if (tier.mode == ExamMode.BOARD_PATTERN) {
            val expectedMarks = tier.maxMarks.toInt()
            val cached = if (!forceFresh) questionCacheStore.getCachedQuestions(cacheKey) else {
                questionCacheStore.clearKey(cacheKey)
                null
            }
            if (cached != null && cached.isNotEmpty() && cached.sumOf { it.marks } == expectedMarks) {
                resolvedSource = QuestionSource.CACHED_AI
                cached
            } else {
                val assembled = BoardPatternQuestionBank.assembleBoardPaper(
                    medium = medium,
                    subject = subject,
                    chapter = chapter,
                    tier = tier,
                    cachedAiPool = (cached.orEmpty() + aiPool),
                    shuffleSeed = System.nanoTime()
                )
                questionCacheStore.saveQuestions(cacheKey, assembled)
                _cachedPaperKeys.value = questionCacheStore.getAllCachedKeys()
                assembled
            }
        } else {
            val exactTarget = tier.questionCount
            if (!forceFresh) {
                val cached = questionCacheStore.getCachedQuestions(cacheKey)
                if (cached != null && cached.size == exactTarget) {
                    resolvedSource = QuestionSource.CACHED_AI
                    cached
                } else {
                    val assembled = SyllabusQuestionBank.assembleExactPaper(
                        medium = medium,
                        subject = subject,
                        chapter = chapter,
                        targetCount = exactTarget,
                        cachedAiPool = (cached.orEmpty() + aiPool),
                        shuffleSeed = System.nanoTime()
                    )
                    questionCacheStore.saveQuestions(cacheKey, assembled)
                    _cachedPaperKeys.value = questionCacheStore.getAllCachedKeys()
                    assembled
                }
            } else {
                questionCacheStore.clearKey(cacheKey)
                val assembled = SyllabusQuestionBank.assembleExactPaper(
                    medium = medium,
                    subject = subject,
                    chapter = chapter,
                    targetCount = exactTarget,
                    cachedAiPool = aiPool,
                    shuffleSeed = System.nanoTime()
                )
                questionCacheStore.saveQuestions(cacheKey, assembled)
                _cachedPaperKeys.value = questionCacheStore.getAllCachedKeys()
                assembled
            }
        }

        if (tier.mode == ExamMode.BOARD_PATTERN) {
            check(paper.sumOf { it.marks } == tier.maxMarks.toInt()) {
                "Board paper marks ${paper.sumOf { it.marks }} != ${tier.maxMarks.toInt()}"
            }
        } else {
            check(paper.size == tier.questionCount) {
                "Paper length ${paper.size} does not match strict target ${tier.questionCount}"
            }
        }

        val totalSeconds = tier.durationMinutes * 60
        _examFlowState.value = ExamFlowState.Active(
            ActiveExamSession(
                medium = medium,
                subject = subject,
                chapter = chapter,
                tier = tier,
                source = resolvedSource,
                questions = paper,
                targetQuestionCount = paper.size,
                isLoadingMore = false,
                backgroundError = null,
                remainingSeconds = totalSeconds,
                totalSeconds = totalSeconds
            )
        )
        startCountdownTimer()

        // Step 3: Silent Background AI Enrichment merged quietly into local AI pool
        if (tier.mode == ExamMode.BOARD_PATTERN) {
            launchSilentBoardAiEnrichment(medium = medium, subject = subject, chapter = chapter)
        } else {
            launchSilentAiEnrichment(medium = medium, subject = subject, chapter = chapter)
        }
    }

    /**
     * Silently fetches 10 fresh Balbharati MCQs from Gemini in the background and merges them into
     * local storage. Failures are completely silent — never interrupts or shows error popups.
     */
    private fun launchSilentAiEnrichment(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef?
    ) {
        silentEnrichmentJob?.cancel()
        silentEnrichmentJob = viewModelScope.launch {
            try {
                val chapterHint = if (chapter == null && subject.chapters.isNotEmpty()) {
                    subject.chapters.shuffled().take(3).joinToString(", ") {
                        MaharashtraSscSyllabus.formatChapterLabel(subject, it, medium)
                    }
                } else {
                    "Fresh board-exam conceptual variations"
                }
                val freshBatch = geminiRepository.generateMcqBatch(
                    medium = medium,
                    subject = subject,
                    chapter = chapter,
                    count = 6,
                    startQuestionId = 1,
                    batchNumber = (System.currentTimeMillis() % 1000).toInt().coerceAtLeast(1),
                    avoidTopicsHint = chapterHint
                )
                if (freshBatch.isNotEmpty()) {
                    val fullPoolKey = questionCacheStore.buildPoolKey(medium, subject, null, ExamMode.OBJECTIVE_MCQ)
                    questionCacheStore.mergeIntoSubjectAiPool(fullPoolKey, freshBatch)
                    if (chapter != null) {
                        val chapterPoolKey = questionCacheStore.buildPoolKey(medium, subject, chapter, ExamMode.OBJECTIVE_MCQ)
                        questionCacheStore.mergeIntoSubjectAiPool(chapterPoolKey, freshBatch)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                // Strictly silent: never show error banners, popups, or retries to students
            }
        }
    }

    private fun launchSilentBoardAiEnrichment(
        medium: Medium,
        subject: SubjectDef,
        chapter: ChapterDef?
    ) {
        silentEnrichmentJob?.cancel()
        silentEnrichmentJob = viewModelScope.launch {
            try {
                val freshBoardBatch = geminiRepository.generateBoardPatternBatch(
                    medium = medium,
                    subject = subject,
                    chapter = chapter,
                    count = 6
                )
                if (freshBoardBatch.isNotEmpty()) {
                    val fullPoolKey = questionCacheStore.buildPoolKey(medium, subject, null, ExamMode.BOARD_PATTERN)
                    questionCacheStore.mergeIntoSubjectAiPool(fullPoolKey, freshBoardBatch)
                    if (chapter != null) {
                        val chapterPoolKey = questionCacheStore.buildPoolKey(medium, subject, chapter, ExamMode.BOARD_PATTERN)
                        questionCacheStore.mergeIntoSubjectAiPool(chapterPoolKey, freshBoardBatch)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                // Strictly silent
            }
        }
    }

    /**
     * Launches an instant 0-second exam strictly from the verified local Balbharati syllabus bank
     * with exact question count (Objective) or exact mark budget (Board Pattern).
     */
    fun startOfflinePreviewExam(
        subject: SubjectDef,
        tier: ExamTier = ExamTier.MOCK_10,
        chapter: ChapterDef? = null
    ) {
        val medium = _selectedMedium.value
        stopAllExamJobs()

        val paper = if (tier.mode == ExamMode.BOARD_PATTERN) {
            val assembled = BoardPatternQuestionBank.assembleBoardPaper(
                medium = medium,
                subject = subject,
                chapter = chapter,
                tier = tier,
                cachedAiPool = questionCacheStore.getSubjectAiPool(medium, subject, chapter, ExamMode.BOARD_PATTERN),
                shuffleSeed = System.nanoTime()
            )
            check(assembled.sumOf { it.marks } == tier.maxMarks.toInt()) {
                "Offline board marks ${assembled.sumOf { it.marks }} != ${tier.maxMarks.toInt()}"
            }
            assembled
        } else {
            val exactTarget = tier.questionCount
            val assembled = SyllabusQuestionBank.assembleExactPaper(
                medium = medium,
                subject = subject,
                chapter = chapter,
                targetCount = exactTarget,
                cachedAiPool = questionCacheStore.getSubjectAiPool(medium, subject, chapter, ExamMode.OBJECTIVE_MCQ),
                shuffleSeed = System.nanoTime()
            )
            check(assembled.size == exactTarget) {
                "Offline paper length ${assembled.size} does not match strict target $exactTarget"
            }
            assembled
        }

        val totalSeconds = tier.durationMinutes * 60
        _examFlowState.value = ExamFlowState.Active(
            ActiveExamSession(
                medium = medium,
                subject = subject,
                chapter = chapter,
                tier = tier,
                source = QuestionSource.OFFLINE_PREVIEW,
                questions = paper,
                targetQuestionCount = paper.size,
                isLoadingMore = false,
                remainingSeconds = totalSeconds,
                totalSeconds = totalSeconds
            )
        )
        startCountdownTimer()
    }

    private fun startCountdownTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (isActive) {
                delay(1000L)
                val current = _examFlowState.value
                if (current !is ExamFlowState.Active) break
                val nextRemaining = current.session.remainingSeconds - 1
                if (nextRemaining <= 0) {
                    submitCurrentExam()
                    break
                } else {
                    _examFlowState.value = ExamFlowState.Active(
                        current.session.copy(remainingSeconds = nextRemaining)
                    )
                }
            }
        }
    }

    fun selectOption(questionIndex: Int, optionIndex: Int) {
        _examFlowState.update { state ->
            if (state is ExamFlowState.Active) {
                // Instant-feedback lock: once an option is chosen for a question, it cannot be changed.
                if (state.session.selectedAnswers.containsKey(questionIndex)) {
                    return@update state
                }
                val updated = state.session.selectedAnswers.toMutableMap()
                updated[questionIndex] = optionIndex
                state.copy(session = state.session.copy(selectedAnswers = updated))
            } else state
        }
    }

    fun toggleFlagQuestion(questionIndex: Int) {
        _examFlowState.update { state ->
            if (state is ExamFlowState.Active) {
                val flags = state.session.flaggedIndices.toMutableSet()
                if (!flags.add(questionIndex)) flags.remove(questionIndex)
                state.copy(session = state.session.copy(flaggedIndices = flags))
            } else state
        }
    }

    fun navigateToQuestion(index: Int) {
        _examFlowState.update { state ->
            if (state is ExamFlowState.Active && index in state.session.questions.indices) {
                state.copy(session = state.session.copy(currentIndex = index))
            } else state
        }
    }

    fun submitCurrentExam() {
        val current = _examFlowState.value as? ExamFlowState.Active ?: return
        stopAllExamJobs()
        val session = current.session
        val questions = session.questions
        val answeredCount = session.selectedAnswers.size

        var correctCount = 0
        var wrongCount = 0
        val wrongChapterCounts = mutableMapOf<String, Int>()

        questions.forEachIndexed { idx, q ->
            val selected = session.selectedAnswers[idx]
            if (selected == q.correctIndex) {
                correctCount++
            } else {
                if (selected != null) {
                    wrongCount++
                }
                wrongChapterCounts[q.chapter] = (wrongChapterCounts[q.chapter] ?: 0) + 1
            }
        }

        // Zero negative marking across all exams; Board Pattern scores by question mark weightage
        val (effectiveMaxMarks, rawScore) = if (session.tier.mode == ExamMode.BOARD_PATTERN) {
            val totalWeight = questions.sumOf { it.marks }.toDouble().coerceAtLeast(1.0)
            val earnedWeight = questions.indices
                .filter { session.selectedAnswers[it] == questions[it].correctIndex }
                .sumOf { questions[it].marks }
                .toDouble()
            totalWeight to earnedWeight
        } else {
            session.tier.maxMarks to (correctCount * session.tier.marksPerQuestion)
        }
        val scoreObtained = round(rawScore * 10.0) / 10.0
        val accuracy = if (effectiveMaxMarks > 0.0) {
            if (session.tier.mode == ExamMode.BOARD_PATTERN) {
                round((scoreObtained / effectiveMaxMarks) * 1000.0) / 10.0
            } else if (questions.isNotEmpty()) {
                round((correctCount.toDouble() / questions.size.toDouble()) * 1000.0) / 10.0
            } else 0.0
        } else 0.0

        val elapsedSeconds = (session.totalSeconds - session.remainingSeconds).coerceAtLeast(1)
        val weakChapters = wrongChapterCounts.entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(15)

        val resultSummary = ExamResultSummary(
            medium = session.medium,
            subject = session.subject,
            chapter = session.chapter,
            tier = session.tier,
            source = session.source,
            questions = questions,
            selectedAnswers = session.selectedAnswers,
            correctCount = correctCount,
            wrongCount = wrongCount,
            answeredCount = answeredCount,
            scoreObtained = scoreObtained,
            maxMarks = effectiveMaxMarks,
            accuracyPercent = accuracy,
            durationSeconds = elapsedSeconds,
            weakChapters = weakChapters
        )
        _examFlowState.value = ExamFlowState.Completed(resultSummary)

        val strings = LocalizedStrings.forMedium(session.medium)
        val contentMedium = session.subject.contentMedium(session.medium)
        val localizedSubject = session.subject.name.get(contentMedium)
        val localizedChapter = session.chapter?.let {
            MaharashtraSscSyllabus.formatChapterLabel(session.subject, it, session.medium)
        } ?: strings.fullSubjectLabel

        viewModelScope.launch {
            val localAttempt = ExamAttempt(
                userId = currentUserId,
                medium = session.medium.code,
                subjectId = session.subject.id,
                subjectName = localizedSubject,
                chapterId = session.chapter?.id ?: "",
                chapterName = localizedChapter,
                examType = session.tier.code,
                totalQuestions = questions.size.toLong(),
                answeredCount = answeredCount.toLong(),
                correctCount = correctCount.toLong(),
                scoreObtained = scoreObtained,
                maxMarks = effectiveMaxMarks,
                accuracyPercent = accuracy,
                durationSeconds = elapsedSeconds.toLong(),
                weakChapters = weakChapters
            )
            _localAttemptsState.value = deviceSessionManager.saveLocalExamAttempt(currentUserId, localAttempt)
        }
    }

    fun closeExamFlow() {
        stopAllExamJobs()
        _examFlowState.value = ExamFlowState.Idle
    }

    private fun stopAllExamJobs() {
        timerJob?.cancel()
        timerJob = null
        // Note: silentEnrichmentJob is allowed to finish populating the local AI pool quietly
    }

    private fun computeAnalytics(attempts: List<ExamAttempt>): ProgressAnalytics {
        if (attempts.isEmpty()) return ProgressAnalytics()
        val totalTests = attempts.size
        val avgAccuracy = round(attempts.map { it.accuracyPercent }.average() * 10.0) / 10.0
        val bestPct = attempts.maxOf { it.accuracyPercent }
        val totalSolved = attempts.sumOf { it.answeredCount.toInt() }

        val chapterMisses = mutableMapOf<String, Triple<String, String, Int>>()
        attempts.forEach { attempt ->
            attempt.weakChapters.forEach { chap ->
                val existing = chapterMisses[chap]
                chapterMisses[chap] = Triple(
                    attempt.subjectId,
                    attempt.subjectName,
                    (existing?.third ?: 0) + 1
                )
            }
        }

        val weakInsights = chapterMisses.entries
            .sortedByDescending { it.value.third }
            .take(6)
            .map { (chapterName, triple) ->
                WeakChapterInsight(
                    chapterName = chapterName,
                    subjectId = triple.first,
                    subjectName = triple.second,
                    missCount = triple.third
                )
            }

        val recentAccuracies = attempts.take(10).reversed().map { it.accuracyPercent }

        return ProgressAnalytics(
            totalTests = totalTests,
            averageAccuracy = avgAccuracy,
            bestPercentage = bestPct,
            totalQuestionsSolved = totalSolved,
            weakChapters = weakInsights,
            recentAccuracies = recentAccuracies
        )
    }

    override fun onCleared() {
        super.onCleared()
        stopAllExamJobs()
    }
}
