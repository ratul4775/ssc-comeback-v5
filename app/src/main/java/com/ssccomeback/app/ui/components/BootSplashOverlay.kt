package com.ssccomeback.app.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ssccomeback.app.theme.AppColors
import kotlin.math.roundToInt

/**
 * Fast Liquid Glass booting animation shown on Frame 1 while OfflineStore
 * hydrates asynchronously on Dispatchers.IO.
 */
@Composable
fun BootSplashOverlay(
    progress: Float,
    statusText: String
) {
    val logoScale = remember { Animatable(0.72f) }
    val logoAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        logoAlpha.animateTo(1f, animationSpec = tween(260, easing = FastOutSlowInEasing))
    }
    LaunchedEffect(Unit) {
        logoScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        )
    }

    val infinite = rememberInfiniteTransition(label = "bootInfinite")
    val ringRotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ringRot"
    )
    val glowPulse by infinite.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )

    val safeProgress = progress.coerceIn(0f, 1f)
    val pctText = "${(safeProgress * 100f).roundToInt()}%"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF05070D)),
        contentAlignment = Alignment.Center
    ) {
        // Subtle Obsidian Aurora ambient radial glow
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height * 0.44f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        AppColors.Cyan.copy(alpha = 0.22f),
                        AppColors.Cyan.copy(alpha = 0.06f),
                        Color.Transparent
                    ),
                    center = Offset(cx - size.width * 0.14f, cy),
                    radius = size.minDimension * 0.62f * glowPulse
                ),
                radius = size.minDimension * 0.62f * glowPulse,
                center = Offset(cx - size.width * 0.14f, cy)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        AppColors.CheckGreen.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = Offset(cx + size.width * 0.16f, cy + size.height * 0.06f),
                    radius = size.minDimension * 0.55f * glowPulse
                ),
                radius = size.minDimension * 0.55f * glowPulse,
                center = Offset(cx + size.width * 0.16f, cy + size.height * 0.06f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated Liquid Glass crest with spinning cyan arc
            Box(
                modifier = Modifier
                    .size(128.dp)
                    .graphicsLayer {
                        scaleX = logoScale.value
                        scaleY = logoScale.value
                        alpha = logoAlpha.value
                    },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val strokeOuter = 4.dp.toPx()
                    val inset = strokeOuter
                    val arcSize = Size(size.width - inset * 2f, size.height - inset * 2f)

                    // Faint outer glass ring track
                    drawArc(
                        color = Color.White.copy(alpha = 0.10f),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = arcSize,
                        style = Stroke(width = strokeOuter, cap = StrokeCap.Round)
                    )

                    // Spinning aurora arc
                    drawArc(
                        brush = Brush.sweepGradient(
                            colors = listOf(
                                Color.Transparent,
                                AppColors.Cyan,
                                AppColors.CheckGreen,
                                AppColors.Cyan.copy(alpha = 0.25f)
                            )
                        ),
                        startAngle = ringRotation,
                        sweepAngle = 210f,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = arcSize,
                        style = Stroke(width = strokeOuter, cap = StrokeCap.Round)
                    )

                    // Inner frosted disc
                    val innerRadius = size.minDimension * 0.36f
                    val center = Offset(size.width / 2f, size.height / 2f)
                    drawCircle(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.16f),
                                Color(0xFF0E1729).copy(alpha = 0.85f)
                            ),
                            start = Offset(center.x - innerRadius, center.y - innerRadius),
                            end = Offset(center.x + innerRadius, center.y + innerRadius)
                        ),
                        radius = innerRadius,
                        center = center
                    )
                    drawCircle(
                        color = AppColors.Cyan.copy(alpha = 0.35f),
                        radius = innerRadius,
                        center = center,
                        style = Stroke(width = 1.5.dp.toPx())
                    )

                    // Rising comeback spark / bolt arrow emblem
                    val path = Path().apply {
                        val s = innerRadius * 0.56f
                        moveTo(center.x - s * 0.85f, center.y + s * 0.48f)
                        lineTo(center.x - s * 0.18f, center.y - s * 0.10f)
                        lineTo(center.x + s * 0.18f, center.y + s * 0.18f)
                        lineTo(center.x + s * 0.85f, center.y - s * 0.55f)
                    }
                    drawPath(
                        path = path,
                        brush = Brush.linearGradient(
                            colors = listOf(AppColors.Cyan, AppColors.CheckGreen)
                        ),
                        style = Stroke(
                            width = 4.2.dp.toPx(),
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                    // Arrow tip
                    val tip = Path().apply {
                        val s = innerRadius * 0.56f
                        val tx = center.x + s * 0.85f
                        val ty = center.y - s * 0.55f
                        moveTo(tx - s * 0.42f, ty + s * 0.04f)
                        lineTo(tx, ty)
                        lineTo(tx + s * 0.04f, ty + s * 0.42f)
                    }
                    drawPath(
                        path = tip,
                        color = AppColors.CheckGreen,
                        style = Stroke(
                            width = 4.2.dp.toPx(),
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "SSC Comeback",
                color = AppColors.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.6.sp,
                modifier = Modifier.graphicsLayer { alpha = logoAlpha.value }
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Focus • Revise • Rise",
                color = AppColors.Cyan.copy(alpha = 0.9f),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.0.sp,
                modifier = Modifier.graphicsLayer { alpha = logoAlpha.value }
            )

            Spacer(modifier = Modifier.height(34.dp))

            // Liquid Glass progress pill
            Box(
                modifier = Modifier
                    .width(220.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.10f))
                    .border(
                        width = 0.8.dp,
                        color = Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(safeProgress)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(AppColors.Cyan, AppColors.CheckGreen)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = statusText,
                transitionSpec = {
                    fadeIn(tween(180)) togetherWith fadeOut(tween(140))
                },
                label = "bootStatus"
            ) { text ->
                Text(
                    text = "$text  •  $pctText",
                    color = AppColors.TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.3.sp
                )
            }
        }
    }
}
