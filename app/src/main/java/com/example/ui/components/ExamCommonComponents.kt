package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExamPaperEntity
import com.example.ui.BottomNavTab
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette

@Composable
fun ExamShadowCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    elevation: Dp = 11.dp,
    containerColor: Color = LocalExamPalette.current.cardSurface,
    borderColor: Color = LocalExamPalette.current.cardBorder,
    borderWidth: Dp = 1.35.dp,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val palette = LocalExamPalette.current
    val shape = RoundedCornerShape(cornerRadius)
    val outlineBrush = Brush.verticalGradient(
        colors = listOf(
            borderColor.copy(alpha = 0.85f),
            palette.cardBorderStrong.copy(alpha = 0.95f)
        )
    )
    val baseModifier = modifier
        .shadow(
            elevation = elevation,
            shape = shape,
            ambientColor = palette.shadowTint.copy(alpha = 0.30f),
            spotColor = palette.shadowTint.copy(alpha = 0.45f)
        )
        .clip(shape)
        .background(containerColor)
        .border(
            width = borderWidth,
            brush = if (borderColor == palette.cardBorder) outlineBrush else Brush.linearGradient(listOf(borderColor, borderColor)),
            shape = shape
        )
        .let { mod ->
            if (onClick != null) mod.clickable(onClick = onClick) else mod
        }
        .padding(contentPadding)

    Column(modifier = baseModifier, content = content)
}

@Composable
fun ExamTopAppBar(
    title: String,
    onBackClick: () -> Unit,
    currentThemeMode: AppThemeMode,
    onThemeClick: () -> Unit,
    trailingContent: (@Composable () -> Unit)? = null
) {
    val palette = LocalExamPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            onClick = onBackClick,
            shape = CircleShape,
            color = palette.cardSurface,
            shadowElevation = 5.dp,
            border = BorderStroke(1.2.dp, palette.cardBorder),
            modifier = Modifier
                .size(40.dp)
                .testTag("back_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = palette.primaryBlueDark,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                color = palette.textPrimary
            ),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (trailingContent != null) {
            trailingContent()
        } else {
            val isDarkMode = currentThemeMode == AppThemeMode.DARK_SLATE
            IconButton(
                onClick = onThemeClick,
                modifier = Modifier.testTag("theme_quick_chip")
            ) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                    contentDescription = if (isDarkMode) "Switch to Light Mode" else "Switch to Dark Mode",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun ThemeQuickChip(
    themeMode: AppThemeMode,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalExamPalette.current
    val icon = when (themeMode) {
        AppThemeMode.EXAM_BLUE -> Icons.Filled.LightMode
        AppThemeMode.PAPER_MODE -> Icons.Filled.MenuBook
        AppThemeMode.DARK_SLATE -> Icons.Filled.DarkMode
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = palette.cardSurface,
        shadowElevation = 5.dp,
        border = BorderStroke(1.25.dp, palette.cardBorderStrong),
        modifier = modifier.testTag("theme_quick_chip")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "Change Theme",
                tint = palette.primaryBlue,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = themeMode.title,
                style = MaterialTheme.typography.labelMedium.copy(
                    color = palette.textPrimary,
                    fontWeight = FontWeight.ExtraBold
                )
            )
        }
    }
}

@Composable
fun ExamPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
    testTag: String = "primary_action_button"
) {
    val palette = LocalExamPalette.current
    val shape = RoundedCornerShape(15.dp)
    Box(
        modifier = modifier
            .height(52.dp)
            .shadow(
                elevation = if (enabled) 11.dp else 0.dp,
                shape = shape,
                ambientColor = palette.primaryBlueDark.copy(alpha = 0.45f),
                spotColor = palette.primaryBlueDark.copy(alpha = 0.55f)
            )
            .clip(shape)
            .background(
                if (enabled) {
                    if (palette.mode == AppThemeMode.EXAM_BLUE) {
                        Brush.horizontalGradient(
                            listOf(palette.primaryBlueDark, palette.primaryBlue, palette.primaryBlueLight)
                        )
                    } else {
                        Brush.horizontalGradient(
                            listOf(palette.primaryBlue, palette.primaryBlue)
                        )
                    }
                } else {
                    Brush.horizontalGradient(
                        listOf(palette.textMuted.copy(alpha = 0.4f), palette.textMuted.copy(alpha = 0.4f))
                    )
                }
            )
            .border(
                width = 1.dp,
                color = palette.onPrimary.copy(alpha = if (enabled) 0.22f else 0.08f),
                shape = shape
            )
            .clickable(enabled = enabled, onClick = onClick)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 18.dp)
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = palette.onPrimary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = palette.onPrimary,
                    fontWeight = FontWeight.ExtraBold
                )
            )
        }
    }
}

