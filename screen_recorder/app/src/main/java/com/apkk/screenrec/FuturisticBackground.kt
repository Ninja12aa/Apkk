package com.apkk.screenrec

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.view.View
import android.view.animation.LinearInterpolator
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/** Animated backdrop: drifting neon nebulae, twinkling stars and a scrolling perspective grid. */
class FuturisticBackground(c: Context) : View(c) {
    private var t = 0f
    private val anim = ValueAnimator.ofFloat(0f, 1f).apply {
        duration = 24_000; repeatCount = ValueAnimator.INFINITE; interpolator = LinearInterpolator()
        addUpdateListener { t = it.animatedValue as Float; invalidate() }
    }
    private val bg = Paint()
    private val orb = Paint(Paint.ANTI_ALIAS_FLAG)
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = UI.dp(c, 1f); color = UI.CYAN }
    private val star = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFFFFFFFF.toInt() }
    private val rnd = Random(7)
    private val stars = Array(40) { floatArrayOf(rnd.nextFloat(), rnd.nextFloat() * 0.62f, rnd.nextFloat()) }
    private var orbs: List<Shader> = emptyList()
    private var orbR = 0f
    private val TAU = (2 * PI).toFloat()

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        bg.shader = LinearGradient(0f, 0f, 0f, h.toFloat(),
            intArrayOf(0xFF04060D.toInt(), 0xFF0A1030.toInt(), 0xFF150B33.toInt()), floatArrayOf(0f, 0.6f, 1f), Shader.TileMode.CLAMP)
        orbR = w * 0.62f
        fun rg(color: Int) = RadialGradient(0f, 0f, orbR, (color and 0x00FFFFFF) or 0x66000000, color and 0x00FFFFFF, Shader.TileMode.CLAMP)
        orbs = listOf(rg(UI.CYAN), rg(UI.VIOLET), rg(UI.MAGENTA))
    }

    override fun onAttachedToWindow() { super.onAttachedToWindow(); anim.start() }
    override fun onDetachedFromWindow() { anim.cancel(); super.onDetachedFromWindow() }

    override fun onDraw(canvas: Canvas) {
        val w = width.toFloat(); val h = height.toFloat()
        canvas.drawPaint(bg)

        val pos = listOf(
            w * (0.15f + 0.15f * sin(TAU * t)) to h * (0.16f + 0.06f * cos(TAU * t)),
            w * (0.88f - 0.15f * sin(TAU * t + 1f)) to h * (0.46f + 0.08f * sin(TAU * t * 2)),
            w * (0.30f + 0.20f * cos(TAU * t + 2f)) to h * (0.88f + 0.03f * sin(TAU * t * 3)),
        )
        for ((i, p) in pos.withIndex()) {
            orb.shader = orbs.getOrNull(i) ?: continue
            canvas.save(); canvas.translate(p.first, p.second); canvas.drawCircle(0f, 0f, orbR, orb); canvas.restore()
        }

        for (s in stars) {
            star.alpha = (60 + 150 * abs(sin(TAU * (t * 3 + s[2])))).toInt().coerceIn(0, 255)
            canvas.drawCircle(s[0] * w, s[1] * h, UI.dp(context, 0.9f) * (0.6f + s[2]), star)
        }

        // perspective grid
        val hy = h * 0.68f
        val phase = (t * 6f) % 1f
        for (i in 0..11) {
            val z = (i + phase) / 12f
            val y = hy + (h - hy) * z * z
            line.alpha = (z * 120).toInt()
            canvas.drawLine(0f, y, w, y, line)
        }
        for (k in -9..9) {
            line.alpha = 55
            canvas.drawLine(w / 2, hy, w / 2 + k * w * 0.2f, h, line)
        }
    }
}
