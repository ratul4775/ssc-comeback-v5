package com.ssccomeback.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ssccomeback.app.theme.AppColors
import com.ssccomeback.app.theme.AppType

/**
 * Full-screen deep Obsidian Aurora canvas that gives translucent Liquid Glass
 * cards natural atmospheric depth without noisy blurs.
 */
@Composable
fun AuroraGlassBackground(content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        AppColors.BgDeep,
                        AppColors.AuroraIndigo.copy(alpha = 0.55f),
                        AppColors.Bg
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(1000f, 1800f)
                )
            )
            .background(
                Brush.radialGradient(
                    colors = listOf(AppColors.AuroraCyan.copy(alpha = 0.55f), Color.Transparent),
                    center = Offset(180f, 160f),
                    radius = 650f
                )
            )
            .background(
                Brush.radialGradient(
                    colors = listOf(AppColors.AuroraEmerald.copy(alpha = 0.38f), Color.Transparent),
                    center = Offset(920f, 1150f),
                    radius = 680f
                )
            )
    ) {
        content()
    }
}

/**
 * Reusable Liquid Glass card with subtle frosted fill and specular diagonal rim.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    accentBorder: Color? = null,
    tintFill: Color? = null,
    padding: Dp = 16.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val borderBrush = if (accentBorder != null) {
        Brush.linearGradient(
            listOf(
                accentBorder.copy(alpha = 0.85f),
                accentBorder.copy(alpha = 0.35f),
                Color(0x33FFFFFF)
            )
        )
    } else {
        Brush.linearGradient(
            listOf(
                Color(0x4DFFFFFF),
                Color(0x14FFFFFF),
                Color(0x2B38BDF8)
            )
        )
    }
    val fillBrush = Brush.verticalGradient(
        listOf(
            tintFill ?: Color(0x26FFFFFF),
            tintFill?.copy(alpha = 0.08f) ?: Color(0x10FFFFFF)
        )
    )
    val baseMod = modifier
        .clip(shape)
        .background(fillBrush, shape)
        .border(1.dp, borderBrush, shape)
    val clickMod = if (onClick != null) baseMod.clickable(onClick = onClick) else baseMod

    Column(modifier = clickMod.padding(padding), content = content)
}

/**
 * Neon Liquid Glass text with subtle glowing aura and crisp SansSerif tracking.
 */
@Composable
fun NeonGlassText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColors.TextPrimary,
    glowColor: Color = AppColors.Cyan,
    fontSize: TextUnit = 22.sp,
    fontWeight: FontWeight = FontWeight.ExtraBold,
    letterSpacing: TextUnit = 0.6.sp,
    blurRadius: Float = 18f
) {
    Text(
        text = text,
        modifier = modifier,
        style = TextStyle(
            fontFamily = AppType.Display,
            fontWeight = fontWeight,
            fontSize = fontSize,
            letterSpacing = letterSpacing,
            color = color,
            shadow = Shadow(
                color = glowColor.copy(alpha = 0.68f),
                offset = Offset(0f, 0f),
                blurRadius = blurRadius
            )
        )
    )
}
