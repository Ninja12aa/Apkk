package k0;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.i;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.k;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13138a = i.f("Schedulers");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Scheduler a(Context context, g gVar) {
        androidx.work.impl.background.systemjob.d dVar = new androidx.work.impl.background.systemjob.d(context, gVar);
        androidx.work.impl.utils.e.a(context, SystemJobService.class, true);
        i.c().a(f13138a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return dVar;
    }

    public static void b(Configuration configuration, WorkDatabase workDatabase, List list) {
        if (list != null && list.size() != 0) {
            WorkSpecDao B = workDatabase.B();
            workDatabase.c();
            try {
                List f6 = B.f(configuration.h());
                List t6 = B.t(200);
                if (f6 != null && f6.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator it = f6.iterator();
                    while (it.hasNext()) {
                        B.c(((k) it.next()).f5170a, currentTimeMillis);
                    }
                }
                workDatabase.r();
                workDatabase.g();
                if (f6 != null && f6.size() > 0) {
                    k[] kVarArr = (k[]) f6.toArray(new k[f6.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Scheduler scheduler = (Scheduler) it2.next();
                        if (scheduler.c()) {
                            scheduler.a(kVarArr);
                        }
                    }
                }
                if (t6 != null && t6.size() > 0) {
                    k[] kVarArr2 = (k[]) t6.toArray(new k[t6.size()]);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Scheduler scheduler2 = (Scheduler) it3.next();
                        if (!scheduler2.c()) {
                            scheduler2.a(kVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.g();
                throw th;
            }
        }
    }
}
