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
                        if (buf != null && info.size > 0 && !isConfig && track >= 0) {
                            if (firstPtsUs < 0) firstPtsUs = info.presentationTimeUs
                            // Zero-based, strictly non-decreasing timestamps.
                            val pts = max(info.presentationTimeUs - firstPtsUs, lastPtsUs)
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
         * Picks the best combination the device can really encode, in this order:
         * requested fps at native size -> same fps with the other codec -> same fps at
         * smaller sizes -> lower fps. Frame rate is preserved before resolution is.
         */
        fun create(cfg: RecConfig, srcW: Int, srcH: Int): VideoEncoder {
            val mimes = if (cfg.hevc) listOf(MediaFormat.MIMETYPE_VIDEO_HEVC, MediaFormat.MIMETYPE_VIDEO_AVC)
            else listOf(MediaFormat.MIMETYPE_VIDEO_AVC, MediaFormat.MIMETYPE_VIDEO_HEVC)

            val short = min(srcW, srcH)
            val first = min(short, cfg.shortSideLimit)
            val limits = listOf(first) + listOf(1440, 1080, 720).filter { it < first }
            val fpsList = (listOf(cfg.fps) + FPS_FALLBACK.filter { it < cfg.fps }).distinct()

            var lastError: Exception? = null
            for (fps in fpsList) for (limit in limits) for (mime in mimes) {
                val enc = findEncoder(mime) ?: continue
                val caps = enc.getCapabilitiesForType(mime).videoCapabilities ?: continue
                val s = min(1.0, limit.toDouble() / short)
                val w = align((srcW * s).roundToInt(), caps.widthAlignment.coerceAtLeast(2))
                val h = align((srcH * s).roundToInt(), caps.heightAlignment.coerceAtLeast(2))
                if (!caps.isSizeSupported(w, h) || !caps.areSizeAndRateSupported(w, h, fps.toDouble())) continue

                val wanted = (w.toLong() * h * fps * cfg.bitsPerPixel).toLong()
                val bitrate = min(wanted, caps.bitrateRange.upper.toLong()).coerceAtLeast(caps.bitrateRange.lower.toLong()).toInt()
                try {
                    return build(enc, mime, w, h, fps, bitrate, enc.getCapabilitiesForType(mime).encoderCapabilities
                        .isBitrateModeSupported(MediaCodecInfo.EncoderCapabilities.BITRATE_MODE_VBR))
                } catch (e: Exception) { lastError = e }
            }
            throw IllegalStateException("No supported encoder configuration" + (lastError?.let { ": ${it.message}" } ?: ""))
        }

        private val FPS_FALLBACK = listOf(120, 90, 60, 30)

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
