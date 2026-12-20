package com.ninja.btcontrol

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import org.json.JSONArray
import org.json.JSONObject

data class DeviceInfo(
    val name: String,
    val address: String,
    val connected: Boolean,
    val battery: Int?,
)

/** Bandas virtuales: 60 Hz, 230 Hz, 910 Hz, 3.6 kHz, 14 kHz (en dB, -12..+12). */
data class EqSettings(
    val enabled: Boolean = false,
    val bands: List<Float> = List(5) { 0f },
    val bass: Int = 0,      // 0..1000
    val virt: Int = 0,      // 0..1000
    val loud: Int = 0,      // 0..1500 mB
    val preset: String = "Flat",
) {
    fun toJson(): String = JSONObject()
        .put("enabled", enabled)
        .put("bands", JSONArray(bands.map { it.toDouble() }))
        .put("bass", bass).put("virt", virt).put("loud", loud).put("preset", preset)
        .toString()

    companion object {
        fun fromJson(s: String?): EqSettings? = try {
            if (s == null) null else {
                val o = JSONObject(s)
                val a = o.getJSONArray("bands")
                EqSettings(
                    o.getBoolean("enabled"),
                    List(5) { a.optDouble(it, 0.0).toFloat() },
                    o.optInt("bass"), o.optInt("virt"), o.optInt("loud"),
                    o.optString("preset", "Custom"),
                )
            }
        } catch (e: Exception) { null }
    }
}

object Presets {
    val bandLabels = listOf("60 Hz", "230 Hz", "910 Hz", "3.6 kHz", "14 kHz")
    val bandHz = listOf(60.0, 230.0, 910.0, 3600.0, 14000.0)
    val all: Map<String, List<Float>> = linkedMapOf(
        "Flat" to listOf(0f, 0f, 0f, 0f, 0f),
        "Bass boost" to listOf(7f, 5f, 1f, 0f, 0f),
        "Bass reducer" to listOf(-6f, -3f, 0f, 0f, 0f),
        "Treble boost" to listOf(0f, 0f, 0f, 4f, 7f),
        "Vocal" to listOf(-3f, -1f, 3f, 5f, 2f),
        "Rock" to listOf(5f, 3f, -1f, 3f, 5f),
        "Pop" to listOf(-2f, 2f, 4f, 2f, -1f),
        "Jazz" to listOf(3f, 2f, -2f, 2f, 4f),
        "Classical" to listOf(4f, 3f, -1f, 3f, 4f),
        "Electronic" to listOf(6f, 4f, 0f, 3f, 5f),
        "Hip-hop" to listOf(6f, 4f, 1f, 2f, 3f),
        "Podcast" to listOf(-4f, 0f, 5f, 4f, -2f),
        "Loudness" to listOf(6f, 3f, 0f, 3f, 6f),
    )
}

data class Automation(
    val autoVolume: Int = -1,          // -1 = desactivado, 0..100 %
    val autoPlay: Boolean = false,
    val pauseOnDisconnect: Boolean = true,
    val notifyOnConnect: Boolean = true,
    val useProfile: Boolean = true,
) {
    fun toJson(): String = JSONObject().put("v", autoVolume).put("p", autoPlay)
        .put("d", pauseOnDisconnect).put("n", notifyOnConnect).put("u", useProfile).toString()

    companion object {
        fun fromJson(s: String?): Automation = try {
            if (s == null) Automation() else JSONObject(s).let {
                Automation(it.optInt("v", -1), it.optBoolean("p"), it.optBoolean("d", true),
                    it.optBoolean("n", true), it.optBoolean("u", true))
            }
        } catch (e: Exception) { Automation() }
    }
}

data class Usage(
    val totalMs: Long, val sessions: Int, val lastSeen: Long, val since: Long,
    val lat: Double?, val lon: Double?,
)

/** Estado compartido entre la UI y el servicio (mismo proceso). */
object Hub {
    val devices = MutableStateFlow<List<DeviceInfo>>(emptyList())
    val batteries = MutableStateFlow<Map<String, Int>>(emptyMap())
    val eq = MutableStateFlow(EqSettings())
    val sleepLeft = MutableStateFlow(0)
    val fxStatus = MutableStateFlow("Servicio detenido")
    val showAll = MutableStateFlow(false)
    val tapInfo = MutableStateFlow("Sin actividad")
    @Volatile var eqLoaded = false

    fun setBattery(addr: String, pct: Int) { batteries.value = batteries.value + (addr to pct) }

