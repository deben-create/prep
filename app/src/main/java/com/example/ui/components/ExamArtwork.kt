package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.BannerArtworkType
import com.example.data.HighlightArtworkType
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OdishaTempleCrestIcon(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    primaryColor: Color = Color(0xFF132D7E)
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.linearGradient(
                    listOf(primaryColor.copy(alpha = 0.14f), primaryColor.copy(alpha = 0.26f))
                )
            )
            .border(1.5.dp, primaryColor.copy(alpha = 0.5f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height
            // Temple spire (Rekha Deula silhouette)
            val spirePath = Path().apply {
                moveTo(w * 0.5f, h * 0.08f)
                lineTo(w * 0.72f, h * 0.48f)
                lineTo(w * 0.84f, h * 0.85f)
                lineTo(w * 0.16f, h * 0.85f)
                lineTo(w * 0.28f, h * 0.48f)
                close()
            }
            drawPath(spirePath, color = primaryColor)
            // Amalaka top disc
            drawCircle(
                color = primaryColor,
                radius = w * 0.11f,
                center = Offset(w * 0.5f, h * 0.14f)
            )
            // Base line
            drawLine(
                color = primaryColor,
                start = Offset(w * 0.08f, h * 0.88f),
                end = Offset(w * 0.92f, h * 0.88f),
                strokeWidth = 3f,
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
fun KonarkWheelHeroArtwork(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Warm golden sandstone temple backdrop on right side of hero banner
        val sandstoneBrush = Brush.linearGradient(
            colors = listOf(
                Color(0xFFE09F5A),
                Color(0xFFC67D38),
                Color(0xFF8F511C)
            ),
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )
        drawRoundRect(
            brush = sandstoneBrush,
            topLeft = Offset(w * 0.05f, h * 0.04f),
            size = Size(w * 0.92f, h * 0.92f),
            cornerRadius = CornerRadius(24f, 24f)
        )

        val center = Offset(w * 0.56f, h * 0.54f)
        val outerRadius = minOf(w, h) * 0.38f
        val midRadius = outerRadius * 0.76f
        val innerRadius = outerRadius * 0.26f

        // Outer carved rim
        drawCircle(
            color = Color(0xFF5A2E0C),
            radius = outerRadius,
            center = center,
            style = Stroke(width = 12f)
        )
        drawCircle(
            color = Color(0xFFF6C98E),
            radius = outerRadius * 0.92f,
            center = center,
            style = Stroke(width = 4f)
        )
        drawCircle(
            color = Color(0xFF6B3710),
            radius = midRadius,
            center = center,
            style = Stroke(width = 7f)
        )

        // 12 ornate Konark wheel spokes with medallions
        for (i in 0 until 12) {
            val angleRad = Math.toRadians((i * 30.0))
            val cosA = cos(angleRad).toFloat()
            val sinA = sin(angleRad).toFloat()

            val start = Offset(
                center.x + innerRadius * cosA,
                center.y + innerRadius * sinA
            )
            val end = Offset(
                center.x + outerRadius * 0.88f * cosA,
                center.y + outerRadius * 0.88f * sinA
            )
            drawLine(
                color = Color(0xFF5A2E0C),
                start = start,
                end = end,
                strokeWidth = if (i % 2 == 0) 6f else 3.5f,
                cap = StrokeCap.Round
            )
            if (i % 2 == 0) {
                val medallionCenter = Offset(
                    center.x + (outerRadius * 0.54f) * cosA,
                    center.y + (outerRadius * 0.54f) * sinA
                )
                drawCircle(
                    color = Color(0xFFFAD7A0),
                    radius = 6.5f,
                    center = medallionCenter
                )
                drawCircle(
                    color = Color(0xFF5A2E0C),
                    radius = 6.5f,
                    center = medallionCenter,
                    style = Stroke(width = 2.5f)
                )
            }
        }

        // Hub
        drawCircle(
            color = Color(0xFF5A2E0C),
            radius = innerRadius,
            center = center
        )
        drawCircle(
            color = Color(0xFFF6C98E),
            radius = innerRadius * 0.52f,
            center = center
        )
    }
}

@Composable
fun CategoryBannerIllustration(
    type: BannerArtworkType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(78.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.16f))
            .border(1.dp, Color.White.copy(alpha = 0.28f), RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        when (type) {
            BannerArtworkType.CAPITOL_DOC -> {
                Icon(
                    imageVector = Icons.Filled.AccountBalance,
                    contentDescription = "Capitol and Document",
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }
            BannerArtworkType.CLIPBOARD_CHECK -> {
                Icon(
                    imageVector = Icons.Filled.AssignmentTurnedIn,
                    contentDescription = "Exam Clipboard",
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }
            BannerArtworkType.OPEN_BOOK -> {
                Icon(
                    imageVector = Icons.Filled.MenuBook,
                    contentDescription = "Open Book",
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }
            BannerArtworkType.TECH_GEAR -> {
                Icon(
                    imageVector = Icons.Filled.Settings,
                    contentDescription = "Technical Gear",
                    tint = Color(0xFF93C5FD),
                    modifier = Modifier.size(48.dp)
                )
            }
            BannerArtworkType.HARDHAT_BLUEPRINT -> {
                Icon(
                    imageVector = Icons.Filled.Engineering,
                    contentDescription = "Engineering Hardhat",
                    tint = Color(0xFFFACC15),
                    modifier = Modifier.size(48.dp)
                )
            }
            BannerArtworkType.PEOPLE_GROUP -> {
                Icon(
                    imageVector = Icons.Filled.Groups,
                    contentDescription = "Combined Recruitment Group",
                    tint = Color(0xFF93C5FD),
                    modifier = Modifier.size(48.dp)
                )
            }
            BannerArtworkType.NURSE_AVATAR -> {
                Icon(
                    imageVector = Icons.Filled.LocalHospital,
                    contentDescription = "Nursing Officer",
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }
            BannerArtworkType.FOREST_DEER -> {
                Icon(
                    imageVector = Icons.Filled.Forest,
                    contentDescription = "Forest and Wildlife",
                    tint = Color(0xFFA7F3D0),
                    modifier = Modifier.size(46.dp)
                )
            }
        }
    }
}

@Composable
fun CategoryHighlightIllustration(
    type: HighlightArtworkType,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(tint.copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
    ) {
        val icon = when (type) {
            HighlightArtworkType.TARGET -> Icons.Filled.TrackChanges
            HighlightArtworkType.BOOKS -> Icons.Filled.AutoStories
            HighlightArtworkType.GEARS -> Icons.Filled.Build
            HighlightArtworkType.CRANE -> Icons.Filled.Construction
            HighlightArtworkType.CLIPBOARD -> Icons.Filled.AssignmentTurnedIn
            HighlightArtworkType.HEART_ECG -> Icons.Filled.Favorite
            HighlightArtworkType.BINOCULARS -> Icons.Filled.Visibility
        }
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(34.dp)
        )
    }
}

@Composable
fun GoldenTrophyArtwork(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(110.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(110.dp)) {
            val w = size.width
            val h = size.height
            // Celebratory stars & confetti dots around trophy
            val confettiColors = listOf(
                Color(0xFFF59E0B),
                Color(0xFF3B82F6),
                Color(0xFF10B981),
                Color(0xFFEC4899)
            )
            val offsets = listOf(
                Offset(w * 0.14f, h * 0.22f),
                Offset(w * 0.85f, h * 0.20f),
                Offset(w * 0.10f, h * 0.62f),
                Offset(w * 0.88f, h * 0.58f),
                Offset(w * 0.26f, h * 0.10f),
                Offset(w * 0.74f, h * 0.12f)
            )
            offsets.forEachIndexed { idx, pos ->
                drawCircle(
                    color = confettiColors[idx % confettiColors.size],
                    radius = if (idx % 2 == 0) 7f else 5f,
                    center = pos
                )
            }
            // Soft golden halo
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFFDE68A).copy(alpha = 0.55f), Color.Transparent)
                ),
                radius = w * 0.42f,
                center = Offset(w * 0.5f, h * 0.5f)
            )
        }
        Icon(
            imageVector = Icons.Filled.EmojiEvents,
            contentDescription = "Golden Trophy",
            tint = Color(0xFFF59E0B),
            modifier = Modifier.size(74.dp)
        )
    }
}
