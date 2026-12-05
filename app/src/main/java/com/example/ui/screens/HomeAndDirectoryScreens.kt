package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DemoExamCatalog
import com.example.data.ExamAttemptEntity
import com.example.data.ExamPaperEntity
import com.example.ui.components.CategoryBannerIllustration
import com.example.ui.components.CategoryHighlightIllustration
import com.example.ui.components.ExamPrimaryButton
import com.example.ui.components.ExamShadowCard
import com.example.ui.components.ExamTopAppBar
import com.example.ui.components.OfflineMcqDownloadCard
import com.example.ui.components.StartTestActionButton
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette

private data class HomeShortcutAction(
    val label: String,
    val subtitle: String,
    val icon: ImageVector,
    val isNotification: Boolean = false,
    val testTag: String,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    attempts: List<ExamAttemptEntity>,
    downloadingMap: Map<String, Int>,
    onThemeClick: () -> Unit,
    onOpenMock: () -> Unit,
    onOpenPyq: () -> Unit,
    onOpenCurrentAffairs: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProgressDashboard: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val colors = MaterialTheme.colorScheme
    val isDarkMode = themeMode == AppThemeMode.DARK_SLATE
    val downloadedCount = papers.count { it.isDownloaded }
    val totalPacks = papers.size.coerceAtLeast(1)
    val avgAccuracy = if (attempts.isNotEmpty()) {
        attempts.map { it.accuracyPercent }.average().toInt()
    } else {
        75
    }

    val shortcuts = listOf(
        HomeShortcutAction(
            label = "Mock Tests",
            subtitle = "Full-length & topic tests",
            icon = Icons.AutoMirrored.Filled.Assignment,
            testTag = "home_card_mock",
            onClick = onOpenMock
        ),
        HomeShortcutAction(
            label = "PYQ",
            subtitle = "Previous-year questions",
            icon = Icons.Default.Description,
            testTag = "home_card_pyq",
            onClick = onOpenPyq
        ),
        HomeShortcutAction(
            label = "Current Affairs",
            subtitle = "Monthly updates",
            icon = Icons.Default.CalendarMonth,
            testTag = "home_card_current_affairs",
            onClick = onOpenCurrentAffairs
        ),
        HomeShortcutAction(
            label = "Notifications",
            subtitle = "Exam updates",
            icon = Icons.Default.Notifications,
            isNotification = true,
            testTag = "home_card_notification",
            onClick = onOpenNotifications
        )
    )

    val featuredPaper = papers.firstOrNull { it.paperId == "DEMO_OSSC_CGLRE" } ?: papers.firstOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Top Bar matching OdishaHomeScreen
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 12.dp, top = 8.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = colors.primary
            )
            Text(
                text = "Odisha Exam Prep",
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 10.dp),
                color = colors.primary,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = onThemeClick,
                modifier = Modifier.testTag("theme_quick_chip")
            ) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                    contentDescription = if (isDarkMode) "Switch to Paper Mode" else "Switch to Dark Mode",
                    tint = colors.primary
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Konark Wheel Exam Banner (switches cleanly between light & dark artwork)
            HomeExamBanner(
                artwork = if (isDarkMode) R.drawable.konark_wheel_dark else R.drawable.konark_wheel
            )

            // 2x2 Shortcut Grid
            shortcuts.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { action ->
                        HomeShortcutCard(
                            action = action,
                            hasNewNotifications = true,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                }
            }

            // Practice Progress Card
            HomeProgressCard(
                availablePacks = downloadedCount,
                totalPacks = totalPacks,
                testsTaken = attempts.size,
                accuracyPercent = avgAccuracy,
                onClick = onOpenProgressDashboard
            )

            // Featured Test Section
            if (featuredPaper != null) {
                Text(
                    text = "Featured Test",
                    color = colors.primary,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                HomeFeaturedCard(
                    paper = featuredPaper,
                    downloadProgress = downloadingMap[featuredPaper.paperId],
                    onDownloadClick = { onDownloadPaper(featuredPaper.paperId) },
                    onStartClick = { onAttendPaper(featuredPaper.paperId) }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HomeExamBanner(@DrawableRes artwork: Int) {
    val palette = LocalExamPalette.current
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(18.dp)
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 146.dp)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                ambientColor = palette.shadowTint.copy(alpha = 0.22f),
                spotColor = palette.shadowTint.copy(alpha = 0.34f)
            )
            .clip(shape)
            .background(colors.secondaryContainer)
            .border(1.2.dp, colors.outlineVariant, shape)
    ) {
        val bannerWidth = maxWidth
        Image(
            painter = painterResource(artwork),
            contentDescription = "Konark Sun Wheel",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .width(bannerWidth * 0.43f)
                .height(146.dp)
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .width(bannerWidth * 0.62f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Odisha\nGovt. Exams",
                color = colors.onSecondaryContainer,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "OPSC · OSSC · OSSSC",
                color = colors.onSecondaryContainer,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun HomeShortcutCard(
    action: HomeShortcutAction,
    hasNewNotifications: Boolean,
    modifier: Modifier = Modifier
) {
    val palette = LocalExamPalette.current
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(16.dp)
    OutlinedCard(
        onClick = action.onClick,
        shape = shape,
        border = androidx.compose.foundation.BorderStroke(1.2.dp, palette.cardBorder),
        colors = CardDefaults.outlinedCardColors(containerColor = colors.surface),
        elevation = CardDefaults.outlinedCardElevation(defaultElevation = 3.dp),
        modifier = modifier.testTag(action.testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 86.dp)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BadgedBox(
                badge = {
                    if (action.isNotification && hasNewNotifications) {
                        Badge(
                            modifier = Modifier.semantics {
                                contentDescription = "New notifications"
                            },
                            containerColor = Color(0xFFC46132)
                        )
                    }
                }
            ) {
                Icon(
                    imageVector = action.icon,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(23.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = action.label,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = action.subtitle,
                    color = colors.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun HomeProgressCard(
    availablePacks: Int,
    totalPacks: Int,
    testsTaken: Int,
    accuracyPercent: Int,
    onClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    val colors = MaterialTheme.colorScheme
    val fraction = if (totalPacks > 0) {
        (availablePacks.toFloat() / totalPacks).coerceIn(0f, 1f)
    } else 0f

    OutlinedCard(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.2.dp, palette.cardBorder),
        colors = CardDefaults.outlinedCardColors(containerColor = colors.surface),
        elevation = CardDefaults.outlinedCardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_progress_dashboard_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = null,
                    tint = colors.primary
                )
                Text(
                    text = "Practice Progress",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HomeProgressMetric("$availablePacks/$totalPacks", "Packs", Modifier.weight(1f))
                HomeMetricDivider()
                HomeProgressMetric(testsTaken.toString(), "Tests", Modifier.weight(0.8f))
                HomeMetricDivider()
                HomeProgressMetric("$accuracyPercent%", "Accuracy", Modifier.weight(1.25f))
            }
            val track = RoundedCornerShape(50)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(track)
                    .background(colors.outlineVariant)
                    .semantics { progressBarRangeInfo = ProgressBarRangeInfo(fraction, 0f..1f) }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .fillMaxHeight()
                        .clip(track)
                        .background(colors.primary)
                )
            }
        }
    }
}

@Composable
private fun HomeMetricDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(18.dp)
            .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f))
    )
}

