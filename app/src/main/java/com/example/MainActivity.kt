package com.example

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.cache.QuestionCacheStore
import com.example.data.firebase.GeminiQuestionRepository
import com.example.data.firebase.configureAppCheck
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.SubscriptionPlanConfig
import com.example.data.network.NetworkConnectivityMonitor
import com.example.data.session.DeviceSessionManager
import com.example.data.session.LocalRegisteredSession
import com.example.data.syllabus.MaharashtraSscSyllabus
import com.example.ui.components.ActivationCodeSection
import com.example.ui.components.GurukulBrandLogo
import com.example.ui.components.GurukulPlatformFooter
import com.example.ui.components.OfflineBlockingOverlay
import com.example.ui.components.formatStudentWatermark
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ExamGeneratingScreen
import com.example.ui.screens.ExamGenerationErrorScreen
import com.example.ui.screens.ExamResultScreen
import com.example.ui.screens.ExamSessionScreen
import com.example.ui.screens.HomeMediumsScreen
import com.example.ui.screens.MyProgressScreen
import com.example.ui.screens.PyqArchiveScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.SupportScreen
import com.example.ui.screens.UpgradeProScreen
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldCorrect
import com.example.ui.theme.GurukulTheme
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.SaffronOrange
import com.example.util.SupportLinks
import com.example.viewmodel.DataUiState
import com.example.viewmodel.ExamFlowState
import com.example.viewmodel.GurukulViewModel
import com.example.viewmodel.MainTab

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent BEFORE Compose UI, ViewModels, or Firebase operations.
        configureAppCheck(this, intent)

        // STEP 2: Enable OS-level screenshot & screen-recording protection
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        // STEP 3: Enable edge-to-edge display and launch Compose UI
        enableEdgeToEdge()
        setContent {
            GurukulTheme {
                GurukulAppRoot()
            }
        }
    }
}

