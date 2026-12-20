package com.ninja.btcontrol

import android.annotation.SuppressLint
import android.bluetooth.*
import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.Looper
import java.util.UUID

@SuppressLint("MissingPermission")
object BtController {
    private val main = Handler(Looper.getMainLooper())
    private val BAT_SVC = UUID.fromString("0000180f-0000-1000-8000-00805f9b34fb")
    private val BAT_CHR = UUID.fromString("00002a19-0000-1000-8000-00805f9b34fb")

    fun adapter(c: Context): BluetoothAdapter? =
        c.getSystemService(BluetoothManager::class.java)?.adapter

    fun displayName(d: BluetoothDevice): String =
        Store.alias(d.address)
            ?: (if (Build.VERSION.SDK_INT >= 30) d.alias else null)
            ?: d.name ?: d.address

    /** Lee dispositivos emparejados + conectados (A2DP/HFP) y publica en [Hub.devices]. */
    fun refresh(ctx: Context) {
        if (!hasBtPerm(ctx)) return
        val c = ctx.applicationContext
        val ad = adapter(c) ?: return
        if (!ad.isEnabled) { Hub.devices.value = emptyList(); return }
        val connected = HashSet<String>()
        var pending = 2
        fun done() { if (--pending == 0) publish(ad, connected) }
        for (profile in listOf(BluetoothProfile.A2DP, BluetoothProfile.HEADSET)) {
            val ok = ad.getProfileProxy(c, object : BluetoothProfile.ServiceListener {
                override fun onServiceConnected(p: Int, proxy: BluetoothProfile) {
                    try { proxy.connectedDevices.forEach { connected += it.address } } catch (_: Exception) {}
                    ad.closeProfileProxy(p, proxy); done()
                }
                override fun onServiceDisconnected(p: Int) {}
            }, profile)
            if (!ok) done()
        }
    }

    private fun publish(ad: BluetoothAdapter, connected: Set<String>) {
        val cache = Hub.batteries.value
        val list = ad.bondedDevices.filter {
            Hub.showAll.value || it.address in connected ||
                it.bluetoothClass?.majorDeviceClass == BluetoothClass.Device.Major.AUDIO_VIDEO
        }.map {
            val reflected = try {
                BluetoothDevice::class.java.getMethod("getBatteryLevel").invoke(it) as? Int
            } catch (_: Throwable) { null }
            val bat = reflected?.takeIf { b -> b in 0..100 } ?: cache[it.address]
            if (reflected != null && reflected in 0..100) Hub.setBattery(it.address, reflected)
            DeviceInfo(displayName(it), it.address, it.address in connected, bat)
        }.sortedWith(compareByDescending<DeviceInfo> { it.connected }.thenBy { it.name.lowercase() })
        Hub.devices.value = list
    }

    /** Conectar/desconectar vía perfiles (API oculta: puede estar bloqueada por Android). */
    fun setConnected(ctx: Context, addr: String, connect: Boolean, result: (Boolean) -> Unit) {
        val c = ctx.applicationContext
        val ad = adapter(c) ?: return result(false)
        val dev = ad.getRemoteDevice(addr)
        var ok = false
        var pending = 2
        fun fin() { if (--pending == 0) { result(ok); main.postDelayed({ refresh(c) }, 2500) } }
        for (profile in listOf(BluetoothProfile.A2DP, BluetoothProfile.HEADSET)) {
            val started = ad.getProfileProxy(c, object : BluetoothProfile.ServiceListener {
                override fun onServiceConnected(p: Int, proxy: BluetoothProfile) {
                    try {
                        val m = proxy.javaClass.getMethod(if (connect) "connect" else "disconnect", BluetoothDevice::class.java)
                        if (m.invoke(proxy, dev) == true) ok = true
                    } catch (_: Throwable) {}
                    ad.closeProfileProxy(p, proxy); fin()
                }
                override fun onServiceDisconnected(p: Int) {}
            }, profile)
            if (!started) fin()
        }
    }

    fun forget(ctx: Context, addr: String): Boolean = try {
        val d = adapter(ctx)!!.getRemoteDevice(addr)
        d.javaClass.getMethod("removeBond").invoke(d) == true
    } catch (_: Throwable) { false }

    fun rename(ctx: Context, addr: String, name: String) {
        Store.setAlias(addr, name)
        if (Build.VERSION.SDK_INT >= 30) {
            try { adapter(ctx)?.getRemoteDevice(addr)?.setAlias(name.ifBlank { null }) } catch (_: Throwable) {}
        }
        refresh(ctx)
    }

    /** Lee el servicio estándar BLE Battery (0x180F) si el dispositivo lo expone. */
    fun readBleBattery(ctx: Context, addr: String, done: (Int?) -> Unit) {
        val c = ctx.applicationContext
        val dev = adapter(c)?.getRemoteDevice(addr) ?: return done(null)
        var finished = false
        var gattRef: BluetoothGatt? = null
        fun finish(v: Int?) {
            if (finished) return
            finished = true
            try { gattRef?.close() } catch (_: Throwable) {}
            if (v != null) Hub.setBattery(addr, v)
            main.post { done(v); refresh(c) }
        }
        main.postDelayed({ finish(null) }, 12_000)
        val cb = object : BluetoothGattCallback() {
            override fun onConnectionStateChange(g: BluetoothGatt, status: Int, newState: Int) {
                if (newState == BluetoothProfile.STATE_CONNECTED) g.discoverServices() else finish(null)
            }
            override fun onServicesDiscovered(g: BluetoothGatt, status: Int) {
                val ch = g.getService(BAT_SVC)?.getCharacteristic(BAT_CHR)
                if (ch == null || !g.readCharacteristic(ch)) finish(null)
            }
            @Deprecated("API < 33")
            override fun onCharacteristicRead(g: BluetoothGatt, ch: BluetoothGattCharacteristic, status: Int) {
                finish(if (status == BluetoothGatt.GATT_SUCCESS) ch.value?.firstOrNull()?.toInt()?.and(0xFF) else null)
            }
        }
        gattRef = dev.connectGatt(c, false, cb, BluetoothDevice.TRANSPORT_LE)
    }
}
