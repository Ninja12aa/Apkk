package com.ninja.btcontrol

import android.Manifest
import android.app.*
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothClass
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHeadset
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.location.Location
import android.location.LocationManager
import android.media.AudioManager
import android.media.audiofx.AudioEffect
import android.os.Build
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.IBinder
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.SystemClock
import android.view.KeyEvent
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.core.content.IntentCompat
import kotlinx.coroutines.*
import kotlin.math.roundToInt

class FxService : Service() {
    companion object {
        const val A_PREV = "btc.PREV"
        const val A_PLAY = "btc.PLAY"
        const val A_NEXT = "btc.NEXT"
        const val A_SLEEP = "btc.SLEEP"
        const val A_SLEEP_CANCEL = "btc.SLEEP_CANCEL"
        const val A_RELOAD = "btc.RELOAD"
        const val X_MIN = "min"
        private const val CH_STATUS = "status"
        private const val CH_ALERT = "alerts"
        private const val ID_STATUS = 1
        private var nextAlertId = 100

        fun start(c: Context) {
            if (hasBtPerm(c)) ContextCompat.startForegroundService(c, Intent(c, FxService::class.java))
        }
        fun stop(c: Context) { c.stopService(Intent(c, FxService::class.java)) }
        fun send(c: Context, action: String, minutes: Int = 0) {
            ContextCompat.startForegroundService(c, Intent(c, FxService::class.java).setAction(action).putExtra(X_MIN, minutes))
        }
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private lateinit var audio: AudioManager
    private lateinit var nm: NotificationManager
    private val fx = Effects()
    private var sleepJob: Job? = null
    private var loudMinutes = 0
    private val known = HashSet<String>()         // dispositivos conectados que ya procesamos
    private val lowBatNotified = HashSet<String>()
    private var taps: TapDetector? = null
    private var near = false
    private var proxListener: SensorEventListener? = null
    private var wakeLock: PowerManager.WakeLock? = null

    override fun onBind(i: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        Store.init(this)
        Hub.loadInitialEq()
        audio = getSystemService(AudioManager::class.java)
        nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(CH_STATUS, "Estado", NotificationManager.IMPORTANCE_LOW))
        nm.createNotificationChannel(NotificationChannel(CH_ALERT, "Avisos", NotificationManager.IMPORTANCE_DEFAULT))
        val n = buildStatus()
        if (Build.VERSION.SDK_INT >= 29)
            startForeground(ID_STATUS, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE)
        else startForeground(ID_STATUS, n)

        registerReceivers()
        fx.attach(0)
        applyTaps()
        scope.launch { Hub.eq.collect { fx.apply(it); Hub.fxStatus.value = fx.status() } }
        scope.launch { Hub.devices.collect { nm.notify(ID_STATUS, buildStatus()) } }
        scope.launch {
            BtController.refresh(this@FxService)
            while (isActive) { delay(60_000); tick() }
        }
    }

