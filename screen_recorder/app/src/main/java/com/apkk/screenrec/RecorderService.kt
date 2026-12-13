package com.apkk.screenrec

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.ParcelFileDescriptor
import android.provider.MediaStore
import android.util.DisplayMetrics
import android.view.WindowManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.concurrent.thread

class RecorderService : Service() {
    private val main = Handler(Looper.getMainLooper())
    private var projection: MediaProjection? = null
    private var vdisplay: VirtualDisplay? = null
    private var video: VideoEncoder? = null
    private var audio: AudioCapture? = null
    private var mux: Mux? = null
    private var pfd: ParcelFileDescriptor? = null
    private var uri: Uri? = null
    private var recording = false
        set(v) { field = v; isRecording = v }
    private var stopping = false
    private var paused = false
    private var controls: FloatingControls? = null
    private var startMs = 0L
    private var pausedMs = 0L
    private var pauseStartMs = 0L
    private val ticker = object : Runnable {
        override fun run() {
            if (!recording) return
            controls?.update(elapsedMs() / 1000, paused)
            main.postDelayed(this, 250)
        }
    }

    private fun elapsedMs(): Long {
        val now = android.os.SystemClock.elapsedRealtime()
        return now - startMs - pausedMs - (if (paused) now - pauseStartMs else 0)
    }

