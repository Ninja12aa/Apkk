package com.apkk.screenrec

import android.media.MediaCodec
import android.media.MediaFormat
import android.media.MediaMuxer
import java.io.FileDescriptor
import java.nio.ByteBuffer

/**
 * Thread-safe MP4 muxer wrapper. Starts once every expected track has been added;
 * samples that arrive before that are buffered so no video is lost while the audio
 * encoder is still producing its format.
 */
class Mux(fd: FileDescriptor, private var expectedTracks: Int) {
    private class Pending(val track: Int, val data: ByteArray, val info: MediaCodec.BufferInfo)

    private val muxer = MediaMuxer(fd, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
    private val pending = ArrayList<Pending>()
    private var added = 0
    private var started = false
    private var released = false

    val hasStarted: Boolean @Synchronized get() = started

    @Synchronized
    fun addTrack(format: MediaFormat): Int {
        val idx = muxer.addTrack(format)
        added++
        maybeStart()
        return idx
    }

    /** Called when an optional track (audio) failed, so the muxer must not wait for it. */
    @Synchronized
    fun dropExpectedTrack() {
        expectedTracks--
        maybeStart()
    }

    private fun maybeStart() {
        if (started || added < expectedTracks || expectedTracks <= 0) return
        muxer.start()
        started = true
        for (p in pending) muxer.writeSampleData(p.track, ByteBuffer.wrap(p.data), p.info)
        pending.clear()
    }

    @Synchronized
    fun write(track: Int, buf: ByteBuffer, info: MediaCodec.BufferInfo) {
        if (released) return
        if (!started) {
            val bytes = ByteArray(info.size)
            buf.position(info.offset); buf.limit(info.offset + info.size); buf.get(bytes)
            val copy = MediaCodec.BufferInfo().also { it.set(0, info.size, info.presentationTimeUs, info.flags) }
            pending.add(Pending(track, bytes, copy))
            return
        }
        buf.position(info.offset); buf.limit(info.offset + info.size)
        muxer.writeSampleData(track, buf, info)
    }

    /** @return true if a playable file was finalized. */
    @Synchronized
    fun finish(): Boolean {
        if (released) return false
        released = true
        var ok = false
        try { if (started) { muxer.stop(); ok = true } } catch (_: Exception) {}
        try { muxer.release() } catch (_: Exception) {}
        return ok
    }
}
