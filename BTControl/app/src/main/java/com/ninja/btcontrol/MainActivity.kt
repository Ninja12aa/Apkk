package com.ninja.btcontrol

import android.Manifest
import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.KeyEvent
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import kotlinx.coroutines.delay
import java.text.DateFormat
import java.util.Date
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Store.init(this)
        Hub.loadInitialEq()
        val clear = android.graphics.Color.TRANSPARENT
        enableEdgeToEdge(SystemBarStyle.dark(clear), SystemBarStyle.dark(clear))
        requestHighRefreshRate()
        setContent { AppTheme { Root() } }
    }

    override fun onResume() { super.onResume(); requestHighRefreshRate() }

    /** Pide al sistema el modo de pantalla con más Hz (p. ej. 120) a la resolución actual. */
    @Suppress("DEPRECATION")
    private fun requestHighRefreshRate() {
        try {
            val d = if (Build.VERSION.SDK_INT >= 30) display else windowManager.defaultDisplay
            d ?: return
            val cur = d.mode
            val best = d.supportedModes
                .filter { it.physicalWidth == cur.physicalWidth && it.physicalHeight == cur.physicalHeight }
                .maxByOrNull { it.refreshRate } ?: return
            window.attributes = window.attributes.also {
                it.preferredDisplayModeId = best.modeId
                it.preferredRefreshRate = best.refreshRate
            }
        } catch (_: Exception) {}
    }
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary = Cyan, onPrimary = Color(0xFF04121A), secondary = Violet, tertiary = Pink,
        background = Bg0, onBackground = Color(0xFFEAF0FF), surface = Color(0xFF161B38), onSurface = Color(0xFFEAF0FF),
        surfaceVariant = Color(0xFF2A3166), onSurfaceVariant = Color(0xFFC9D0FF), outline = Color(0xFF9AA3D6),
        primaryContainer = Color(0xFF2B3A8C), onPrimaryContainer = Color.White,
        secondaryContainer = Color(0xFF3B2F9E), onSecondaryContainer = Color.White,
        surfaceContainer = Color(0xFF1C2250), surfaceContainerHigh = Color(0xFF232A66), surfaceContainerHighest = Color(0xFF2A3166),
    )
    MaterialTheme(colorScheme = scheme, content = content)
}

private fun neededPermissions(): Array<String> = buildList {
    if (Build.VERSION.SDK_INT >= 31) add(Manifest.permission.BLUETOOTH_CONNECT)
    if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.POST_NOTIFICATIONS)
    add(Manifest.permission.ACCESS_COARSE_LOCATION)
}.toTypedArray()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Root() {
    val ctx = LocalContext.current
    var granted by remember { mutableStateOf(hasBtPerm(ctx)) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        granted = hasBtPerm(ctx)
    }
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val tabs = listOf("🎧" to "Equipos", "🎚" to "Sonido", "🎛" to "Control", "⚙" to "Auto", "ℹ" to "Más")

    LaunchedEffect(granted) {
        if (granted) {
            if (Store.serviceEnabled) FxService.start(ctx)
            BtController.refresh(ctx)
        }
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { if (granted) BtController.refresh(ctx) }
    LaunchedEffect(granted) { while (granted) { delay(5000); BtController.refresh(ctx) } }

    Backdrop {
        Column(Modifier.fillMaxSize().statusBarsPadding()) {
            var fps by remember { mutableIntStateOf(0) }
            LaunchedEffect(Unit) {
                var n = 0; var t0 = 0L
                while (true) withFrameNanos { ts ->
                    if (t0 == 0L) t0 = ts
                    n++
                    if (ts - t0 >= 1_000_000_000L) { fps = n; n = 0; t0 = ts }
                }
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("BT Control", Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        brush = Brush.linearGradient(listOf(Cyan, Violet, Pink)), fontWeight = FontWeight.ExtraBold))
                Text("⚡ $fps FPS", color = if (fps >= 100) Cyan else Color(0xFF9AA3D6), fontWeight = FontWeight.Bold)
            }
            Box(Modifier.weight(1f).fillMaxWidth()) {
                if (!granted) PermissionScreen { launcher.launch(neededPermissions()) }
                else Crossfade(tab, label = "tab") {
                    when (it) {
                        0 -> DevicesScreen()
                        1 -> SoundScreen()
                        2 -> ControlScreen()
                        3 -> AutoScreen()
                        else -> MoreScreen()
                    }
                }
            }
            if (granted) Box(Modifier.navigationBarsPadding()) { FloatingNav(tabs, tab) { tab = it } }
        }
    }
}

