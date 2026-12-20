package dev.apkk.prefsviewer

import android.app.Activity
import android.content.pm.ApplicationInfo
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.ViewGroup
import android.widget.*
import kotlin.concurrent.thread

/** Three screens in one activity: apps -> prefs files -> key/value entries. */
class MainActivity : Activity() {
    private data class App(val label: String, val pkg: String, val dataDir: String)

    private lateinit var list: ListView
    private lateinit var filter: EditText
    private lateinit var status: TextView

    private var level = 0
    private var apps = listOf<App>()
    private var app: App? = null
    private var mode = Mode.NONE
    private var file = ""
    private var entries = listOf<Entry>()
    private var rows = listOf<Pair<String, String>>() // title, subtitle
    private var shown = listOf<Pair<String, String>>()

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        status = TextView(this).apply { setPadding(24, 16, 24, 8) }
        filter = EditText(this).apply { hint = "Filtrar…" }
        list = ListView(this)
        root.addView(status); root.addView(filter)
        root.addView(list, ViewGroup.LayoutParams(-1, -1))
        setContentView(root)

        filter.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = refresh()
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
        })
        list.setOnItemClickListener { _, _, i, _ -> open(i) }
        loadApps()
    }

    private fun loadApps() {
        status.text = "Cargando apps…"
        thread {
            val pm = packageManager
            apps = pm.getInstalledApplications(0)
                .filter { it.flags and ApplicationInfo.FLAG_SYSTEM == 0 }
                .map { App(pm.getApplicationLabel(it).toString(), it.packageName, it.dataDir) }
                .sortedBy { it.label.lowercase() }
            runOnUiThread { level = 0; show(apps.map { it.label to it.pkg }, "Apps instaladas (${apps.size})") }
        }
    }

    private fun open(i: Int) {
        val title = shown[i].first
        when (level) {
            0 -> {
                val a = apps.first { it.pkg == shown[i].second }
                app = a
                bg("Leyendo…") {
                    mode = PrefsReader.modeFor(this, a.pkg, a.dataDir)
                    val files = PrefsReader.listFiles(this, a.pkg, a.dataDir, mode)
                    val msg = if (mode == Mode.NONE)
                        "Sin acceso (sin root): agrega PrefsDebugProvider al build debug de ${a.pkg} (ver snippets/) y reinstálala; authority esperada: ${PrefsReader.authority(a.pkg)}"
                    else "${a.label} · acceso: $mode · ${files.size} archivos"
                    runOnUiThread { level = 1; show(files.map { it to "" }, msg) }
                }
            }
            1 -> {
                val a = app!!; file = title
                bg("Leyendo…") {
                    val e = PrefsReader.read(this, a.pkg, a.dataDir, mode, file)
                    runOnUiThread { level = 2; showEntries(e) }
                }
            }
            2 -> entries.firstOrNull { it.key == title }?.let { edit(it) }
        }
    }

    private fun showEntries(e: List<Entry>) {
        entries = e
        val hint = if (PrefsReader.canEdit(mode)) " · toca para editar" else " · solo lectura"
        show(e.map { it.key to "${it.type} = ${it.value}" }, "$file (${e.size} entradas)$hint")
    }

    private fun edit(e: Entry) {
        if (!PrefsReader.canEdit(mode)) { toast("Edición solo con acceso PROVIDER"); return }
        val a = app!!
        val input = EditText(this).apply { setText(e.value); setSelection(text.length) }
        val b = android.app.AlertDialog.Builder(this).setTitle("${e.key} (${e.type})")
            .setNegativeButton("Cancelar", null)
            .setNeutralButton("Eliminar") { _, _ -> confirmDelete(e) }
        if (PrefsReader.isEditableType(e.type)) {
            b.setView(input).setPositiveButton("Guardar") { _, _ ->
                apply("Guardando…") { PrefsReader.save(this, a.pkg, file, e, input.text.toString()) }
            }
        } else b.setMessage("Tipo ${e.type}: valor ${e.value}\n(solo se puede eliminar)")
        b.show()
    }

    private fun confirmDelete(e: Entry) {
        android.app.AlertDialog.Builder(this).setTitle("¿Eliminar ${e.key}?")
            .setNegativeButton("No", null)
            .setPositiveButton("Eliminar") { _, _ -> apply("Eliminando…") { PrefsReader.delete(this, app!!.pkg, file, e.key) } }
            .show()
    }

    /** Ejecuta la escritura y recarga el archivo. */
    private fun apply(msg: String, write: () -> Unit) = bg(msg) {
        write()
        val a = app!!
        val e = PrefsReader.read(this, a.pkg, a.dataDir, mode, file)
        runOnUiThread { showEntries(e); toast("Listo") }
    }

    private fun toast(m: String) = Toast.makeText(this, m, Toast.LENGTH_SHORT).show()

    private fun bg(msg: String, f: () -> Unit) {
        status.text = msg
        thread {
            try { f() } catch (t: Throwable) { runOnUiThread { status.text = "Error: ${t.message}" } }
        }
    }

    private fun show(r: List<Pair<String, String>>, header: String) {
        rows = r; filter.setText(""); status.text = header; refresh()
    }

    private fun refresh() {
        val q = filter.text.toString().lowercase()
        shown = rows.filter { q.isEmpty() || it.first.lowercase().contains(q) || it.second.lowercase().contains(q) }
        list.adapter = object : ArrayAdapter<Pair<String, String>>(this, android.R.layout.simple_list_item_2, android.R.id.text1, shown) {
            override fun getView(pos: Int, v: android.view.View?, p: ViewGroup): android.view.View {
                val view = super.getView(pos, v, p)
                view.findViewById<TextView>(android.R.id.text1).text = shown[pos].first
                view.findViewById<TextView>(android.R.id.text2).text = shown[pos].second
                return view
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        when (level) {
            2 -> { level = 1; val a = app!!
                bg("Leyendo…") {
                    val f = PrefsReader.listFiles(this, a.pkg, a.dataDir, mode)
                    runOnUiThread { show(f.map { it to "" }, "${a.label} · acceso: $mode · ${f.size} archivos") }
                } }
            1 -> { level = 0; show(apps.map { it.label to it.pkg }, "Apps instaladas (${apps.size})") }
            else -> super.onBackPressed()
        }
    }
}
