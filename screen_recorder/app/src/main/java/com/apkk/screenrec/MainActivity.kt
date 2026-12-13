package com.apkk.screenrec

import android.Manifest
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.WindowInsets
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var home: HomePage
    private lateinit var gallery: GalleryPage
    private lateinit var settings: SettingsPage
    private lateinit var pages: List<View>
    private lateinit var pageHost: FrameLayout
    private lateinit var content: LinearLayout
    private lateinit var indicator: View
    private lateinit var navItems: List<Pair<ImageView, TextView>>
    private var current = -1
    private var recording = false
    private var paused = false
    private var revealed = false

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            val state = i.getStringExtra("state")
            val msg = i.getStringExtra("msg") ?: ""
            recording = state == RecorderService.STATE_RECORDING || state == RecorderService.STATE_PAUSED
            paused = state == RecorderService.STATE_PAUSED
            when (state) {
                RecorderService.STATE_RECORDING -> home.setState(true, false, msg)
                RecorderService.STATE_PAUSED -> home.setState(true, true, null)
                RecorderService.STATE_SAVED -> { home.setState(false, false, msg); gallery.refresh() }
                else -> home.setState(false, false, msg, isError = true)
            }
        }
    }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        if (Build.VERSION.SDK_INT >= 30) window.setDecorFitsSystemWindows(false)
        else @Suppress("DEPRECATION") { window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION }
        preferHighRefresh()

        home = HomePage(this) { toggle() }
        gallery = GalleryPage(this)
        settings = SettingsPage(this) { home.refreshChips() }
        pages = listOf(home.view, gallery.view, settings.view)

        val root = FrameLayout(this)
        root.addView(FuturisticBackground(this), FrameLayout.LayoutParams(-1, -1))

        pageHost = FrameLayout(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(pageHost, LinearLayout.LayoutParams(-1, 0, 1f))
            addView(buildNav(), LinearLayout.LayoutParams(-1, UI.dpi(this@MainActivity, 68)).apply {
                val m = UI.dpi(this@MainActivity, 16); setMargins(m, UI.dpi(this@MainActivity, 8), m, UI.dpi(this@MainActivity, 12))
            })
            alpha = 0f
        }
        root.addView(content, FrameLayout.LayoutParams(-1, -1))
        root.setOnApplyWindowInsetsListener { _, ins ->
            val top: Int; val bottom: Int
            if (Build.VERSION.SDK_INT >= 30) { val s = ins.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout()); top = s.top; bottom = s.bottom }
            else @Suppress("DEPRECATION") { top = ins.systemWindowInsetTop; bottom = ins.systemWindowInsetBottom }
            content.setPadding(0, top, 0, bottom)
            ins
        }

        if (b == null) {
            root.addView(SplashView(this, onReveal = { reveal() }, onDone = { root.removeView(root.getChildAt(root.childCount - 1)) }),
                FrameLayout.LayoutParams(-1, -1))
        } else reveal(animate = false)

        setContentView(root)
        show(0, animate = false)
        home.refreshChips()
        home.setState(RecorderService.isRecording, false, null)
        recording = RecorderService.isRecording
    }

    /** Content slides up and fades in as the splash dissolves. */
    private fun reveal(animate: Boolean = true) {
        if (revealed) return
        revealed = true
        if (!animate) { content.alpha = 1f; return }
        content.translationY = UI.dp(this, 40f)
        content.animate().alpha(1f).translationY(0f).setDuration(700).setInterpolator(DecelerateInterpolator(2f)).start()
    }

    // ---------- navigation ----------
    private fun buildNav(): View {
        val c = this
        val specs = listOf(R.drawable.ic_videocam to "Grabar", R.drawable.ic_video_library to "Galería", R.drawable.ic_settings to "Ajustes")
        val bar = FrameLayout(c).apply { background = UI.glass(c, 34, 0x6600E5FF, 0x22101830) }
        indicator = View(c).apply { background = UI.neon(c, 28, 0x5500E5FF, 0x557C4DFF) }
        bar.addView(indicator)
        val row = LinearLayout(c).apply { gravity = Gravity.CENTER_VERTICAL }
        val items = ArrayList<Pair<ImageView, TextView>>()
        for ((i, s) in specs.withIndex()) {
            val img = UI.icon(c, s.first, 24, UI.MUTED)
            val lbl = UI.text(c, s.second, 11f, UI.MUTED)
            row.addView(LinearLayout(c).apply {
                orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
                addView(img); addView(lbl)
                setOnClickListener { show(i) }
            }, LinearLayout.LayoutParams(0, -1, 1f))
            items += img to lbl
        }
        navItems = items
        bar.addView(row, FrameLayout.LayoutParams(-1, -1))
        bar.addOnLayoutChangeListener { _, l, _, r, _, _, _, _, _ ->
            val w = (r - l) / 3
            val m = UI.dpi(c, 6)
            indicator.layoutParams = FrameLayout.LayoutParams(w - 2 * m, UI.dpi(c, 68) - 2 * m).apply { setMargins(m, m, 0, 0) }
            indicator.translationX = (current.coerceAtLeast(0) * w).toFloat()
        }
        return bar
    }

    private fun show(index: Int, animate: Boolean = true) {
        if (index == current) return
        val old = current
        current = index
        val next = pages[index]
        if (index == 1) gallery.refresh()
        if (index == 2) settings.build()
        if (index == 0) home.refreshChips()

        navItems.forEachIndexed { i, (img, lbl) ->
            val col = if (i == index) UI.CYAN else UI.MUTED
            img.setColorFilter(col); lbl.setTextColor(col)
            img.animate().scaleX(if (i == index) 1.2f else 1f).scaleY(if (i == index) 1.2f else 1f).setDuration(220).start()
        }
        val w = (indicator.parent as View).width / 3
        if (animate && w > 0) indicator.animate().translationX((index * w).toFloat()).setDuration(380).setInterpolator(OvershootInterpolator(1.1f)).start()
        else indicator.translationX = (index * w).toFloat()

        val dir = if (index > old) 1 else -1
        if (old >= 0 && animate) {
            val prev = pages[old]
            prev.animate().cancel()
            prev.animate().alpha(0f).translationX(-dir * UI.dp(this, 40f)).setDuration(180).withEndAction {
                pageHost.removeView(prev); prev.alpha = 1f; prev.translationX = 0f
            }.start()
        } else if (old >= 0) pageHost.removeView(pages[old])
        next.animate().cancel()
        (next.parent as? android.view.ViewGroup)?.removeView(next)
        pageHost.addView(next, FrameLayout.LayoutParams(-1, -1))
        if (animate) {
            next.alpha = 0f; next.translationX = dir * UI.dp(this, 40f)
            next.animate().alpha(1f).translationX(0f).setDuration(300).setStartDelay(120).setInterpolator(DecelerateInterpolator(2f)).start()
        }
    }

    // ---------- recording flow ----------
    private fun toggle() {
        if (recording || RecorderService.isRecording) startService(RecorderService.stopIntent(this)) else begin()
    }

    private fun begin() {
        val cfg = RecConfig.load(this)

        if (!Settings.canDrawOverlays(this)) {
            home.setState(false, false, "Activa «Mostrar sobre otras apps» para los controles flotantes y vuelve a tocar el botón.", true)
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            return
        }
        val need = ArrayList<String>()
        if (cfg.audio != 0 && checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
            need += Manifest.permission.RECORD_AUDIO
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            need += Manifest.permission.POST_NOTIFICATIONS
        if (need.isNotEmpty()) requestPermissions(need.toTypedArray(), REQ_PERM) else askCapture()
    }

    override fun onRequestPermissionsResult(code: Int, perms: Array<out String>, results: IntArray) {
        if (code != REQ_PERM) return
        val micDenied = perms.indices.any { perms[it] == Manifest.permission.RECORD_AUDIO && results[it] != PackageManager.PERMISSION_GRANTED }
        if (micDenied) {
            RecConfig.save(this, RecConfig.load(this).copy(audio = 0))
            home.refreshChips()
            home.setState(false, false, "Permiso de micrófono denegado: se grabará sin audio.")
        }
        askCapture()
    }

    private fun askCapture() {
        startActivityForResult(getSystemService(MediaProjectionManager::class.java).createScreenCaptureIntent(), REQ_CAPTURE)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(req: Int, res: Int, data: Intent?) {
        if (req != REQ_CAPTURE) return
        if (res != RESULT_OK || data == null) { home.setState(false, false, "No se concedió el permiso de captura de pantalla.", true); return }
        startForegroundService(
            Intent(this, RecorderService::class.java).setAction(RecorderService.ACTION_START)
                .putExtra(RecorderService.EXTRA_CODE, res).putExtra(RecorderService.EXTRA_DATA, data)
        )
        moveTaskToBack(true) // ve a la app que quieras grabar; usa la burbuja flotante
    }

    /** Ask the system to run this window at the highest refresh rate of the current resolution. */
    @Suppress("DEPRECATION")
    private fun preferHighRefresh() {
        try {
            val d = windowManager.defaultDisplay
            val cur = d.mode
            val best = d.supportedModes.filter { it.physicalWidth == cur.physicalWidth && it.physicalHeight == cur.physicalHeight }
                .maxByOrNull { it.refreshRate } ?: return
            window.attributes = window.attributes.also { it.preferredDisplayModeId = best.modeId }
        } catch (_: Exception) {}
    }

    // The RECEIVER_NOT_EXPORTED flag only exists on API 33+; on older versions the broadcast is package-restricted by the sender (setPackage).
    @android.annotation.SuppressLint("UnspecifiedRegisterReceiverFlag")
    override fun onStart() {
        super.onStart()
        val f = android.content.IntentFilter(RecorderService.ACTION_STATE)
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(receiver, f, Context.RECEIVER_NOT_EXPORTED) else registerReceiver(receiver, f)
        recording = RecorderService.isRecording
        if (!recording && home.let { true }) home.setState(false, false, null)
        else if (recording) home.setState(true, paused, null)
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