@Composable
fun PermissionScreen(onGrant: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Headphones3D(null, true)
        Spacer(Modifier.height(16.dp))
        Text("Permisos necesarios", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text("Bluetooth (para ver y controlar tus auriculares), notificaciones (estado y avisos) " +
            "y ubicación aproximada (opcional, para recordar dónde los usaste por última vez).")
        Spacer(Modifier.height(16.dp))
        Btn3D("Conceder permisos", onClick = onGrant)
    }
}

// ------------------------------------------------------------------ helpers UI

@Composable
fun Section(title: String) = SectionTitle(title)

@Composable
fun LabeledSlider(label: String, valueText: String, value: Float, range: ClosedFloatingPointRange<Float>,
                  steps: Int = 0, onChange: (Float) -> Unit) {
    Column {
        Row { Text(label, Modifier.weight(1f)); Text(valueText, fontWeight = FontWeight.Medium) }
        Slider(value = value, onValueChange = onChange, valueRange = range, steps = steps)
    }
}

@Composable
fun SwitchRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f)); Switch(checked, onChange)
    }
}

@Composable
fun Picker(options: List<Pair<String, String>>, selected: String, onSelect: (String) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { open = true }) {
            Text(options.firstOrNull { it.first == selected }?.second ?: "—")
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { (id, label) ->
                DropdownMenuItem(text = { Text(label) }, onClick = { open = false; onSelect(id) })
            }
        }
    }
}

fun toast(c: Context, s: String) = Toast.makeText(c, s, Toast.LENGTH_SHORT).show()

fun openSettings(c: Context, action: String) {
    try { c.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    catch (_: Exception) { toast(c, "No disponible en este dispositivo") }
}

// ------------------------------------------------------------------ Equipos

@Composable
fun DevicesScreen() {
    val ctx = LocalContext.current
    val devs by Hub.devices.collectAsState()
    val showAll by Hub.showAll.collectAsState()
    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        val main = devs.firstOrNull { it.connected } ?: devs.firstOrNull()
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Headphones3D(main?.battery, main?.connected == true)
            Text(main?.name ?: "Sin auriculares", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(if (main?.connected == true) "Conectado" else "Desconectado", color = if (main?.connected == true) Cyan else MaterialTheme.colorScheme.outline)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Btn3D("Emparejar nuevo", Modifier.weight(1f), Cyan) { openSettings(ctx, Settings.ACTION_BLUETOOTH_SETTINGS) }
            Btn3D("Actualizar", Modifier.weight(1f), Violet, dark = false) { BtController.refresh(ctx) }
        }
        SwitchRow("Mostrar todos los dispositivos Bluetooth", showAll) {
            Hub.showAll.value = it; BtController.refresh(ctx)
        }
        if (devs.isEmpty()) Text("No hay auriculares emparejados. Empareja uno desde los ajustes de Bluetooth.")
        devs.forEach { DeviceCard(it) }
    }
}

