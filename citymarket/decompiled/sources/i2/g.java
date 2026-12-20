package i2;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.medallia.digital.mobilesdk.o2;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final c f29007a;

    /* renamed from: b, reason: collision with root package name */
    private final DownloadManager f29008b;

    /* renamed from: c, reason: collision with root package name */
    private final long f29009c;

    /* renamed from: d, reason: collision with root package name */
    private ContentObserver f29010d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private BroadcastReceiver f29011e = new b();

    class a extends ContentObserver {
        a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(g.this.f29009c);
            Cursor query2 = g.this.f29008b.query(query);
            try {
                if (!query2.moveToFirst()) {
                    query2.close();
                    return;
                }
                g.this.f29007a.b((int) Math.round((query2.getLong(query2.getColumnIndex("bytes_so_far")) / query2.getLong(query2.getColumnIndex("total_size"))) * 100.0d));
                query2.close();
            } catch (Throwable th) {
                if (query2 != null) {
                    try {
                        query2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            long longExtra = intent.getLongExtra("extra_download_id", 0L);
            if (longExtra == g.this.f29009c && "android.intent.action.DOWNLOAD_COMPLETE".equals(action)) {
                context.unregisterReceiver(g.this.f29011e);
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(longExtra);
                Cursor query2 = g.this.f29008b.query(query);
                try {
                    if (!query2.moveToFirst()) {
                        g.this.f29007a.a();
                        query2.close();
                        return;
                    }
                    try {
                        g.this.f29008b.openDownloadedFile(longExtra);
                        if (8 != query2.getInt(query2.getColumnIndex("status"))) {
                            g.this.f29007a.a();
                            query2.close();
                        } else {
                            g.this.f29007a.c(Uri.parse(query2.getString(query2.getColumnIndex("local_uri"))), query2.getString(query2.getColumnIndex("title")));
                            query2.close();
                        }
                    } catch (FileNotFoundException unused) {
                        g.this.f29007a.a();
                        query2.close();
                    }
                } catch (Throwable th) {
                    if (query2 != null) {
                        try {
                            query2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public interface c {
        void a();

        void b(int i10);

        void c(Uri uri, String str);
    }

    private g(Context context, Uri uri, String str, c cVar) {
        this.f29007a = cVar;
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        this.f29008b = downloadManager;
        DownloadManager.Request request = new DownloadManager.Request(uri);
        if (x3.v.d(str)) {
            String substring = uri.toString().substring(uri.toString().lastIndexOf(o2.f23978c) + 1);
            request.setTitle("Downloading needed file...");
            request.setDescription("");
            request.setDestinationInExternalFilesDir(context, str, substring);
        }
        if (Build.VERSION.SDK_INT < 29) {
            request.setVisibleInDownloadsUi(true);
        }
        long enqueue = downloadManager.enqueue(request);
        this.f29009c = enqueue;
        y3.n.a(context, this.f29011e, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        context.getContentResolver().registerContentObserver(Uri.parse("content://downloads/my_downloads/" + enqueue), false, this.f29010d);
    }

    public static void e(Uri uri, Context context, c cVar) {
        f(uri, context, null, cVar);
    }

    public static void f(Uri uri, Context context, String str, c cVar) {
        new g(context, uri, str, cVar);
    }
}
