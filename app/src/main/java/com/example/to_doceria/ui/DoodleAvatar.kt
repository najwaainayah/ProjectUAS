package com.example.todoceria.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.todoceria.ui.theme.Palette

private val DoodleInk = Color(0xFF231F20)
private val DoodleYellow = Color(0xFFF6C23E)

val doodleAvatarCount = 12

val doodleAvatarBgColors = listOf(
    Color(0xFFFFF5EE),
    Color(0xFFF4F8FF),
    Color(0xFFFFF9EA),
    Color(0xFFF3FBF4),
    Color(0xFFFFF3F0),
    Color(0xFFF4F8FF),
    Color(0xFFFFF9EA),
    Color(0xFFFFF5EE),
    Color(0xFFF3FBF4),
    Color(0xFFFFF3F0),
    Color(0xFFF4F8FF),
    Color(0xFFFFF5EE)
)

@Composable
fun DoodleAvatar(
    index: Int,
    size: Dp = 48.dp,
    modifier: Modifier = Modifier,
    borderColor: Color = Palette.Peach,
    borderWidth: Dp = 1.5.dp
) {
    val safeIndex = index.coerceIn(0, doodleAvatarCount - 1)
    val bgColor = doodleAvatarBgColors[safeIndex]

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(bgColor)
            .border(borderWidth, borderColor, CircleShape)
            .padding(size * 0.12f),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val s = this.size.minDimension
            val strokeW = (s * 0.055f).coerceAtLeast(2f)
            val stroke = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round)

            when (safeIndex) {
                0 -> drawGlassesBunGirl(s, stroke)
                1 -> drawSpikyHappy(s, stroke)
                2 -> drawCollaredBoy(s, stroke)
                3 -> drawSunnyBow(s, stroke)
                4 -> drawBlueHood(s, stroke)
                5 -> drawYellowDogEars(s, stroke)
                6 -> drawCuteCloud(s, stroke)
                7 -> drawBlueHairYellowShirt(s, stroke)
                8 -> drawPigtailsGirl(s, stroke)
                9 -> drawRedMouse(s, stroke)
                10 -> drawBlueBeanie(s, stroke)
                else -> drawRedBobGirl(s, stroke)
            }
        }
    }
}

private fun DrawScope.drawFaceDots(
    cx: Float,
    cy: Float,
    eyeSpread: Float,
    eyeR: Float,
    inkColor: Color = DoodleInk,
    blush: Boolean = true
) {
    drawCircle(inkColor, radius = eyeR, center = Offset(cx - eyeSpread, cy))
    drawCircle(inkColor, radius = eyeR, center = Offset(cx + eyeSpread, cy))
    if (blush) {
        drawCircle(
            Palette.Red.copy(alpha = 0.25f),
            radius = eyeR * 1.9f,
            center = Offset(cx - eyeSpread * 1.55f, cy + eyeR * 2.2f)
        )
        drawCircle(
            Palette.Red.copy(alpha = 0.25f),
            radius = eyeR * 1.9f,
            center = Offset(cx + eyeSpread * 1.55f, cy + eyeR * 2.2f)
        )
    }
}

private fun DrawScope.drawGlassesBunGirl(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val c = Palette.Red
    // Top bun
    drawCircle(c, radius = s * 0.11f, center = Offset(cx, s * 0.17f), style = Fill)
    // Hair & head
    drawCircle(Color.White, radius = s * 0.24f, center = Offset(cx, s * 0.44f), style = Fill)
    drawCircle(c, radius = s * 0.24f, center = Offset(cx, s * 0.44f), style = stroke)
    // Ears
    drawCircle(Color.White, radius = s * 0.06f, center = Offset(cx - s * 0.25f, s * 0.45f), style = Fill)
    drawCircle(c, radius = s * 0.06f, center = Offset(cx - s * 0.25f, s * 0.45f), style = stroke)
    drawCircle(Color.White, radius = s * 0.06f, center = Offset(cx + s * 0.25f, s * 0.45f), style = Fill)
    drawCircle(c, radius = s * 0.06f, center = Offset(cx + s * 0.25f, s * 0.45f), style = stroke)
    // Glasses
    drawCircle(c, radius = s * 0.075f, center = Offset(cx - s * 0.09f, s * 0.44f), style = stroke)
    drawCircle(c, radius = s * 0.075f, center = Offset(cx + s * 0.09f, s * 0.44f), style = stroke)
    drawLine(c, Offset(cx - s * 0.015f, s * 0.44f), Offset(cx + s * 0.015f, s * 0.44f), stroke.width)
    drawFaceDots(cx, s * 0.44f, s * 0.09f, s * 0.022f, c, blush = false)
    // Smile & shoulders
    drawArc(c, 20f, 140f, false, Offset(cx - s * 0.05f, s * 0.50f), Size(s * 0.10f, s * 0.06f), style = stroke)
    val body = Path().apply {
        moveTo(cx - s * 0.22f, s * 0.88f)
        quadraticBezierTo(cx, s * 0.65f, cx + s * 0.22f, s * 0.88f)
    }
    drawPath(body, c, style = stroke)
}

