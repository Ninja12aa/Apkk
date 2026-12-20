// Copia este archivo a app/src/debug/kotlin/... de TU app (solo debug!) y declara el
// provider en app/src/debug/AndroidManifest.xml:
//
// <provider android:name=".PrefsDebugProvider"
//           android:authorities="${applicationId}.prefsdebug"
//           android:exported="true" />
//
// Cambia el package de abajo al de tu app.
package com.example.myapp

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import java.io.File

class PrefsDebugProvider : ContentProvider() {
    override fun onCreate() = true

    override fun query(uri: Uri, p: Array<String>?, s: String?, a: Array<String>?, o: String?): Cursor? {
        val ctx = context ?: return null
        val seg = uri.pathSegments
        return when (seg.firstOrNull()) {
            "files" -> MatrixCursor(arrayOf("name")).also { c ->
                File(ctx.applicationInfo.dataDir, "shared_prefs").list()
                    ?.filter { it.endsWith(".xml") }?.forEach { c.addRow(arrayOf(it.removeSuffix(".xml"))) }
            }
            "file" -> MatrixCursor(arrayOf("key", "type", "value")).also { c ->
                val name = seg.getOrNull(1)?.replace("/", "") ?: return@also
                ctx.getSharedPreferences(name, 0).all.forEach { (k, v) ->
                    c.addRow(arrayOf(k, typeOf(v), if (v is Set<*>) v.joinToString(", ", "[", "]") else v.toString()))
                }
            }
            else -> null
        }
    }

    override fun getType(uri: Uri): String? = null
    override fun insert(uri: Uri, v: ContentValues?): Uri? = null

    private fun typeOf(v: Any?) = when (v) {
        is String -> "String"; is Boolean -> "Boolean"; is Int -> "Integer"
        is Long -> "Long"; is Float -> "Float"; is Set<*> -> "Set"; else -> "null"
    }

    /** Edita una clave: values = key, type, value. Devuelve 1 si se guardó. */
    override fun update(uri: Uri, v: ContentValues?, s: String?, a: Array<String>?): Int {
        val ctx = context ?: return 0
        val name = uri.pathSegments.getOrNull(1)?.replace("/", "") ?: return 0
        val key = v?.getAsString("key") ?: return 0
        val raw = v.getAsString("value") ?: ""
        val e = ctx.getSharedPreferences(name, 0).edit()
        when (v.getAsString("type")) {
            "String" -> e.putString(key, raw)
            "Boolean" -> e.putBoolean(key, raw.trim().lowercase().toBooleanStrict())
            "Integer" -> e.putInt(key, raw.trim().toInt())
            "Long" -> e.putLong(key, raw.trim().toLong())
            "Float" -> e.putFloat(key, raw.trim().toFloat())
            else -> throw IllegalArgumentException("Tipo no editable")
        }
        return if (e.commit()) 1 else 0
    }

    /** Elimina una clave: selectionArgs[0] = key. */
    override fun delete(uri: Uri, s: String?, a: Array<String>?): Int {
        val ctx = context ?: return 0
        val name = uri.pathSegments.getOrNull(1)?.replace("/", "") ?: return 0
        val key = a?.firstOrNull() ?: return 0
        return if (ctx.getSharedPreferences(name, 0).edit().remove(key).commit()) 1 else 0
    }
}
