package j4;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1478e f10337S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f10338T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10339U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ o f10340V;

    public n(o oVar, C1478e c1478e, String str, MethodChannel.Result result) {
        this.f10340V = oVar;
        this.f10337S = c1478e;
        this.f10338T = str;
        this.f10339U = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (o.f10344X) {
            C1478e c1478e = this.f10337S;
            if (c1478e != null) {
                o.a(this.f10340V, c1478e);
            }
            try {
                if (AbstractC1474a.a(o.f10345Y)) {
                    Log.d("Sqflite", "delete database " + this.f10338T);
                }
                SQLiteDatabase.deleteDatabase(new File(this.f10338T));
            } catch (Exception e6) {
                Log.e("Sqflite", "error " + e6 + " while closing database " + o.f10349c0);
            }
        }
        this.f10339U.success(null);
    }
}
