package androidx.work.impl.workers;

import a1.j;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import com.google.api.client.http.HttpStatusCodes;
import h1.g;
import h1.h;
import h1.k;
import h1.p;
import h1.q;
import h1.t;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5182f = l.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String a(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f28359a, pVar.f28361c, num, pVar.f28360b.name(), str, str2);
    }

    private static String c(k kVar, t tVar, h hVar, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            g c10 = hVar.c(pVar.f28359a);
            sb2.append(a(pVar, TextUtils.join(",", kVar.b(pVar.f28359a)), c10 != null ? Integer.valueOf(c10.f28337b) : null, TextUtils.join(",", tVar.a(pVar.f28359a))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        WorkDatabase q10 = j.m(getApplicationContext()).q();
        q B = q10.B();
        k z10 = q10.z();
        t C = q10.C();
        h y10 = q10.y();
        List d10 = B.d(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List i10 = B.i();
        List s10 = B.s(HttpStatusCodes.STATUS_CODE_OK);
        if (d10 != null && !d10.isEmpty()) {
            l c10 = l.c();
            String str = f5182f;
            c10.d(str, "Recently completed work:\n\n", new Throwable[0]);
            l.c().d(str, c(z10, C, y10, d10), new Throwable[0]);
        }
        if (i10 != null && !i10.isEmpty()) {
            l c11 = l.c();
            String str2 = f5182f;
            c11.d(str2, "Running work:\n\n", new Throwable[0]);
            l.c().d(str2, c(z10, C, y10, i10), new Throwable[0]);
        }
        if (s10 != null && !s10.isEmpty()) {
            l c12 = l.c();
            String str3 = f5182f;
            c12.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            l.c().d(str3, c(z10, C, y10, s10), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
