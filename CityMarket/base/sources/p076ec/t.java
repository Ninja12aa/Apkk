package p076ec;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;

/* JADX INFO: compiled from: SqflitePlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f26984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f26986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f26987d;

    public t(u uVar, f fVar, String str, MethodChannel.Result result) {
        this.f26987d = uVar;
        this.f26984a = fVar;
        this.f26985b = str;
        this.f26986c = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (u.f26991f) {
            f fVar = this.f26984a;
            if (fVar != null) {
                u.a(this.f26987d, fVar);
            }
            try {
                if (l.b(u.f26992g)) {
                    Log.d("Sqflite", "delete database " + this.f26985b);
                }
                SQLiteDatabase.deleteDatabase(new File(this.f26985b));
            } catch (Exception e10) {
                Log.e("Sqflite", "error " + e10 + " while closing database " + u.f26996k);
            }
        }
        this.f26986c.success(null);
    }
}
