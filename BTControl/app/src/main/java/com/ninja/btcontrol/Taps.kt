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

    private val handler = Handler(Looper.getMainLooper())
    private var px = 0f; private var py = 0f; private var pz = 0f
    private var have = false
    private var lastSpikeMs = 0L
    private var lastDisplayMs = 0L
    private var count = 0
    private var cooldownUntil = 0L

    fun start(): Boolean {
        val s = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) ?: return false
        return sm.registerListener(this, s, 5000) // 200 Hz
    }

    fun stop() {
        sm.unregisterListener(this)
        handler.removeCallbacksAndMessages(null)
        count = 0; have = false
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
        if (have) {
            val dx = x - px; val dy = y - py; val dz = z - pz
            val jerk = sqrt(dx * dx + dy * dy + dz * dz)
            val t = e.timestamp / 1_000_000
            if (jerk > 1.5f && t - lastDisplayMs > 150) {
                lastDisplayMs = t
                Hub.tapInfo.value = "Último pico: %.1f (umbral %.1f)".format(jerk, threshold)
            }
            if (jerk > threshold && t - lastSpikeMs >= 90) { lastSpikeMs = t; onTap(t) }
        }
        px = x; py = y; pz = z; have = true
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
