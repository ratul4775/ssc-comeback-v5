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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ssccomeback.app.theme.AppColors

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
