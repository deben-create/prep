package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Factory
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExamAttemptEntity
import com.example.data.ExamPaperEntity
import com.example.data.McqQuestionEntity
import com.example.ui.components.ExamPrimaryButton
import com.example.ui.components.ExamShadowCard
import com.example.ui.components.ExamTopAppBar
import com.example.ui.components.OfflineMcqDownloadCard
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette

@Composable
fun CurrentAffairsScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val tabs = listOf("Daily", "Weekly", "Monthly")
    var selectedTab by remember { mutableStateOf("Daily") }

    // 1 Demo Data item per Current Affairs tab matching Screen 18
    val demoHeadline = when (selectedTab) {
        "Daily" -> Triple(
            "Odisha Announces New Industrial Policy 2026",
            "30 Nov 2026",
            Icons.Filled.Factory
        )
        "Weekly" -> Triple(
            "ISRO Launches New Earth Observation Satellite",
            "29 Nov 2026",
            Icons.Filled.RocketLaunch
        )
        else -> Triple(
            "Odisha Tops in Forest Cover Increase",
            "26 Nov 2026",
            Icons.Filled.Forest
        )
    }

    val caPaper = papers.firstOrNull { it.paperId == "DEMO_CA_2026" } ?: papers.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Current Affairs",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Filter Pills: Daily, Weekly, Monthly matching Screen 18
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                tabs.forEach { tab ->
                    val isSelected = tab == selectedTab
                    Box(
                        modifier = Modifier
                            .shadow(
                                elevation = if (isSelected) 7.dp else 3.dp,
                                shape = RoundedCornerShape(50),
                                ambientColor = palette.shadowTint.copy(alpha = 0.25f),
                                spotColor = palette.shadowTint.copy(alpha = 0.35f)
                            )
                            .clip(RoundedCornerShape(50))
                            .background(if (isSelected) palette.primaryBlue else palette.cardSurface)
                            .border(
                                1.35.dp,
                                if (isSelected) palette.primaryBlueDark else palette.cardBorderStrong,
                                RoundedCornerShape(50)
                            )
                            .clickable { selectedTab = tab }
                            .padding(horizontal = 20.dp, vertical = 9.dp)
                            .testTag("ca_tab_$tab")
                    ) {
                        Text(
                            text = tab,
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isSelected) palette.onPrimary else palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "1 Demo Current Affairs Entry ($selectedTab)",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = palette.textSecondary,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            // Current Affairs Headline Card matching Screen 18
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 7.dp,
                onClick = {
                    if (caPaper.isDownloaded) onAttendPaper(caPaper.paperId)
                    else onDownloadPaper(caPaper.paperId)
                },
                contentPadding = PaddingValues(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val isDark = palette.mode == AppThemeMode.DARK_SLATE
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                if (isDark) {
                                    Brush.linearGradient(listOf(palette.navIndicatorBg, palette.navIndicatorBg))
                                } else {
                                    Brush.linearGradient(
                                        listOf(palette.primaryBlueDark, palette.primaryBlueLight)
                                    )
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = demoHeadline.third,
                            contentDescription = null,
                            tint = if (isDark) palette.primaryBlue else Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = demoHeadline.first,
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = demoHeadline.second,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.textMuted
                            )
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = palette.textPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Offline Current Affairs MCQ Quiz",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            OfflineMcqDownloadCard(
                paper = caPaper.copy(title = "${demoHeadline.first} (MCQ Test)"),
                downloadProgress = downloadingMap[caPaper.paperId],
                onDownloadClick = { onDownloadPaper(caPaper.paperId) },
                onAttendClick = { onAttendPaper(caPaper.paperId) }
            )
        }
    }
}

