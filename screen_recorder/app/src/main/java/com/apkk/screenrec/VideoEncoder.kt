package com.apkk.screenrec

import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaCodecList
import android.media.MediaFormat
import android.view.Surface
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** Hardware surface encoder fed by a VirtualDisplay. */
class VideoEncoder private constructor(
    private val codec: MediaCodec,
    val surface: Surface,
    val mime: String,
    val width: Int,
    val height: Int,
    val fps: Int,
    val bitrate: Int,
) {
    @Volatile var frames = 0L; private set
    @Volatile var lastPtsUs = 0L; private set
    @Volatile private var firstPtsUs = -1L
    private var thread: Thread? = null
    @Volatile private var paused = false
    @Volatile private var pauseStartUs = Long.MAX_VALUE
    @Volatile private var resumeUs = 0L
    @Volatile private var pausedTotalUs = 0L

    private fun nowUs() = System.nanoTime() / 1000

    fun pause() {
        pauseStartUs = nowUs(); paused = true
        setSuspend(true)
    }

    fun resume() {
        resumeUs = nowUs()
        pausedTotalUs += resumeUs - pauseStartUs
        paused = false
        setSuspend(false)
        try { codec.setParameters(android.os.Bundle().apply { putInt(MediaCodec.PARAMETER_KEY_REQUEST_SYNC_FRAME, 0) }) } catch (_: Exception) {}
    }

    private fun setSuspend(on: Boolean) {
        try { codec.setParameters(android.os.Bundle().apply { putInt(MediaCodec.PARAMETER_KEY_SUSPEND, if (on) 1 else 0) }) } catch (_: Exception) {}
    }

    val label: String
        get() = "${width}x$height @${fps}fps ${if (mime == MediaFormat.MIMETYPE_VIDEO_HEVC) "HEVC" else "H.264"} ${bitrate / 1_000_000} Mbps"

    fun start(mux: Mux) {
        codec.start()
        thread = Thread({ drain(mux) }, "video-drain").also { it.start() }
    }

    private fun drain(mux: Mux) {
        val info = MediaCodec.BufferInfo()
        var track = -1
        try {
            while (true) {
                val i = codec.dequeueOutputBuffer(info, 10_000)
                when {
                    i == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> track = mux.addTrack(codec.outputFormat)
                    i >= 0 -> {
                        val buf = codec.getOutputBuffer(i)
                        val isConfig = info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG != 0
                        val raw = info.presentationTimeUs
                        // Frames captured while paused are dropped (encoder suspend is only a hint on some devices).
                        val inPause = raw >= pauseStartUs && (paused || raw < resumeUs)
                        if (buf != null && info.size > 0 && !isConfig && track >= 0 && !inPause) {
                            if (firstPtsUs < 0) firstPtsUs = raw
                            // Zero-based, strictly non-decreasing timestamps, with paused time removed.
                            val pts = max(raw - firstPtsUs - pausedTotalUs, lastPtsUs)
                            info.presentationTimeUs = pts
                            lastPtsUs = pts
                            mux.write(track, buf, info)
                            frames++
                        }
                        codec.releaseOutputBuffer(i, false)
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) break
                    }
                }
            }
        } catch (_: Exception) {
            // Encoder stopped/released underneath us; the service finalizes the file.
        }
    }

    fun stop() {
        try { codec.signalEndOfInputStream() } catch (_: Exception) {}
        thread?.join(3000)
        try { codec.stop() } catch (_: Exception) {}
        try { codec.release() } catch (_: Exception) {}
        surface.release()
    }

    companion object {
        private fun align(v: Int, a: Int) = max(a, v / a * a)

        private fun findEncoder(mime: String): MediaCodecInfo? {
            val all = MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos
                .filter { it.isEncoder && it.supportedTypes.any { t -> t.equals(mime, true) } }
            return all.firstOrNull { it.isHardwareAccelerated && !it.isSoftwareOnly } ?: all.firstOrNull()
        }

        /**
         * Frame rate is FORCED to 120 fps: it is never lowered. If the encoder does not report
         * support for 120 fps at the screen size, the resolution is reduced (never the fps).
         * A second, lenient pass ignores the reported rate limit and lets the codec try anyway.
         */
        fun create(cfg: RecConfig, srcW: Int, srcH: Int): VideoEncoder {
            val fps = RecConfig.FPS
            val mimes = if (cfg.hevc) listOf(MediaFormat.MIMETYPE_VIDEO_HEVC, MediaFormat.MIMETYPE_VIDEO_AVC)
            else listOf(MediaFormat.MIMETYPE_VIDEO_AVC, MediaFormat.MIMETYPE_VIDEO_HEVC)

            val short = min(srcW, srcH)
            val first = min(short, cfg.shortSideLimit)
            val limits = listOf(first) + listOf(1440, 1080, 720, 540).filter { it < first }

            var lastError: Exception? = null
            for (strict in listOf(true, false)) for (limit in limits) for (mime in mimes) {
                val enc = findEncoder(mime) ?: continue
                val caps = enc.getCapabilitiesForType(mime).videoCapabilities ?: continue
                val s = min(1.0, limit.toDouble() / short)
                val w = align((srcW * s).roundToInt(), caps.widthAlignment.coerceAtLeast(2))
                val h = align((srcH * s).roundToInt(), caps.heightAlignment.coerceAtLeast(2))
                if (!caps.isSizeSupported(w, h)) continue
                if (strict && !caps.areSizeAndRateSupported(w, h, fps.toDouble())) continue

                val wanted = (w.toLong() * h * fps * cfg.bitsPerPixel).toLong()
                val bitrate = min(wanted, caps.bitrateRange.upper.toLong()).coerceAtLeast(caps.bitrateRange.lower.toLong()).toInt()
                try {
                    return build(enc, mime, w, h, fps, bitrate, enc.getCapabilitiesForType(mime).encoderCapabilities
                        .isBitrateModeSupported(MediaCodecInfo.EncoderCapabilities.BITRATE_MODE_VBR))
                } catch (e: Exception) { lastError = e }
            }
            throw IllegalStateException("Este teléfono no puede codificar 120 fps" + (lastError?.let { ": ${it.message}" } ?: ""))
        }

        private fun build(enc: MediaCodecInfo, mime: String, w: Int, h: Int, fps: Int, bitrate: Int, vbr: Boolean): VideoEncoder {
            fun format(withProfile: Boolean) = MediaFormat.createVideoFormat(mime, w, h).apply {
                setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface)
                setInteger(MediaFormat.KEY_BIT_RATE, bitrate)
                setInteger(MediaFormat.KEY_FRAME_RATE, fps)
                setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1)
                setInteger(MediaFormat.KEY_BITRATE_MODE,
                    if (vbr) MediaCodecInfo.EncoderCapabilities.BITRATE_MODE_VBR else MediaCodecInfo.EncoderCapabilities.BITRATE_MODE_CBR)
                setInteger(MediaFormat.KEY_PRIORITY, 0)            // real-time
                setInteger(MediaFormat.KEY_OPERATING_RATE, fps)
                // Force a constant 120 fps stream: if the screen delivers no new frame within one
                // 120 fps interval (static screen or a 60 Hz display) the previous frame is repeated.
                setLong(MediaFormat.KEY_REPEAT_PREVIOUS_FRAME_AFTER, 1_000_000L / fps)
                if (withProfile) {
                    if (mime == MediaFormat.MIMETYPE_VIDEO_HEVC)
                        setInteger(MediaFormat.KEY_PROFILE, MediaCodecInfo.CodecProfileLevel.HEVCProfileMain)
                    else
                        setInteger(MediaFormat.KEY_PROFILE, MediaCodecInfo.CodecProfileLevel.AVCProfileHigh)
                }
            }

            for (withProfile in listOf(true, false)) {
                val codec = MediaCodec.createByCodecName(enc.name)
                try {
                    codec.configure(format(withProfile), null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                    return VideoEncoder(codec, codec.createInputSurface(), mime, w, h, fps, bitrate)
                } catch (e: Exception) {
                    codec.release()
                    if (!withProfile) throw e
                }
            }
            throw IllegalStateException("unreachable")
        }
    }
}