private fun DrawScope.drawSpikyHappy(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Spikes
    drawLine(DoodleInk, Offset(cx, s * 0.26f), Offset(cx, s * 0.13f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx - s * 0.12f, s * 0.28f), Offset(cx - s * 0.20f, s * 0.16f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx + s * 0.12f, s * 0.28f), Offset(cx + s * 0.20f, s * 0.16f), stroke.width, StrokeCap.Round)
    // Wide oval head
    drawOval(Color.White, Offset(cx - s * 0.28f, s * 0.27f), Size(s * 0.56f, s * 0.34f), style = Fill)
    drawOval(DoodleInk, Offset(cx - s * 0.28f, s * 0.27f), Size(s * 0.56f, s * 0.34f), style = stroke)
    drawFaceDots(cx, s * 0.41f, s * 0.10f, s * 0.025f)
    // Open happy mouth
    drawOval(DoodleInk, Offset(cx - s * 0.07f, s * 0.47f), Size(s * 0.14f, s * 0.08f), style = Fill)
    // Shoulders
    drawLine(DoodleInk, Offset(cx - s * 0.14f, s * 0.61f), Offset(cx - s * 0.22f, s * 0.86f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx + s * 0.14f, s * 0.61f), Offset(cx + s * 0.22f, s * 0.86f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawCollaredBoy(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Hair
    drawOval(DoodleInk, Offset(cx - s * 0.24f, s * 0.18f), Size(s * 0.48f, s * 0.26f), style = Fill)
    // Face
    drawCircle(Color.White, radius = s * 0.22f, center = Offset(cx, s * 0.43f), style = Fill)
    drawCircle(DoodleInk, radius = s * 0.22f, center = Offset(cx, s * 0.43f), style = stroke)
    // Hair fringe
    drawArc(DoodleInk, 180f, 180f, true, Offset(cx - s * 0.22f, s * 0.21f), Size(s * 0.44f, s * 0.24f), style = Fill)
    drawFaceDots(cx, s * 0.46f, s * 0.08f, s * 0.023f)
    drawArc(DoodleInk, 20f, 140f, false, Offset(cx - s * 0.04f, s * 0.51f), Size(s * 0.08f, s * 0.05f), style = stroke)
    // Collar & shoulders
    val body = Path().apply {
        moveTo(cx - s * 0.26f, s * 0.88f)
        quadraticBezierTo(cx, s * 0.62f, cx + s * 0.26f, s * 0.88f)
    }
    drawPath(body, DoodleInk, style = stroke)
}

private fun DrawScope.drawSunnyBow(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Sun rays
    for (i in -2..2) {
        val x1 = cx + i * s * 0.08f
        val x2 = cx + i * s * 0.13f
        drawLine(DoodleYellow, Offset(x1, s * 0.22f), Offset(x2, s * 0.11f), stroke.width, StrokeCap.Round)
    }
    // Head
    drawCircle(Color.White, radius = s * 0.21f, center = Offset(cx, s * 0.44f), style = Fill)
    drawCircle(DoodleYellow, radius = s * 0.21f, center = Offset(cx, s * 0.44f), style = stroke)
    // Ears
    drawCircle(Color.White, radius = s * 0.055f, center = Offset(cx - s * 0.23f, s * 0.44f), style = Fill)
    drawCircle(DoodleYellow, radius = s * 0.055f, center = Offset(cx - s * 0.23f, s * 0.44f), style = stroke)
    drawCircle(Color.White, radius = s * 0.055f, center = Offset(cx + s * 0.23f, s * 0.44f), style = Fill)
    drawCircle(DoodleYellow, radius = s * 0.055f, center = Offset(cx + s * 0.23f, s * 0.44f), style = stroke)
    drawFaceDots(cx, s * 0.44f, s * 0.075f, s * 0.022f)
    // Bow
    drawCircle(DoodleYellow, radius = s * 0.045f, center = Offset(cx - s * 0.05f, s * 0.68f), style = Fill)
    drawCircle(DoodleYellow, radius = s * 0.045f, center = Offset(cx + s * 0.05f, s * 0.68f), style = Fill)
    drawLine(DoodleInk, Offset(cx - s * 0.14f, s * 0.88f), Offset(cx - s * 0.09f, s * 0.66f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx + s * 0.14f, s * 0.88f), Offset(cx + s * 0.09f, s * 0.66f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawBlueHood(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val b = Palette.Blue
    // Hood outer
    drawCircle(b, radius = s * 0.26f, center = Offset(cx, s * 0.44f), style = Fill)
    // Face inner
    drawOval(Color.White, Offset(cx - s * 0.15f, s * 0.30f), Size(s * 0.30f, s * 0.27f), style = Fill)
    drawFaceDots(cx, s * 0.43f, s * 0.065f, s * 0.022f)
    drawArc(DoodleInk, 20f, 140f, false, Offset(cx - s * 0.04f, s * 0.48f), Size(s * 0.08f, s * 0.04f), style = stroke)
    // Shoulders
    val body = Path().apply {
        moveTo(cx - s * 0.28f, s * 0.88f)
        quadraticBezierTo(cx, s * 0.64f, cx + s * 0.28f, s * 0.88f)
    }
    drawPath(body, b, style = stroke)
}

private fun DrawScope.drawYellowDogEars(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Floppy ears
    drawOval(DoodleYellow, Offset(cx - s * 0.36f, s * 0.34f), Size(s * 0.18f, s * 0.28f), style = Fill)
    drawOval(DoodleYellow, Offset(cx + s * 0.18f, s * 0.34f), Size(s * 0.18f, s * 0.28f), style = Fill)
    // Head
    drawCircle(Color.White, radius = s * 0.20f, center = Offset(cx, s * 0.43f), style = Fill)
    drawCircle(DoodleYellow, radius = s * 0.20f, center = Offset(cx, s * 0.43f), style = stroke)
    drawFaceDots(cx, s * 0.43f, s * 0.07f, s * 0.022f)
    // Body lines
    drawLine(DoodleInk, Offset(cx - s * 0.15f, s * 0.62f), Offset(cx - s * 0.20f, s * 0.88f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx + s * 0.15f, s * 0.62f), Offset(cx + s * 0.20f, s * 0.88f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawCuteCloud(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val cy = s * 0.54f
    // Cloud puffs
    drawCircle(Color.White, radius = s * 0.17f, center = Offset(cx, cy - s * 0.08f), style = Fill)
    drawCircle(Color.White, radius = s * 0.14f, center = Offset(cx - s * 0.18f, cy), style = Fill)
    drawCircle(Color.White, radius = s * 0.14f, center = Offset(cx + s * 0.18f, cy), style = Fill)
    drawRoundRect(Color.White, Offset(cx - s * 0.22f, cy - s * 0.04f), Size(s * 0.44f, s * 0.18f), CornerRadius(s * 0.1f))
    // Cloud outline
    drawCircle(DoodleInk, radius = s * 0.17f, center = Offset(cx, cy - s * 0.08f), style = stroke)
    drawCircle(DoodleInk, radius = s * 0.14f, center = Offset(cx - s * 0.18f, cy), style = stroke)
    drawCircle(DoodleInk, radius = s * 0.14f, center = Offset(cx + s * 0.18f, cy), style = stroke)
    drawRoundRect(Color.White, Offset(cx - s * 0.22f, cy - s * 0.06f), Size(s * 0.44f, s * 0.18f), CornerRadius(s * 0.09f))
    drawLine(DoodleInk, Offset(cx - s * 0.20f, cy + s * 0.14f), Offset(cx + s * 0.20f, cy + s * 0.14f), stroke.width, StrokeCap.Round)
    // Face
    drawFaceDots(cx, cy, s * 0.08f, s * 0.022f, blush = false)
    drawCircle(DoodleInk, radius = s * 0.032f, center = Offset(cx, cy + s * 0.06f), style = stroke)
    // Sparkle
    drawLine(DoodleYellow, Offset(cx + s * 0.20f, s * 0.24f), Offset(cx + s * 0.28f, s * 0.16f), stroke.width, StrokeCap.Round)
    drawCircle(DoodleYellow, radius = s * 0.04f, center = Offset(cx + s * 0.28f, s * 0.16f), style = Fill)
}

private fun DrawScope.drawBlueHairYellowShirt(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Yellow shirt
    val shirt = Path().apply {
        moveTo(cx - s * 0.28f, s * 0.88f)
        quadraticBezierTo(cx, s * 0.56f, cx + s * 0.28f, s * 0.88f)
        close()
    }
    drawPath(shirt, DoodleYellow, style = Fill)
    // Blue hair
    drawCircle(Palette.Blue, radius = s * 0.21f, center = Offset(cx, s * 0.36f), style = Fill)
    // Face
    drawCircle(Color.White, radius = s * 0.16f, center = Offset(cx, s * 0.44f), style = Fill)
    drawCircle(Palette.Blue, radius = s * 0.16f, center = Offset(cx, s * 0.44f), style = stroke)
    drawFaceDots(cx, s * 0.45f, s * 0.06f, s * 0.02f)
}

private fun DrawScope.drawPigtailsGirl(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    // Pigtails
    drawCircle(DoodleInk, radius = s * 0.10f, center = Offset(cx - s * 0.28f, s * 0.52f), style = Fill)
    drawCircle(DoodleInk, radius = s * 0.10f, center = Offset(cx + s * 0.28f, s * 0.52f), style = Fill)
    // Face
    drawCircle(Color.White, radius = s * 0.21f, center = Offset(cx, s * 0.44f), style = Fill)
    drawCircle(DoodleInk, radius = s * 0.21f, center = Offset(cx, s * 0.44f), style = stroke)
    drawArc(DoodleInk, 180f, 180f, true, Offset(cx - s * 0.21f, s * 0.23f), Size(s * 0.42f, s * 0.20f), style = Fill)
    drawFaceDots(cx, s * 0.46f, s * 0.075f, s * 0.022f)
    // Neck/body
    drawLine(DoodleInk, Offset(cx - s * 0.11f, s * 0.64f), Offset(cx - s * 0.14f, s * 0.86f), stroke.width, StrokeCap.Round)
    drawLine(DoodleInk, Offset(cx + s * 0.11f, s * 0.64f), Offset(cx + s * 0.14f, s * 0.86f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawRedMouse(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val c = Palette.Red
    // Round ears
    drawCircle(Color.White, radius = s * 0.11f, center = Offset(cx - s * 0.19f, s * 0.27f), style = Fill)
    drawCircle(c, radius = s * 0.11f, center = Offset(cx - s * 0.19f, s * 0.27f), style = stroke)
    drawCircle(Color.White, radius = s * 0.11f, center = Offset(cx + s * 0.19f, s * 0.27f), style = Fill)
    drawCircle(c, radius = s * 0.11f, center = Offset(cx + s * 0.19f, s * 0.27f), style = stroke)
    // Head
    drawCircle(Color.White, radius = s * 0.20f, center = Offset(cx, s * 0.47f), style = Fill)
    drawCircle(c, radius = s * 0.20f, center = Offset(cx, s * 0.47f), style = stroke)
    drawFaceDots(cx, s * 0.46f, s * 0.07f, s * 0.022f, c)
    // Nose
    drawCircle(c, radius = s * 0.028f, center = Offset(cx, s * 0.50f), style = Fill)
    // Body
    drawLine(c, Offset(cx - s * 0.11f, s * 0.66f), Offset(cx - s * 0.15f, s * 0.86f), stroke.width, StrokeCap.Round)
    drawLine(c, Offset(cx + s * 0.11f, s * 0.66f), Offset(cx + s * 0.15f, s * 0.86f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawBlueBeanie(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val b = Palette.Blue
    // Pompom
    drawCircle(b, radius = s * 0.06f, center = Offset(cx, s * 0.17f), style = Fill)
    // Beanie
    drawArc(b, 180f, 180f, true, Offset(cx - s * 0.21f, s * 0.21f), Size(s * 0.42f, s * 0.26f), style = Fill)
    // Face
    drawCircle(Color.White, radius = s * 0.19f, center = Offset(cx, s * 0.46f), style = Fill)
    drawCircle(DoodleInk, radius = s * 0.19f, center = Offset(cx, s * 0.46f), style = stroke)
    drawFaceDots(cx, s * 0.46f, s * 0.07f, s * 0.022f)
    // Collar
    val body = Path().apply {
        moveTo(cx - s * 0.25f, s * 0.88f)
        quadraticBezierTo(cx, s * 0.63f, cx + s * 0.25f, s * 0.88f)
    }
    drawPath(body, DoodleInk, style = stroke)
}

private fun DrawScope.drawRedBobGirl(s: Float, stroke: Stroke) {
    val cx = s * 0.5f
    val c = Palette.Red
    // Rays
    drawLine(c, Offset(cx, s * 0.21f), Offset(cx, s * 0.12f), stroke.width, StrokeCap.Round)
    drawLine(c, Offset(cx - s * 0.12f, s * 0.23f), Offset(cx - s * 0.18f, s * 0.14f), stroke.width, StrokeCap.Round)
    drawLine(c, Offset(cx + s * 0.12f, s * 0.23f), Offset(cx + s * 0.18f, s * 0.14f), stroke.width, StrokeCap.Round)
    // Bob hair
    drawArc(c, 180f, 180f, true, Offset(cx - s * 0.28f, s * 0.27f), Size(s * 0.56f, s * 0.48f), style = Fill)
    // Face
    drawOval(Color.White, Offset(cx - s * 0.17f, s * 0.41f), Size(s * 0.34f, s * 0.24f), style = Fill)
    drawFaceDots(cx, s * 0.53f, s * 0.07f, s * 0.022f)
    drawArc(DoodleInk, 20f, 140f, false, Offset(cx - s * 0.04f, s * 0.58f), Size(s * 0.08f, s * 0.04f), style = stroke)
}
