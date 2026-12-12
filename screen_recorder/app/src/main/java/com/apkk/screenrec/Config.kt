package com.apkk.screenrec

import android.content.Context

/** User-selectable recording settings, persisted in SharedPreferences. */
data class RecConfig(
    val fps: Int = 120,
    val hevc: Boolean = true,
    val quality: Int = 0,      // 0 = Max, 1 = High, 2 = Medium
    val audio: Int = 0,        // 0 = off, 1 = microphone, 2 = internal (playback capture)
    val scale: Int = 0,        // 0 = native, 1 = max 1440p short side, 2 = max 1080p short side
    val landscape: Boolean = false,
) {
    /** Bits per pixel per frame for H.264; HEVC needs ~30% less for the same quality. */
    val bitsPerPixel: Double
        get() = when (quality) { 0 -> 0.30; 1 -> 0.20; else -> 0.12 } * (if (hevc) 0.7 else 1.0)

    val shortSideLimit: Int
        get() = when (scale) { 1 -> 1440; 2 -> 1080; else -> Int.MAX_VALUE }

    companion object {
        val FPS_OPTIONS = intArrayOf(120, 90, 60, 30)
        private const val PREFS = "rec"

        fun load(c: Context): RecConfig {
            val p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val d = RecConfig()
            return RecConfig(
                fps = p.getInt("fps", d.fps),
                hevc = p.getBoolean("hevc", d.hevc),
                quality = p.getInt("quality", d.quality),
                audio = p.getInt("audio", d.audio),
                scale = p.getInt("scale", d.scale),
                landscape = p.getBoolean("landscape", d.landscape),
            )
        }

        fun save(c: Context, r: RecConfig) {
            c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putInt("fps", r.fps).putBoolean("hevc", r.hevc).putInt("quality", r.quality)
                .putInt("audio", r.audio).putInt("scale", r.scale).putBoolean("landscape", r.landscape)
                .apply()
        }
    }
}
