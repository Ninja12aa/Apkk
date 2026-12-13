package com.apkk.screenrec

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.ImageView
import android.widget.TextView

/** Shared look & feel: neon cyan / violet / magenta on deep navy, glass cards. */
object UI {
    val BG = 0xFF05070F.toInt()
    val CYAN = 0xFF00E5FF.toInt()
    val VIOLET = 0xFF7C4DFF.toInt()
    val MAGENTA = 0xFFFF2D95.toInt()
    val AMBER = 0xFFFFB300.toInt()
    val TEXT = 0xFFE8F0FF.toInt()
    val MUTED = 0xFF8A97B5.toInt()

    fun dp(c: Context, v: Float) = v * c.resources.displayMetrics.density
    fun dpi(c: Context, v: Int) = (v * c.resources.displayMetrics.density).toInt()

    fun glass(c: Context, radiusDp: Int, stroke: Int = 0x4400E5FF, fill: Int = 0x14FFFFFF) = GradientDrawable().apply {
        setColor(fill); cornerRadius = dp(c, radiusDp.toFloat()); setStroke(dpi(c, 1), stroke)
    }

    fun neon(c: Context, radiusDp: Int, a: Int = CYAN, b: Int = VIOLET) = GradientDrawable(
        GradientDrawable.Orientation.LEFT_RIGHT, intArrayOf(a, b)
    ).apply { cornerRadius = dp(c, radiusDp.toFloat()) }

    fun text(c: Context, s: String, sp: Float, color: Int = TEXT, bold: Boolean = false, spacing: Float = 0f) =
        TextView(c).apply {
            text = s; textSize = sp; setTextColor(color); letterSpacing = spacing
            typeface = Typeface.create(if (bold) "sans-serif-condensed" else "sans-serif", if (bold) Typeface.BOLD else Typeface.NORMAL)
        }

    fun icon(c: Context, res: Int, sizeDp: Int, tint: Int = TEXT) = ImageView(c).apply {
        setImageResource(res); setColorFilter(tint)
        layoutParams = android.widget.LinearLayout.LayoutParams(dpi(c, sizeDp), dpi(c, sizeDp))
        scaleType = ImageView.ScaleType.FIT_CENTER
    }

    fun center() = Gravity.CENTER
}
