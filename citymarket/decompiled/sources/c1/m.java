package c1;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.u;
import h1.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class m implements a1.e {

    /* renamed from: e, reason: collision with root package name */
    private static final String f5697e = androidx.work.l.f("SystemJobScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5698a;

    /* renamed from: b, reason: collision with root package name */
    private final JobScheduler f5699b;

    /* renamed from: c, reason: collision with root package name */
    private final a1.j f5700c;

    /* renamed from: d, reason: collision with root package name */
    private final l f5701d;

    public m(Context context, a1.j jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new l(context));
    }

    public static void b(Context context) {
        List g10;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (g10 = g(context, jobScheduler)) == null || g10.isEmpty()) {
            return;
        }
        Iterator it = g10.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            androidx.work.l.c().b(f5697e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g10 = g(context, jobScheduler);
        if (g10 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g10) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            androidx.work.l.c().b(f5697e, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, a1.j jVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g10 = g(context, jobScheduler);
        List a10 = jVar.q().y().a();
        boolean z10 = false;
        HashSet hashSet = new HashSet(g10 != null ? g10.size() : 0);
        if (g10 != null && !g10.isEmpty()) {
            for (JobInfo jobInfo : g10) {
                String h10 = h(jobInfo);
                if (TextUtils.isEmpty(h10)) {
                    c(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(h10);
                }
            }
        }
        Iterator it = a10.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                androidx.work.l.c().a(f5697e, "Reconciling jobs", new Throwable[0]);
                z10 = true;
                break;
            }
        }
        if (z10) {
            WorkDatabase q10 = jVar.q();
            q10.c();
            try {
                q B = q10.B();
                Iterator it2 = a10.iterator();
                while (it2.hasNext()) {
                    B.b((String) it2.next(), -1L);
                }
                q10.r();
                q10.g();
            } catch (Throwable th) {
                q10.g();
                throw th;
            }
        }
        return z10;
    }

    @Override // a1.e
    public boolean a() {
        return true;
    }

    @Override // a1.e
    public void d(String str) {
        List f10 = f(this.f5698a, this.f5699b, str);
        if (f10 == null || f10.isEmpty()) {
            return;
        }
        Iterator it = f10.iterator();
        while (it.hasNext()) {
            c(this.f5699b, ((Integer) it.next()).intValue());
        }
        this.f5700c.q().y().d(str);
    }

    @Override // a1.e
    public void e(h1.p... pVarArr) {
        List f10;
        WorkDatabase q10 = this.f5700c.q();
        i1.f fVar = new i1.f(q10);
        for (h1.p pVar : pVarArr) {
            q10.c();
            try {
                h1.p m10 = q10.B().m(pVar.f28359a);
                if (m10 == null) {
                    androidx.work.l.c().h(f5697e, "Skipping scheduling " + pVar.f28359a + " because it's no longer in the DB", new Throwable[0]);
                } else if (m10.f28360b != u.ENQUEUED) {
                    androidx.work.l.c().h(f5697e, "Skipping scheduling " + pVar.f28359a + " because it is no longer enqueued", new Throwable[0]);
                } else {
                    h1.g c10 = q10.y().c(pVar.f28359a);
                    int d10 = c10 != null ? c10.f28337b : fVar.d(this.f5700c.k().i(), this.f5700c.k().g());
                    if (c10 == null) {
                        this.f5700c.q().y().b(new h1.g(pVar.f28359a, d10));
                    }
                    j(pVar, d10);
                    if (Build.VERSION.SDK_INT == 23 && (f10 = f(this.f5698a, this.f5699b, pVar.f28359a)) != null) {
                        int indexOf = f10.indexOf(Integer.valueOf(d10));
                        if (indexOf >= 0) {
                            f10.remove(indexOf);
                        }
                        j(pVar, !f10.isEmpty() ? ((Integer) f10.get(0)).intValue() : fVar.d(this.f5700c.k().i(), this.f5700c.k().g()));
                    }
                }
                q10.r();
            } finally {
                q10.g();
            }
        }
    }

    public void j(h1.p pVar, int i10) {
        JobInfo a10 = this.f5701d.a(pVar, i10);
        androidx.work.l c10 = androidx.work.l.c();
        String str = f5697e;
        c10.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.f28359a, Integer.valueOf(i10)), new Throwable[0]);
        try {
            if (this.f5699b.schedule(a10) == 0) {
                androidx.work.l.c().h(str, String.format("Unable to schedule work ID %s", pVar.f28359a), new Throwable[0]);
                if (pVar.f28375q && pVar.f28376r == androidx.work.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f28375q = false;
                    androidx.work.l.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f28359a), new Throwable[0]);
                    j(pVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List g10 = g(this.f5698a, this.f5699b);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(g10 != null ? g10.size() : 0), Integer.valueOf(this.f5700c.q().B().f().size()), Integer.valueOf(this.f5700c.k().h()));
            androidx.work.l.c().b(f5697e, format, new Throwable[0]);
            throw new IllegalStateException(format, e10);
        } catch (Throwable th) {
            androidx.work.l.c().b(f5697e, String.format("Unable to schedule %s", pVar), th);
        }
    }

    public m(Context context, a1.j jVar, JobScheduler jobScheduler, l lVar) {
        this.f5698a = context;
        this.f5700c = jVar;
        this.f5699b = jobScheduler;
        this.f5701d = lVar;
    }
}
