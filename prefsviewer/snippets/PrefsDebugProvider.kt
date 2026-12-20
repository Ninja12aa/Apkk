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
                    c.addRow(arrayOf(k, v?.javaClass?.simpleName ?: "null", v.toString()))
                }
            }
            else -> null
        }
    }

    override fun getType(uri: Uri): String? = null
    override fun insert(uri: Uri, v: ContentValues?): Uri? = null
    override fun delete(uri: Uri, s: String?, a: Array<String>?) = 0
    override fun update(uri: Uri, v: ContentValues?, s: String?, a: Array<String>?) = 0
}
