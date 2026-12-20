package com.ninja.btcontrol

import android.media.audiofx.AudioEffect
import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.LoudnessEnhancer
import android.media.audiofx.Virtualizer
import kotlin.math.ln

/** Gestiona EQ, bass boost, virtualizer y loudness sobre las sesiones de audio activas. */
class Effects {
    private class Bundle {
        var eq: Equalizer? = null
        var bass: BassBoost? = null
        var virt: Virtualizer? = null
        var loud: LoudnessEnhancer? = null
        fun release() {
            listOf<AudioEffect?>(eq, bass, virt, loud).forEach { try { it?.release() } catch (_: Throwable) {} }
        }
    }

    private val sessions = HashMap<Int, Bundle>()
    private var current = EqSettings()

    fun attach(session: Int) {
        if (session < 0 || sessions.containsKey(session)) return
        val b = Bundle()
        try { b.eq = Equalizer(0, session) } catch (_: Throwable) {}
        try { b.bass = BassBoost(0, session) } catch (_: Throwable) {}
        try { b.virt = Virtualizer(0, session) } catch (_: Throwable) {}
        try { b.loud = LoudnessEnhancer(session) } catch (_: Throwable) {}
        if (b.eq == null && b.bass == null && b.virt == null && b.loud == null) return
        sessions[session] = b
        applyTo(b)
    }

    fun detach(session: Int) { sessions.remove(session)?.release() }

    fun apply(s: EqSettings) { current = s; sessions.values.forEach { applyTo(it) } }

    fun releaseAll() { sessions.values.forEach { it.release() }; sessions.clear() }

    fun status(): String {
        val global = sessions.containsKey(0)
        val apps = sessions.size - if (global) 1 else 0
        return "Mezcla global: ${if (global) "sí" else "no disponible"} · sesiones de apps: $apps"
    }

    private fun applyTo(b: Bundle) {
        val s = current
        try {
            b.eq?.let { e ->
                e.setEnabled(s.enabled)
                if (s.enabled) {
                    val r = e.bandLevelRange
                    for (i in 0 until e.numberOfBands) {
                        val hz = e.getCenterFreq(i.toShort()) / 1000.0
                        val mb = (interpolate(hz, s.bands) * 100).toInt().coerceIn(r[0].toInt(), r[1].toInt())
                        e.setBandLevel(i.toShort(), mb.toShort())
                    }
                }
            }
        } catch (_: Throwable) {}
        try {
            b.bass?.let {
                it.setEnabled(s.enabled && s.bass > 0)
                if (it.strengthSupported) it.setStrength(s.bass.toShort())
            }
        } catch (_: Throwable) {}
        try {
            b.virt?.let {
                it.setEnabled(s.enabled && s.virt > 0)
                if (it.strengthSupported) it.setStrength(s.virt.toShort())
            }
        } catch (_: Throwable) {}
        try {
            b.loud?.let {
                it.setTargetGain(s.loud)
                it.setEnabled(s.enabled && s.loud > 0)
            }
        } catch (_: Throwable) {}
    }

    /** Interpola en escala logarítmica entre las 5 bandas virtuales. */
    private fun interpolate(hz: Double, bands: List<Float>): Double {
        val f = Presets.bandHz
        if (hz <= f.first()) return bands.first().toDouble()
        if (hz >= f.last()) return bands.last().toDouble()
        for (i in 0 until f.size - 1) {
            if (hz <= f[i + 1]) {
                val t = (ln(hz) - ln(f[i])) / (ln(f[i + 1]) - ln(f[i]))
                return bands[i] + (bands[i + 1] - bands[i]) * t
            }
        }
        return 0.0
    }
}
