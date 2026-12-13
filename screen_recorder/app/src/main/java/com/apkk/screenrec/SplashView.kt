package com.apkk.screenrec

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.LinearInterpolator
import android.view.animation.OvershootInterpolator
import kotlin.math.min

/** Intro animation: neon ring draws itself, record dot pops in, title types in, then the screen fades into the app. */
class SplashView(c: Context, private val onReveal: () -> Unit, private val onDone: () -> Unit) : View(c) {
    private var p = 0f
    private var revealed = false
    private val title = "GRABAR PANTALLA"
    private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND }
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val txt = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER; typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD)
        letterSpacing = 0.25f; textSize = UI.dp(c, 26f)
    }
    private val sub = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER; typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        letterSpacing = 0.3f; textSize = UI.dp(c, 12f); color = UI.CYAN
    }
    private val overshoot = OvershootInterpolator(2.2f)
    private val decel = DecelerateInterpolator(2f)

    private val anim = ValueAnimator.ofFloat(0f, 1f).apply {
        duration = 2800; interpolator = LinearInterpolator()
        addUpdateListener { p = it.animatedValue as Float; if (p > 0.82f && !revealed) { revealed = true; onReveal() }; invalidate() }
        addListener(object : AnimatorListenerAdapter() { override fun onAnimationEnd(a: Animator) { onDone() } })
    }

    init { isClickable = true }
    override fun onAttachedToWindow() { super.onAttachedToWindow(); anim.start() }
    override fun onDetachedFromWindow() { anim.cancel(); super.onDetachedFromWindow() }

    private fun seg(a: Float, b: Float) = ((p - a) / (b - a)).coerceIn(0f, 1f)

    override fun onDraw(canvas: Canvas) {
        val w = width.toFloat(); val h = height.toFloat()
        val fade = 1f - seg(0.82f, 1f)
        canvas.drawColor(((fade * 255).toInt() shl 24) or (UI.BG and 0x00FFFFFF))
        if (fade <= 0f) return
        val cx = w / 2; val cy = h * 0.4f
        val r = min(w, h) * 0.16f
        val sc = 1f + seg(0.82f, 1f) * 0.25f
        canvas.save(); canvas.scale(sc, sc, cx, cy)

        val sweep = decel.getInterpolation(seg(0.02f, 0.55f)) * 360f
        val rect = RectF(cx - r, cy - r, cx + r, cy + r)
        // glow passes + crisp ring
        for ((i, wd) in listOf(18f, 11f, 5f).withIndex()) {
            ring.strokeWidth = UI.dp(context, wd); ring.color = UI.CYAN; ring.alpha = 28 + i * 20
            canvas.drawArc(rect, -90f, sweep, false, ring)
        }
        ring.strokeWidth = UI.dp(context, 3f); ring.color = UI.CYAN; ring.alpha = (255 * fade).toInt()
        canvas.drawArc(rect, -90f, sweep, false, ring)

        // outer rotating violet arcs
        val rot = p * 720f
        val r2 = r * 1.35f
        val rect2 = RectF(cx - r2, cy - r2, cx + r2, cy + r2)
        ring.strokeWidth = UI.dp(context, 2f); ring.color = UI.VIOLET; ring.alpha = (200 * seg(0.1f, 0.4f) * fade).toInt()
        for (k in 0..2) canvas.drawArc(rect2, rot + k * 120f, 50f, false, ring)

        // record dot pop
        val dot = overshoot.getInterpolation(seg(0.38f, 0.62f)) * r * 0.5f
        for ((i, g) in listOf(2.2f, 1.6f, 1.25f).withIndex()) {
            fill.color = UI.MAGENTA; fill.alpha = 25 + i * 20
            canvas.drawCircle(cx, cy, dot * g, fill)
        }
        fill.color = UI.MAGENTA; fill.alpha = 255
        canvas.drawCircle(cx, cy, dot, fill)
        canvas.restore()

        // title: letters appear one by one
        val y = h * 0.4f + r * 2.2f
        val shown = (seg(0.45f, 0.8f) * title.length).toInt()
        txt.color = UI.TEXT; txt.alpha = (255 * fade).toInt()
        val full = txt.measureText(title)
        // draw with fixed layout so letters do not shift while appearing
        val x0 = cx - full / 2
        var x = x0
        for (i in 0 until title.length) {
            val ch = title[i].toString()
            val cw = txt.measureText(title.substring(0, i + 1)) - txt.measureText(title.substring(0, i))
            if (i < shown) {
                txt.textAlign = Paint.Align.LEFT
                canvas.drawText(ch, x, y, txt)
            }
            x += cw
        }
        txt.textAlign = Paint.Align.CENTER
        sub.alpha = (255 * seg(0.7f, 0.85f) * fade).toInt()
        canvas.drawText("120 FPS  ·  MÁXIMA CALIDAD", cx, y + UI.dp(context, 30f), sub)
    }
}
