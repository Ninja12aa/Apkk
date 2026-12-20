package com.ninja.btcontrol

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/** Tonos de prueba para comprobar canales izquierdo/derecho y respuesta en frecuencia. */
object Tones {
    enum class Kind(val label: String) { LEFT("Izquierdo"), RIGHT("Derecho"), BOTH("Ambos"), SWEEP("Barrido 20 Hz–20 kHz") }

    private const val RATE = 44100
    @Volatile private var track: AudioTrack? = null
    @Volatile private var thread: Thread? = null

    fun stop() {
        thread?.interrupt(); thread = null
        try { track?.stop() } catch (_: Throwable) {}
        try { track?.release() } catch (_: Throwable) {}
        track = null
    }

    fun play(kind: Kind, freq: Double = 440.0) {
        stop()
        val seconds = if (kind == Kind.SWEEP) 12 else 2
        val n = RATE * seconds
        val pcm = ShortArray(n * 2)
        var phase = 0.0
        for (i in 0 until n) {
            val t = i.toDouble() / n
            val f = if (kind == Kind.SWEEP) 20.0 * 1000.0.pow(t) else freq
            phase += 2 * PI * f / RATE
            val fade = min(1.0, min(i, n - i) / 2000.0)
            val v = (sin(phase) * 0.25 * fade * Short.MAX_VALUE).toInt().toShort()
            pcm[2 * i] = if (kind == Kind.RIGHT) 0 else v
            pcm[2 * i + 1] = if (kind == Kind.LEFT) 0 else v
        }
        val t = AudioTrack.Builder()
            .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
            .setAudioFormat(AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(RATE).setChannelMask(AudioFormat.CHANNEL_OUT_STEREO).build())
            .setBufferSizeInBytes(pcm.size * 2)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
        track = t
        thread = Thread {
            try {
                t.write(pcm, 0, pcm.size)
                t.play()
                Thread.sleep(seconds * 1000L + 300)
            } catch (_: Throwable) {} finally {
                if (track === t) stop()
            }
        }.also { it.start() }
    }
}
