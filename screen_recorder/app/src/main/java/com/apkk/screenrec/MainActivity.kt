package com.apkk.screenrec

import android.Manifest
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Color
import android.media.MediaCodecList
import android.media.MediaFormat
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var fps: Spinner
    private lateinit var codec: Spinner
    private lateinit var quality: Spinner
    private lateinit var audio: Spinner
    private lateinit var scale: Spinner
    private lateinit var orient: Spinner
    private lateinit var button: Button
    private lateinit var status: TextView
    private var recording = false

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            val state = i.getStringExtra("state")
            val msg = i.getStringExtra("msg") ?: ""
            recording = state == RecorderService.STATE_RECORDING || state == RecorderService.STATE_PAUSED
            status.text = when (state) {
                RecorderService.STATE_RECORDING -> "● Recording\n$msg"
                RecorderService.STATE_PAUSED -> "⏸ Paused"
                RecorderService.STATE_SAVED -> "✔ $msg"
                else -> "✖ $msg"
            }
            refreshButton()
        }
    }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val dp = resources.displayMetrics.density
        fun px(v: Int) = (v * dp).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(px(20), px(32), px(20), px(20))
            setBackgroundColor(Color.parseColor("#111418"))
        }
        fun label(t: String) = TextView(this).apply {
            text = t; setTextColor(Color.parseColor("#9AA4B2")); textSize = 12f
            setPadding(0, px(14), 0, 0)
        }
        fun spinner(items: List<String>) = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, items)
        }

        root.addView(TextView(this).apply {
            text = "Screen Recorder"; setTextColor(Color.WHITE); textSize = 26f
        })
        root.addView(TextView(this).apply {
            text = capabilityText(); setTextColor(Color.parseColor("#9AA4B2")); textSize = 13f
            setPadding(0, px(6), 0, px(6))
        })

        fps = spinner(RecConfig.FPS_OPTIONS.map { "$it fps" })
        codec = spinner(listOf("HEVC (H.265) – best quality per bit", "H.264 – most compatible"))
        quality = spinner(listOf("Maximum", "High", "Medium"))
        scale = spinner(listOf("Native (full screen resolution)", "Max 1440p", "Max 1080p"))
        orient = spinner(listOf("Portrait", "Landscape"))
        audio = spinner(listOf("No audio", "Microphone", "Internal audio (apps/games)"))
        for ((t, s) in listOf("Frame rate" to fps, "Codec" to codec, "Quality" to quality, "Resolution" to scale,
            "Orientation (fixed for the whole recording)" to orient, "Audio" to audio)) {
            root.addView(label(t)); root.addView(s)
        }

        val cfg = RecConfig.load(this)
        fps.setSelection(RecConfig.FPS_OPTIONS.indexOf(cfg.fps).coerceAtLeast(0))
        codec.setSelection(if (cfg.hevc) 0 else 1)
        quality.setSelection(cfg.quality)
        scale.setSelection(cfg.scale)
        orient.setSelection(if (cfg.landscape) 1 else 0)
        audio.setSelection(cfg.audio)

        button = Button(this).apply {
            setOnClickListener { if (recording) startService(RecorderService.stopIntent(this@MainActivity)) else begin() }
        }
        root.addView(button, LinearLayout.LayoutParams(-1, px(56)).apply { topMargin = px(24) })

        status = TextView(this).apply {
            setTextColor(Color.WHITE); textSize = 14f; gravity = Gravity.START
            setPadding(0, px(16), 0, 0)
            text = "Ready. Files are saved to Movies/ScreenRecorder.\nOn Android 14+ choose \"Entire screen\" in the system prompt so any app can be recorded."
        }
        root.addView(status)
        root.addView(TextView(this).apply {
            text = "Note: the recording can only reach 120 fps if the screen itself is running at 120 Hz " +
                "(enable the high/smooth refresh rate in Android display settings; some apps and games lock to 60 Hz)."
            setTextColor(Color.parseColor("#6B7686")); textSize = 12f; setPadding(0, px(20), 0, 0)
        })
        setContentView(ScrollView(this).apply { setBackgroundColor(Color.parseColor("#111418")); addView(root) })
        refreshButton()
    }

    private fun refreshButton() {
        button.text = if (recording) "Stop recording" else "Start recording"
    }

    @Suppress("DEPRECATION")
    private fun capabilityText(): String {
        val d = windowManager.defaultDisplay
        val maxHz = d.supportedModes.maxOfOrNull { it.refreshRate } ?: d.refreshRate
        fun hw(mime: String) = MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos.any {
            it.isEncoder && it.isHardwareAccelerated && it.supportedTypes.any { t -> t.equals(mime, true) }
        }
        return "Display: ${"%.0f".format(maxHz)} Hz max · HW encoders: " +
            listOfNotNull(
                "HEVC".takeIf { hw(MediaFormat.MIMETYPE_VIDEO_HEVC) },
                "H.264".takeIf { hw(MediaFormat.MIMETYPE_VIDEO_AVC) },
            ).joinToString().ifEmpty { "none" }
    }

    private fun begin() {
        val c = RecConfig(
            fps = RecConfig.FPS_OPTIONS[fps.selectedItemPosition],
            hevc = codec.selectedItemPosition == 0,
            quality = quality.selectedItemPosition,
            audio = audio.selectedItemPosition,
            scale = scale.selectedItemPosition,
            landscape = orient.selectedItemPosition == 1,
        )
        RecConfig.save(this, c)

        if (!android.provider.Settings.canDrawOverlays(this)) {
            status.text = "Allow 'Display over other apps' so the floating controls can appear, then press Start again."
            startActivity(Intent(android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION, android.net.Uri.parse("package:$packageName")))
            return
        }

        val need = ArrayList<String>()
        if (c.audio != 0 && checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
            need += Manifest.permission.RECORD_AUDIO
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            need += Manifest.permission.POST_NOTIFICATIONS
        if (need.isNotEmpty()) requestPermissions(need.toTypedArray(), REQ_PERM) else askCapture()
    }

    override fun onRequestPermissionsResult(code: Int, perms: Array<out String>, results: IntArray) {
        if (code != REQ_PERM) return
        val micDenied = perms.indices.any { perms[it] == Manifest.permission.RECORD_AUDIO && results[it] != PackageManager.PERMISSION_GRANTED }
        if (micDenied) {
            audio.setSelection(0)
            status.text = "Microphone permission denied – recording without audio."
        }
        askCapture()
    }

    private fun askCapture() {
        val mpm = getSystemService(MediaProjectionManager::class.java)
        startActivityForResult(mpm.createScreenCaptureIntent(), REQ_CAPTURE)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(req: Int, res: Int, data: Intent?) {
        if (req != REQ_CAPTURE) return
        if (res != RESULT_OK || data == null) { status.text = "Screen capture permission was not granted."; return }
        // Re-save in case audio was downgraded after a denied permission.
        val saved = RecConfig.load(this)
        RecConfig.save(this, saved.copy(audio = audio.selectedItemPosition))
        startForegroundService(
            Intent(this, RecorderService::class.java).setAction(RecorderService.ACTION_START)
                .putExtra(RecorderService.EXTRA_CODE, res).putExtra(RecorderService.EXTRA_DATA, data)
        )
        status.text = "Starting…"
        moveTaskToBack(true) // go to the app you want to record; use the floating bubble to control
    }

    override fun onStart() {
        super.onStart()
        val f = IntentFilter(RecorderService.ACTION_STATE)
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(receiver, f, Context.RECEIVER_NOT_EXPORTED)
        else registerReceiver(receiver, f)
    }

    override fun onStop() {
        unregisterReceiver(receiver)
        super.onStop()
    }

    companion object {
        private const val REQ_PERM = 10
        private const val REQ_CAPTURE = 11
    }
}