@Composable
private fun GurukulAppRoot() {
    val context = LocalContext.current
    val isOnline by NetworkConnectivityMonitor.observeIsOnline(context)
        .collectAsStateWithLifecycle(initialValue = NetworkConnectivityMonitor.isCurrentlyOnline(context))

    val sessionManager = remember(context) { DeviceSessionManager(context.applicationContext) }
    var activeSession by remember { mutableStateOf(sessionManager.getActiveAuthenticatedSession()) }
    var preAuthMedium by remember {
        mutableStateOf(
            activeSession?.preferredMedium?.let { Medium.fromCode(it) } ?: Medium.MARATHI
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val session = activeSession
        if (session == null) {
            AuthScreen(
                selectedMedium = preAuthMedium,
                onSelectMedium = { preAuthMedium = it },
                onRegisterSuccess = { fullName, city, mobileNumber, email ->
                    val created = sessionManager.loginOrRegisterDirect(
                        fullName = fullName,
                        city = city,
                        mobileNumber = mobileNumber,
                        email = email,
                        medium = preAuthMedium
                    )
                    activeSession = created
                }
            )
        } else {
            key(session.accountKey) {
                GurukulAuthenticatedShell(
                    activeSession = session,
                    onLoggedOut = { activeSession = null }
                )
            }
        }

        // Strict Online-Only Mode: immediately hides/disables app content when internet is turned off
        if (!isOnline) {
            OfflineBlockingOverlay()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GurukulAuthenticatedShell(
    activeSession: LocalRegisteredSession,
    onLoggedOut: () -> Unit
) {
    val context = LocalContext.current
    val sessionManager = remember(context) { DeviceSessionManager(context.applicationContext) }
    val currentUserId = activeSession.accountKey
    val initialDisplayName = activeSession.fullName
    val initialEmail = activeSession.email
    val initialMedium = Medium.fromCode(activeSession.preferredMedium)

    val viewModel: GurukulViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                GurukulViewModel(
                    geminiRepository = GeminiQuestionRepository(),
                    questionCacheStore = QuestionCacheStore(app.applicationContext),
                    deviceSessionManager = DeviceSessionManager(app.applicationContext),
                    currentUserId = currentUserId,
                    initialDisplayName = initialDisplayName,
                    initialMedium = initialMedium
                )
            }
        }
    )

    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedMedium by viewModel.selectedMedium.collectAsStateWithLifecycle()
    val selectedSubjectId by viewModel.selectedSubjectId.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val attemptsState by viewModel.attemptsState.collectAsStateWithLifecycle()
    val analytics by viewModel.analytics.collectAsStateWithLifecycle()
    val examFlowState by viewModel.examFlowState.collectAsStateWithLifecycle()
    val cachedPaperKeys by viewModel.cachedPaperKeys.collectAsStateWithLifecycle()
    val showProDialog by viewModel.showProRequiredDialog.collectAsStateWithLifecycle()
    val isUpdatingSub by viewModel.isUpdatingSubscription.collectAsStateWithLifecycle()
    val isAwaitingPaymentConfirmation by viewModel.isAwaitingPaymentConfirmation.collectAsStateWithLifecycle()
    val activationError by viewModel.activationErrorMessage.collectAsStateWithLifecycle()
    val bannerMessage by viewModel.statusBannerMessage.collectAsStateWithLifecycle()

    val loadedProfile = (profileState as? DataUiState.Success)?.data
    if (profileState is DataUiState.Loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = RoyalBlue)
        }
        return
    }

    val isProUnlocked = loadedProfile?.let {
        SubscriptionPlanConfig.isSubscriptionActive(it.proUnlocked, it.proExpiresAtMillis)
    } == true
    val strings = LocalizedStrings.forMedium(selectedMedium)
    val snackbarHostState = remember { SnackbarHostState() }

    val studentNameDisplay = loadedProfile?.fullName?.ifBlank { loadedProfile.displayName } ?: initialDisplayName
    val studentCityDisplay = loadedProfile?.city?.trim().orEmpty()
    val studentMobileDisplay = loadedProfile?.mobileNumber?.ifBlank { activeSession.mobileNumber } ?: activeSession.mobileNumber
    val studentEmailDisplay = loadedProfile?.email?.ifBlank { initialEmail } ?: initialEmail
    val studentWatermark = remember(studentNameDisplay, studentMobileDisplay, studentEmailDisplay) {
        formatStudentWatermark(
            fullName = studentNameDisplay,
            mobileNumber = studentMobileDisplay,
            email = studentEmailDisplay
        )
    }
    val headerSubtitle = buildString {
        if (studentNameDisplay.isNotBlank()) append(studentNameDisplay)
        if (studentCityDisplay.isNotBlank()) append(" • $studentCityDisplay")
        append(" • ${selectedMedium.nativeTitle}")
    }

    LaunchedEffect(bannerMessage) {
        if (!bannerMessage.isNullOrBlank()) {
            snackbarHostState.showSnackbar(bannerMessage!!)
            viewModel.dismissStatusBanner()
        }
    }

    // Full-screen Exam Flows take precedence over tabbed shell
    when (val exam = examFlowState) {
        is ExamFlowState.Generating -> {
            ExamGeneratingScreen(
                state = exam,
                onCancel = { viewModel.closeExamFlow() }
            )
            return
        }
        is ExamFlowState.GenerationError -> {
            ExamGenerationErrorScreen(
                state = exam,
                onRetry = { viewModel.startAiExam(exam.subject, exam.tier, exam.chapter, forceFresh = true) },
                onUseOfflinePreview = { viewModel.startOfflinePreviewExam(exam.subject, exam.tier, exam.chapter) },
                onBack = { viewModel.closeExamFlow() }
            )
            return
        }
        is ExamFlowState.Active -> {
            ExamSessionScreen(
                session = exam.session,
                studentWatermark = studentWatermark,
                onSelectOption = viewModel::selectOption,
                onToggleFlag = viewModel::toggleFlagQuestion,
                onNavigateQuestion = viewModel::navigateToQuestion,
                onGenerateFreshPaper = {
                    viewModel.startAiExam(
                        subject = exam.session.subject,
                        tier = exam.session.tier,
                        chapter = exam.session.chapter,
                        forceFresh = true
                    )
                },
                onSubmitExam = viewModel::submitCurrentExam,
                onExitExam = viewModel::closeExamFlow
            )
            return
        }
        is ExamFlowState.Completed -> {
            ExamResultScreen(
                result = exam.result,
                studentWatermark = studentWatermark,
                onGenerateFreshPaper = {
                    viewModel.startAiExam(
                        subject = exam.result.subject,
                        tier = exam.result.tier,
                        chapter = exam.result.chapter,
                        forceFresh = true
                    )
                },
                onDone = { viewModel.closeExamFlow() }
            )
            return
        }
        ExamFlowState.Idle -> Unit
    }

    val visibleTabs = remember(isProUnlocked) {
        if (isProUnlocked) MainTab.entries.filterNot { it == MainTab.UPGRADE } else MainTab.entries
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail) {
                NavigationRail(
                    modifier = Modifier.fillMaxHeight(),
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    Spacer(modifier = Modifier.size(16.dp))
                    GurukulBrandLogo(size = 44.dp)
                    Spacer(modifier = Modifier.size(20.dp))
                    visibleTabs.forEach { tab ->
                        val isSelected = selectedTab == tab
                        val (label, icon) = tabInfo(tab, isSelected, strings)
                        NavigationRailItem(
                            selected = isSelected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                snackbarHost = { SnackbarHost(snackbarHostState) },
                floatingActionButton = {
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable {
                                if (!SupportLinks.openWhatsAppSupport(context)) {
                                    viewModel.postStatusMessage("WhatsApp / Browser unavailable on this device.")
                                }
                            }
                            .testTag("floating_whatsapp_support_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            modifier = Modifier.size(44.dp),
                            shape = CircleShape,
                            color = Color(0xFF16A34A),
                            contentColor = Color.White,
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Chat,
                                    contentDescription = strings.studentSupportButton,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                },
                topBar = {
                    Surface(
                        color = RoyalBlue,
                        contentColor = Color.White,
                        shadowElevation = 3.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .heightIn(min = 48.dp)
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                GurukulBrandLogo(size = 32.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = strings.appTitle,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = headerSubtitle,
                                        fontSize = 11.sp,
                                        lineHeight = 13.sp,
                                        color = AcademicGold,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Surface(
                                    onClick = viewModel::openPyqArchive,
                                    color = if (selectedTab == MainTab.PYQ_ARCHIVE) AcademicGold else Color.White.copy(alpha = 0.16f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("topbar_pyq_button")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.PictureAsPdf,
                                            contentDescription = strings.pyqCardTitle,
                                            tint = if (selectedTab == MainTab.PYQ_ARCHIVE) Color(0xFF0F172A) else AcademicGold,
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Text(
                                            text = strings.pyqNavPill,
                                            color = if (selectedTab == MainTab.PYQ_ARCHIVE) Color(0xFF0F172A) else Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Surface(
                                    onClick = {
                                        viewModel.selectTab(if (isProUnlocked) MainTab.SUPPORT else MainTab.UPGRADE)
                                    },
                                    color = if (isProUnlocked) EmeraldCorrect else Color(0xFF16A34A),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("topbar_plan_badge")
                                ) {
                                    Text(
                                        text = if (isProUnlocked) {
                                            "Pro Active • ${SubscriptionPlanConfig.formatExpiryDate(loadedProfile.proExpiresAtMillis)}"
                                        } else {
                                            "76% OFF"
                                        },
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        viewModel.logoutFromDevice {
                                            onLoggedOut()
                                        }
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("sign_out_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Logout,
                                        contentDescription = strings.logoutFromDeviceButton,
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                },
                bottomBar = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        if (!useNavRail) {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                tonalElevation = 4.dp,
                                shadowElevation = 6.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(56.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    visibleTabs.forEach { tab ->
                                        val isSelected = selectedTab == tab
                                        val (label, icon) = tabInfo(tab, isSelected, strings)
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .fillMaxHeight()
                                                .clickable { viewModel.selectTab(tab) }
                                                .padding(horizontal = 2.dp, vertical = 4.dp)
                                                .testTag("nav_tab_${tab.name.lowercase()}"),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(
                                                        if (isSelected) RoyalBlueContainer else Color.Transparent
                                                    )
                                                    .padding(horizontal = 12.dp, vertical = 3.dp),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = icon,
                                                    contentDescription = label,
                                                    tint = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = label,
                                                fontSize = 10.sp,
                                                lineHeight = 12.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                color = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        GurukulPlatformFooter(applyNavigationBarsPadding = true)
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    val activeSubjectId = selectedSubjectId
                    when {
                        selectedTab == MainTab.HOME && activeSubjectId != null -> {
                            val subject = MaharashtraSscSyllabus.getSubjectById(activeSubjectId)
                            SubjectDetailScreen(
                                subject = subject,
                                medium = selectedMedium,
                                isProUnlocked = isProUnlocked,
                                cachedPaperKeys = cachedPaperKeys,
                                cacheKeyProvider = { subj, tier, chap ->
                                    viewModel.cacheKeyFor(subj, tier, chap, selectedMedium)
                                },
                                onBack = viewModel::closeSubject,
                                onStartAiExam = { subj, tier, chap, fresh ->
                                    viewModel.startAiExam(subj, tier, chap, forceFresh = fresh)
                                },
                                onStartOfflinePreview = viewModel::startOfflinePreviewExam
                            )
                        }
                        selectedTab == MainTab.HOME -> {
                            HomeMediumsScreen(
                                selectedMedium = selectedMedium,
                                isProUnlocked = isProUnlocked,
                                proExpiresAtMillis = loadedProfile?.proExpiresAtMillis ?: 0L,
                                onSelectMedium = viewModel::selectMedium,
                                onSelectSubject = { viewModel.openSubject(it.id) },
                                onOpenPyqArchive = viewModel::openPyqArchive
                            )
                        }
                        selectedTab == MainTab.PYQ_ARCHIVE -> {
                            PyqArchiveScreen(
                                selectedMedium = selectedMedium,
                                isProUnlocked = isProUnlocked,
                                studentWatermark = studentWatermark,
                                onRequirePro = viewModel::requestProUpgrade,
                                onShowMessage = viewModel::postStatusMessage
                            )
                        }
                        selectedTab == MainTab.PROGRESS -> {
                            MyProgressScreen(
                                medium = selectedMedium,
                                attemptsState = attemptsState,
                                analytics = analytics,
                                onPracticeSubject = viewModel::openSubject,
                                onStartFirstMock = { viewModel.openSubject("science_1") },
                                onDeleteAttempt = viewModel::deleteAttempt
                            )
                        }
                        selectedTab == MainTab.SUPPORT -> {
                            SupportScreen(
                                medium = selectedMedium,
                                profile = loadedProfile,
                                onLogoutFromDevice = {
                                    viewModel.logoutFromDevice {
                                        onLoggedOut()
                                    }
                                },
                                onShowMessage = viewModel::postStatusMessage
                            )
                        }
                        selectedTab == MainTab.UPGRADE -> {
                            UpgradeProScreen(
                                medium = selectedMedium,
                                isProUnlocked = isProUnlocked,
                                proExpiresAtMillis = loadedProfile?.proExpiresAtMillis ?: 0L,
                                isUpdating = isUpdatingSub,
                                isAwaitingPaymentConfirmation = isAwaitingPaymentConfirmation,
                                activationError = activationError,
                                studentName = studentNameDisplay,
                                studentMobile = studentMobileDisplay,
                                studentEmail = studentEmailDisplay,
                                onPaymentPageOpened = viewModel::onPaymentPageOpened,
                                onActivateWithCode = viewModel::redeemActivationCode,
                                onClearActivationError = viewModel::clearActivationError,
                                onShowMessage = viewModel::postStatusMessage
                            )
                        }
                    }
                }
            }
        }
    }

    if (showProDialog) {
        AlertDialog(
            onDismissRequest = viewModel::dismissProDialog,
            icon = {
                Icon(
                    imageVector = Icons.Default.WorkspacePremium,
                    contentDescription = null,
                    tint = SaffronOrange,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = { Text(strings.proRequiredDialogTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = EmeraldContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = strings.discountOfferBadge,
                                color = EmeraldCorrect,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = strings.originalPriceTag,
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    textDecoration = TextDecoration.LineThrough
                                )
                                Text(
                                    text = strings.offerPriceTag,
                                    color = EmeraldCorrect,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = strings.saveOfferAmountLabel,
                                color = RoyalBlue,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Text(text = strings.proRequiredDialogBody)
                    Text(
                        text = strings.singleAccountValidityNote,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Button(
                        onClick = {
                            val opened = SupportLinks.openRazorpayPaymentLink(
                                context = context,
                                studentName = studentNameDisplay,
                                mobileNumber = studentMobileDisplay,
                                email = studentEmailDisplay
                            )
                            if (opened) {
                                viewModel.onPaymentPageOpened()
                            } else {
                                viewModel.postStatusMessage("Unable to open Razorpay payment page.")
                            }
                        },
                        enabled = !isUpdatingSub,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SaffronOrange,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("dialog_go_to_upgrade_button")
                    ) {
                        Text(
                            text = strings.goToUpgradeButton,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = strings.paymentInstructionsNote,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    ActivationCodeSection(
                        strings = strings,
                        isUpdating = isUpdatingSub,
                        activationError = activationError,
                        onCodeChanged = viewModel::clearActivationError,
                        onActivateWithCode = viewModel::redeemActivationCode,
                        onGetActivationCodeHelp = {
                            val opened = SupportLinks.openActivationHelpWhatsApp(
                                context = context,
                                studentName = studentNameDisplay,
                                mobileNumber = studentMobileDisplay,
                                email = studentEmailDisplay
                            )
                            if (!opened) {
                                viewModel.postStatusMessage("Unable to open WhatsApp on this device.")
                            }
                        }
                    )
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = viewModel::dismissProDialog) {
                    Text(strings.cancelButton)
                }
            }
        )
    }
}

private fun tabInfo(
    tab: MainTab,
    selected: Boolean,
    strings: com.example.data.model.AppStrings
): Pair<String, androidx.compose.ui.graphics.vector.ImageVector> = when (tab) {
    MainTab.HOME -> strings.tabHome to if (selected) Icons.Filled.Home else Icons.Outlined.Home
    MainTab.PYQ_ARCHIVE -> strings.tabPyqArchive to if (selected) Icons.Filled.PictureAsPdf else Icons.Outlined.PictureAsPdf
    MainTab.PROGRESS -> strings.tabProgress to if (selected) Icons.Filled.BarChart else Icons.Outlined.BarChart
    MainTab.SUPPORT -> strings.tabSupport to if (selected) Icons.Filled.SupportAgent else Icons.Outlined.SupportAgent
    MainTab.UPGRADE -> strings.tabUpgrade to if (selected) Icons.Filled.WorkspacePremium else Icons.Outlined.WorkspacePremium
}
