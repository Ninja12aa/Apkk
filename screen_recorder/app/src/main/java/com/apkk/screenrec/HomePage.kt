package com.apkk.screenrec

import android.content.Context
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

/** Home: big record orb, state text and a summary of the active settings. */
class HomePage(private val c: Context, private val onToggle: () -> Unit) {
    private val orb = RecordOrb(c)
    private val orbIcon = ImageView(c).apply { setImageResource(R.drawable.ic_videocam); setColorFilter(0xFFFFFFFF.toInt()) }
    private val title = UI.text(c, "TOCA PARA GRABAR", 15f, UI.TEXT, true, 0.2f).apply { gravity = Gravity.CENTER }
    private val msg = UI.text(c, "", 13f, UI.MUTED).apply { gravity = Gravity.CENTER }
    private val chips = LinearLayout(c).apply { gravity = Gravity.CENTER }
    private val msgCard = LinearLayout(c).apply {
        orientation = LinearLayout.VERTICAL; visibility = View.GONE
        background = UI.glass(c, 18); setPadding(UI.dpi(c, 16), UI.dpi(c, 12), UI.dpi(c, 16), UI.dpi(c, 12))
    }

    val view: View = LinearLayout(c).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        setPadding(UI.dpi(c, 20), UI.dpi(c, 12), UI.dpi(c, 20), 0)

        val header = LinearLayout(c).apply {
            gravity = Gravity.CENTER_VERTICAL
            addView(UI.icon(c, R.drawable.ic_bolt, 20, UI.CYAN))
            addView(UI.text(c, "GRABAR PANTALLA", 18f, UI.TEXT, true, 0.18f).apply { setPadding(UI.dpi(c, 8), 0, 0, 0) })
        }
        addView(header, LinearLayout.LayoutParams(-1, -2))

        val orbBox = FrameLayout(c).apply {
            addView(orb, FrameLayout.LayoutParams(-1, -1))
            addView(orbIcon, FrameLayout.LayoutParams(UI.dpi(c, 72), UI.dpi(c, 72), Gravity.CENTER))
            contentDescription = "Iniciar o detener grabación"
            setOnClickListener { onToggle() }
        }
        addView(orbBox, LinearLayout.LayoutParams(-1, 0, 1f).apply { topMargin = UI.dpi(c, 8) })

        addView(title, LinearLayout.LayoutParams(-1, -2))
        addView(msgCard.apply { addView(msg) }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = UI.dpi(c, 12) })
        addView(chips, LinearLayout.LayoutParams(-1, -2).apply { topMargin = UI.dpi(c, 16); bottomMargin = UI.dpi(c, 12) })
    }

    private fun chip(icon: Int, label: String): View = LinearLayout(c).apply {
        gravity = Gravity.CENTER_VERTICAL
        background = UI.glass(c, 16)
        setPadding(UI.dpi(c, 10), UI.dpi(c, 6), UI.dpi(c, 12), UI.dpi(c, 6))
        addView(UI.icon(c, icon, 16, UI.CYAN))
        addView(UI.text(c, label, 12f, UI.TEXT).apply { setPadding(UI.dpi(c, 5), 0, 0, 0) })
        layoutParams = LinearLayout.LayoutParams(-2, -2).apply { marginStart = UI.dpi(c, 4); marginEnd = UI.dpi(c, 4) }
    }

    fun refreshChips() {
        val cfg = RecConfig.load(c)
        chips.removeAllViews()
        chips.addView(chip(R.drawable.ic_speed, "120 FPS"))
        chips.addView(chip(R.drawable.ic_hd, if (cfg.hevc) "HEVC" else "H.264"))
        chips.addView(chip(R.drawable.ic_mic, listOf("Sin audio", "Micrófono", "Audio interno")[cfg.audio]))
    }

    fun setState(recording: Boolean, paused: Boolean, text: String?, isError: Boolean = false) {
        orb.mode = when { recording && paused -> RecordOrb.Mode.PAUSED; recording -> RecordOrb.Mode.RECORDING; else -> RecordOrb.Mode.IDLE }
        orbIcon.setImageResource(if (recording) R.drawable.ic_stop else R.drawable.ic_videocam)
        title.text = when { recording && paused -> "EN PAUSA"; recording -> "GRABANDO · TOCA PARA DETENER"; else -> "TOCA PARA GRABAR" }
        title.setTextColor(if (recording) (if (paused) UI.AMBER else UI.MAGENTA) else UI.TEXT)
        if (text.isNullOrBlank()) msgCard.visibility = View.GONE
        else { msg.text = text; msg.setTextColor(if (isError) UI.MAGENTA else UI.MUTED); msgCard.visibility = View.VISIBLE }
    }
}