@Composable
fun NotificationsScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val tabs = listOf("All", "OPSC", "OSSC", "OSSSC")
    var selectedTab by remember { mutableStateOf("All") }

    // 1 Demo Notification Item per tab matching Screen 19
    val demoNotification = when (selectedTab) {
        "All", "OPSC" -> Pair("OPSC ASO 2026 – Notification Released", "30 Nov 2026")
        "OSSC" -> Pair("OSSC CGLRE – Exam Date Announced", "28 Nov 2026")
        else -> Pair("OSSSC Nursing Officer – Admit Card Out", "26 Nov 2026")
    }

    val notifPaper = papers.firstOrNull { it.paperId == "DEMO_NOTIF_2026" } ?: papers.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Notifications",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                tabs.forEach { tab ->
                    val isSelected = tab == selectedTab
                    Box(
                        modifier = Modifier
                            .shadow(
                                elevation = if (isSelected) 7.dp else 3.dp,
                                shape = RoundedCornerShape(50),
                                ambientColor = palette.shadowTint.copy(alpha = 0.25f),
                                spotColor = palette.shadowTint.copy(alpha = 0.35f)
                            )
                            .clip(RoundedCornerShape(50))
                            .background(if (isSelected) palette.primaryBlue else palette.cardSurface)
                            .border(
                                1.35.dp,
                                if (isSelected) palette.primaryBlueDark else palette.cardBorderStrong,
                                RoundedCornerShape(50)
                            )
                            .clickable { selectedTab = tab }
                            .padding(horizontal = 18.dp, vertical = 9.dp)
                            .testTag("notif_tab_$tab")
                    ) {
                        Text(
                            text = tab,
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isSelected) palette.onPrimary else palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "1 Demo Exam Alert ($selectedTab)",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = palette.textSecondary,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            // Notification Card matching Screen 19
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 7.dp,
                onClick = {
                    if (notifPaper.isDownloaded) onAttendPaper(notifPaper.paperId)
                    else onDownloadPaper(notifPaper.paperId)
                },
                contentPadding = PaddingValues(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(palette.primaryBlue.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = null,
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .align(Alignment.TopEnd)
                                .offset(x = (-6).dp, y = 6.dp)
                                .clip(CircleShape)
                                .background(palette.dangerRed)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = demoNotification.first,
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = demoNotification.second,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.textMuted
                            )
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = palette.textPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Attached Syllabus Pattern Offline MCQ Test",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            OfflineMcqDownloadCard(
                paper = notifPaper.copy(title = demoNotification.first),
                downloadProgress = downloadingMap[notifPaper.paperId],
                onDownloadClick = { onDownloadPaper(notifPaper.paperId) },
                onAttendClick = { onAttendPaper(notifPaper.paperId) }
            )
        }
    }
}

