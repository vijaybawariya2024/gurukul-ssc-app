package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.LocalizedStrings
import com.example.data.model.Medium
import com.example.data.model.SubscriptionPlanConfig
import com.example.ui.components.ActivationCodeSection
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldCorrect
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDark
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronDark
import com.example.ui.theme.SaffronOrange
import com.example.util.SupportLinks

@Composable
fun UpgradeProScreen(
    medium: Medium,
    isProUnlocked: Boolean,
    proExpiresAtMillis: Long = 0L,
    isUpdating: Boolean,
    isAwaitingPaymentConfirmation: Boolean = false,
    activationError: String? = null,
    studentName: String = "",
    studentMobile: String = "",
    studentEmail: String = "",
    onPaymentPageOpened: () -> Unit = {},
    onActivateWithCode: (String) -> Unit = {},
    onClearActivationError: () -> Unit = {},
    onShowMessage: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val strings = LocalizedStrings.forMedium(medium)

    val launchRazorpay: () -> Unit = {
        val opened = SupportLinks.openRazorpayPaymentLink(
            context = context,
            studentName = studentName,
            mobileNumber = studentMobile,
            email = studentEmail
        )
        if (opened) {
            onPaymentPageOpened()
        } else {
            onShowMessage("Unable to open Razorpay payment page. Please check your browser.")
        }
    }

    val launchActivationHelp: () -> Unit = {
        val opened = SupportLinks.openActivationHelpWhatsApp(
            context = context,
            studentName = studentName,
            mobileNumber = studentMobile,
            email = studentEmail
        )
        if (!opened) {
            onShowMessage("Unable to open WhatsApp on this device.")
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 64.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Pro Discounted Pricing Hero Banner (₹2,500 -> ₹599 / 6 Months • 76% OFF)
            if (!isProUnlocked) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(RoyalBlue, RoyalBlueDark, Color(0xFF312E81))
                                    )
                                )
                                .padding(22.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.WorkspacePremium,
                                        contentDescription = null,
                                        tint = AcademicGold,
                                        modifier = Modifier.size(30.dp)
                                    )
                                    Surface(
                                        color = Color(0xFF16A34A),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.LocalOffer,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Text(
                                                text = strings.discountOfferBadge,
                                                color = Color.White,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = strings.upgradeHeading,
                                    color = Color.White,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = strings.upgradeSubtitle,
                                    color = Color.White.copy(alpha = 0.88f),
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                // Struck-through ₹2,500 + Bold Large ₹599 / 6 Months + Save ₹1,901 badge
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = strings.originalPriceTag,
                                        color = Color(0xFFFCA5A5),
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Bold,
                                        textDecoration = TextDecoration.LineThrough
                                    )
                                    Text(
                                        text = strings.offerPriceTag,
                                        color = Color(0xFF4ADE80),
                                        style = MaterialTheme.typography.displaySmall,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        color = AcademicGold.copy(alpha = 0.24f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = strings.saveOfferAmountLabel,
                                            color = AcademicGold,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(
                                        text = strings.planValidity,
                                        color = Color.White.copy(alpha = 0.85f),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }

                                // Single registered Mobile Number & Email ID access rule
                                Surface(
                                    color = Color.White.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Devices,
                                            contentDescription = null,
                                            tint = AcademicGold,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = strings.singleAccountValidityNote,
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Helpful prompt after returning from Razorpay checkout
            if (!isProUnlocked && isAwaitingPaymentConfirmation) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("waiting_payment_confirmation_card"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = RoyalBlueContainer),
                        border = BorderStroke(1.5.dp, RoyalBlue)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.HourglassTop,
                                    contentDescription = null,
                                    tint = RoyalBlue,
                                    modifier = Modifier.size(26.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = strings.waitingPaymentTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = RoyalBlueDark
                                    )
                                    Text(
                                        text = "$studentEmail • +91 $studentMobile",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = RoyalBlue,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Text(
                                text = strings.paymentInstructionsNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Current Unlock Status & Razorpay Checkout Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isProUnlocked) EmeraldContainer else SaffronContainer
                    ),
                    border = BorderStroke(
                        1.5.dp,
                        if (isProUnlocked) EmeraldCorrect else SaffronOrange
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (isProUnlocked) Icons.Default.Verified else Icons.Default.LockOpen,
                                contentDescription = null,
                                tint = if (isProUnlocked) EmeraldCorrect else SaffronDark,
                                modifier = Modifier.size(26.dp)
                            )
                            Column {
                                Text(
                                    text = strings.currentStatusLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                val statusHeading = if (isProUnlocked) {
                                    strings.proActiveValidTillFormat(
                                        SubscriptionPlanConfig.formatExpiryDate(proExpiresAtMillis)
                                    )
                                } else {
                                    strings.freePlanStatus
                                }
                                Text(
                                    text = statusHeading,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isProUnlocked) EmeraldCorrect else SaffronDark
                                )
                            }
                        }

                        if (isProUnlocked) {
                            val daysLeft = SubscriptionPlanConfig.remainingDays(proExpiresAtMillis)
                            Text(
                                text = "${strings.proActiveMessage} ($daysLeft / ${SubscriptionPlanConfig.VALIDITY_DAYS} Days remaining)",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF14532D)
                            )
                        } else {
                            Button(
                                onClick = launchRazorpay,
                                enabled = !isUpdating,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("activate_pro_599_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SaffronOrange,
                                    contentColor = Color.White
                                )
                            ) {
                                Icon(Icons.Default.WorkspacePremium, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = strings.activateProButton,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = strings.paymentInstructionsNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF7C2D12),
                                fontWeight = FontWeight.Medium
                            )

                            ActivationCodeSection(
                                strings = strings,
                                isUpdating = isUpdating,
                                activationError = activationError,
                                onCodeChanged = onClearActivationError,
                                onActivateWithCode = onActivateWithCode,
                                onGetActivationCodeHelp = launchActivationHelp
                            )
                        }
                    }
                }
            }

            // Feature Comparison Heading
            item {
                Text(
                    text = strings.featureCompareHeading,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Pro ₹599 (6 Months / 180 Days) Features Card
            item {
                PlanFeatureCard(
                    title = "Gurukul ${strings.proBadge} — 6 Months (76% OFF)",
                    accentColor = RoyalBlue,
                    features = strings.proFeaturesList + strings.singleAccountValidityNote
                )
            }

            // Free Features Card
            item {
                PlanFeatureCard(
                    title = strings.freeMockBadge,
                    accentColor = EmeraldCorrect,
                    features = strings.freeFeaturesList
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun PlanFeatureCard(
    title: String,
    accentColor: Color,
    features: List<String>
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            features.forEach { feature ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