@Composable
private fun HomeProgressMetric(value: String, label: String, modifier: Modifier) {
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(value) }
            append(" ")
            append(label)
        },
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurface,
        style = MaterialTheme.typography.bodySmall
    )
}

@Composable
private fun HomeFeaturedCard(
    paper: ExamPaperEntity,
    downloadProgress: Int?,
    onDownloadClick: () -> Unit,
    onStartClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    val colors = MaterialTheme.colorScheme
    val isDownloading = downloadProgress != null
    val scoreText = when {
        paper.lastScore != null -> "Score ${paper.lastScore}/${paper.totalMarks}"
        isDownloading -> "Downloading… ${downloadProgress}%"
        paper.isDownloaded -> "Offline Ready"
        else -> null
    }

    OutlinedCard(
        onClick = {
            if (paper.isDownloaded) onStartClick()
            else if (!isDownloading) onDownloadClick()
        },
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.2.dp, palette.cardBorder),
        colors = CardDefaults.outlinedCardColors(containerColor = colors.surface),
        elevation = CardDefaults.outlinedCardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.FactCheck,
                contentDescription = null,
                tint = colors.primary
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = paper.title,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "${paper.totalQuestionsLabel} questions · ${paper.durationMinutes} min",
                    color = colors.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
                scoreText?.let {
                    Text(
                        text = it,
                        color = colors.primary,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            StartTestActionButton(
                isDownloaded = paper.isDownloaded,
                downloadProgress = downloadProgress,
                onDownloadClick = onDownloadClick,
                onAttendClick = onStartClick,
                paperId = paper.paperId
            )
        }
    }
}