    private fun togglePause() {
        if (!recording || stopping) return
        val now = android.os.SystemClock.elapsedRealtime()
        paused = !paused
        if (paused) { pauseStartMs = now; video?.pause(); audio?.paused = true }
        else { pausedMs += now - pauseStartMs; video?.resume(); audio?.paused = false }
        controls?.update(elapsedMs() / 1000, paused)
        notify(notification(if (paused) "En pausa" else "Grabando ${video?.label}"))
        broadcast(if (paused) STATE_PAUSED else STATE_RECORDING, video?.label ?: "")
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> if (!recording) startRecording(intent) else Unit
            ACTION_STOP -> stopRecording()
            ACTION_PAUSE -> togglePause()
        }
        return START_NOT_STICKY
    }

    private fun startRecording(intent: Intent) {
        val cfg = RecConfig.load(this)
        val code = intent.getIntExtra(EXTRA_CODE, 0)
        val data: Intent? = intent.getParcelableExtra(EXTRA_DATA)
        if (data == null) { fail("Falta el permiso de captura de pantalla"); return }

        var types = ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION
        if (cfg.audio == AudioCapture.MIC) types = types or ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
        startForeground(NOTIF_ID, notification("Iniciando…"), types)

        try {
            val mpm = getSystemService(MediaProjectionManager::class.java)
            val proj = mpm.getMediaProjection(code, data) ?: throw IllegalStateException("No se pudo iniciar la captura")
            projection = proj
            proj.registerCallback(object : MediaProjection.Callback() {
                override fun onStop() { main.post { stopRecording() } }
            }, main)

            @Suppress("DEPRECATION")
            val dm = DisplayMetrics().also { getSystemService(WindowManager::class.java).defaultDisplay.getRealMetrics(it) }
            var w = dm.widthPixels
            var h = dm.heightPixels
            if (cfg.landscape && h > w || !cfg.landscape && w > h) { val t = w; w = h; h = t }

            val enc = VideoEncoder.create(cfg, w, h)
            video = enc
            audio = if (cfg.audio != 0) AudioCapture.create(cfg.audio, proj) else null

            val name = "Rec_" + SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
            val values = ContentValues().apply {
                put(MediaStore.Video.Media.DISPLAY_NAME, "$name.mp4")
                put(MediaStore.Video.Media.MIME_TYPE, "video/mp4")
                put(MediaStore.Video.Media.RELATIVE_PATH, "Movies/ScreenRecorder")
                put(MediaStore.Video.Media.IS_PENDING, 1)
            }
            val u = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values)
                ?: throw IllegalStateException("No se pudo crear el archivo")
            uri = u
            val p = contentResolver.openFileDescriptor(u, "rw") ?: throw IllegalStateException("No se pudo abrir el archivo")
            pfd = p

            val m = Mux(p.fileDescriptor, if (audio != null) 2 else 1)
            mux = m
            val startUs = System.nanoTime() / 1000
            enc.start(m)
            vdisplay = proj.createVirtualDisplay(
                "GrabarPantalla", enc.width, enc.height, dm.densityDpi,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR, enc.surface, null, main
            )
            audio?.start(m, startUs)

            recording = true
            startMs = android.os.SystemClock.elapsedRealtime(); pausedMs = 0; paused = false
            if (android.provider.Settings.canDrawOverlays(this)) {
                controls = FloatingControls(this, { togglePause() }, { stopRecording() }).also { it.show() }
            }
            main.post(ticker)
            notify(notification("Grabando ${enc.label}"))
            broadcast(STATE_RECORDING, enc.label)
        } catch (e: Exception) {
            cleanup(deleteFile = true)
            fail(e.message ?: e.javaClass.simpleName)
        }
    }

    private fun stopRecording() {
        if (!recording || stopping) return
        stopping = true
        recording = false
        controls?.hide(); controls = null
        notify(notification("Guardando…"))
        thread(name = "finalize") {
            val enc = video
            val seconds = (enc?.lastPtsUs ?: 0) / 1e6
            val avg = if (seconds > 0.5) enc!!.frames / seconds else 0.0
            val ok = cleanup(deleteFile = false)
            main.post {
                broadcast(
                    if (ok) STATE_SAVED else STATE_ERROR,
                    if (ok) "Guardado en Movies/ScreenRecorder\n${enc?.label}\nPromedio ${"%.1f".format(avg)} fps en ${"%.1f".format(seconds)} s"
                    else "La grabación estaba vacía y se descartó"
                )
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
    }

    /** Releases everything; returns true if a valid file was saved. */
    private fun cleanup(deleteFile: Boolean): Boolean {
        try { vdisplay?.release() } catch (_: Exception) {}
        vdisplay = null
        try { video?.stop() } catch (_: Exception) {}
        try { audio?.stop() } catch (_: Exception) {}
        val ok = mux?.finish() ?: false
        try { pfd?.close() } catch (_: Exception) {}
        val u = uri
        if (u != null) {
            if (ok && !deleteFile) {
                contentResolver.update(u, ContentValues().apply { put(MediaStore.Video.Media.IS_PENDING, 0) }, null, null)
            } else {
                try { contentResolver.delete(u, null, null) } catch (_: Exception) {}
            }
        }
        try { projection?.stop() } catch (_: Exception) {}
        projection = null; mux = null; pfd = null; uri = null; audio = null
        return ok && !deleteFile
    }

    private fun fail(msg: String) {
        broadcast(STATE_ERROR, msg)
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() {
        controls?.hide(); controls = null
        if (recording) { recording = false; cleanup(deleteFile = false) }
        super.onDestroy()
    }

    private fun broadcast(state: String, msg: String) {
        sendBroadcast(Intent(ACTION_STATE).setPackage(packageName).putExtra("state", state).putExtra("msg", msg))
    }

    private fun notify(n: Notification) = getSystemService(NotificationManager::class.java).notify(NOTIF_ID, n)

    private fun notification(text: String): Notification {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(CHANNEL, "Grabación", NotificationManager.IMPORTANCE_LOW))
        val stop = PendingIntent.getService(
            this, 0, Intent(this, RecorderService::class.java).setAction(ACTION_STOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val pause = PendingIntent.getService(
            this, 2, Intent(this, RecorderService::class.java).setAction(ACTION_PAUSE),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val open = PendingIntent.getActivity(
            this, 1, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE
        )
        return Notification.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_stat)
            .setContentTitle("Grabar Pantalla")
            .setContentText(text)
            .setContentIntent(open)
            .setOngoing(true)
            .setUsesChronometer(!paused)
            .addAction(Notification.Action.Builder(null, if (paused) "Reanudar" else "Pausar", pause).build())
            .addAction(Notification.Action.Builder(null, "Detener", stop).build())
            .build()
    }

    companion object {
        const val ACTION_START = "com.apkk.screenrec.START"
        const val ACTION_STOP = "com.apkk.screenrec.STOP"
        @Volatile var isRecording = false
        const val ACTION_PAUSE = "com.apkk.screenrec.PAUSE"
        const val STATE_PAUSED = "paused"
        const val ACTION_STATE = "com.apkk.screenrec.STATE"
        const val EXTRA_CODE = "code"
        const val EXTRA_DATA = "data"
        const val STATE_RECORDING = "recording"
        const val STATE_SAVED = "saved"
        const val STATE_ERROR = "error"
        private const val CHANNEL = "rec"
        private const val NOTIF_ID = 1

        fun stopIntent(c: Context) = Intent(c, RecorderService::class.java).setAction(ACTION_STOP)
    }
}
