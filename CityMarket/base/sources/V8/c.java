package V8;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class c extends AsyncTask<Context, Integer, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f8552a;

    @SuppressLint({"NewApi"})
    public static void a() {
        if (f8552a) {
            return;
        }
        Context context = b.f8551a;
        if (context == null) {
            Log.w(e.a("c"), "checkUpgradeBks, context is null");
            return;
        }
        f8552a = true;
        long j10 = g.a(context).getLong("lastCheckTime", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j10 <= 432000000) {
            e.c("c", "checkUpgradeBks, ignore");
            return;
        }
        g.a(context).edit().putLong("lastCheckTime", jCurrentTimeMillis).apply();
        e.c("c", "checkUpgradeBks, execute check task");
        new c().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, b.f8551a);
    }

    @Override // android.os.AsyncTask
    public final Boolean doInBackground(Context[] contextArr) {
        FileInputStream fileInputStreamJ;
        Context[] contextArr2 = contextArr;
        System.currentTimeMillis();
        try {
            fileInputStreamJ = a.j(contextArr2[0]);
        } catch (Exception e10) {
            e.b("c", "doInBackground: exception : " + e10.getMessage());
            fileInputStreamJ = null;
        }
        System.currentTimeMillis();
        if (fileInputStreamJ == null) {
            return Boolean.FALSE;
        }
        d.a(fileInputStreamJ);
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            e.c("c", "onPostExecute: upate done");
        } else {
            e.b("c", "onPostExecute: upate failed");
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Integer[] numArr) {
        e.c("c", "onProgressUpdate");
    }
}
