package com.ninja.btcontrol

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import kotlin.math.sqrt

/**
 * Detecta toques (golpecitos) en el cuerpo del teléfono con el acelerómetro:
 * un toque = salto brusco de aceleración entre dos muestras consecutivas.
 * Entrega 2 (doble toque) o 3 (triple toque) a [onGesture].
 */
class TapDetector(private val sm: SensorManager, private val onGesture: (Int) -> Unit) : SensorEventListener {
    var threshold = 6f          // m/s² de salto entre muestras
    var wantTriple = false      // si no hay acción de triple toque, el doble se dispara al instante
    var quiet = 1.2f            // movimiento máximo (m/s²) con el móvil fuera del bolsillo: debe estar quieto
    var quietPocket = 4f        // movimiento máximo en el bolsillo (el cuerpo se mueve y la tela amortigua)
    var pocket: () -> Boolean = { false }   // true si el sensor de proximidad está tapado
    var ratio = 5f              // el golpe debe superar N veces la vibración de fondo (permite usarlo en la mano)

    private val handler = Handler(Looper.getMainLooper())
    private var px = 0f; private var py = 0f; private var pz = 0f
    private var have = false
    private var lastSpikeMs = 0L
    private var lastDisplayMs = 0L
    private var lastRejectMs = 0L
    private var gx = 0f; private var gy = 0f; private var gz = 0f
    private var bg = 0f            // vibración de fondo (salto medio entre muestras)
    private var motion = 0f         // movimiento "de fondo" suavizado, sin contar los golpes
    private var count = 0
    private var cooldownUntil = 0L

    fun start(): Boolean {
        val s = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) ?: return false
        return sm.registerListener(this, s, 5000) // 200 Hz
    }

    fun stop() {
        sm.unregisterListener(this)
        handler.removeCallbacksAndMessages(null)
        count = 0; have = false; motion = 0f; bg = 0f
    }

    private fun fire(n: Int) {
        count = 0
        val now = System.currentTimeMillis()
        if (now < cooldownUntil) return
        cooldownUntil = now + 700
        onGesture(n)
    }

    override fun onSensorChanged(e: SensorEvent) {
        val x = e.values[0]; val y = e.values[1]; val z = e.values[2]
        val t = e.timestamp / 1_000_000
        if (!have) { gx = x; gy = y; gz = z; px = x; py = y; pz = z; have = true; return }
        val dx = x - px; val dy = y - py; val dz = z - pz
        val jerk = sqrt(dx * dx + dy * dy + dz * dz)
        gx = 0.9f * gx + 0.1f * x; gy = 0.9f * gy + 0.1f * y; gz = 0.9f * gz + 0.1f * z
        val hx = x - gx; val hy = y - gy; val hz = z - gz
        val hp = sqrt(hx * hx + hy * hy + hz * hz)
        px = x; py = y; pz = z

        val isSpike = jerk > threshold && t - lastSpikeMs >= 90
        if (isSpike) {
            lastSpikeMs = t
            val limit = if (pocket()) quietPocket else quiet
            if (motion <= limit && jerk >= ratio * bg) onTap(t)   // quieto o en bolsillo, y el golpe destaca del fondo
            else {                                  // se confunde con el movimiento: es manipulación
                count = 0; handler.removeCallbacksAndMessages(null)
                if (t - lastRejectMs > 500) Hub.tapInfo.value = "Ignorado: no destaca del movimiento (golpe %.1f, fondo %.1f)".format(jerk, bg)
                lastRejectMs = t
            }
        } else if (t - lastSpikeMs >= 80 && jerk <= threshold) {
            bg = 0.98f * bg + 0.02f * jerk
            motion = 0.97f * motion + 0.03f * hp    // se excluye el golpe y su vibración inmediata
            if (jerk > 1.5f && t - lastDisplayMs > 150) {
                lastDisplayMs = t
                Hub.tapInfo.value = "Último pico: %.1f (umbral %.1f) · fondo %.1f".format(jerk, threshold, bg)
            }
        }
    }

    private fun onTap(t: Long) {
        handler.removeCallbacksAndMessages(null)
        count++
        when {
            count >= 3 -> fire(3)
            count == 2 && !wantTriple -> fire(2)
            count == 2 -> handler.postDelayed({ fire(2) }, 420)
            else -> handler.postDelayed({ count = 0 }, 420)
        }
    }

    override fun onAccuracyChanged(s: Sensor?, a: Int) {}
}

object TapActions {
    val all = listOf(
        "NONE" to "Nada", "NEXT" to "Siguiente canción", "PREV" to "Canción anterior",
        "PLAY_PAUSE" to "Reproducir / pausar", "VOL_UP" to "Subir volumen", "VOL_DOWN" to "Bajar volumen",
    )
    fun label(id: String) = all.firstOrNull { it.first == id }?.second ?: id
}