@Composable
fun DeviceCard(d: DeviceInfo) {
    val ctx = LocalContext.current
    var renaming by remember { mutableStateOf(false) }
    var forgetting by remember { mutableStateOf(false) }
    GlassCard(Modifier.fillMaxWidth(), glow = if (d.connected) Cyan else Violet, pad = 0.dp) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(d.name, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(if (d.connected) "● Conectado" else "○ Desconectado",
                    color = if (d.connected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline)
            }
            Text(d.address, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
            if (d.battery != null) {
                Text("🔋 Batería: ${d.battery} %")
                LinearProgressIndicator(progress = { d.battery / 100f }, Modifier.fillMaxWidth())
            } else Text("🔋 Batería: desconocida", color = MaterialTheme.colorScheme.outline)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Btn3D(if (d.connected) "Desconectar" else "Conectar", Modifier.weight(1f), if (d.connected) Pink else Cyan, dark = !d.connected, onClick = {
                    BtController.setConnected(ctx, d.address, !d.connected) { ok ->
                        if (ok) toast(ctx, if (d.connected) "Desconectando…" else "Conectando…")
                        else {
                            toast(ctx, "Android bloquea esta acción; usa los ajustes de Bluetooth")
                            openSettings(ctx, Settings.ACTION_BLUETOOTH_SETTINGS)
                        }
                    }
                })
                Btn3D("Leer 🔋", Modifier.weight(1f), Violet, dark = false) {
                    BtController.readBleBattery(ctx, d.address) {
                        toast(ctx, if (it != null) "Batería: $it %" else "Este equipo no expone batería por BLE")
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = { renaming = true }) { Text("Renombrar") }
                TextButton(onClick = { forgetting = true }) { Text("Olvidar") }
            }
        }
    }
    if (renaming) {
        var text by remember { mutableStateOf(d.name) }
        AlertDialog(onDismissRequest = { renaming = false },
            title = { Text("Renombrar") },
            text = { OutlinedTextField(text, { text = it }, singleLine = true) },
            confirmButton = { TextButton(onClick = { BtController.rename(ctx, d.address, text); renaming = false }) { Text("Guardar") } },
            dismissButton = { TextButton(onClick = { renaming = false }) { Text("Cancelar") } })
    }
    if (forgetting) {
        AlertDialog(onDismissRequest = { forgetting = false },
            title = { Text("Olvidar ${d.name}") },
            text = { Text("Se eliminará el emparejamiento. Tendrás que volver a emparejarlo.") },
            confirmButton = {
                TextButton(onClick = {
                    forgetting = false
                    if (BtController.forget(ctx, d.address)) BtController.refresh(ctx)
                    else { toast(ctx, "Android lo impide; hazlo desde los ajustes de Bluetooth"); openSettings(ctx, Settings.ACTION_BLUETOOTH_SETTINGS) }
                }) { Text("Olvidar") }
            },
            dismissButton = { TextButton(onClick = { forgetting = false }) { Text("Cancelar") } })
    }
}

// ------------------------------------------------------------------ Sonido

@Composable
fun SoundScreen() {
    val devs by Hub.devices.collectAsState()
    val eq by Hub.eq.collectAsState()
    val status by Hub.fxStatus.collectAsState()
    var target by rememberSaveable { mutableStateOf("global") }
    val options = listOf("global" to "Todos (por defecto)") + devs.map { it.address to it.name }
    fun update(n: EqSettings) { Hub.eq.value = n; Store.saveEq(target, n) }

    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Section("Ecualizador y efectos")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Perfil para: ")
            Picker(options, target) { target = it; Hub.eq.value = Store.loadEq(it) ?: Store.loadEq("global") ?: EqSettings() }
        }
        GlassCard(Modifier.fillMaxWidth(), glow = Pink) { EqBars3D(eq.bands, eq.enabled) }
        SwitchRow("Activar efectos", eq.enabled) { update(eq.copy(enabled = it)) }
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Presets.all.forEach { (name, v) ->
                FilterChip(selected = eq.preset == name, onClick = { update(eq.copy(bands = v, preset = name, enabled = true)) },
                    label = { Text(name) })
            }
        }
        Presets.bandLabels.forEachIndexed { i, label ->
            LabeledSlider(label, "%+.1f dB".format(eq.bands[i]), eq.bands[i], -12f..12f) {
                update(eq.copy(bands = eq.bands.toMutableList().also { l -> l[i] = (it * 2).roundToInt() / 2f }, preset = "Personalizado"))
            }
        }
        LabeledSlider("Refuerzo de graves", "${eq.bass / 10} %", eq.bass.toFloat(), 0f..1000f) { update(eq.copy(bass = it.toInt())) }
        LabeledSlider("Sonido envolvente (virtualizer)", "${eq.virt / 10} %", eq.virt.toFloat(), 0f..1000f) { update(eq.copy(virt = it.toInt())) }
        LabeledSlider("Ganancia / loudness", "+${eq.loud / 100} dB", eq.loud.toFloat(), 0f..1500f) { update(eq.copy(loud = it.toInt())) }
        OutlinedButton(onClick = { update(EqSettings(enabled = eq.enabled)) }) { Text("Restablecer") }
        GlassCard(Modifier.fillMaxWidth()) {
            Text(status, style = MaterialTheme.typography.bodyMedium)
            Text("Los efectos se aplican a las apps de música que anuncian su sesión de audio (Spotify, YouTube Music, VLC, Poweramp…) y, en algunos móviles, a toda la mezcla. " +
                "Necesita el servicio en segundo plano activo (pestaña Auto).",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
        }
    }
}

