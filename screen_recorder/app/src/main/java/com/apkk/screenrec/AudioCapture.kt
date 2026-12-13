package com.apkk.screenrec

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioPlaybackCaptureConfiguration
import android.media.AudioRecord
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.MediaRecorder
import android.media.projection.MediaProjection
import android.annotation.SuppressLint

/** Records microphone or internal (playback-capture) audio and encodes it to AAC-LC 256 kbps. */
class AudioCapture private constructor(
    private val record: AudioRecord,
    private val codec: MediaCodec,
) {
    @Volatile private var running = false
    @Volatile var paused = false
    private var thread: Thread? = null

    fun start(mux: Mux, startUs: Long) {
        codec.start()
        record.startRecording()
        running = true
        thread = Thread({ loop(mux, startUs) }, "audio").also { it.start() }
    }

    private fun loop(mux: Mux, startUs: Long) {
        val info = MediaCodec.BufferInfo()
        var track = -1
        var frames = 0L
        var baseUs = -1L
        val chunk = ByteArray(4096)
        var eosSent = false

        fun drain(): Boolean { // true when EOS reached
            while (true) {
                val i = codec.dequeueOutputBuffer(info, 0)
                when {
                    i == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> track = mux.addTrack(codec.outputFormat)
                    i >= 0 -> {
                        val buf = codec.getOutputBuffer(i)
                        val cfg = info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG != 0
                        if (buf != null && info.size > 0 && !cfg && track >= 0) mux.write(track, buf, info)
                        codec.releaseOutputBuffer(i, false)
                        if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) return true
                    }
                    else -> return false
                }
            }
        }

        try {
            while (true) {
                if (running) {
                    val n = record.read(chunk, 0, chunk.size)
                    if (n > 0 && !paused) {
                        if (baseUs < 0) baseUs = System.nanoTime() / 1000 - startUs - n / 4 * 1_000_000L / RATE
                        val idx = codec.dequeueInputBuffer(20_000)
                        if (idx >= 0) {
                            val ib = codec.getInputBuffer(idx)!!
                            ib.clear(); ib.put(chunk, 0, n)
                            val pts = baseUs.coerceAtLeast(0) + frames * 1_000_000L / RATE
                            codec.queueInputBuffer(idx, 0, n, pts, 0)
                            frames += n / 4
                        }
                    }
                } else if (!eosSent) {
                    val idx = codec.dequeueInputBuffer(100_000)
                    if (idx >= 0) {
                        codec.queueInputBuffer(idx, 0, 0, baseUs.coerceAtLeast(0) + frames * 1_000_000L / RATE,
                            MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                        eosSent = true
                    }
                }
                if (drain()) break
                if (!running && eosSent) Thread.sleep(5)
            }
        } catch (_: Exception) {
        }
    }

    fun stop() {
        running = false
        thread?.join(3000)
        try { record.stop() } catch (_: Exception) {}
        record.release()
        try { codec.stop() } catch (_: Exception) {}
        codec.release()
    }

    companion object {
        private const val RATE = 48_000
        const val MIC = 1
        const val INTERNAL = 2

        /** Returns null (and the caller records video only) if the device refuses this audio source. */
        @SuppressLint("MissingPermission")
        fun create(source: Int, projection: MediaProjection): AudioCapture? = try {
            val fmt = AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(RATE)
                .setChannelMask(AudioFormat.CHANNEL_IN_STEREO)
                .build()
            val min = AudioRecord.getMinBufferSize(RATE, AudioFormat.CHANNEL_IN_STEREO, AudioFormat.ENCODING_PCM_16BIT)
            val b = AudioRecord.Builder().setAudioFormat(fmt).setBufferSizeInBytes(maxOf(min * 4, 65536))
            if (source == INTERNAL) {
                b.setAudioPlaybackCaptureConfig(
                    AudioPlaybackCaptureConfiguration.Builder(projection)
                        .addMatchingUsage(AudioAttributes.USAGE_MEDIA)
                        .addMatchingUsage(AudioAttributes.USAGE_GAME)
                        .addMatchingUsage(AudioAttributes.USAGE_UNKNOWN)
                        .build()
                )
            } else {
                b.setAudioSource(MediaRecorder.AudioSource.MIC)
            }
            val rec = b.build()
            if (rec.state != AudioRecord.STATE_INITIALIZED) { rec.release(); null } else {
                val f = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, RATE, 2).apply {
                    setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
                    setInteger(MediaFormat.KEY_BIT_RATE, 256_000)
                    setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384)
                }
                val c = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC)
                c.configure(f, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                AudioCapture(rec, c)
            }
        } catch (_: Exception) {
            null
        }
    }
}
