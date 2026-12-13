package com.apkk.screenrec

import android.content.Context
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.abs

/** Draggable overlay bubble: timer (tap to expand/collapse) + pause/resume + stop. Works over any app. */
class FloatingControls(
    private val ctx: Context,
    private val onTogglePause: () -> Unit,
    private val onStop: () -> Unit,
) {
    private val wm = ctx.getSystemService(WindowManager::class.java)
    private val dp = ctx.resources.displayMetrics.density
    private fun px(v: Int) = (v * dp).toInt()

    private fun pill(color: Int) = GradientDrawable().apply { setColor(color); cornerRadius = px(24).toFloat() }

    private val timer = TextView(ctx).apply {
        setTextColor(Color.WHITE); textSize = 15f; text = "00:00"
        setPadding(px(14), px(8), px(14), px(8)); background = pill(Color.parseColor("#E6111418"))
    }
    private fun button(res: Int, tint: Int, desc: String, click: () -> Unit) = ImageView(ctx).apply {
        contentDescription = desc
        setImageResource(res); setColorFilter(tint); setPadding(px(9), px(9), px(9), px(9))
        background = pill(Color.parseColor("#E6111418")); visibility = View.GONE
        setOnClickListener { click() }
    }
    private val pauseBtn = button(R.drawable.ic_pause, 0xFF00E5FF.toInt(), "Pausar o reanudar") { onTogglePause() }
    private val stopBtn = button(R.drawable.ic_stop, 0xFFFF2D95.toInt(), "Detener grabación") { onStop() }

    private val root = LinearLayout(ctx).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        addView(timer)
        for (b in listOf(pauseBtn, stopBtn))
            addView(b, LinearLayout.LayoutParams(px(44), px(40)).apply { marginStart = px(6) })
    }

    private val lp = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        PixelFormat.TRANSLUCENT,
    ).apply { gravity = Gravity.TOP or Gravity.START; x = px(16); y = px(120) }

    private var shown = false
    private var expanded = false
    private var paused = false

    init {
        var downX = 0f; var downY = 0f; var startX = 0; var startY = 0; var moved = false
        timer.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { downX = e.rawX; downY = e.rawY; startX = lp.x; startY = lp.y; moved = false }
                MotionEvent.ACTION_MOVE -> {
                    val dx = e.rawX - downX; val dy = e.rawY - downY
                    if (abs(dx) > px(8) || abs(dy) > px(8)) moved = true
                    if (moved && shown) { lp.x = startX + dx.toInt(); lp.y = startY + dy.toInt(); wm.updateViewLayout(root, lp) }
                }
                MotionEvent.ACTION_UP -> if (!moved) toggleExpanded()
            }
            true
        }
    }

    private fun toggleExpanded() {
        expanded = !expanded
        val v = if (expanded) View.VISIBLE else View.GONE
        pauseBtn.visibility = v; stopBtn.visibility = v
    }

    fun show() { if (!shown) { wm.addView(root, lp); shown = true } }
    fun hide() { if (shown) { try { wm.removeView(root) } catch (_: Exception) {}; shown = false } }

    fun update(seconds: Long, paused: Boolean) {
        this.paused = paused
        val t = "%02d:%02d".format(seconds / 60, seconds % 60).let { if (seconds >= 3600) "%d:%s".format(seconds / 3600, "%02d:%02d".format(seconds / 60 % 60, seconds % 60)) else it }
        timer.text = t
        timer.setTextColor(if (paused) 0xFFFFB300.toInt() else Color.WHITE)
        timer.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_fiber_manual_record, 0, 0, 0)
        timer.compoundDrawableTintList = android.content.res.ColorStateList.valueOf(if (paused) 0xFFFFB300.toInt() else 0xFFFF2D95.toInt())
        timer.compoundDrawablePadding = px(4)
        pauseBtn.setImageResource(if (paused) R.drawable.ic_play_arrow else R.drawable.ic_pause)
    }
}
