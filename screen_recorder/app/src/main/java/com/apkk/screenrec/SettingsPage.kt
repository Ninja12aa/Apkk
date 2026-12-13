package com.apkk.screenrec

import android.content.Context
import android.graphics.drawable.ColorDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView

/** Settings; every change is saved immediately. Frame rate is fixed at 120 fps. */
class SettingsPage(private val c: Context, private val onChanged: () -> Unit) {
    private val col = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL }

    val view: View = LinearLayout(c).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(UI.dpi(c, 20), UI.dpi(c, 12), UI.dpi(c, 20), 0)
        addView(UI.text(c, "AJUSTES", 18f, UI.TEXT, true, 0.18f))
        addView(ScrollView(c).apply { isVerticalScrollBarEnabled = false; addView(col) },
            LinearLayout.LayoutParams(-1, 0, 1f).apply { topMargin = UI.dpi(c, 12) })
    }

    private var building = false

    fun build() {
        building = true
        col.removeAllViews()
        val cfg = RecConfig.load(c)

        col.addView(LinearLayout(c).apply {
            gravity = Gravity.CENTER_VERTICAL
            background = UI.glass(c, 18, UI.CYAN and 0x00FFFFFF or 0x88000000.toInt())
            setPadding(UI.dpi(c, 14), UI.dpi(c, 14), UI.dpi(c, 14), UI.dpi(c, 14))
            addView(UI.icon(c, R.drawable.ic_speed, 26, UI.CYAN))
            addView(LinearLayout(c).apply {
                orientation = LinearLayout.VERTICAL
                addView(UI.text(c, "120 FPS · FORZADO", 14f, UI.CYAN, true, 0.1f))
                addView(UI.text(c, "La velocidad no se reduce nunca; si hace falta baja la resolución. " +
                    "En pantallas de 60 Hz los fotogramas extra son repeticiones.", 12f, UI.MUTED))
            }, LinearLayout.LayoutParams(0, -2, 1f).apply { marginStart = UI.dpi(c, 12) })
        }, lp())

        row(R.drawable.ic_movie, "Códec", listOf("HEVC (H.265) · mejor calidad", "H.264 · más compatible"), if (cfg.hevc) 0 else 1) {
            save { it.copy(hevc = this == 0) }
        }
        row(R.drawable.ic_hd, "Calidad", listOf("Máxima", "Alta", "Media"), cfg.quality) { save { it.copy(quality = this) } }
        row(R.drawable.ic_memory, "Resolución", listOf("Nativa (pantalla completa)", "Máx. 1440p", "Máx. 1080p"), cfg.scale) { save { it.copy(scale = this) } }
        row(R.drawable.ic_screen_rotation, "Orientación (fija durante la grabación)", listOf("Vertical", "Horizontal"), if (cfg.landscape) 1 else 0) {
            save { it.copy(landscape = this == 1) }
        }
        row(R.drawable.ic_volume_up, "Audio", listOf("Sin audio", "Micrófono", "Audio interno (apps y juegos)"), cfg.audio) { save { it.copy(audio = this) } }

        col.addView(UI.text(c, "Los vídeos se guardan en Movies/ScreenRecorder. Iconos: Material Design Icons (Apache 2.0).", 11f, UI.MUTED)
            .apply { setPadding(0, UI.dpi(c, 8), 0, UI.dpi(c, 16)) })
        building = false
    }

    private fun lp() = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = UI.dpi(c, 10) }

    private fun save(f: (RecConfig) -> RecConfig) {
        if (building) return
        RecConfig.save(c, f(RecConfig.load(c)))
        onChanged()
    }

    private fun row(icon: Int, label: String, options: List<String>, selected: Int, onPick: Int.() -> Unit) {
        val adapter = object : ArrayAdapter<String>(c, android.R.layout.simple_spinner_item, options) {
            private fun styled(v: View, bg: Boolean): View {
                (v as TextView).setTextColor(UI.TEXT); v.textSize = 14f
                if (bg) { v.setBackgroundColor(0xFF0B1026.toInt()); v.setPadding(UI.dpi(c, 16), UI.dpi(c, 14), UI.dpi(c, 16), UI.dpi(c, 14)) }
                return v
            }
            override fun getView(p: Int, cv: View?, parent: ViewGroup) = styled(super.getView(p, cv, parent), false)
            override fun getDropDownView(p: Int, cv: View?, parent: ViewGroup) = styled(super.getDropDownView(p, cv, parent), true)
        }
        val sp = Spinner(c).apply {
            this.adapter = adapter; setSelection(selected)
            setPopupBackgroundDrawable(ColorDrawable(0xFF0B1026.toInt()))
            onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) = pos.onPick()
                override fun onNothingSelected(p: AdapterView<*>?) {}
            }
        }
        col.addView(LinearLayout(c).apply {
            orientation = LinearLayout.VERTICAL
            background = UI.glass(c, 18)
            setPadding(UI.dpi(c, 14), UI.dpi(c, 10), UI.dpi(c, 10), UI.dpi(c, 6))
            addView(LinearLayout(c).apply {
                gravity = Gravity.CENTER_VERTICAL
                addView(UI.icon(c, icon, 16, UI.CYAN))
                addView(UI.text(c, label.uppercase(), 11f, UI.MUTED, false, 0.12f).apply { setPadding(UI.dpi(c, 8), 0, 0, 0) })
            })
            addView(sp, LinearLayout.LayoutParams(-1, -2))
        }, lp())
    }
}