@Composable
fun MockDirectoryScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSelectCategory: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    var showOnlyOneDemoPerBoard by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Mock",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
            // Filter toggle allowing user to inspect either 1 demo entry per board or all 8 mockup exam sections
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Select Exam Category (Offline MCQ)",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = palette.textSecondary
                    )
                )
                Surface(
                    onClick = { showOnlyOneDemoPerBoard = !showOnlyOneDemoPerBoard },
                    shape = RoundedCornerShape(50),
                    color = palette.cardSecondarySurface,
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder),
                    modifier = Modifier.testTag("toggle_demo_view_mode")
                ) {
                    Text(
                        text = if (showOnlyOneDemoPerBoard) "Showing: 1 Demo/Board" else "All Exam Screens",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = palette.primaryBlue,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // OPSC Section
            BoardSectionCard(
                boardName = "OPSC",
                items = listOf(
                    MockBoardItem("OPSC_ASO", "ASO", Icons.Filled.AccountBalance)
                ),
                papers = papers,
                onItemClick = onSelectCategory
            )

            Spacer(modifier = Modifier.height(14.dp))

            // OSSC Section
            val osscItems = if (showOnlyOneDemoPerBoard) {
                listOf(MockBoardItem("OSSC_CGLRE", "CGLRE", Icons.Filled.AccountBalance))
            } else {
                listOf(
                    MockBoardItem("OSSC_CGLRE", "CGLRE", Icons.Filled.AccountBalance),
                    MockBoardItem("OSSC_CHSL", "CHSL", Icons.AutoMirrored.Filled.Assignment),
                    MockBoardItem("OSSC_CTSRE", "CTSRE", Icons.Filled.Settings),
                    MockBoardItem("OSSC_JE", "JE Civil & Mechanical", Icons.Filled.Engineering)
                )
            }
            BoardSectionCard(
                boardName = "OSSC",
                items = osscItems,
                papers = papers,
                onItemClick = onSelectCategory
            )

            Spacer(modifier = Modifier.height(14.dp))

            // OSSSC Section
            val ossscItems = if (showOnlyOneDemoPerBoard) {
                listOf(
                    MockBoardItem(
                        "OSSSC_CRE",
                        "OSSSC Combined Recruitment Examination",
                        Icons.Filled.Groups
                    )
                )
            } else {
                listOf(
                    MockBoardItem(
                        "OSSSC_CRE",
                        "OSSSC Combined Recruitment Examination",
                        Icons.Filled.Groups
                    ),
                    MockBoardItem(
                        "OSSSC_NURSING",
                        "Nursing Officer Recruitment",
                        Icons.Filled.LocalHospital
                    ),
                    MockBoardItem(
                        "OSSSC_FOREST",
                        "Forest & Excise Field Exams",
                        Icons.Filled.Extension
                    )
                )
            }
            BoardSectionCard(
                boardName = "OSSSC",
                items = ossscItems,
                papers = papers,
                onItemClick = onSelectCategory
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private data class MockBoardItem(
    val categoryId: String,
    val title: String,
    val icon: ImageVector
)

@Composable
private fun BoardSectionCard(
    boardName: String,
    items: List<MockBoardItem>,
    papers: List<ExamPaperEntity>,
    onItemClick: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val sectionShape = RoundedCornerShape(20.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 7.dp,
                shape = sectionShape,
                ambientColor = palette.shadowTint.copy(alpha = 0.22f),
                spotColor = palette.shadowTint.copy(alpha = 0.32f)
            )
            .clip(sectionShape)
            .background(palette.cardSecondarySurface)
            .border(1.35.dp, palette.cardBorderStrong, sectionShape)
            .padding(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 10.dp, start = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.AccountBalance,
                contentDescription = boardName,
                tint = palette.primaryBlue,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = boardName,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.primaryBlueDark,
                    fontWeight = FontWeight.ExtraBold
                )
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEach { item ->
                val demoPaper = papers.firstOrNull { it.categoryId == item.categoryId }
                val isDownloaded = demoPaper?.isDownloaded == true
                ExamShadowCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mock_item_${item.categoryId}"),
                    cornerRadius = 15.dp,
                    elevation = 5.dp,
                    onClick = { onItemClick(item.categoryId) },
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 13.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = if (isDownloaded) "1 Demo MCQ Pack • Downloaded Offline ✓"
                                else "1 Demo MCQ Pack • Tap to Download & Attend",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (isDownloaded) palette.successGreen else palette.textMuted
                                )
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Open",
                            tint = palette.textPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryDetailScreen(
    categoryId: String,
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit,
    onDeleteOfflinePaper: (String) -> Unit,
    onOpenBoardPyq: (String, String) -> Unit
) {
    val palette = LocalExamPalette.current
    val category = remember(categoryId) { DemoExamCatalog.getCategory(categoryId) }
    val demoPaper = papers.firstOrNull { it.paperId == category.demoPaperId }
        ?: DemoExamCatalog.initialDemoPapers().first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = category.topBarTitle,
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Top Category Hero Banner matching Screens 3..10 (and Home Dark Mode when dark)
            val isDark = palette.mode == AppThemeMode.DARK_SLATE
            val bannerShape = RoundedCornerShape(22.dp)
            val bannerGradient = when {
                isDark && category.isForestGreenBanner -> Brush.horizontalGradient(
                    listOf(Color(0xFF1F3527), Color(0xFF284231))
                )
                isDark -> Brush.horizontalGradient(
                    listOf(palette.bannerContainer, palette.bannerContainer)
                )
                category.isForestGreenBanner -> Brush.horizontalGradient(
                    listOf(Color(0xFF14532D), Color(0xFF15803D), Color(0xFF22C55E))
                )
                else -> Brush.horizontalGradient(
                    listOf(palette.primaryBlueDark, palette.primaryBlue, palette.primaryBlueLight)
                )
            }
            val bannerTextColor = if (isDark) palette.onBannerContainer else Color.White
            val bannerBorderColor = if (isDark) palette.cardBorder else Color.White.copy(alpha = 0.26f)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 14.dp,
                        shape = bannerShape,
                        ambientColor = palette.shadowTint.copy(alpha = 0.45f),
                        spotColor = palette.shadowTint.copy(alpha = 0.55f)
                    )
                    .clip(bannerShape)
                    .background(bannerGradient)
                    .border(1.4.dp, bannerBorderColor, bannerShape)
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = category.bannerTag,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = bannerTextColor.copy(alpha = 0.92f),
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = category.bannerBigTitle,
                            style = MaterialTheme.typography.headlineLarge.copy(
                                color = bannerTextColor,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = category.bannerSubtitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = bannerTextColor.copy(alpha = 0.9f)
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    CategoryBannerIllustration(type = category.bannerArtwork)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Side-by-side Mock Tests & Previous Year Questions (PYQ) cards matching Screens 3..10
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                ExamShadowCard(
                    modifier = Modifier
                        .weight(1f)
                        .height(124.dp),
                    cornerRadius = 18.dp,
                    elevation = 7.dp,
                    onClick = {
                        if (demoPaper.isDownloaded) onAttendPaper(demoPaper.paperId)
                        else onDownloadPaper(demoPaper.paperId)
                    },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Assignment,
                            contentDescription = "Mock Tests",
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(34.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Mock Tests",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = category.leftCardSubtitle,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.textSecondary
                            ),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                ExamShadowCard(
                    modifier = Modifier
                        .weight(1f)
                        .height(124.dp),
                    cornerRadius = 18.dp,
                    elevation = 7.dp,
                    onClick = { onOpenBoardPyq(category.board, demoPaper.filterTag) },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Description,
                            contentDescription = "Previous Year Questions",
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(34.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = category.rightCardTitle,
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = category.rightCardSubtitle,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.textSecondary
                            ),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 1 Demo Data Section: Download Locally for Offline Access -> Attend MCQ
            Text(
                text = "Offline MCQ Exam Paper (1 Demo Pack)",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = palette.textSecondary,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 2.dp)
            )

            OfflineMcqDownloadCard(
                paper = demoPaper,
                downloadProgress = downloadingMap[demoPaper.paperId],
                onDownloadClick = { onDownloadPaper(demoPaper.paperId) },
                onAttendClick = { onAttendPaper(demoPaper.paperId) },
                onDeleteOfflineClick = { onDeleteOfflinePaper(demoPaper.paperId) }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Highlights Card matching bottom of Screens 3..10
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 7.dp,
                contentPadding = PaddingValues(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = category.highlightHeading,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.primaryBlueDark,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        category.highlightBullets.forEach { bullet ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 3.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(palette.textPrimary)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = bullet,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    CategoryHighlightIllustration(
                        type = category.highlightArtwork,
                        tint = if (category.isForestGreenBanner) Color(0xFF15803D) else palette.primaryBlue
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun PyqSelectBoardScreen(
    themeMode: AppThemeMode,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSelectBoard: (String) -> Unit
) {
    val palette = LocalExamPalette.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "PYQ",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Top Banner matching Screen 11 (and Home Dark Mode when dark)
            val isDark = palette.mode == AppThemeMode.DARK_SLATE
            val bannerShape = RoundedCornerShape(22.dp)
            val bannerBg = if (isDark) {
                Brush.horizontalGradient(listOf(palette.bannerContainer, palette.bannerContainer))
            } else {
                Brush.horizontalGradient(
                    listOf(palette.primaryBlueDark, palette.primaryBlue, palette.primaryBlueLight)
                )
            }
            val bannerFg = if (isDark) palette.onBannerContainer else Color.White
            val bannerBorder = if (isDark) palette.cardBorder else Color.White.copy(alpha = 0.25f)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 13.dp,
                        shape = bannerShape,
                        ambientColor = palette.shadowTint.copy(alpha = 0.4f),
                        spotColor = palette.shadowTint.copy(alpha = 0.55f)
                    )
                    .clip(bannerShape)
                    .background(bannerBg)
                    .border(1.4.dp, bannerBorder, bannerShape)
                    .padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Previous Year\nQuestions (PYQ)",
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = bannerFg,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Solve real exam papers & know the pattern",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = bannerFg.copy(alpha = 0.9f)
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Assignment,
                        contentDescription = null,
                        tint = bannerFg,
                        modifier = Modifier.size(54.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Select Board",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.primaryBlueDark,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 12.dp, start = 4.dp)
            )

            val boards = listOf(
                Triple("OSSC", Icons.Filled.AccountBalance, "CGLRE"),
                Triple("OPSC", Icons.Filled.AccountBalance, "ASO"),
                Triple("OSSSC", Icons.Filled.Groups, "CRE")
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                boards.forEach { (board, icon, _) ->
                    ExamShadowCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pyq_board_$board"),
                        cornerRadius = 16.dp,
                        elevation = 6.dp,
                        onClick = { onSelectBoard(board) },
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(palette.primaryBlue.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = board,
                                    tint = palette.primaryBlue,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = board,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                                Text(
                                    text = "1 Demo Offline PYQ Paper Available",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = palette.textSecondary
                                    )
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Select $board",
                                tint = palette.textPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PyqBoardListScreen(
    board: String,
    initialFilter: String,
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onStartPaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val chips = when (board) {
        "OSSC" -> listOf("CGLRE", "CHSL", "CTSRE", "JE")
        "OPSC" -> listOf("ASO")
        else -> listOf("CRE", "NURSING", "FOREST")
    }
    var selectedChip by remember(board, initialFilter) {
        mutableStateOf(if (initialFilter in chips) initialFilter else chips.first())
    }

    // 1 Demo Data Paper for the selected section/chip as requested by the user
    val demoPaper = papers.firstOrNull {
        it.board == board && it.filterTag.equals(selectedChip, ignoreCase = true)
    } ?: papers.firstOrNull { it.board == board } ?: papers.first()

    val isDownloading = downloadingMap.containsKey(demoPaper.paperId)
    val progress = downloadingMap[demoPaper.paperId]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "$board – PYQ",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Horizontal Filter Chips matching Screen 12 (CGLRE, CHSL, CTSRE, JE)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                chips.forEach { chip ->
                    val isSelected = chip == selectedChip
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (isSelected) palette.primaryBlue else palette.cardSurface
                            )
                            .border(
                                1.dp,
                                if (isSelected) palette.primaryBlue else palette.cardBorder,
                                RoundedCornerShape(50)
                            )
                            .clickable { selectedChip = chip }
                            .padding(horizontal = 18.dp, vertical = 8.dp)
                            .testTag("pyq_chip_$chip")
                    ) {
                        Text(
                            text = chip,
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isSelected) palette.onPrimary else palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "1 Demo PYQ Paper (Offline Download & Attend)",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = palette.textSecondary,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            // Paper Card matching Screen 12 with compact right-side download icon
            ExamShadowCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pyq_demo_paper_card"),
                cornerRadius = 18.dp,
                elevation = 10.dp,
                borderColor = if (demoPaper.isDownloaded) palette.successGreen.copy(alpha = 0.65f) else palette.cardBorder,
                onClick = {
                    if (demoPaper.isDownloaded) onStartPaper(demoPaper.paperId)
                    else if (!isDownloading) onDownloadPaper(demoPaper.paperId)
                },
                contentPadding = PaddingValues(15.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(
                                if (demoPaper.isDownloaded) palette.successGreenBg else palette.cardSecondarySurface
                            )
                            .border(
                                1.2.dp,
                                if (demoPaper.isDownloaded) palette.successGreen.copy(alpha = 0.5f) else palette.cardBorder,
                                RoundedCornerShape(13.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (demoPaper.isDownloaded) Icons.Filled.CloudDone else Icons.Filled.Description,
                            contentDescription = null,
                            tint = if (demoPaper.isDownloaded) palette.successGreen else palette.primaryBlue,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = demoPaper.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = demoPaper.subtitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = palette.textSecondary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        if (isDownloading || demoPaper.isDownloaded) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (isDownloading) "Downloading… ${progress}%" else "Offline Ready",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (demoPaper.isDownloaded) palette.successGreen else palette.primaryBlue,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    StartTestActionButton(
                        isDownloaded = demoPaper.isDownloaded,
                        downloadProgress = progress,
                        onDownloadClick = { onDownloadPaper(demoPaper.paperId) },
                        onAttendClick = { onStartPaper(demoPaper.paperId) },
                        paperId = demoPaper.paperId
                    )
                }
            }

            if (demoPaper.isDownloaded) {
                Spacer(modifier = Modifier.height(20.dp))
                ExamPrimaryButton(
                    text = "Start Paper",
                    leadingIcon = Icons.Filled.PlayArrow,
                    onClick = { onStartPaper(demoPaper.paperId) },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "pyq_start_paper_button"
                )
            }
        }
    }
}
