package com.apkk.screenrec

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.view.View
import android.view.animation.LinearInterpolator
import kotlin.math.min

/** Big glowing record button: idle = rotating dashed ring, recording = expanding magenta pulses. */
class RecordOrb(c: Context) : View(c) {
    enum class Mode { IDLE, RECORDING, PAUSED }
    var mode = Mode.IDLE
        set(v) { field = v; buildShader(); invalidate() }
    private var t = 0f
    private val anim = ValueAnimator.ofFloat(0f, 1f).apply {
        duration = 3000; repeatCount = ValueAnimator.INFINITE; interpolator = LinearInterpolator()
        addUpdateListener { t = it.animatedValue as Float; invalidate() }
    }
    private val glow = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)

    private fun accent() = when (mode) { Mode.IDLE -> UI.CYAN; Mode.RECORDING -> UI.MAGENTA; Mode.PAUSED -> UI.AMBER }

    private fun buildShader() {
        val r = min(width, height) / 2f * 0.6f
        if (r <= 0) return
        val a = accent(); val b = if (mode == Mode.IDLE) UI.VIOLET else UI.VIOLET
        body.shader = LinearGradient(width / 2f - r, height / 2f - r, width / 2f + r, height / 2f + r, a, b, Shader.TileMode.CLAMP)
    }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) = buildShader()
    override fun onAttachedToWindow() { super.onAttachedToWindow(); anim.start() }
    override fun onDetachedFromWindow() { anim.cancel(); super.onDetachedFromWindow() }

    override fun onDraw(canvas: Canvas) {
        val cx = width / 2f; val cy = height / 2f
        val r = min(width, height) / 2f * 0.6f
        val maxExp = min(width, height) / 2f - r
        val acc = accent()

        if (mode == Mode.RECORDING) {
            for (k in 0..2) {
                val f = (t * 3 + k / 3f) % 1f
                glow.color = acc; glow.strokeWidth = UI.dp(context, 2f)
                glow.alpha = ((1f - f) * 200).toInt()
                canvas.drawCircle(cx, cy, r + maxExp * f, glow)
            }
        } else {
            val rect = RectF(cx - r - UI.dp(context, 14f), cy - r - UI.dp(context, 14f), cx + r + UI.dp(context, 14f), cy + r + UI.dp(context, 14f))
            glow.color = acc; glow.strokeWidth = UI.dp(context, 2.5f); glow.alpha = if (mode == Mode.PAUSED) 160 else 230
            glow.strokeCap = Paint.Cap.ROUND
            for (k in 0..2) canvas.drawArc(rect, t * 360f * (if (mode == Mode.PAUSED) 0.2f else 1f) + k * 120f, 55f, false, glow)
        }
        // soft halo
        for (i in 1..5) {
            glow.color = acc; glow.strokeWidth = UI.dp(context, 4f); glow.alpha = 50 - i * 8
            canvas.drawCircle(cx, cy, r + UI.dp(context, i * 4f), glow)
        }
        val breathe = if (mode == Mode.IDLE) 1f + 0.02f * kotlin.math.sin(t * 2 * Math.PI.toFloat() * 2) else 1f
        canvas.drawCircle(cx, cy, r * breathe, body)
        glow.color = 0x66FFFFFF; glow.strokeWidth = UI.dp(context, 1.5f); glow.alpha = 90
        canvas.drawCircle(cx, cy, r * breathe, glow)
    }
}
