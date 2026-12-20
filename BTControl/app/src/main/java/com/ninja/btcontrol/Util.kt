package com.ninja.btcontrol

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Build
import android.view.KeyEvent
import kotlin.math.roundToInt

fun hasBtPerm(c: Context): Boolean =
    Build.VERSION.SDK_INT < 31 ||
        c.checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED

fun mediaKey(am: AudioManager, code: Int) {
    am.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, code))
    am.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, code))
}

fun setVolumePct(am: AudioManager, pct: Int, showUi: Boolean = false) {
    val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    am.setStreamVolume(
        AudioManager.STREAM_MUSIC, (pct.coerceIn(0, 100) * max / 100.0).roundToInt(),
        if (showUi) AudioManager.FLAG_SHOW_UI else 0,
    )
}

fun fmtDuration(ms: Long): String {
    val m = ms / 60_000
    return if (m >= 60) "${m / 60} h ${m % 60} min" else "$m min"
}

fun btOutputs(am: AudioManager): List<String> =
    am.getDevices(AudioManager.GET_DEVICES_OUTPUTS).filter {
        it.type == AudioDeviceInfo.TYPE_BLUETOOTH_A2DP || it.type == AudioDeviceInfo.TYPE_BLUETOOTH_SCO ||
            (Build.VERSION.SDK_INT >= 31 && (it.type == AudioDeviceInfo.TYPE_BLE_HEADSET ||
                it.type == AudioDeviceInfo.TYPE_BLE_SPEAKER))
    }.map { "${it.productName} (${if (it.type == AudioDeviceInfo.TYPE_BLUETOOTH_SCO) "llamadas" else "música"})" }