@Composable
fun ShopScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val subjects = listOf(
        Triple("ODIA", "Books, eNotes & Practice Sets", Icons.Filled.MenuBook),
        Triple("ENGLISH", "Books, eNotes & Practice Sets", Icons.Filled.MenuBook),
        Triple("GK", "General Knowledge & Current Affairs", Icons.Filled.Public),
        Triple("MATH", "Quantitative Aptitude & Practice", Icons.Filled.Calculate)
    )
    var selectedSubject by remember { mutableStateOf("ODIA") }
    val shopPaper = papers.firstOrNull { it.paperId == "DEMO_SHOP_ODIA" } ?: papers.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Shop",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Subject Cards matching Screen 20
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                subjects.forEach { (title, subtitle, icon) ->
                    val isSelected = selectedSubject == title
                    ExamShadowCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("shop_card_$title"),
                        cornerRadius = 18.dp,
                        elevation = if (isSelected) 12.dp else 9.dp,
                        borderColor = if (isSelected) palette.primaryBlue else palette.cardBorder,
                        borderWidth = if (isSelected) 2.dp else 1.35.dp,
                        onClick = { selectedSubject = title },
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(palette.primaryBlue.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = title,
                                    tint = palette.primaryBlue,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                                Text(
                                    text = subtitle,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = palette.textSecondary
                                    )
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = palette.textPrimary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "1 Demo Practice Set for $selectedSubject (Free Offline Download)",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            OfflineMcqDownloadCard(
                paper = shopPaper.copy(
                    title = "$selectedSubject – Practice MCQ Set",
                    subtitle = "100 Questions • 90 Minutes"
                ),
                downloadProgress = downloadingMap[shopPaper.paperId],
                onDownloadClick = { onDownloadPaper(shopPaper.paperId) },
                onAttendClick = { onAttendPaper(shopPaper.paperId) }
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ProfileScreen(
    themeMode: AppThemeMode,
    notificationsEnabled: Boolean,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onOpenMyTestsAndReports: () -> Unit,
    onOpenMyPurchases: () -> Unit,
    onOpenSavedQuestions: () -> Unit
) {
    val palette = LocalExamPalette.current
    var dialogTitle by remember { mutableStateOf<String?>(null) }
    var dialogMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Profile",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)) {
            // Avatar + Exam Aspirant Header matching Image 1
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                val isDark = palette.mode == AppThemeMode.DARK_SLATE
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(
                            if (isDark) {
                                Brush.linearGradient(listOf(palette.navIndicatorBg, palette.navIndicatorBg))
                            } else {
                                Brush.linearGradient(
                                    listOf(Color(0xFF6093FF), palette.primaryBlue)
                                )
                            }
                        )
                        .border(2.dp, if (isDark) palette.primaryBlue else Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Exam Aspirant Avatar",
                        tint = if (isDark) palette.primaryBlue else Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Exam Aspirant",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = palette.textPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "exam.odisha@gmail.com",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = palette.textSecondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 7-Row Profile Menu Card matching Image 1 exact layout, icons, toggle, and shadow
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 22.dp,
                elevation = 13.dp,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
            ) {
                ProfileMenuRow(
                    icon = Icons.AutoMirrored.Filled.Assignment,
                    title = "My Tests & Reports",
                    onClick = onOpenMyTestsAndReports,
                    testTag = "profile_my_tests_reports"
                )
                HorizontalDivider(color = palette.dividerColor)
                ProfileMenuRow(
                    icon = Icons.Filled.ShoppingBasket,
                    title = "My Purchases (Shop)",
                    onClick = onOpenMyPurchases,
                    testTag = "profile_my_purchases"
                )
                HorizontalDivider(color = palette.dividerColor)
                ProfileMenuRow(
                    icon = Icons.Filled.StarBorder,
                    title = "Saved Questions",
                    onClick = onOpenSavedQuestions,
                    testTag = "profile_saved_questions"
                )
                HorizontalDivider(color = palette.dividerColor)

                // Notifications Row with Blue Toggle Switch matching Image 1
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.NotificationsNone,
                        contentDescription = "Notifications",
                        tint = palette.primaryBlueDark,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Notifications",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = palette.textPrimary,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    Switch(
                        checked = notificationsEnabled,
                        onCheckedChange = onToggleNotifications,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = palette.onPrimary,
                            checkedTrackColor = palette.primaryBlue,
                            uncheckedThumbColor = palette.textMuted,
                            uncheckedTrackColor = palette.cardSecondarySurface
                        ),
                        modifier = Modifier.testTag("profile_notifications_switch")
                    )
                }

                HorizontalDivider(color = palette.dividerColor)
                ProfileMenuRow(
                    icon = Icons.Filled.Settings,
                    title = if (themeMode == AppThemeMode.DARK_SLATE) "Dark Mode: On" else "Dark Mode: Off",
                    onClick = onThemeClick,
                    testTag = "profile_app_settings"
                )
                HorizontalDivider(color = palette.dividerColor)
                ProfileMenuRow(
                    icon = Icons.AutoMirrored.Filled.HelpOutline,
                    title = "Help & Support",
                    onClick = {
                        dialogTitle = "Help & Support"
                        dialogMessage = "All MCQ papers can be downloaded locally for 100% offline access. Tap 'Download MCQ Offline' on any exam pack, then tap 'Start Paper' to attend the timed exam."
                    },
                    testTag = "profile_help_support"
                )
                HorizontalDivider(color = palette.dividerColor)
                ProfileMenuRow(
                    icon = Icons.Filled.Info,
                    title = "About",
                    onClick = {
                        dialogTitle = "About Odisha Exam Practice"
                        dialogMessage = "Odisha Govt. Exams Practice App (OPSC, OSSC, OSSSC) with offline local MCQ storage, Progress Tracking Dashboard, and Eye-Care Paper Mode."
                    },
                    testTag = "profile_about"
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (dialogTitle != null && dialogMessage != null) {
        AlertDialog(
            onDismissRequest = { dialogTitle = null },
            containerColor = palette.cardSurface,
            title = {
                Text(
                    text = dialogTitle.orEmpty(),
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
            },
            text = {
                Text(
                    text = dialogMessage.orEmpty(),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = palette.textSecondary
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = { dialogTitle = null }) {
                    Text("Close", color = palette.primaryBlue, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    testTag: String
) {
    val palette = LocalExamPalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp)
            .testTag(testTag)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = palette.primaryBlueDark,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                color = palette.textPrimary,
                fontWeight = FontWeight.ExtraBold
            ),
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = palette.textPrimary
        )
    }
}

@Composable
fun ProgressDashboardScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    attempts: List<ExamAttemptEntity>,
    bookmarkedCount: Int,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadAllClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit,
    onDeleteOfflinePaper: (String) -> Unit,
    onReviewAttempt: (ExamAttemptEntity) -> Unit
) {
    val palette = LocalExamPalette.current
    val downloadedCount = papers.count { it.isDownloaded }
    val totalCount = papers.size.coerceAtLeast(1)
    val avgAccuracy = if (attempts.isNotEmpty()) {
        attempts.map { it.accuracyPercent }.average().toInt()
    } else 76
    val totalQuestionsSolved = if (attempts.isNotEmpty()) {
        attempts.sumOf { it.correctCount + it.wrongCount }
    } else 100

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Offline Progress Dashboard",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Top Visual Accuracy & Offline Readiness Card
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                elevation = 8.dp,
                contentPadding = PaddingValues(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier.size(94.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        val ringColor = palette.primaryBlue
                        val trackColor = palette.cardSecondarySurface
                        Canvas(modifier = Modifier.size(86.dp)) {
                            drawArc(
                                color = trackColor,
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = 22f, cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = ringColor,
                                startAngle = -90f,
                                sweepAngle = (avgAccuracy / 100f) * 360f,
                                useCenter = false,
                                style = Stroke(width = 22f, cap = StrokeCap.Round)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$avgAccuracy%",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = palette.primaryBlue,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                            Text(
                                text = "Accuracy",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = palette.textSecondary,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Offline Exam Readiness",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "• Offline Packs Downloaded: $downloadedCount / $totalCount",
                            style = MaterialTheme.typography.bodyMedium.copy(color = palette.textSecondary)
                        )
                        Text(
                            text = "• Total MCQs Practiced: $totalQuestionsSolved",
                            style = MaterialTheme.typography.bodyMedium.copy(color = palette.textSecondary)
                        )
                        Text(
                            text = "• Saved Bookmarks: $bookmarkedCount MCQs",
                            style = MaterialTheme.typography.bodyMedium.copy(color = palette.textSecondary)
                        )
                    }
                }

                if (downloadedCount < totalCount) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.cardSecondarySurface)
                            .border(1.2.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                            .clickable(onClick = onDownloadAllClick)
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                            .testTag("download_all_offline_button"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Download All Remaining Packs",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(palette.primaryBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CloudDownload,
                                contentDescription = "Download All Offline",
                                tint = palette.onPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Subject-wise Mastery Breakdown
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 7.dp,
                contentPadding = PaddingValues(16.dp)
            ) {
                Text(
                    text = "Subject-wise MCQ Mastery",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
                Spacer(modifier = Modifier.height(10.dp))
                val subjectStats = listOf(
                    "Odisha GK & Heritage" to 0.85f,
                    "Odisha History & Polity" to 0.78f,
                    "Odia Grammar (ବ୍ୟାକରଣ)" to 0.80f,
                    "English & Reasoning" to 0.72f,
                    "Quantitative Aptitude" to 0.70f
                )
                subjectStats.forEach { (subject, ratio) ->
                    Column(modifier = Modifier.padding(vertical = 5.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = subject,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "${(ratio * 100).toInt()}%",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = palette.primaryBlue,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { ratio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(RoundedCornerShape(50)),
                            color = palette.primaryBlue,
                            trackColor = palette.cardSecondarySurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Recent Exam Attempts History
            if (attempts.isNotEmpty()) {
                Text(
                    text = "Completed Test Reports (${attempts.size})",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    attempts.forEach { attempt ->
                        ExamShadowCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 16.dp,
                            elevation = 6.dp,
                            onClick = { onReviewAttempt(attempt) },
                            contentPadding = PaddingValues(14.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = attempt.paperTitle,
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            color = palette.textPrimary,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    )
                                    Text(
                                        text = "Score: ${attempt.scaledScoreOutOf100}/${attempt.totalQuestions} • Accuracy: ${attempt.accuracyPercent}%",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            color = palette.successGreen,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                                Text(
                                    text = "View Solutions >",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = palette.primaryBlue,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
            }

            // Offline MCQ Pack Manager (Download Locally -> Attend MCQ)
            Text(
                text = "All Offline MCQ Exam Packs ($downloadedCount/$totalCount Downloaded)",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 10.dp, start = 4.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                papers.forEach { paper ->
                    OfflineMcqDownloadCard(
                        paper = paper,
                        downloadProgress = downloadingMap[paper.paperId],
                        onDownloadClick = { onDownloadPaper(paper.paperId) },
                        onAttendClick = { onAttendPaper(paper.paperId) },
                        onDeleteOfflineClick = { onDeleteOfflinePaper(paper.paperId) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SavedQuestionsScreen(
    themeMode: AppThemeMode,
    bookmarkedQuestions: List<McqQuestionEntity>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit
) {
    val palette = LocalExamPalette.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Saved Questions",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            if (bookmarkedQuestions.isEmpty()) {
                ExamShadowCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 18.dp,
                    elevation = 6.dp,
                    contentPadding = PaddingValues(24.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bookmark,
                            contentDescription = null,
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "No Saved MCQ Questions Yet",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Tap the bookmark icon during any offline MCQ exam to save important questions and explanations here for revision.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = palette.textSecondary
                            )
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    bookmarkedQuestions.forEach { q ->
                        ExamShadowCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 18.dp,
                            elevation = 6.dp,
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Text(
                                text = "Q${q.questionNumber}. ${q.questionText}",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            val correctLabel = listOf(q.optionA, q.optionB, q.optionC, q.optionD)
                                .getOrElse(q.correctOptionIndex) { q.optionB }
                            Text(
                                text = "Correct Answer: $correctLabel",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = palette.successGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = palette.textSecondary
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
