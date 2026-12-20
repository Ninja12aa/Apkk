package dev.apkk.prefsviewer

import android.content.Context
import android.net.Uri
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.File
import java.io.StringReader

data class Entry(val key: String, val type: String, val value: String)

/** Where the prefs came from, shown to the user. */
enum class Mode { SELF, PROVIDER, ROOT, NONE }

object PrefsReader {

    fun authority(pkg: String) = "$pkg.prefsdebug"

    fun modeFor(ctx: Context, pkg: String, dataDir: String): Mode = when {
        pkg == ctx.packageName -> Mode.SELF
        ctx.packageManager.resolveContentProvider(authority(pkg), 0) != null -> Mode.PROVIDER
        hasRoot() -> Mode.ROOT
        else -> Mode.NONE
    }

    fun listFiles(ctx: Context, pkg: String, dataDir: String, mode: Mode): List<String> = when (mode) {
        Mode.SELF -> File(ctx.applicationInfo.dataDir, "shared_prefs").list()
            ?.filter { it.endsWith(".xml") }?.map { it.removeSuffix(".xml") }.orEmpty().sorted()
        Mode.PROVIDER -> {
            val out = mutableListOf<String>()
            ctx.contentResolver.query(Uri.parse("content://${authority(pkg)}/files"), null, null, null, null)
                ?.use { while (it.moveToNext()) out += it.getString(0) }
            out.sorted()
        }
        Mode.ROOT -> su("ls $dataDir/shared_prefs").lines()
            .filter { it.endsWith(".xml") }.map { it.removeSuffix(".xml") }.sorted()
        Mode.NONE -> emptyList()
    }

    fun read(ctx: Context, pkg: String, dataDir: String, mode: Mode, file: String): List<Entry> = when (mode) {
        Mode.SELF -> parse(File(ctx.applicationInfo.dataDir, "shared_prefs/$file.xml").readText())
        Mode.PROVIDER -> {
            val out = mutableListOf<Entry>()
            ctx.contentResolver.query(Uri.parse("content://${authority(pkg)}/file/${Uri.encode(file)}"), null, null, null, null)
                ?.use { while (it.moveToNext()) out += Entry(it.getString(0), it.getString(1), it.getString(2)) }
            out.sortedBy { it.key }
        }
        Mode.ROOT -> parse(su("cat '$dataDir/shared_prefs/$file.xml'"))
        Mode.NONE -> emptyList()
    }

    fun canEdit(mode: Mode) = mode == Mode.PROVIDER

    private fun fileUri(pkg: String, file: String) = Uri.parse("content://${authority(pkg)}/file/${Uri.encode(file)}")

    private fun canonType(t: String) = when (t.lowercase()) {
        "string" -> "String"; "boolean" -> "Boolean"; "int", "integer" -> "Integer"
        "long" -> "Long"; "float" -> "Float"; else -> t
    }

    fun isEditableType(t: String) = canonType(t) in setOf("String", "Boolean", "Integer", "Long", "Float")

    fun save(ctx: Context, pkg: String, file: String, e: Entry, newValue: String) {
        val cv = android.content.ContentValues().apply {
            put("key", e.key); put("type", canonType(e.type)); put("value", newValue)
        }
        val n = ctx.contentResolver.update(fileUri(pkg, file), cv, null, null)
        if (n < 1) throw IllegalStateException("La app no guardó el valor")
    }

    fun delete(ctx: Context, pkg: String, file: String, key: String) {
        val n = ctx.contentResolver.delete(fileUri(pkg, file), null, arrayOf(key))
        if (n < 1) throw IllegalStateException("La app no eliminó la clave")
    }

    fun parse(xml: String): List<Entry> {
        val p = XmlPullParserFactory.newInstance().newPullParser()
        p.setInput(StringReader(xml))
        val out = mutableListOf<Entry>()
        var ev = p.eventType
        while (ev != XmlPullParser.END_DOCUMENT) {
            if (ev == XmlPullParser.START_TAG && p.name != "map") {
                val name = p.getAttributeValue(null, "name") ?: ""
                when (val t = p.name) {
                    "string" -> out += Entry(name, t, p.nextText())
                    "set" -> {
                        val items = mutableListOf<String>()
                        while (!(p.next() == XmlPullParser.END_TAG && p.name == "set")) {
                            if (p.eventType == XmlPullParser.START_TAG && p.name == "string") items += p.nextText()
                        }
                        out += Entry(name, t, items.joinToString(", ", "[", "]"))
                    }
                    else -> out += Entry(name, t, p.getAttributeValue(null, "value") ?: "")
                }
            }
            ev = p.next()
        }
        return out.sortedBy { it.key }
    }

    private var rootCache: Boolean? = null
    fun hasRoot(): Boolean = rootCache ?: runCatching { su("id").contains("uid=0") }
        .getOrDefault(false).also { rootCache = it }

    private fun su(cmd: String): String {
        val proc = ProcessBuilder("su", "-c", cmd).redirectErrorStream(true).start()
        val text = proc.inputStream.bufferedReader().readText()
        proc.waitFor()
        return text
    }
}
