package com.apkk.screenrec

import android.app.AlertDialog
import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.graphics.Outline
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.util.Size
import android.view.Gravity
import android.view.View
import android.view.ViewOutlineProvider
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import java.util.concurrent.Executors

/** Lists the recordings saved in Movies/ScreenRecorder with thumbnail, play, share and delete. */
class GalleryPage(private val c: Context) {
    private val list = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL }
    private val pool = Executors.newFixedThreadPool(2)
    private val main = Handler(Looper.getMainLooper())

    val view: View = LinearLayout(c).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(UI.dpi(c, 20), UI.dpi(c, 12), UI.dpi(c, 20), 0)
        addView(UI.text(c, "GALERÍA", 18f, UI.TEXT, true, 0.18f))
        addView(ScrollView(c).apply { isVerticalScrollBarEnabled = false; addView(list) },
            LinearLayout.LayoutParams(-1, 0, 1f).apply { topMargin = UI.dpi(c, 12) })
    }

    private data class Item(val uri: Uri, val name: String, val ms: Long, val size: Long, val w: Int, val h: Int)

    fun refresh() {
        val items = ArrayList<Item>()
        try {
            c.contentResolver.query(
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                arrayOf(MediaStore.Video.Media._ID, MediaStore.Video.Media.DISPLAY_NAME, MediaStore.Video.Media.DURATION,
                    MediaStore.Video.Media.SIZE, MediaStore.Video.Media.WIDTH, MediaStore.Video.Media.HEIGHT),
                "${MediaStore.Video.Media.RELATIVE_PATH} LIKE ? AND ${MediaStore.Video.Media.IS_PENDING}=0",
                arrayOf("Movies/ScreenRecorder%"), "${MediaStore.Video.Media.DATE_ADDED} DESC"
            )?.use {
                while (it.moveToNext() && items.size < 200)
                    items += Item(ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, it.getLong(0)),
                        it.getString(1), it.getLong(2), it.getLong(3), it.getInt(4), it.getInt(5))
            }
        } catch (_: Exception) {}

        list.removeAllViews()
        if (items.isEmpty()) {
            list.addView(LinearLayout(c).apply {
                orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
                setPadding(0, UI.dpi(c, 80), 0, 0)
                addView(UI.icon(c, R.drawable.ic_movie, 64, UI.MUTED))
                addView(UI.text(c, "Aún no hay grabaciones", 15f, UI.MUTED).apply { gravity = Gravity.CENTER; setPadding(0, UI.dpi(c, 12), 0, 0) })
            }, LinearLayout.LayoutParams(-1, -2))
            return
        }
        for (i in items) list.addView(card(i), LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = UI.dpi(c, 10) })
    }

    private fun card(i: Item): View {
        val thumb = ImageView(c).apply {
            scaleType = ImageView.ScaleType.CENTER_CROP; setBackgroundColor(0x22FFFFFF)
            clipToOutline = true
            outlineProvider = object : ViewOutlineProvider() {
                override fun getOutline(v: View, o: Outline) { o.setRoundRect(0, 0, v.width, v.height, UI.dp(c, 12f)) }
            }
        }
        pool.execute {
            try {
                val bmp = c.contentResolver.loadThumbnail(i.uri, Size(360, 360), null)
                main.post { thumb.setImageBitmap(bmp) }
            } catch (_: Exception) {}
        }
        val secs = i.ms / 1000
        val info = "%d:%02d · %.1f MB · %dx%d".format(secs / 60, secs % 60, i.size / 1048576.0, i.w, i.h)
        val texts = LinearLayout(c).apply {
            orientation = LinearLayout.VERTICAL
            addView(UI.text(c, i.name, 13f, UI.TEXT).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.MIDDLE })
            addView(UI.text(c, info, 12f, UI.MUTED).apply { setPadding(0, UI.dpi(c, 4), 0, 0) })
        }
        fun action(res: Int, tint: Int, desc: String, click: () -> Unit) = UI.icon(c, res, 22, tint).apply {
            contentDescription = desc
            setPadding(UI.dpi(c, 8), UI.dpi(c, 8), UI.dpi(c, 8), UI.dpi(c, 8))
            layoutParams = LinearLayout.LayoutParams(UI.dpi(c, 40), UI.dpi(c, 40))
            setOnClickListener { click() }
        }
        return LinearLayout(c).apply {
            gravity = Gravity.CENTER_VERTICAL
            background = UI.glass(c, 18)
            setPadding(UI.dpi(c, 10), UI.dpi(c, 10), UI.dpi(c, 6), UI.dpi(c, 10))
            addView(thumb, LinearLayout.LayoutParams(UI.dpi(c, 64), UI.dpi(c, 90)))
            addView(texts, LinearLayout.LayoutParams(0, -2, 1f).apply { marginStart = UI.dpi(c, 12) })
            addView(action(R.drawable.ic_share, UI.CYAN, "Compartir") { share(i) })
            addView(action(R.drawable.ic_delete, UI.MAGENTA, "Eliminar") { confirmDelete(i) })
            setOnClickListener {
                c.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(i.uri, "video/mp4")
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK))
            }
        }
    }

    private fun share(i: Item) {
        c.startActivity(Intent.createChooser(
            Intent(Intent.ACTION_SEND).setType("video/mp4").putExtra(Intent.EXTRA_STREAM, i.uri)
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION), "Compartir").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    private fun confirmDelete(i: Item) {
        AlertDialog.Builder(c, android.R.style.Theme_DeviceDefault_Dialog_Alert)
            .setTitle("Eliminar grabación").setMessage(i.name)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Eliminar") { _, _ ->
                try { c.contentResolver.delete(i.uri, null, null) } catch (_: Exception) {}
                refresh()
            }.show()
    }
}