@Composable
fun StartTestActionButton(
    isDownloaded: Boolean,
    downloadProgress: Int?,
    onDownloadClick: () -> Unit,
    onAttendClick: () -> Unit,
    paperId: String,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val isDownloading = downloadProgress != null

    Button(
        onClick = {
            if (isDownloaded) onAttendClick()
            else if (!isDownloading) onDownloadClick()
        },
        enabled = !isDownloading,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.primary,
            contentColor = colors.onPrimary,
            disabledContainerColor = colors.primary.copy(alpha = 0.72f),
            disabledContentColor = colors.onPrimary
        ),
        modifier = modifier.testTag(
            if (isDownloaded) "attend_mcq_$paperId" else "download_mcq_$paperId"
        )
    ) {
        if (isDownloading) {
            CircularProgressIndicator(
                progress = { (downloadProgress ?: 0) / 100f },
                modifier = Modifier.size(14.dp),
                strokeWidth = 2.dp,
                color = colors.onPrimary,
                trackColor = colors.onPrimary.copy(alpha = 0.25f)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "${downloadProgress}%",
                maxLines = 1,
                softWrap = false
            )
        } else {
            Text(
                text = "Start test",
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Composable
fun OfflineMcqDownloadCard(
    paper: ExamPaperEntity,
    downloadProgress: Int?,
    onDownloadClick: () -> Unit,
    onAttendClick: () -> Unit,
    onDeleteOfflineClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val palette = LocalExamPalette.current
    val isDownloading = downloadProgress != null

    ExamShadowCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 18.dp,
        elevation = 10.dp,
        borderColor = if (paper.isDownloaded) palette.successGreen.copy(alpha = 0.65f) else palette.cardBorder,
        onClick = {
            if (paper.isDownloaded) onAttendClick()
            else if (!isDownloading) onDownloadClick()
        },
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp)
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
                        if (paper.isDownloaded) palette.successGreenBg
                        else palette.cardSecondarySurface
                    )
                    .border(
                        width = 1.2.dp,
                        color = if (paper.isDownloaded) palette.successGreen.copy(alpha = 0.5f) else palette.cardBorder,
                        shape = RoundedCornerShape(13.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (paper.isDownloaded) Icons.Filled.CloudDone else Icons.AutoMirrored.Filled.Assignment,
                    contentDescription = null,
                    tint = if (paper.isDownloaded) palette.successGreen else palette.primaryBlue,
                    modifier = Modifier.size(25.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = paper.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = paper.subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = palette.textSecondary,
                        fontWeight = FontWeight.SemiBold
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (paper.lastScore != null || paper.isDownloaded || isDownloading) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        when {
                            isDownloading -> {
                                Text(
                                    text = "Saving offline… ${downloadProgress}%",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = palette.primaryBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                            paper.isDownloaded -> {
                                Text(
                                    text = "Offline Ready",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = palette.successGreen,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                            }
                        }
                        if (paper.lastScore != null) {
                            Text(
                                text = "• Score ${paper.lastScore}/${paper.totalMarks}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = palette.primaryBlue,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                        }
                    }
                }
            }

            if (paper.isDownloaded && onDeleteOfflineClick != null) {
                IconButton(
                    onClick = onDeleteOfflineClick,
                    modifier = Modifier.size(38.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Remove Offline Pack",
                        tint = palette.textMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Right-side Start test action button (preserves offline download & attend flow)
            StartTestActionButton(
                isDownloaded = paper.isDownloaded,
                downloadProgress = downloadProgress,
                onDownloadClick = onDownloadClick,
                onAttendClick = onAttendClick,
                paperId = paper.paperId
            )
        }
    }
}

@Composable
fun ExamBottomNavigationBar(
    selectedTab: BottomNavTab,
    onSelectTab: (BottomNavTab) -> Unit
) {
    val palette = LocalExamPalette.current
    val items = listOf(
        Triple(BottomNavTab.HOME, "Home", Icons.Filled.Home),
        Triple(BottomNavTab.MOCK, "Mock", Icons.AutoMirrored.Filled.Assignment),
        Triple(BottomNavTab.PYQ, "PYQ", Icons.Filled.Description),
        Triple(BottomNavTab.SHOP, "Shop", Icons.Filled.ShoppingBag),
        Triple(BottomNavTab.PROFILE, "Profile", Icons.Filled.Person)
    )

    NavigationBar(
        containerColor = palette.bottomBarSurface,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        items.forEach { (tab, label, icon) ->
            val isSelected = selectedTab == tab
            NavigationBarItem(
                selected = isSelected,
                onClick = { onSelectTab(tab) },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(label) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = palette.navIndicatorBg,
                    selectedIconColor = palette.onNavIndicator,
                    selectedTextColor = palette.onNavIndicator,
                    unselectedIconColor = palette.textSecondary,
                    unselectedTextColor = palette.textSecondary
                ),
                modifier = Modifier.testTag("bottom_nav_${label.lowercase()}")
            )
        }
    }
}

@Composable
fun ThemeSelectorDialog(
    currentMode: AppThemeMode,
    onSelectMode: (AppThemeMode) -> Unit,
    onDismiss: () -> Unit
) {
    val palette = LocalExamPalette.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.cardSurface,
        titleContentColor = palette.textPrimary,
        title = {
            Text(
                text = "Choose Exam Display Theme",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AppThemeMode.entries.forEach { mode ->
                    val selected = mode == currentMode
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(15.dp))
                            .background(
                                if (selected) palette.optionSelectedBg else palette.cardSecondarySurface
                            )
                            .border(
                                width = if (selected) 1.8.dp else 1.2.dp,
                                color = if (selected) palette.optionSelectedBorder else palette.cardBorder,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .clickable { onSelectMode(mode) }
                            .padding(12.dp)
                            .testTag("theme_option_${mode.name.lowercase()}"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selected,
                            onClick = { onSelectMode(mode) },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = palette.primaryBlue,
                                unselectedColor = palette.textMuted
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = mode.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                                if (mode == AppThemeMode.PAPER_MODE) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .background(palette.accentGold.copy(alpha = 0.2f))
                                            .border(1.dp, palette.accentGold.copy(alpha = 0.45f), RoundedCornerShape(50))
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "Eye Care",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                color = palette.accentGold,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }
                            }
                            Text(
                                text = mode.subtitle,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = palette.textSecondary
                                )
                            )
                        }
                        if (selected) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Selected",
                                tint = palette.primaryBlue
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = "Done",
                    color = palette.primaryBlue,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    )
}