    override fun onStartCommand(i: Intent?, flags: Int, startId: Int): Int {
        when (i?.action) {
            A_PREV -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PREVIOUS)
            A_PLAY -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE)
            A_NEXT -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_NEXT)
            A_SLEEP -> startSleep(i.getIntExtra(X_MIN, 30))
            A_SLEEP_CANCEL -> sleepJob?.cancel()
            A_RELOAD -> applyTaps()
        }
        return START_STICKY
    }

    override fun onDestroy() {
        try { unregisterReceiver(rx) } catch (_: Exception) {}
        try { unregisterReceiver(vendorRx) } catch (_: Exception) {}
        try { unregisterReceiver(screenRx) } catch (_: Exception) {}
        sleepJob?.cancel()
        stopTaps()
        fx.releaseAll()
        scope.cancel()
        Hub.fxStatus.value = "Servicio detenido"
        super.onDestroy()
    }

    // ---------------------------------------------------------------- receptores

    private fun registerReceivers() {
        val f = IntentFilter().apply {
            addAction(BluetoothDevice.ACTION_ACL_CONNECTED)
            addAction(BluetoothDevice.ACTION_ACL_DISCONNECTED)
            addAction("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED")
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
            addAction(AudioEffect.ACTION_OPEN_AUDIO_EFFECT_CONTROL_SESSION)
            addAction(AudioEffect.ACTION_CLOSE_AUDIO_EFFECT_CONTROL_SESSION)
            addAction("android.media.VOLUME_CHANGED_ACTION")
        }
        ContextCompat.registerReceiver(this, rx, f, ContextCompat.RECEIVER_EXPORTED)
        val v = IntentFilter(BluetoothHeadset.ACTION_VENDOR_SPECIFIC_HEADSET_EVENT).apply {
            // 76 = Apple: AirPods y compatibles informan la batería con +IPHONEACCEV
            addCategory(BluetoothHeadset.VENDOR_SPECIFIC_HEADSET_EVENT_COMPANY_ID_CATEGORY + ".76")
        }
        ContextCompat.registerReceiver(this, vendorRx, v, ContextCompat.RECEIVER_EXPORTED)
        ContextCompat.registerReceiver(this, screenRx,
            IntentFilter().apply { addAction(Intent.ACTION_SCREEN_OFF); addAction(Intent.ACTION_SCREEN_ON) },
            ContextCompat.RECEIVER_NOT_EXPORTED)
    }

    private fun dev(i: Intent): BluetoothDevice? =
        IntentCompat.getParcelableExtra(i, BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java)

    private val rx = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            when (i.action) {
                BluetoothDevice.ACTION_ACL_CONNECTED -> dev(i)?.let { onConnected(it) }
                BluetoothDevice.ACTION_ACL_DISCONNECTED -> dev(i)?.let { onDisconnected(it) }
                "android.bluetooth.device.action.BATTERY_LEVEL_CHANGED" -> {
                    val lvl = i.getIntExtra("android.bluetooth.device.extra.BATTERY_LEVEL", -1)
                    dev(i)?.let { if (lvl in 0..100) onBattery(it.address, lvl) }
                }
                BluetoothAdapter.ACTION_STATE_CHANGED -> BtController.refresh(c)
                AudioEffect.ACTION_OPEN_AUDIO_EFFECT_CONTROL_SESSION ->
                    fx.attach(i.getIntExtra(AudioEffect.EXTRA_AUDIO_SESSION, -1))
                AudioEffect.ACTION_CLOSE_AUDIO_EFFECT_CONTROL_SESSION ->
                    fx.detach(i.getIntExtra(AudioEffect.EXTRA_AUDIO_SESSION, -1))
                "android.media.VOLUME_CHANGED_ACTION" -> enforceLimit()
            }
            Hub.fxStatus.value = fx.status()
        }
    }

    private val vendorRx = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            val cmd = i.getStringExtra(BluetoothHeadset.EXTRA_VENDOR_SPECIFIC_HEADSET_EVENT_CMD)
            if (cmd != "+IPHONEACCEV") return
            val args = (i.extras?.get(BluetoothHeadset.EXTRA_VENDOR_SPECIFIC_HEADSET_EVENT_ARGS) as? Array<*>) ?: return
            val d = dev(i) ?: return
            val count = (args.getOrNull(0) as? Int) ?: return
            for (k in 0 until count) {
                val key = args.getOrNull(1 + 2 * k) as? Int
                val value = args.getOrNull(2 + 2 * k) as? Int
                if (key == 1 && value != null) onBattery(d.address, ((value + 1) * 10).coerceIn(0, 100))
            }
        }
    }

    // ---------------------------------------------------------------- eventos

    private fun isAudio(d: BluetoothDevice): Boolean = try {
        d.bondState == BluetoothDevice.BOND_BONDED &&
            (d.bluetoothClass == null || d.bluetoothClass.majorDeviceClass == BluetoothClass.Device.Major.AUDIO_VIDEO)
    } catch (_: SecurityException) { false }

    private fun name(d: BluetoothDevice) = try { BtController.displayName(d) } catch (_: SecurityException) { d.address }

    private fun onConnected(d: BluetoothDevice) {
        if (!isAudio(d) || !known.add(d.address)) return
        val now = System.currentTimeMillis()
        Store.usageStart(d.address, now)
        val a = Store.loadAuto(d.address)
        if (a.useProfile) Hub.eq.value = Store.loadEq(d.address) ?: Store.loadEq("global") ?: EqSettings()
        scope.launch {
            delay(3500) // esperar a que A2DP/HFP terminen de conectar
            BtController.refresh(this@FxService)
            if (a.autoVolume >= 0) setVolumePct(audio, a.autoVolume)
            if (a.autoPlay) mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PLAY)
            if (a.notifyOnConnect) {
                val bat = Hub.batteries.value[d.address]
                alert("🎧 ${name(d)} conectado", bat?.let { "Batería $it %" } ?: "Listo para escuchar")
            }
        }
    }

    private fun onDisconnected(d: BluetoothDevice) {
        if (!known.remove(d.address)) return
        val loc = lastLocation()
        Store.usageEnd(d.address, System.currentTimeMillis(), loc?.latitude, loc?.longitude)
        val a = Store.loadAuto(d.address)
        if (a.pauseOnDisconnect) mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PAUSE)
        if (known.isEmpty() && a.useProfile) Hub.eq.value = Store.loadEq("global") ?: EqSettings()
        lowBatNotified.remove(d.address)
        scope.launch { delay(1500); BtController.refresh(this@FxService) }
    }

    private fun onBattery(addr: String, pct: Int) {
        Hub.setBattery(addr, pct)
        BtController.refresh(this)
        if (!Store.lowBatOn) return
        if (pct <= Store.lowBatPct && lowBatNotified.add(addr)) {
            val n = Hub.devices.value.firstOrNull { it.address == addr }?.name ?: "Auriculares"
            alert("🔋 Batería baja: $n", "Quedan $pct %")
        } else if (pct > Store.lowBatPct + 10) lowBatNotified.remove(addr)
    }

    private fun enforceLimit() {
        if (!Store.limiterOn || Hub.devices.value.none { it.connected }) return
        val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val cap = (Store.limiterPct * max / 100.0).roundToInt()
        if (audio.getStreamVolume(AudioManager.STREAM_MUSIC) > cap)
            audio.setStreamVolume(AudioManager.STREAM_MUSIC, cap, AudioManager.FLAG_SHOW_UI)
    }

    private fun tick() {
        BtController.refresh(this)
        val connected = Hub.devices.value.any { it.connected }
        val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val loud = connected && audio.isMusicActive &&
            audio.getStreamVolume(AudioManager.STREAM_MUSIC) >= 0.8 * max
        loudMinutes = if (loud) loudMinutes + 1 else 0
        if (loudMinutes >= 30 && Store.safeWarn) {
            alert("👂 Cuida tu audición", "Llevas 30 min con el volumen alto. Baja el volumen o haz una pausa.")
            loudMinutes = 0
        }
    }

    private fun lastLocation(): Location? {
        if (checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) return null
        val lm = getSystemService(LocationManager::class.java)
        return lm.getProviders(true).mapNotNull {
            try { lm.getLastKnownLocation(it) } catch (_: SecurityException) { null }
        }.maxByOrNull { it.time }
    }

    // ---------------------------------------------------------------- gestos de toque

    /** Los gestos solo escuchan con la pantalla APAGADA (ver screenRx). */
    private fun applyTaps() {
        stopTaps()
        if (!Store.tapOn) { Hub.tapInfo.value = "Desactivado"; return }
        if (getSystemService(PowerManager::class.java).isInteractive) {
            Hub.tapInfo.value = "Pantalla encendida: gestos en pausa (solo funcionan con la pantalla apagada)"
        } else startTaps()
    }

    private fun stopTaps() {
        taps?.stop(); taps = null
        proxListener?.let { getSystemService(SensorManager::class.java).unregisterListener(it) }
        proxListener = null; near = false
        wakeLock?.let { if (it.isHeld) it.release() }; wakeLock = null
    }

    private fun startTaps() {
        val sm = getSystemService(SensorManager::class.java)
        val d = TapDetector(sm) { n -> onGesture(n) }
        d.threshold = 12f - Store.tapSens
        d.wantTriple = Store.tapTriple != "NONE"
        d.quiet = 0.5f + 0.15f * Store.tapSens
        d.quietPocket = 3f + 0.3f * Store.tapSens
        d.ratio = 7f - 0.4f * Store.tapSens
        d.pocket = { near }
        if (!d.start()) { Hub.tapInfo.value = "Este teléfono no tiene acelerómetro"; return }
        taps = d
        sm.getDefaultSensor(Sensor.TYPE_PROXIMITY)?.let { s ->
            val l = object : SensorEventListener {
                override fun onSensorChanged(e: SensorEvent) { near = e.values[0] < minOf(5f, s.maximumRange) }
                override fun onAccuracyChanged(s: Sensor?, a: Int) {}
            }
            sm.registerListener(l, s, SensorManager.SENSOR_DELAY_NORMAL)
            proxListener = l
        }
        // Necesario para que el acelerómetro siga entregando datos con la pantalla apagada
        wakeLock = getSystemService(PowerManager::class.java)
            .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "btcontrol:taps").also { it.acquire() }
        Hub.tapInfo.value = "Pantalla apagada: escuchando toques (bolsillo o móvil quieto)…"
    }

    private val screenRx = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            if (!Store.tapOn) return
            stopTaps()
            if (i.action == Intent.ACTION_SCREEN_OFF) startTaps()
            else Hub.tapInfo.value = "Pantalla encendida: gestos en pausa (solo funcionan con la pantalla apagada)"
        }
    }

    private fun onGesture(n: Int) {
        if (Store.tapOnlyHp && Hub.devices.value.none { it.connected }) return
        if (getSystemService(PowerManager::class.java).isInteractive) return // seguridad: solo con pantalla apagada
        val action = if (n == 2) Store.tapDouble else Store.tapTriple
        if (action == "NONE") return
        Hub.tapInfo.value = (if (n == 2) "Doble" else "Triple") + " toque → " + TapActions.label(action)
        when (action) {
            "NEXT" -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_NEXT)
            "PREV" -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PREVIOUS)
            "PLAY_PAUSE" -> mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE)
            "VOL_UP" -> audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI)
            "VOL_DOWN" -> audio.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI)
        }
        @Suppress("DEPRECATION")
        getSystemService(Vibrator::class.java)?.vibrate(VibrationEffect.createOneShot(35, VibrationEffect.DEFAULT_AMPLITUDE))
    }

    // ---------------------------------------------------------------- temporizador de sueño

    private fun startSleep(minutes: Int) {
        sleepJob?.cancel()
        sleepJob = scope.launch {
            val end = SystemClock.elapsedRealtime() + minutes * 60_000L
            var startVol = -1
            try {
                while (true) {
                    val left = end - SystemClock.elapsedRealtime()
                    if (left <= 0) break
                    Hub.sleepLeft.value = (left / 1000).toInt() + 1
                    delay(1000)
                }
                startVol = audio.getStreamVolume(AudioManager.STREAM_MUSIC)
                val steps = 20
                for (s in steps - 1 downTo 0) {
                    audio.setStreamVolume(AudioManager.STREAM_MUSIC, (startVol * s / steps.toDouble()).roundToInt(), 0)
                    delay(1000)
                }
                mediaKey(audio, KeyEvent.KEYCODE_MEDIA_PAUSE)
                delay(500)
            } finally {
                if (startVol >= 0) audio.setStreamVolume(AudioManager.STREAM_MUSIC, startVol, 0)
                Hub.sleepLeft.value = 0
            }
        }
    }

    // ---------------------------------------------------------------- notificaciones

    private fun pi(action: String, code: Int) = PendingIntent.getService(
        this, code, Intent(this, FxService::class.java).setAction(action),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
    )

    private fun buildStatus(): Notification {
        val list = Hub.devices.value.filter { it.connected }
        val text = if (list.isEmpty()) "Sin auriculares conectados"
        else list.joinToString("  •  ") { d -> d.name + (d.battery?.let { " 🔋$it%" } ?: "") }
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        return NotificationCompat.Builder(this, CH_STATUS)
            .setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
            .setContentTitle("BT Control").setContentText(text)
            .setContentIntent(open).setOngoing(true).setSilent(true)
            .addAction(0, "⏮", pi(A_PREV, 1)).addAction(0, "⏯", pi(A_PLAY, 2)).addAction(0, "⏭", pi(A_NEXT, 3))
            .build()
    }

    private fun alert(title: String, text: String) {
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        nm.notify(nextAlertId++, NotificationCompat.Builder(this, CH_ALERT)
            .setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
            .setContentTitle(title).setContentText(text).setContentIntent(open).setAutoCancel(true).build())
    }
}
