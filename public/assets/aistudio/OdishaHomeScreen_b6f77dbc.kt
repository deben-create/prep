package com.example.odishaexamprep

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics

enum class HomeDestination {
    Home, Mock, PYQ, Shop, Profile, CurrentAffairs, Notifications, Progress, FeaturedTest
}

// Both modes use the same Android sans-serif family and type scale.
private val DefaultType = Typography()
private val HomeTypography = Typography(
    headlineSmall = DefaultType.headlineSmall.copy(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold,
        fontSize = 27.sp, lineHeight = 29.sp, letterSpacing = (-0.5).sp
    ),
    titleLarge = DefaultType.titleLarge.copy(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold,
        fontSize = 21.sp, letterSpacing = (-0.35).sp
    ),
    titleMedium = DefaultType.titleMedium.copy(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 17.sp
    ),
    titleSmall = DefaultType.titleSmall.copy(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 15.sp
    ),
    bodySmall = DefaultType.bodySmall.copy(
        fontFamily = FontFamily.SansSerif, fontSize = 13.sp, lineHeight = 17.sp
    ),
    labelMedium = DefaultType.labelMedium.copy(fontFamily = FontFamily.SansSerif),
    labelLarge = DefaultType.labelLarge.copy(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold
    )
)

private val PaperColors = lightColorScheme(
    background = Color(0xFFF7F2E7), surface = Color(0xFFFFF9EF),
    primary = Color(0xFF204C39), onPrimary = Color.White,
    onBackground = Color(0xFF202923), onSurface = Color(0xFF202923),
    onSurfaceVariant = Color(0xFF504D43), outlineVariant = Color(0xFFC9BDA6),
    primaryContainer = Color(0xFFDCE8D1), onPrimaryContainer = Color(0xFF173E2D),
    secondaryContainer = Color(0xFFF2E2C6), onSecondaryContainer = Color(0xFF293629)
)

private val DarkColors = darkColorScheme(
    background = Color(0xFF181C19), surface = Color(0xFF232923),
    primary = Color(0xFFA6D3AE), onPrimary = Color(0xFF163622),
    onBackground = Color(0xFFF2EEE2), onSurface = Color(0xFFF2EEE2),
    onSurfaceVariant = Color(0xFFCDCBBF), outlineVariant = Color(0xFF51594D),
    primaryContainer = Color(0xFF324A37), onPrimaryContainer = Color(0xFFCBE8CB),
    secondaryContainer = Color(0xFF333025), onSecondaryContainer = Color(0xFFFFE7C1)
)

private data class Action(
    val label: String, val icon: ImageVector, val destination: HomeDestination,
    val subtitle: String = ""
)

private val shortcuts = listOf(
    Action("Mock Tests", Icons.Default.Assignment, HomeDestination.Mock, "Full-length & topic tests"),
    Action("PYQ", Icons.Default.Description, HomeDestination.PYQ, "Previous-year questions"),
    Action("Current Affairs", Icons.Default.CalendarMonth, HomeDestination.CurrentAffairs, "Monthly updates"),
    Action("Notifications", Icons.Default.Notifications, HomeDestination.Notifications, "Exam updates")
)

private val tabs = listOf(
    Action("Home", Icons.Default.Home, HomeDestination.Home),
    Action("Mock", Icons.Default.Assignment, HomeDestination.Mock),
    Action("PYQ", Icons.Default.Description, HomeDestination.PYQ),
    Action("Shop", Icons.Default.ShoppingBag, HomeDestination.Shop),
    Action("Profile", Icons.Default.Person, HomeDestination.Profile)
)

data class PracticeProgress(
    val availablePacks: Int = 2,
    val totalPacks: Int = 11,
    val testsTaken: Int = 2,
    val accuracyPercent: Int = 75
)

data class FeaturedExam(
    val title: String = "CGLRE 2023 (Prelims)",
    val questionCount: Int = 100,
    val durationMinutes: Int = 120,
    val scoreLabel: String? = "Score 75/100"
)