    fun loadInitialEq() {
        if (!eqLoaded) { eq.value = Store.loadEq("global") ?: EqSettings(); eqLoaded = true }
    }
}

object Store {
    private var sp: SharedPreferences? = null
    private val p: SharedPreferences get() = sp!!

    fun init(c: Context) {
        if (sp == null) sp = c.applicationContext.getSharedPreferences("btcontrol", Context.MODE_PRIVATE)
    }

    var serviceEnabled: Boolean
        get() = p.getBoolean("svc", true); set(v) = p.edit().putBoolean("svc", v).apply()
    var startOnBoot: Boolean
        get() = p.getBoolean("boot", true); set(v) = p.edit().putBoolean("boot", v).apply()
    var limiterOn: Boolean
        get() = p.getBoolean("limOn", false); set(v) = p.edit().putBoolean("limOn", v).apply()
    var limiterPct: Int
        get() = p.getInt("limPct", 80); set(v) = p.edit().putInt("limPct", v).apply()
    var lowBatOn: Boolean
        get() = p.getBoolean("lbOn", true); set(v) = p.edit().putBoolean("lbOn", v).apply()
    var lowBatPct: Int
        get() = p.getInt("lbPct", 20); set(v) = p.edit().putInt("lbPct", v).apply()
    var safeWarn: Boolean
        get() = p.getBoolean("safe", true); set(v) = p.edit().putBoolean("safe", v).apply()

    var tapOn: Boolean
        get() = p.getBoolean("tapOn", false); set(v) = p.edit().putBoolean("tapOn", v).apply()
    var tapDouble: String
        get() = p.getString("tapD", "NEXT")!!; set(v) = p.edit().putString("tapD", v).apply()
    var tapTriple: String
        get() = p.getString("tapT", "PREV")!!; set(v) = p.edit().putString("tapT", v).apply()
    var tapSens: Int
        get() = p.getInt("tapS2", 5); set(v) = p.edit().putInt("tapS2", v).apply()
    var tapOnlyHp: Boolean
        get() = p.getBoolean("tapHp", true); set(v) = p.edit().putBoolean("tapHp", v).apply()
    var tapIgnoreScreenOn: Boolean
        get() = p.getBoolean("tapIgn", false); set(v) = p.edit().putBoolean("tapIgn", v).apply()
    var tapScreenOff: Boolean
        get() = p.getBoolean("tapOff", false); set(v) = p.edit().putBoolean("tapOff", v).apply()

    fun alias(addr: String): String? = p.getString("alias:$addr", null)
    fun setAlias(addr: String, name: String) =
        p.edit().putString("alias:$addr", name.ifBlank { null }).apply()

    fun loadEq(target: String): EqSettings? = EqSettings.fromJson(p.getString("eq:$target", null))
    fun saveEq(target: String, s: EqSettings) = p.edit().putString("eq:$target", s.toJson()).apply()

    fun loadAuto(addr: String) = Automation.fromJson(p.getString("auto:$addr", null))
    fun saveAuto(addr: String, a: Automation) = p.edit().putString("auto:$addr", a.toJson()).apply()

    fun usage(addr: String): Usage = Usage(
        p.getLong("u.tot:$addr", 0), p.getInt("u.n:$addr", 0), p.getLong("u.last:$addr", 0),
        p.getLong("u.since:$addr", 0),
        if (p.contains("u.lat:$addr")) Double.fromBits(p.getLong("u.lat:$addr", 0)) else null,
        if (p.contains("u.lon:$addr")) Double.fromBits(p.getLong("u.lon:$addr", 0)) else null,
    )

    fun usageStart(addr: String, now: Long) {
        val u = usage(addr)
        p.edit().putInt("u.n:$addr", u.sessions + 1).putLong("u.since:$addr", now)
            .putLong("u.last:$addr", now).apply()
    }

    fun usageEnd(addr: String, now: Long, lat: Double?, lon: Double?) {
        val u = usage(addr)
        val e = p.edit()
        if (u.since > 0) e.putLong("u.tot:$addr", u.totalMs + (now - u.since))
        e.putLong("u.since:$addr", 0).putLong("u.last:$addr", now)
        if (lat != null && lon != null) {
            e.putLong("u.lat:$addr", lat.toBits()).putLong("u.lon:$addr", lon.toBits())
        }
        e.apply()
    }

    fun resetUsage(addr: String) {
        p.edit().remove("u.tot:$addr").remove("u.n:$addr").remove("u.last:$addr")
            .remove("u.since:$addr").remove("u.lat:$addr").remove("u.lon:$addr").apply()
    }
}
