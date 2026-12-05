package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DemoExamCatalog
import com.example.data.ExamPaperEntity
import com.example.data.MockSubjectInfo
import com.example.ui.components.ExamShadowCard
import com.example.ui.components.ExamTopAppBar
import com.example.ui.components.OfflineMcqDownloadCard
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette

private data class MockBoardCardInfo(
    val board: String,
    val subtitle: String,
    val countLabel: String,
    val icon: ImageVector
)

private data class MockSubCategoryItem(
    val categoryId: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

private fun subjectIconFor(subjectId: String): ImageVector = when (subjectId) {
    "SUBJ_ENGLISH" -> Icons.Filled.Translate
    "SUBJ_ODIA" -> Icons.Filled.AutoStories
    "SUBJ_GK" -> Icons.Filled.Public
    "SUBJ_ODISHA_GK" -> Icons.Filled.LocationCity
    "SUBJ_ECONOMICS" -> Icons.AutoMirrored.Filled.TrendingUp
    "SUBJ_COMPUTER" -> Icons.Filled.Computer
    "SUBJ_HISTORY" -> Icons.Filled.HistoryEdu
    "SUBJ_POLITY" -> Icons.Filled.Gavel
    "SUBJ_GEOGRAPHY" -> Icons.Filled.Terrain
    else -> Icons.Filled.AutoStories
}

@Composable
fun MockDirectoryScreen(
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSelectBoard: (String) -> Unit,
    onSelectSubject: (String) -> Unit
) {
    val palette = LocalExamPalette.current

    val examBoards = remember {
        listOf(
            MockBoardCardInfo(
                board = "OPSC",
                subtitle = "ASO & State Services",
                countLabel = "1 Exam",
                icon = Icons.Filled.AccountBalance
            ),
            MockBoardCardInfo(
                board = "OSSC",
                subtitle = "CGLRE, CHSL, CTSRE, JE",
                countLabel = "4 Exams",
                icon = Icons.AutoMirrored.Filled.Assignment
            ),
            MockBoardCardInfo(
                board = "OSSSC",
                subtitle = "CRE, Nursing, Forest",
                countLabel = "3 Exams",
                icon = Icons.Filled.Groups
            )
        )
    }

    val subjects = remember { DemoExamCatalog.subjects }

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

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Exams",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.primaryBlueDark,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(start = 2.dp)
            )

            // 2-Column Exam Board Grid (OPSC, OSSC, OSSSC)
            examBoards.chunked(2).forEach { rowBoards ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowBoards.forEach { boardInfo ->
                        val boardDownloadedCount = papers.count {
                            it.board.equals(boardInfo.board, ignoreCase = true) && it.isDownloaded
                        }
                        MockBoardGridCard(
                            boardInfo = boardInfo,
                            downloadedCount = boardDownloadedCount,
                            onClick = { onSelectBoard(boardInfo.board) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                    if (rowBoards.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Subjects",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.primaryBlueDark,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(start = 2.dp)
            )

            // 3x3 Subject Grid (English, Odia, GK, Odisha GK, Economics, Computer, History, Polity, Geography)
            subjects.chunked(3).forEach { rowSubjects ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowSubjects.forEach { subject ->
                        MockSubjectGridCard(
                            subject = subject,
                            icon = subjectIconFor(subject.id),
                            onClick = { onSelectSubject(subject.id) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                    repeat(3 - rowSubjects.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun MockBoardGridCard(
    boardInfo: MockBoardCardInfo,
    downloadedCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalExamPalette.current
    ExamShadowCard(
        modifier = modifier
            .heightIn(min = 122.dp)
            .testTag("mock_board_${boardInfo.board}"),
        cornerRadius = 18.dp,
        elevation = 7.dp,
        onClick = onClick,
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.primaryBlue.copy(alpha = 0.14f))
                    .border(
                        width = 1.dp,
                        color = palette.primaryBlue.copy(alpha = 0.28f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = boardInfo.icon,
                    contentDescription = boardInfo.board,
                    tint = palette.primaryBlue,
                    modifier = Modifier.size(23.dp)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open ${boardInfo.board}",
                tint = palette.textSecondary,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = boardInfo.board,
            style = MaterialTheme.typography.titleMedium.copy(
                color = palette.textPrimary,
                fontWeight = FontWeight.ExtraBold
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = boardInfo.subtitle,
            style = MaterialTheme.typography.bodySmall.copy(
                color = palette.textSecondary
            ),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (downloadedCount > 0) "${boardInfo.countLabel} · $downloadedCount Offline"
            else boardInfo.countLabel,
            style = MaterialTheme.typography.labelMedium.copy(
                color = if (downloadedCount > 0) palette.successGreen else palette.primaryBlue,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
private fun MockSubjectGridCard(
    subject: MockSubjectInfo,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalExamPalette.current
    ExamShadowCard(
        modifier = modifier
            .heightIn(min = 98.dp)
            .testTag("mock_subject_${subject.id}"),
        cornerRadius = 16.dp,
        elevation = 6.dp,
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(palette.primaryBlue.copy(alpha = 0.14f))
                    .border(
                        width = 1.dp,
                        color = palette.primaryBlue.copy(alpha = 0.25f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = subject.title,
                    tint = palette.primaryBlue,
                    modifier = Modifier.size(21.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = subject.title,
                style = MaterialTheme.typography.labelLarge.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    lineHeight = 16.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun MockBoardSubCategoriesScreen(
    board: String,
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSelectCategory: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val subCategories = remember(board) {
        when (board.uppercase()) {
            "OPSC" -> listOf(
                MockSubCategoryItem(
                    categoryId = "OPSC_ASO",
                    title = "ASO",
                    subtitle = "Assistant Section Officer",
                    icon = Icons.Filled.AccountBalance
                )
            )
            "OSSC" -> listOf(
                MockSubCategoryItem(
                    categoryId = "OSSC_CGLRE",
                    title = "CGLRE",
                    subtitle = "Combined Graduate Level Recruitment Exam",
                    icon = Icons.Filled.AccountBalance
                ),
                MockSubCategoryItem(
                    categoryId = "OSSC_CHSL",
                    title = "CHSL",
                    subtitle = "Combined Higher Secondary Level",
                    icon = Icons.AutoMirrored.Filled.Assignment
                ),
                MockSubCategoryItem(
                    categoryId = "OSSC_CTSRE",
                    title = "CTSRE",
                    subtitle = "Combined Technical Services Recruitment Exam",
                    icon = Icons.Filled.Settings
                ),
                MockSubCategoryItem(
                    categoryId = "OSSC_JE",
                    title = "JE Civil & Mechanical",
                    subtitle = "Junior Engineer Civil & Mechanical",
                    icon = Icons.Filled.Engineering
                )
            )
            else -> listOf(
                MockSubCategoryItem(
                    categoryId = "OSSSC_CRE",
                    title = "OSSSC Combined Recruitment Examination",
                    subtitle = "RI · ARI · Amin · SFS · ICDS Supervisor",
                    icon = Icons.Filled.Groups
                ),
                MockSubCategoryItem(
                    categoryId = "OSSSC_NURSING",
                    title = "Nursing Officer Recruitment",
                    subtitle = "State Nursing Officer Mock & PYQ",
                    icon = Icons.Filled.LocalHospital
                ),
                MockSubCategoryItem(
                    categoryId = "OSSSC_FOREST",
                    title = "Forest & Excise Field Exams",
                    subtitle = "Forest Guard · Forester · Excise Constable",
                    icon = Icons.Filled.Extension
                )
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "$board – Exams",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            subCategories.forEach { item ->
                val demoPaper = papers.firstOrNull { it.categoryId == item.categoryId }
                val isDownloaded = demoPaper?.isDownloaded == true
                ExamShadowCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mock_item_${item.categoryId}"),
                    cornerRadius = 16.dp,
                    elevation = 7.dp,
                    onClick = { onSelectCategory(item.categoryId) },
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(palette.primaryBlue.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = palette.primaryBlue,
                                modifier = Modifier.size(23.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = palette.textSecondary
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (isDownloaded) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "Offline Ready",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = palette.successGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Open ${item.title}",
                            tint = palette.textPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SubjectMockDetailScreen(
    subjectId: String,
    themeMode: AppThemeMode,
    papers: List<ExamPaperEntity>,
    downloadingMap: Map<String, Int>,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadPaper: (String) -> Unit,
    onAttendPaper: (String) -> Unit,
    onDeleteOfflinePaper: (String) -> Unit
) {
    val palette = LocalExamPalette.current
    val isDark = palette.mode == AppThemeMode.DARK_SLATE
    val subject = remember(subjectId) { DemoExamCatalog.getSubject(subjectId) }
    val paper = papers.firstOrNull { it.paperId == subject.demoPaperId }
        ?: DemoExamCatalog.initialDemoPapers().firstOrNull { it.paperId == subject.demoPaperId }
        ?: DemoExamCatalog.initialDemoPapers().first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = subject.title,
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            val bannerShape = RoundedCornerShape(20.dp)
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
                        elevation = 11.dp,
                        shape = bannerShape,
                        ambientColor = palette.shadowTint.copy(alpha = 0.35f),
                        spotColor = palette.shadowTint.copy(alpha = 0.45f)
                    )
                    .clip(bannerShape)
                    .background(bannerBg)
                    .border(1.3.dp, bannerBorder, bannerShape)
                    .padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "SUBJECT PRACTICE",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = bannerFg.copy(alpha = 0.85f),
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = subject.title,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                color = bannerFg,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = subject.subtitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = bannerFg.copy(alpha = 0.9f)
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(bannerFg.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = subjectIconFor(subject.id),
                            contentDescription = subject.title,
                            tint = bannerFg,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Practice Test",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = palette.primaryBlueDark,
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(bottom = 8.dp, start = 2.dp)
            )

            OfflineMcqDownloadCard(
                paper = paper,
                downloadProgress = downloadingMap[paper.paperId],
                onDownloadClick = { onDownloadPaper(paper.paperId) },
                onAttendClick = { onAttendPaper(paper.paperId) },
                onDeleteOfflineClick = { onDeleteOfflinePaper(paper.paperId) }
            )

            Spacer(modifier = Modifier.height(18.dp))

            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 6.dp,
                contentPadding = PaddingValues(16.dp)
            ) {
                Text(
                    text = "Key Topics Covered",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.primaryBlueDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                subject.topics.forEach { topic ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 3.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(palette.primaryBlue)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = topic,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
