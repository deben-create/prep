package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExamAttemptEntity
import com.example.data.ExamPaperEntity
import com.example.data.McqQuestionEntity
import com.example.ui.ActiveExamSessionState
import com.example.ui.components.ExamPrimaryButton
import com.example.ui.components.ExamShadowCard
import com.example.ui.components.ExamTopAppBar
import com.example.ui.components.GoldenTrophyArtwork
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette
import java.util.Locale

@Composable
fun ExamInstructionsScreen(
    paper: ExamPaperEntity,
    themeMode: AppThemeMode,
    downloadProgress: Int?,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onDownloadClick: () -> Unit,
    onStartTestClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    val isDownloading = downloadProgress != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = paper.title,
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Exam Instructions",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = palette.primaryBlueDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                    Text(
                        text = when {
                            isDownloading -> "Saving offline… ${downloadProgress}%"
                            paper.isDownloaded -> "Offline Ready"
                            else -> "Tap Start Test to save offline & begin"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = if (paper.isDownloaded) palette.successGreen else palette.textSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 5-Row Specification Card matching Screen 13
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 7.dp,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                InstructionInfoRow(
                    icon = Icons.AutoMirrored.Filled.Assignment,
                    text = "Total Questions: ${paper.totalQuestionsLabel}"
                )
                HorizontalDivider(color = palette.dividerColor)
                InstructionInfoRow(
                    icon = Icons.Filled.CheckBox,
                    text = "Total Marks: ${paper.totalMarks}"
                )
                HorizontalDivider(color = palette.dividerColor)
                InstructionInfoRow(
                    icon = Icons.Filled.AccessTime,
                    text = "Time: ${paper.durationMinutes} Minutes"
                )
                HorizontalDivider(color = palette.dividerColor)
                InstructionInfoRow(
                    icon = Icons.Filled.TrackChanges,
                    text = "Marking: +1 for correct, 0 for wrong"
                )
                HorizontalDivider(color = palette.dividerColor)
                InstructionInfoRow(
                    icon = Icons.Filled.Language,
                    text = "Language: English / Odia"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // "Please read carefully:" card matching Screen 13
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 18.dp,
                elevation = 6.dp,
                contentPadding = PaddingValues(16.dp)
            ) {
                Text(
                    text = "Please read carefully:",
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = palette.primaryBlueDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                val notes = listOf(
                    "All questions are MCQ with one correct answer.",
                    "Timer will start once you begin the test.",
                    "You can review and change answers.",
                    "Click 'Submit Test' to see your result."
                )
                notes.forEach { note ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 3.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(CircleShape)
                                .background(palette.textPrimary)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = note,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            ExamPrimaryButton(
                text = if (isDownloading) "Preparing… ${downloadProgress}%" else "Start Test",
                enabled = !isDownloading,
                onClick = {
                    if (paper.isDownloaded) onStartTestClick()
                    else onDownloadClick()
                },
                modifier = Modifier.fillMaxWidth(),
                testTag = "start_test_button"
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun InstructionInfoRow(
    icon: ImageVector,
    text: String
) {
    val palette = LocalExamPalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 11.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = palette.primaryBlue,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall.copy(
                color = palette.textPrimary,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
fun ActiveMcqExamScreen(
    session: ActiveExamSessionState,
    themeMode: AppThemeMode,
    showOdia: Boolean,
    fontScale: Float,
    onBackClick: () -> Unit,
    onCycleThemeClick: () -> Unit,
    onOpenPaletteClick: () -> Unit,
    onToggleFontSize: () -> Unit,
    onToggleOdiaLanguage: () -> Unit,
    onToggleBookmark: (Int) -> Unit,
    onSelectOption: (Int, Int) -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onSubmitExamClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    val currentQuestion = session.questions.getOrNull(session.currentQuestionIndex)
        ?: session.questions.firstOrNull()
        ?: return

    val selectedOptionIndex = session.selectedOptions[currentQuestion.questionNumber]
    val hours = session.remainingSeconds / 3600
    val minutes = (session.remainingSeconds % 3600) / 60
    val seconds = session.remainingSeconds % 60
    val formattedTimer = String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = session.paper.title,
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onCycleThemeClick,
            trailingContent = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { onToggleBookmark(currentQuestion.questionNumber) },
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("bookmark_question_button")
                    ) {
                        Icon(
                            imageVector = if (currentQuestion.isBookmarked) Icons.Filled.Bookmark
                            else Icons.Filled.BookmarkBorder,
                            contentDescription = "Save Question",
                            tint = if (currentQuestion.isBookmarked) palette.accentGold else palette.primaryBlue
                        )
                    }
                    IconButton(
                        onClick = onOpenPaletteClick,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("open_question_palette_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.GridView,
                            contentDescription = "Question Palette",
                            tint = palette.primaryBlue
                        )
                    }
                    TextButton(
                        onClick = onSubmitExamClick,
                        modifier = Modifier.testTag("top_submit_exam_button")
                    ) {
                        Text(
                            text = "Submit",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = palette.primaryBlue,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }
            }
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
            // Top Status Bar Pills matching Screen 14: [01:59:26]  [Q. 12 / 100]  [A A]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Timer Pill
                Surface(
                    shape = RoundedCornerShape(13.dp),
                    color = palette.cardSurface,
                    shadowElevation = 7.dp,
                    border = androidx.compose.foundation.BorderStroke(1.35.dp, palette.cardBorderStrong)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AccessTime,
                            contentDescription = "Timer",
                            tint = palette.primaryBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = formattedTimer,
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }

                // Question Counter Pill (tapping opens Question Palette)
                Surface(
                    onClick = onOpenPaletteClick,
                    shape = RoundedCornerShape(13.dp),
                    color = palette.cardSurface,
                    shadowElevation = 7.dp,
                    border = androidx.compose.foundation.BorderStroke(1.35.dp, palette.cardBorderStrong),
                    modifier = Modifier.testTag("question_counter_pill")
                ) {
                    Text(
                        text = "Q. ${currentQuestion.questionNumber} / ${session.paper.totalQuestionsLabel}",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = palette.textPrimary,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }

                // Font Size "A  A" & Paper Mode / Odia Quick Controls
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        onClick = onToggleOdiaLanguage,
                        shape = RoundedCornerShape(13.dp),
                        color = if (showOdia) palette.optionSelectedBg else palette.cardSurface,
                        shadowElevation = 6.dp,
                        border = androidx.compose.foundation.BorderStroke(
                            1.35.dp,
                            if (showOdia) palette.primaryBlue else palette.cardBorderStrong
                        ),
                        modifier = Modifier.testTag("toggle_odia_button")
                    ) {
                        Text(
                            text = if (showOdia) "EN+ଓଡ଼ିଆ" else "ଓଡ଼ିଆ",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.primaryBlue,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp)
                        )
                    }

                    Surface(
                        onClick = onToggleFontSize,
                        shape = RoundedCornerShape(13.dp),
                        color = palette.cardSurface,
                        shadowElevation = 7.dp,
                        border = androidx.compose.foundation.BorderStroke(1.35.dp, palette.cardBorderStrong),
                        modifier = Modifier.testTag("font_size_toggle_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Text(
                                text = "A",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "A",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main MCQ Question Card matching Screen 14
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                elevation = 8.dp,
                contentPadding = PaddingValues(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${currentQuestion.subject} • Offline MCQ",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = palette.primaryBlue,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Surface(
                        onClick = onCycleThemeClick,
                        shape = RoundedCornerShape(50),
                        color = palette.cardSecondarySurface
                    ) {
                        Text(
                            text = if (themeMode == AppThemeMode.DARK_SLATE) "Dark Mode" else "Light Mode",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = palette.textSecondary,
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Q${currentQuestion.questionNumber}. ${currentQuestion.questionText}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = (16.5f * fontScale).sp,
                        lineHeight = (23f * fontScale).sp
                    )
                )

                if (showOdia) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = currentQuestion.questionTextOdia,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = palette.textSecondary,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = (14.5f * fontScale).sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                val options = listOf(
                    "(A) ${currentQuestion.optionA}",
                    "(B) ${currentQuestion.optionB}",
                    "(C) ${currentQuestion.optionC}",
                    "(D) ${currentQuestion.optionD}"
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    options.forEachIndexed { index, optionLabel ->
                        val isSelected = selectedOptionIndex == index
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(15.dp))
                                .background(
                                    if (isSelected) palette.optionSelectedBg
                                    else palette.cardSecondarySurface.copy(alpha = 0.65f)
                                )
                                .border(
                                    width = if (isSelected) 2.dp else 1.3.dp,
                                    color = if (isSelected) palette.optionSelectedBorder else palette.cardBorderStrong.copy(alpha = 0.7f),
                                    shape = RoundedCornerShape(15.dp)
                                )
                                .clickable { onSelectOption(currentQuestion.questionNumber, index) }
                                .padding(horizontal = 14.dp, vertical = 14.dp)
                                .testTag("mcq_option_$index"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Custom Radio Circle matching Screen 14
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isSelected) palette.primaryBlue else Color.Transparent
                                    )
                                    .border(
                                        width = 2.dp,
                                        color = if (isSelected) palette.primaryBlue else palette.textMuted,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(Color.White)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optionLabel,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = palette.textPrimary,
                                    fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                    fontSize = (15f * fontScale).sp
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom "< Previous" and "Next >" Row matching Screen 14
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    onClick = onPreviousClick,
                    enabled = session.currentQuestionIndex > 0,
                    shape = RoundedCornerShape(14.dp),
                    color = palette.cardSurface,
                    shadowElevation = 6.dp,
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("previous_question_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = null,
                            tint = palette.textPrimary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Previous",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                val isLastQuestion = session.currentQuestionIndex >= session.questions.size - 1
                ExamPrimaryButton(
                    text = if (isLastQuestion) "Submit Test" else "Next  >",
                    onClick = {
                        if (isLastQuestion) onSubmitExamClick() else onNextClick()
                    },
                    modifier = Modifier.weight(1f),
                    testTag = "next_question_button"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun QuestionPaletteScreen(
    session: ActiveExamSessionState,
    themeMode: AppThemeMode,
    onBackToTestClick: () -> Unit,
    onThemeClick: () -> Unit,
    onSelectQuestionIndex: (Int) -> Unit,
    onSubmitExamClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    val currentQuestionNumber = session.questions.getOrNull(session.currentQuestionIndex)?.questionNumber ?: 12

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Question Palette",
            onBackClick = onBackToTestClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 22.dp,
                elevation = 8.dp,
                contentPadding = PaddingValues(18.dp)
            ) {
                // 5-Column Grid of Questions 1..20 matching Screen 15
                val rows = session.questions.chunked(5)
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    rows.forEach { rowQuestions ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowQuestions.forEach { q ->
                                val qNum = q.questionNumber
                                val isCurrent = qNum == currentQuestionNumber
                                val isAnswered = session.selectedOptions.containsKey(qNum)
                                val isUnansweredVisited = !isAnswered &&
                                    (session.explicitlyUnansweredVisited.contains(qNum) || session.visitedQuestions.contains(qNum))

                                val tileBg = when {
                                    isCurrent -> palette.primaryBlue
                                    isAnswered -> palette.successGreen
                                    isUnansweredVisited -> palette.dangerRed
                                    else -> palette.cardSecondarySurface
                                }
                                val tileTextColor = when {
                                    isCurrent || isAnswered -> palette.onPrimary
                                    isUnansweredVisited -> Color.White
                                    else -> palette.textPrimary
                                }

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(tileBg)
                                        .border(
                                            width = 1.dp,
                                            color = if (isCurrent || isAnswered || isUnansweredVisited) Color.Transparent else palette.cardBorder,
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .clickable {
                                            onSelectQuestionIndex(qNum - 1)
                                            onBackToTestClick()
                                        }
                                        .testTag("palette_tile_$qNum"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = qNum.toString(),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            color = tileTextColor,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))
                HorizontalDivider(color = palette.dividerColor)
                Spacer(modifier = Modifier.height(14.dp))

                // Legend matching Screen 15
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    PaletteLegendItem(color = palette.successGreen, label = "Answered", filled = true)
                    PaletteLegendItem(color = palette.dangerRed, label = "Not Answered", filled = true)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    PaletteLegendItem(color = palette.primaryBlue, label = "Current", filled = true)
                    PaletteLegendItem(color = palette.cardBorder, label = "Not Visited", filled = false)
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            ExamPrimaryButton(
                text = "Back to Test",
                onClick = onBackToTestClick,
                modifier = Modifier.fillMaxWidth(),
                testTag = "back_to_test_button"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onSubmitExamClick,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.successGreen,
                    contentColor = palette.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("palette_submit_test_button")
            ) {
                Text(
                    text = "Submit Final Test",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
private fun PaletteLegendItem(
    color: Color,
    label: String,
    filled: Boolean
) {
    val palette = LocalExamPalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.width(140.dp)
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(if (filled) color else palette.cardSurface)
                .border(1.dp, color, RoundedCornerShape(4.dp))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = palette.textPrimary,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

@Composable
fun TestResultScreen(
    attempt: ExamAttemptEntity,
    themeMode: AppThemeMode,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit,
    onViewSolutionsClick: () -> Unit,
    onRetakeTestClick: () -> Unit
) {
    val palette = LocalExamPalette.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Test Result",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 22.dp,
                elevation = 8.dp,
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GoldenTrophyArtwork()

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Test Completed!",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = palette.primaryBlueDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Score Box ("Your Score 76 / 100")
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(palette.cardSecondarySurface)
                            .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
                            .padding(vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Your Score",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = palette.textSecondary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${attempt.scaledScoreOutOf100} / ${attempt.totalQuestions}",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                color = palette.primaryBlue,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 32.sp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    ResultStatRow(
                        icon = Icons.Filled.CheckCircle,
                        iconTint = palette.successGreen,
                        label = "Correct Answers",
                        value = "${attempt.correctCount}",
                        valueColor = palette.successGreen
                    )
                    HorizontalDivider(color = palette.dividerColor, modifier = Modifier.padding(vertical = 10.dp))
                    ResultStatRow(
                        icon = Icons.Filled.Cancel,
                        iconTint = palette.dangerRed,
                        label = "Wrong Answers",
                        value = "${attempt.wrongCount}",
                        valueColor = palette.textPrimary
                    )
                    HorizontalDivider(color = palette.dividerColor, modifier = Modifier.padding(vertical = 10.dp))
                    ResultStatRow(
                        icon = Icons.Filled.RemoveCircle,
                        iconTint = palette.textMuted,
                        label = "Not Attempted",
                        value = "${attempt.unattemptedCount}",
                        valueColor = palette.textPrimary
                    )
                    HorizontalDivider(color = palette.dividerColor, modifier = Modifier.padding(vertical = 10.dp))
                    ResultStatRow(
                        icon = Icons.Filled.TrackChanges,
                        iconTint = palette.primaryBlueDark,
                        label = "Accuracy",
                        value = "${attempt.accuracyPercent}%",
                        valueColor = palette.textPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom "View Solutions" & "Retake Test" buttons matching Screen 16
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    onClick = onViewSolutionsClick,
                    shape = RoundedCornerShape(14.dp),
                    color = palette.cardSurface,
                    shadowElevation = 6.dp,
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("view_solutions_button")
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text(
                            text = "View Solutions",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }

                ExamPrimaryButton(
                    text = "Retake Test",
                    onClick = onRetakeTestClick,
                    modifier = Modifier.weight(1f),
                    testTag = "retake_test_button"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ResultStatRow(
    icon: ImageVector,
    iconTint: Color,
    label: String,
    value: String,
    valueColor: Color
) {
    val palette = LocalExamPalette.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall.copy(
                color = palette.textPrimary,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                color = valueColor,
                fontWeight = FontWeight.ExtraBold
            )
        )
    }
}

@Composable
fun SolutionsAndExplanationsScreen(
    attempt: ExamAttemptEntity,
    questions: List<McqQuestionEntity>,
    themeMode: AppThemeMode,
    onBackClick: () -> Unit,
    onThemeClick: () -> Unit
) {
    val palette = LocalExamPalette.current
    var selectedFilter by remember { mutableStateOf("ALL") }

    // Parse user's recorded answers
    val userAnswers = remember(attempt.answersEncoded) {
        attempt.answersEncoded.split(";")
            .mapNotNull { token ->
                val parts = token.split(":")
                if (parts.size == 2) {
                    val qNum = parts[0].toIntOrNull()
                    val ans = parts[1].toIntOrNull()
                    if (qNum != null && ans != null && ans >= 0) qNum to ans else null
                } else null
            }.toMap()
    }

    val filteredQuestions = remember(questions, selectedFilter, userAnswers) {
        when (selectedFilter) {
            "CORRECT" -> questions.filter { userAnswers[it.questionNumber] == it.correctOptionIndex }
            "WRONG" -> questions.filter {
                val picked = userAnswers[it.questionNumber]
                picked != null && picked != it.correctOptionIndex
            }
            else -> questions
        }.ifEmpty { questions }
    }

    // Default to Question 12 ("Which of the following is the capital of Odisha?") to match Screen 17
    val initialIdx = remember(filteredQuestions) {
        val q12Idx = filteredQuestions.indexOfFirst { it.questionNumber == 12 }
        if (q12Idx >= 0) q12Idx else 0
    }
    var selectedIdx by remember(filteredQuestions) { mutableIntStateOf(initialIdx) }
    val currentQuestion = filteredQuestions.getOrNull(selectedIdx) ?: filteredQuestions.firstOrNull() ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ExamTopAppBar(
            title = "Solutions & Explanations",
            onBackClick = onBackClick,
            currentThemeMode = themeMode,
            onThemeClick = onThemeClick
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            // Filter Chips matching Screen 17: [All (100)] [Correct (76)] [Wrong (24)]
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val chips = listOf(
                    "ALL" to "All (${attempt.totalQuestions})",
                    "CORRECT" to "Correct (${attempt.correctCount})",
                    "WRONG" to "Wrong (${attempt.wrongCount})"
                )
                chips.forEach { (key, label) ->
                    val isSelected = selectedFilter == key
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (isSelected) palette.primaryBlue else palette.cardSurface)
                            .border(
                                1.dp,
                                if (isSelected) palette.primaryBlue else palette.cardBorder,
                                RoundedCornerShape(50)
                            )
                            .clickable {
                                selectedFilter = key
                                selectedIdx = 0
                            }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .testTag("solutions_filter_$key")
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isSelected) palette.onPrimary else palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Horizontal Question Selector Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filteredQuestions.forEachIndexed { idx, q ->
                    val isCurrent = idx == selectedIdx
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isCurrent) palette.primaryBlue else palette.cardSurface)
                            .border(1.dp, palette.cardBorder, RoundedCornerShape(10.dp))
                            .clickable { selectedIdx = idx }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Q${q.questionNumber}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = if (isCurrent) palette.onPrimary else palette.textPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Solution Card matching Screen 17
            ExamShadowCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                elevation = 8.dp,
                contentPadding = PaddingValues(18.dp)
            ) {
                Text(
                    text = "Q${currentQuestion.questionNumber}. ${currentQuestion.questionText}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                val options = listOf(
                    "(A) ${currentQuestion.optionA}",
                    "(B) ${currentQuestion.optionB}",
                    "(C) ${currentQuestion.optionC}",
                    "(D) ${currentQuestion.optionD}"
                )
                val userPicked = userAnswers[currentQuestion.questionNumber]

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    options.forEachIndexed { idx, text ->
                        val isCorrect = idx == currentQuestion.correctOptionIndex
                        val isWrongUserPick = userPicked == idx && !isCorrect

                        val rowBg = when {
                            isCorrect -> palette.successGreenBg
                            isWrongUserPick -> palette.dangerRedBg
                            else -> palette.cardSecondarySurface.copy(alpha = 0.5f)
                        }
                        val rowBorder = when {
                            isCorrect -> palette.successGreen
                            isWrongUserPick -> palette.dangerRed
                            else -> palette.cardBorder
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(13.dp))
                                .background(rowBg)
                                .border(1.dp, rowBorder, RoundedCornerShape(13.dp))
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isCorrect -> palette.successGreen
                                            isWrongUserPick -> palette.dangerRed
                                            else -> Color.Transparent
                                        }
                                    )
                                    .border(
                                        width = 1.8.dp,
                                        color = when {
                                            isCorrect -> palette.successGreen
                                            isWrongUserPick -> palette.dangerRed
                                            else -> palette.textMuted
                                        },
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isCorrect) {
                                    Icon(
                                        imageVector = Icons.Filled.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(13.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = if (isCorrect) palette.successGreen else palette.textPrimary,
                                    fontWeight = if (isCorrect) FontWeight.ExtraBold else FontWeight.SemiBold
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            if (isCorrect) {
                                Text(
                                    text = "✓ (Correct)",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = palette.successGreen,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Explanation Container matching bottom of Screen 17
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(palette.cardSecondarySurface)
                        .border(1.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = "Explanation",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = palette.primaryBlueDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = currentQuestion.explanation,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = palette.textPrimary,
                            lineHeight = 20.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
