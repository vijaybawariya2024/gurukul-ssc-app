package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppStrings
import com.example.data.model.InputSanitizer
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.StudentRegistrationValidator
import com.example.ui.components.GurukulBrandLogo
import com.example.ui.components.GurukulPlatformFooter
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDark
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.ui.theme.SaffronOrange

/**
 * Direct Student Registration / Login screen with zero Google Auth or account chooser popups.
 * Submitting valid details immediately authenticates the student and opens the dashboard.
 */
@Composable
fun AuthScreen(
    selectedMedium: Medium,
    onSelectMedium: (Medium) -> Unit,
    onRegisterSuccess: (fullName: String, city: String, mobileNumber: String, email: String) -> Unit
) {
    var fullName by rememberSaveable { mutableStateOf("") }
    var city by rememberSaveable { mutableStateOf("") }
    var mobileNumber by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var showValidationErrors by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val strings = LocalizedStrings.forMedium(selectedMedium)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 560.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .statusBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Language medium selector pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                    ) {
                        Medium.entries.forEach { medium ->
                            FilterChip(
                                selected = selectedMedium == medium,
                                onClick = { onSelectMedium(medium) },
                                label = { Text(medium.nativeTitle, style = MaterialTheme.typography.labelMedium) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = RoyalBlue,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("auth_medium_${medium.code.lowercase()}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Compact Hero Card featuring Uploaded Gurukul E-Learning Logo inside gold ring border
                    RegistrationHeroBanner(strings = strings)

                    Spacer(modifier = Modifier.height(10.dp))

                    // Manual Student Registration Form Card (Full Name, City, Mobile, Email ONLY)
                    StudentRegistrationFormCard(
                        strings = strings,
                        fullName = fullName,
                        city = city,
                        mobileNumber = mobileNumber,
                        email = email,
                        showErrors = showValidationErrors,
                        onFullNameChange = { fullName = it },
                        onCityChange = { city = it },
                        onMobileChange = { raw ->
                            mobileNumber = raw.filter { it.isDigit() }.take(10)
                        },
                        onEmailChange = { email = it }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Single-Device Security Policy Note
                    SingleDeviceNoteCard(noteText = strings.regSingleDeviceNote)

                    Spacer(modifier = Modifier.height(12.dp))

                    if (errorMessage != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp)
                        ) {
                            Text(
                                text = errorMessage.orEmpty(),
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(10.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    // Direct Form Submit Button -> Validates & navigates straight to Dashboard
                    Button(
                        onClick = {
                            showValidationErrors = true
                            val rawValid = StudentRegistrationValidator.isAllValid(fullName, city, mobileNumber, email)
                            val cleanName = InputSanitizer.sanitizeSingleLine(fullName, 100)
                            val cleanCity = InputSanitizer.sanitizeSingleLine(city, 100)
                            val cleanMobile = mobileNumber.filter { it.isDigit() }.take(10)
                            val cleanEmail = InputSanitizer.sanitizeSingleLine(email, 160).lowercase()
                            if (!rawValid || !StudentRegistrationValidator.isAllValid(cleanName, cleanCity, cleanMobile, cleanEmail)) {
                                errorMessage = strings.regValidationError
                                return@Button
                            }
                            errorMessage = null
                            onRegisterSuccess(cleanName, cleanCity, cleanMobile, cleanEmail)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("register_login_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = strings.regCompleteButton,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            // Absolute bottom slim footer bar below everything
            GurukulPlatformFooter()
        }
    }
}

/**
 * Shown only if an active session lacks completed registration fields.
 */
@Composable
fun StudentRegistrationGateScreen(
    selectedMedium: Medium,
    initialFullName: String,
    initialEmail: String,
    isSubmitting: Boolean,
    onSelectMedium: (Medium) -> Unit,
    onSubmitRegistration: (
        fullName: String,
        city: String,
        mobileNumber: String,
        email: String,
        onError: (String) -> Unit
    ) -> Unit
) {
    val strings = LocalizedStrings.forMedium(selectedMedium)

    var fullName by rememberSaveable(initialFullName) { mutableStateOf(initialFullName) }
    var city by rememberSaveable { mutableStateOf("") }
    var mobileNumber by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable(initialEmail) { mutableStateOf(initialEmail) }
    var showValidationErrors by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 560.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .statusBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                    ) {
                        Medium.entries.forEach { medium ->
                            FilterChip(
                                selected = selectedMedium == medium,
                                onClick = { onSelectMedium(medium) },
                                label = { Text(medium.nativeTitle, style = MaterialTheme.typography.labelMedium) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = RoyalBlue,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    RegistrationHeroBanner(strings = strings)
                    Spacer(modifier = Modifier.height(10.dp))

                    StudentRegistrationFormCard(
                        strings = strings,
                        fullName = fullName,
                        city = city,
                        mobileNumber = mobileNumber,
                        email = email,
                        showErrors = showValidationErrors,
                        onFullNameChange = { fullName = it },
                        onCityChange = { city = it },
                        onMobileChange = { raw ->
                            mobileNumber = raw.filter { it.isDigit() }.take(10)
                        },
                        onEmailChange = { email = it }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    SingleDeviceNoteCard(noteText = strings.regSingleDeviceNote)
                    Spacer(modifier = Modifier.height(12.dp))

                    if (errorMessage != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp)
                        ) {
                            Text(
                                text = errorMessage.orEmpty(),
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(10.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Button(
                        onClick = {
                            showValidationErrors = true
                            val rawValid = StudentRegistrationValidator.isAllValid(fullName, city, mobileNumber, email)
                            val cleanName = InputSanitizer.sanitizeSingleLine(fullName, 100)
                            val cleanCity = InputSanitizer.sanitizeSingleLine(city, 100)
                            val cleanMobile = mobileNumber.filter { it.isDigit() }.take(10)
                            val cleanEmail = InputSanitizer.sanitizeSingleLine(email, 160).lowercase()
                            if (!rawValid || !StudentRegistrationValidator.isAllValid(cleanName, cleanCity, cleanMobile, cleanEmail)) {
                                errorMessage = strings.regValidationError
                                return@Button
                            }
                            errorMessage = null
                            onSubmitRegistration(cleanName, cleanCity, cleanMobile, cleanEmail) { msg ->
                                errorMessage = msg
                            }
                        },
                        enabled = !isSubmitting,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("complete_registration_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SaffronOrange,
                            contentColor = Color.White
                        )
                    ) {
                        if (isSubmitting) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = Color.White,
                                strokeWidth = 2.5.dp
                            )
                        } else {
                            Text(
                                text = strings.regCompleteButton,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            GurukulPlatformFooter()
        }
    }
}

@Composable
private fun RegistrationHeroBanner(strings: AppStrings) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_gurukul_1797339233146),
                contentDescription = "Gurukul SSC Maharashtra educational banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                RoyalBlueDark.copy(alpha = 0.94f),
                                RoyalBlue.copy(alpha = 0.80f),
                                RoyalBlueDark.copy(alpha = 0.45f)
                            )
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GurukulBrandLogo(size = 62.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = AcademicGold.copy(alpha = 0.24f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = strings.syllabusBadge,
                            color = AcademicGold,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.signInTitle,
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Gurukul E-Learning Platform",
                        color = AcademicGold,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun StudentRegistrationFormCard(
    strings: AppStrings,
    fullName: String,
    city: String,
    mobileNumber: String,
    email: String,
    showErrors: Boolean,
    onFullNameChange: (String) -> Unit,
    onCityChange: (String) -> Unit,
    onMobileChange: (String) -> Unit,
    onEmailChange: (String) -> Unit
) {
    val nameError = showErrors && !StudentRegistrationValidator.isValidFullName(fullName)
    val cityError = showErrors && !StudentRegistrationValidator.isValidCity(city)
    val mobileError = showErrors && !StudentRegistrationValidator.isValidIndianMobile(mobileNumber)
    val emailError = showErrors && !StudentRegistrationValidator.isValidEmail(email)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, RoyalBlueContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = strings.regCardTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            OutlinedTextField(
                value = fullName,
                onValueChange = onFullNameChange,
                label = { Text(strings.regFullNameLabel) },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                singleLine = true,
                isError = nameError,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_full_name_input")
            )

            OutlinedTextField(
                value = city,
                onValueChange = onCityChange,
                label = { Text(strings.regCityLabel) },
                leadingIcon = { Icon(Icons.Default.LocationCity, contentDescription = null) },
                singleLine = true,
                isError = cityError,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_city_input")
            )

            OutlinedTextField(
                value = mobileNumber,
                onValueChange = onMobileChange,
                label = { Text(strings.regMobileLabel) },
                leadingIcon = { Icon(Icons.Default.PhoneAndroid, contentDescription = null) },
                prefix = { Text("+91 ", fontWeight = FontWeight.Bold) },
                singleLine = true,
                isError = mobileError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_mobile_input")
            )

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text(strings.regEmailLabel) },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                singleLine = true,
                isError = emailError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_email_input")
            )
        }
    }
}

@Composable
private fun SingleDeviceNoteCard(noteText: String) {
    Surface(
        color = SaffronContainer,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, SaffronOrange.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Devices,
                contentDescription = null,
                tint = SaffronDark,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = noteText,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = SaffronDark
            )
        }
    }
}