// ------------------------------------------------------------------ Control

@Composable
fun ControlScreen() {
    val ctx = LocalContext.current
    val am = remember { ctx.getSystemService(AudioManager::class.java) }
    val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    var vol by remember { mutableFloatStateOf(am.getStreamVolume(AudioManager.STREAM_MUSIC).toFloat()) }
    var limOn by remember { mutableStateOf(Store.limiterOn) }
    var limPct by remember { mutableFloatStateOf(Store.limiterPct.toFloat()) }
    val sleepLeft by Hub.sleepLeft.collectAsState()
    var outputs by remember { mutableStateOf(btOutputs(am)) }
    LaunchedEffect(Unit) {
        while (true) {
            vol = am.getStreamVolume(AudioManager.STREAM_MUSIC).toFloat(); outputs = btOutputs(am); delay(1000)
        }
    }

    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Section("Salida de audio")
        Text(if (outputs.isEmpty()) "Sin salida Bluetooth disponible" else outputs.joinToString("\n"))

        Section("Reproducción")
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("⏮" to KeyEvent.KEYCODE_MEDIA_PREVIOUS, "⏪" to KeyEvent.KEYCODE_MEDIA_REWIND,
                "⏯" to KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, "⏩" to KeyEvent.KEYCODE_MEDIA_FAST_FORWARD,
                "⏭" to KeyEvent.KEYCODE_MEDIA_NEXT).forEach { (l, k) ->
                Btn3D(l, Modifier.weight(1f), if (k == KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE) Pink else Violet, dark = false) { mediaKey(am, k) }
            }
        }

        Section("Volumen")
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Knob3D(vol / max, { f ->
                vol = (f * max).roundToInt().toFloat()
                am.setStreamVolume(AudioManager.STREAM_MUSIC, vol.roundToInt(), 0)
            }, "MULTIMEDIA")
        }
        SwitchRow("Limitador de volumen para auriculares", limOn) { limOn = it; Store.limiterOn = it }
        if (limOn) LabeledSlider("Máximo permitido", "${limPct.roundToInt()} %", limPct, 20f..100f) {
            limPct = it; Store.limiterPct = it.roundToInt()
        }

        Section("Temporizador de sueño")
        if (sleepLeft > 0) {
            Text("⏳ Se detendrá en %d:%02d (con fundido de volumen)".format(sleepLeft / 60, sleepLeft % 60))
            OutlinedButton(onClick = { FxService.send(ctx, FxService.A_SLEEP_CANCEL) }) { Text("Cancelar") }
        } else Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(10, 15, 30, 45, 60, 90).forEach { m ->
                AssistChip(onClick = { FxService.send(ctx, FxService.A_SLEEP, m); toast(ctx, "Temporizador: $m min") }, label = { Text("$m min") })
            }
        }

        Section("Prueba de audio")
        Text("Comprueba cada canal y la respuesta en frecuencia (volumen bajo, por seguridad).",
            style = MaterialTheme.typography.bodySmall)
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Tones.Kind.values().forEach { k -> Btn3D(k.label, color = Violet, dark = false) { Tones.play(k) } }
            OutlinedButton(onClick = { Tones.stop() }) { Text("Parar") }
        }
    }
}

