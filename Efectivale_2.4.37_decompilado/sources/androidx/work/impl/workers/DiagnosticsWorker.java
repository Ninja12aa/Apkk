package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.model.e;
import androidx.work.impl.model.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* renamed from: b, reason: collision with root package name */
    private static final String f5329b = i.f("DiagnosticsWrkr");

    public DiagnosticsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String a(k kVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", kVar.f5170a, kVar.f5172c, num, kVar.f5171b.name(), str, str2);
    }

    private static String c(WorkNameDao workNameDao, WorkTagDao workTagDao, SystemIdInfoDao systemIdInfoDao, List list) {
        Integer num;
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            e c7 = systemIdInfoDao.c(kVar.f5170a);
            if (c7 != null) {
                num = Integer.valueOf(c7.f5148b);
            } else {
                num = null;
            }
            sb.append(a(kVar, TextUtils.join(",", workNameDao.b(kVar.f5170a)), num, TextUtils.join(",", workTagDao.b(kVar.f5170a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        WorkDatabase q6 = g.m(getApplicationContext()).q();
        WorkSpecDao B = q6.B();
        WorkNameDao z6 = q6.z();
        WorkTagDao C = q6.C();
        SystemIdInfoDao y6 = q6.y();
        List e6 = B.e(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List j6 = B.j();
        List t6 = B.t(200);
        if (e6 != null && !e6.isEmpty()) {
            i c7 = i.c();
            String str = f5329b;
            c7.d(str, "Recently completed work:\n\n", new Throwable[0]);
            i.c().d(str, c(z6, C, y6, e6), new Throwable[0]);
        }
        if (j6 != null && !j6.isEmpty()) {
            i c8 = i.c();
            String str2 = f5329b;
            c8.d(str2, "Running work:\n\n", new Throwable[0]);
            i.c().d(str2, c(z6, C, y6, j6), new Throwable[0]);
        }
        if (t6 != null && !t6.isEmpty()) {
            i c9 = i.c();
            String str3 = f5329b;
            c9.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            i.c().d(str3, c(z6, C, y6, t6), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