@Composable
fun OdishaHomeScreen(
    onNavigate: (HomeDestination) -> Unit,
    modifier: Modifier = Modifier,
    progress: PracticeProgress = PracticeProgress(),
    exam: FeaturedExam = FeaturedExam(),
    hasNewNotifications: Boolean = true,
    @DrawableRes wheelArtwork: Int = R.drawable.konark_wheel,
    @DrawableRes darkWheelArtwork: Int = R.drawable.konark_wheel_dark
) {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences("odisha_exam_theme", Context.MODE_PRIVATE)
    }
    var darkMode by remember(preferences) { mutableStateOf(preferences.getBoolean("dark", false)) }

    MaterialTheme(
        colorScheme = if (darkMode) DarkColors else PaperColors,
        typography = HomeTypography
    ) {
        val colors = MaterialTheme.colorScheme
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = colors.background,
            topBar = {
                Row(
                    Modifier.background(colors.background).statusBarsPadding()
                        .fillMaxWidth().padding(start = 20.dp, end = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.MenuBook, contentDescription = null, tint = colors.primary)
                    Text(
                        "Odisha Exam Prep",
                        Modifier.weight(1f).padding(start = 10.dp),
                        color = colors.primary,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = {
                        darkMode = !darkMode
                        preferences.edit().putBoolean("dark", darkMode).apply()
                    }) {
                        Icon(
                            if (darkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (darkMode) "Switch to Paper Mode" else "Switch to Dark Mode",
                            tint = colors.primary
                        )
                    }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = colors.surface) {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = tab.destination == HomeDestination.Home,
                            onClick = { onNavigate(tab.destination) },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = colors.primaryContainer,
                                selectedIconColor = colors.onPrimaryContainer,
                                selectedTextColor = colors.onPrimaryContainer
                            )
                        )
                    }
                }
            }
        ) { insets ->
            Column(
                Modifier.fillMaxSize().padding(insets).verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ExamBanner(if (darkMode) darkWheelArtwork else wheelArtwork)
                shortcuts.chunked(2).forEach { row ->
                    Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        row.forEach { action ->
                            ShortcutCard(action, hasNewNotifications, Modifier.weight(1f).fillMaxHeight()) {
                                onNavigate(action.destination)
                            }
                        }
                    }
                }
                ProgressCard(progress) { onNavigate(HomeDestination.Progress) }
                Text("Featured Test", color = colors.primary, style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold)
                FeaturedCard(exam) { onNavigate(HomeDestination.FeaturedTest) }
            }
        }
    }
}

@Composable
private fun ExamBanner(@DrawableRes artwork: Int) {
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(18.dp)
    BoxWithConstraints(
        Modifier.fillMaxWidth().heightIn(min = 146.dp).clip(shape)
            .background(colors.secondaryContainer).border(1.dp, colors.outlineVariant, shape)
    ) {
        val bannerWidth = maxWidth
        Image(
            painterResource(artwork), contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.align(Alignment.CenterEnd).width(bannerWidth * .43f).height(146.dp)
        )
        Column(
            Modifier.align(Alignment.CenterStart).width(bannerWidth * .62f).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("Odisha\nGovt. Exams", color = colors.onSecondaryContainer,
                style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("OPSC · OSSC · OSSSC", color = colors.onSecondaryContainer,
                style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun ShortcutCard(action: Action, hasNewNotifications: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    OutlinedCard(
        onClick = onClick, modifier = modifier,
        colors = CardDefaults.outlinedCardColors(containerColor = colors.surface)
    ) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 86.dp).padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BadgedBox(badge = {
                if (action.destination == HomeDestination.Notifications && hasNewNotifications) {
                    Badge(
                        modifier = Modifier.semantics { contentDescription = "New notifications" },
                        containerColor = Color(0xFFC46132)
                    )
                }
            }) {
                Icon(action.icon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(23.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(action.label, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                Text(action.subtitle, color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun ProgressCard(progress: PracticeProgress, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val fraction = if (progress.totalPacks > 0) {
        (progress.availablePacks.toFloat() / progress.totalPacks).coerceIn(0f, 1f)
    } else 0f
    OutlinedCard(onClick = onClick, colors = CardDefaults.outlinedCardColors(containerColor = colors.surface)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Default.BarChart, contentDescription = null, tint = colors.primary)
                Text("Practice Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProgressMetric("${progress.availablePacks}/${progress.totalPacks}", "Packs", Modifier.weight(1f))
                MetricDivider()
                ProgressMetric(progress.testsTaken.toString(), "Tests", Modifier.weight(0.8f))
                MetricDivider()
                ProgressMetric("${progress.accuracyPercent}%", "Accuracy", Modifier.weight(1.25f))
            }
            val track = RoundedCornerShape(50)
            Box(Modifier.fillMaxWidth().height(7.dp).clip(track).background(colors.outlineVariant)
                .semantics { progressBarRangeInfo = ProgressBarRangeInfo(fraction, 0f..1f) }) {
                Box(Modifier.fillMaxWidth(fraction).fillMaxHeight().clip(track).background(colors.primary))
            }
        }
    }
}

@Composable
private fun MetricDivider() {
    Box(
        Modifier.width(1.dp).height(18.dp)
            .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f))
    )
}

@Composable
private fun ProgressMetric(value: String, label: String, modifier: Modifier) {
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
private fun FeaturedCard(exam: FeaturedExam, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    OutlinedCard(colors = CardDefaults.outlinedCardColors(containerColor = colors.surface)) {
        Row(
            Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.FactCheck, contentDescription = null, tint = colors.primary)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(exam.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                Text("${exam.questionCount} questions · ${exam.durationMinutes} min",
                    color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                exam.scoreLabel?.let { Text(it, color = colors.primary, style = MaterialTheme.typography.bodySmall) }
            }
            Button(onClick = onClick, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)) {
                Text("Start test")
            }
        }
    }
}