// ------------------------------------------------------------------ Automatización

@Composable
fun AutoScreen() {
    val ctx = LocalContext.current
    val devs by Hub.devices.collectAsState()
    var svc by remember { mutableStateOf(Store.serviceEnabled) }
    var boot by remember { mutableStateOf(Store.startOnBoot) }
    var lowOn by remember { mutableStateOf(Store.lowBatOn) }
    var lowPct by remember { mutableFloatStateOf(Store.lowBatPct.toFloat()) }
    var safe by remember { mutableStateOf(Store.safeWarn) }
    var sel by rememberSaveable { mutableStateOf("") }
    val addr = sel.ifEmpty { devs.firstOrNull()?.address ?: "" }

    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Section("Servicio en segundo plano")
        SwitchRow("Activo (efectos, automatizaciones y avisos)", svc) {
            svc = it; Store.serviceEnabled = it
            if (it) FxService.start(ctx) else FxService.stop(ctx)
        }
        SwitchRow("Iniciar al encender el teléfono", boot) { boot = it; Store.startOnBoot = it }

        Section("Gestos: toca el teléfono")
        var tapOn by remember { mutableStateOf(Store.tapOn) }
        var dbl by remember { mutableStateOf(Store.tapDouble) }
        var tri by remember { mutableStateOf(Store.tapTriple) }
        var sens by remember { mutableFloatStateOf(Store.tapSens.toFloat()) }
        var onlyHp by remember { mutableStateOf(Store.tapOnlyHp) }
        val tapInfo by Hub.tapInfo.collectAsState()
        fun reload() { if (Store.serviceEnabled) FxService.send(ctx, FxService.A_RELOAD) }
        SwitchRow("Activar gestos de toque (doble / triple)", tapOn) { tapOn = it; Store.tapOn = it; reload() }
        if (tapOn) {
            Row(verticalAlignment = Alignment.CenterVertically) { Text("Doble toque: "); Picker(TapActions.all, dbl) { dbl = it; Store.tapDouble = it; reload() } }
            Row(verticalAlignment = Alignment.CenterVertically) { Text("Triple toque: "); Picker(TapActions.all, tri) { tri = it; Store.tapTriple = it; reload() } }
            LabeledSlider("Sensibilidad", "${sens.roundToInt()} / 10", sens, 1f..10f, steps = 8) {
                sens = it; Store.tapSens = it.roundToInt()
            }
            OutlinedButton(onClick = { reload() }) { Text("Aplicar sensibilidad") }
            SwitchRow("Solo con auriculares conectados", onlyHp) { onlyHp = it; Store.tapOnlyHp = it }
            Text(tapInfo, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            Text("Solo funciona con la pantalla APAGADA y con el móvil en el bolsillo (sensor de proximidad tapado) o quieto, " +
                "por ejemplo sobre una mesa. Con la pantalla encendida o moviéndolo en la mano se ignora. " +
                "Da dos golpecitos secos; si no responde, sube la sensibilidad. Mantiene la CPU activa con la pantalla apagada, así que gasta algo de batería.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
        }

        Section("Avisos")
        SwitchRow("Aviso de batería baja", lowOn) { lowOn = it; Store.lowBatOn = it }
        if (lowOn) LabeledSlider("Avisar al llegar a", "${lowPct.roundToInt()} %", lowPct, 5f..50f) {
            lowPct = it; Store.lowBatPct = it.roundToInt()
        }
        SwitchRow("Aviso de volumen alto prolongado (30 min)", safe) { safe = it; Store.safeWarn = it }

        Section("Al conectar / desconectar")
        if (addr.isEmpty()) Text("Empareja unos auriculares para configurarlos.")
        else {
            Picker(devs.map { it.address to it.name }, addr) { sel = it }
            var a by remember(addr) { mutableStateOf(Store.loadAuto(addr)) }
            fun upd(n: Automation) { a = n; Store.saveAuto(addr, n) }
            SwitchRow("Poner volumen automáticamente", a.autoVolume >= 0) { upd(a.copy(autoVolume = if (it) 40 else -1)) }
            if (a.autoVolume >= 0) LabeledSlider("Volumen al conectar", "${a.autoVolume} %", a.autoVolume.toFloat(), 0f..100f) {
                upd(a.copy(autoVolume = it.roundToInt()))
            }
            SwitchRow("Reproducir música al conectar", a.autoPlay) { upd(a.copy(autoPlay = it)) }
            SwitchRow("Pausar al desconectar", a.pauseOnDisconnect) { upd(a.copy(pauseOnDisconnect = it)) }
            SwitchRow("Notificar al conectar", a.notifyOnConnect) { upd(a.copy(notifyOnConnect = it)) }
            SwitchRow("Aplicar su perfil de ecualizador", a.useProfile) { upd(a.copy(useProfile = it)) }
        }
    }
}

// ------------------------------------------------------------------ Más

@Composable
fun MoreScreen() {
    val ctx = LocalContext.current
    val devs by Hub.devices.collectAsState()
    var tick by remember { mutableIntStateOf(0) }
    val df = remember { DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT) }

    Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Section("Estadísticas de uso")
        if (devs.isEmpty()) Text("Sin dispositivos.")
        devs.forEach { d ->
            key(tick, d.address) {
                val u = Store.usage(d.address)
                val total = u.totalMs + if (u.since > 0) System.currentTimeMillis() - u.since else 0
                GlassCard(Modifier.fillMaxWidth(), pad = 0.dp) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(d.name, fontWeight = FontWeight.Bold)
                    Text("Escucha total: ${fmtDuration(total)} · Sesiones: ${u.sessions}")
                    Text(if (d.connected) "Conectado ahora" else "Visto: " + if (u.lastSeen > 0) df.format(Date(u.lastSeen)) else "nunca")
                    Row {
                        if (u.lat != null && u.lon != null) TextButton(onClick = {
                            val uri = Uri.parse("geo:${u.lat},${u.lon}?q=${u.lat},${u.lon}(${Uri.encode(d.name)})")
                            try { ctx.startActivity(Intent(Intent.ACTION_VIEW, uri)) } catch (_: Exception) { toast(ctx, "Sin app de mapas") }
                        }) { Text("📍 Última ubicación") }
                        TextButton(onClick = { Store.resetUsage(d.address); tick++ }) { Text("Borrar") }
                    }
                } }
            }
        }

        Section("Atajos del sistema")
        listOf(
            "Ajustes de Bluetooth" to Settings.ACTION_BLUETOOTH_SETTINGS,
            "Sonido y volumen" to Settings.ACTION_SOUND_SETTINGS,
            "Accesibilidad (audio mono / balance)" to Settings.ACTION_ACCESSIBILITY_SETTINGS,
            "Opciones de desarrollador (códec Bluetooth)" to Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS,
        ).forEach { (l, a) -> OutlinedButton(onClick = { openSettings(ctx, a) }, Modifier.fillMaxWidth()) { Text(l) } }

        Section("Acerca de")
        Text("Android restringe algunas funciones a apps del sistema: cambiar el códec, el control de ruido activo " +
            "de cada marca o conectar/desconectar sin pasar por los ajustes puede no funcionar en tu móvil. " +
            "Para ANC y modos propios de tu marca usa su app oficial; BT Control cubre lo común a cualquier auricular.",
            style = MaterialTheme.typography.bodySmall)
    }
}
