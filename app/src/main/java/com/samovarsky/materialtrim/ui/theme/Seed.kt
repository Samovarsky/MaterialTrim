package com.samovarsky.materialtrim.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import kotlin.math.abs

private fun tonal(hue: Float, chroma: Float, tone: Int): Color {
    val l = tone.coerceIn(0, 100) / 100f
    val s = (chroma * (1f - abs(2f * l - 1f))).coerceIn(0f, 1f)
    return Color.hsl(hue, s, l)
}

fun seedToHsv(seed: Int): FloatArray {
    val out = FloatArray(3)
    android.graphics.Color.colorToHSV(seed, out)
    return out
}

fun hsvToSeed(h: Float, s: Float, v: Float): Int =
    android.graphics.Color.HSVToColor(floatArrayOf(h.coerceIn(0f, 360f), s.coerceIn(0f, 1f), v.coerceIn(0f, 1f)))

private fun shiftTone(tone: Int, delta: Float, lo: Int, hi: Int): Int =
    (tone + delta).toInt().coerceIn(lo, hi)

fun seedColorScheme(seed: Int, dark: Boolean): ColorScheme {
    val hsv = seedToHsv(seed)
    val h = hsv[0]
    val base = hsv[1].coerceAtLeast(0.12f)
    val v = hsv[2].coerceIn(0.05f, 1f)
    val ht = (h + 60f) % 360f
    val sec = base * 0.38f
    val ter = base * 0.62f
    val neu = base * 0.07f
    val nev = base * 0.14f

    val shift = (v - 0.65f) * 40f
    val half = shift * 0.5f
    val third = shift * 0.3f
    val bgShift = (shift / 4f).coerceIn(-4f, 4f)

    return if (dark) darkColorScheme(
        primary = tonal(h, base, shiftTone(80, shift, 62, 94)),
        onPrimary = tonal(h, base, shiftTone(20, third, 6, 30)),
        primaryContainer = tonal(h, base, shiftTone(30, shift, 16, 48)),
        onPrimaryContainer = tonal(h, base, shiftTone(90, half, 78, 98)),
        inversePrimary = tonal(h, base, shiftTone(40, shift, 22, 56)),
        secondary = tonal(h, sec, shiftTone(80, shift, 62, 94)),
        onSecondary = tonal(h, sec, shiftTone(20, third, 6, 30)),
        secondaryContainer = tonal(h, sec, shiftTone(30, shift, 16, 48)),
        onSecondaryContainer = tonal(h, sec, shiftTone(90, half, 78, 98)),
        tertiary = tonal(ht, ter, shiftTone(80, shift, 62, 94)),
        onTertiary = tonal(ht, ter, shiftTone(20, third, 6, 30)),
        tertiaryContainer = tonal(ht, ter, shiftTone(30, shift, 16, 48)),
        onTertiaryContainer = tonal(ht, ter, shiftTone(90, half, 78, 98)),
        background = tonal(h, neu, shiftTone(6, bgShift, 2, 12)),
        onBackground = tonal(h, neu, 90),
        surface = tonal(h, neu, shiftTone(6, bgShift, 2, 12)),
        onSurface = tonal(h, neu, 90),
        surfaceVariant = tonal(h, nev, shiftTone(30, bgShift, 22, 38)),
        onSurfaceVariant = tonal(h, nev, 80),
        surfaceTint = tonal(h, base, shiftTone(80, shift, 62, 94)),
        inverseSurface = tonal(h, neu, 90),
        inverseOnSurface = tonal(h, neu, 20),
        outline = tonal(h, nev, shiftTone(60, half, 46, 72)),
        outlineVariant = tonal(h, nev, shiftTone(30, bgShift, 22, 40)),
        scrim = Color.Black,
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6)
    ) else lightColorScheme(
        primary = tonal(h, base, shiftTone(40, shift, 22, 46)),
        onPrimary = tonal(h, base, 100),
        primaryContainer = tonal(h, base, shiftTone(90, half, 78, 96)),
        onPrimaryContainer = tonal(h, base, shiftTone(10, third, 4, 24)),
        inversePrimary = tonal(h, base, shiftTone(80, shift, 62, 94)),
        secondary = tonal(h, sec, shiftTone(40, shift, 22, 46)),
        onSecondary = tonal(h, sec, 100),
        secondaryContainer = tonal(h, sec, shiftTone(90, half, 78, 96)),
        onSecondaryContainer = tonal(h, sec, shiftTone(10, third, 4, 24)),
        tertiary = tonal(ht, ter, shiftTone(40, shift, 22, 46)),
        onTertiary = tonal(ht, ter, 100),
        tertiaryContainer = tonal(ht, ter, shiftTone(90, half, 78, 96)),
        onTertiaryContainer = tonal(ht, ter, shiftTone(10, third, 4, 24)),
        background = tonal(h, neu, shiftTone(98, bgShift, 93, 99)),
        onBackground = tonal(h, neu, 10),
        surface = tonal(h, neu, shiftTone(98, bgShift, 93, 99)),
        onSurface = tonal(h, neu, 10),
        surfaceVariant = tonal(h, nev, shiftTone(90, bgShift, 84, 94)),
        onSurfaceVariant = tonal(h, nev, 30),
        surfaceTint = tonal(h, base, shiftTone(40, shift, 22, 46)),
        inverseSurface = tonal(h, neu, 20),
        inverseOnSurface = tonal(h, neu, 95),
        outline = tonal(h, nev, shiftTone(50, half, 38, 62)),
        outlineVariant = tonal(h, nev, shiftTone(80, bgShift, 72, 88)),
        scrim = Color.Black,
        error = Color(0xFFBA1A1A),
        onError = Color.White,
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002)
    )
}

