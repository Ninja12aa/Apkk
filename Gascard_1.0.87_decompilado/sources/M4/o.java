package M4;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ e f2172H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ String f2173L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f2174M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ p f2175Q;

    public o(p pVar, e eVar, String str, io.flutter.plugin.common.a aVar) {
        this.f2175Q = pVar;
        this.f2172H = eVar;
        this.f2173L = str;
        this.f2174M = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (p.f2179Y) {
            e eVar = this.f2172H;
            if (eVar != null) {
                p.a(this.f2175Q, eVar);
            }
            try {
                if (a.a(p.f2180Z)) {
                    Log.d("Sqflite", "delete database " + this.f2173L);
                }
                SQLiteDatabase.deleteDatabase(new File(this.f2173L));
            } catch (Exception e5) {
                Log.e("Sqflite", "error " + e5 + " while closing database " + p.f2184d0);
            }
        }
        this.f2174M.a(null);
    }
}
