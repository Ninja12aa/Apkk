package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.i;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.e;
import androidx.work.impl.model.k;
import androidx.work.l;
import androidx.work.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Scheduler {

    /* renamed from: h, reason: collision with root package name */
    private static final String f5059h = i.f("SystemJobScheduler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f5060b;

    /* renamed from: e, reason: collision with root package name */
    private final JobScheduler f5061e;

    /* renamed from: f, reason: collision with root package name */
    private final g f5062f;

    /* renamed from: g, reason: collision with root package name */
    private final c f5063g;

    public d(Context context, g gVar) {
        this(context, gVar, (JobScheduler) context.getSystemService("jobscheduler"), new c(context));
    }

    public static void b(Context context) {
        List g6;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (g6 = g(context, jobScheduler)) != null && !g6.isEmpty()) {
            Iterator it = g6.iterator();
            while (it.hasNext()) {
                d(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
    }

    private static void d(JobScheduler jobScheduler, int i6) {
        try {
            jobScheduler.cancel(i6);
        } catch (Throwable th) {
            i.c().b(f5059h, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i6)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g6 = g(context, jobScheduler);
        if (g6 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g6) {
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
            i.c().b(f5059h, "getAllPendingJobs() is not reliable on this device.", th);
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
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return extras.getString("EXTRA_WORK_SPEC_ID");
                }
                return null;
            } catch (NullPointerException unused) {
                return null;
            }
        }
        return null;
    }

    public static boolean i(Context context, g gVar) {
        int i6;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g6 = g(context, jobScheduler);
        List a7 = gVar.q().y().a();
        boolean z6 = false;
        if (g6 != null) {
            i6 = g6.size();
        } else {
            i6 = 0;
        }
        HashSet hashSet = new HashSet(i6);
        if (g6 != null && !g6.isEmpty()) {
            for (JobInfo jobInfo : g6) {
                String h6 = h(jobInfo);
                if (!TextUtils.isEmpty(h6)) {
                    hashSet.add(h6);
                } else {
                    d(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it = a7.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                i.c().a(f5059h, "Reconciling jobs", new Throwable[0]);
                z6 = true;
                break;
            }
        }
        if (z6) {
            WorkDatabase q6 = gVar.q();
            q6.c();
            try {
                WorkSpecDao B = q6.B();
                Iterator it2 = a7.iterator();
                while (it2.hasNext()) {
                    B.c((String) it2.next(), -1L);
                }
                q6.r();
                q6.g();
                return z6;
            } catch (Throwable th) {
                q6.g();
                throw th;
            }
        }
        return z6;
    }

    @Override // androidx.work.impl.Scheduler
    public void a(k... kVarArr) {
        int d6;
        List f6;
        int d7;
        WorkDatabase q6 = this.f5062f.q();
        androidx.work.impl.utils.d dVar = new androidx.work.impl.utils.d(q6);
        for (k kVar : kVarArr) {
            q6.c();
            try {
                k n6 = q6.B().n(kVar.f5170a);
                if (n6 == null) {
                    i.c().h(f5059h, "Skipping scheduling " + kVar.f5170a + " because it's no longer in the DB", new Throwable[0]);
                    q6.r();
                } else if (n6.f5171b != o.ENQUEUED) {
                    i.c().h(f5059h, "Skipping scheduling " + kVar.f5170a + " because it is no longer enqueued", new Throwable[0]);
                    q6.r();
                } else {
                    e c7 = q6.y().c(kVar.f5170a);
                    if (c7 != null) {
                        d6 = c7.f5148b;
                    } else {
                        d6 = dVar.d(this.f5062f.k().i(), this.f5062f.k().g());
                    }
                    if (c7 == null) {
                        this.f5062f.q().y().b(new e(kVar.f5170a, d6));
                    }
                    j(kVar, d6);
                    if (Build.VERSION.SDK_INT == 23 && (f6 = f(this.f5060b, this.f5061e, kVar.f5170a)) != null) {
                        int indexOf = f6.indexOf(Integer.valueOf(d6));
                        if (indexOf >= 0) {
                            f6.remove(indexOf);
                        }
                        if (!f6.isEmpty()) {
                            d7 = ((Integer) f6.get(0)).intValue();
                        } else {
                            d7 = dVar.d(this.f5062f.k().i(), this.f5062f.k().g());
                        }
                        j(kVar, d7);
                    }
                    q6.r();
                }
            } finally {
                q6.g();
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    public boolean c() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    public void e(String str) {
        List f6 = f(this.f5060b, this.f5061e, str);
        if (f6 != null && !f6.isEmpty()) {
            Iterator it = f6.iterator();
            while (it.hasNext()) {
                d(this.f5061e, ((Integer) it.next()).intValue());
            }
            this.f5062f.q().y().d(str);
        }
    }

    public void j(k kVar, int i6) {
        int i7;
        JobInfo a7 = this.f5063g.a(kVar, i6);
        i c7 = i.c();
        String str = f5059h;
        c7.a(str, String.format("Scheduling work ID %s Job ID %s", kVar.f5170a, Integer.valueOf(i6)), new Throwable[0]);
        try {
            if (this.f5061e.schedule(a7) == 0) {
                i.c().h(str, String.format("Unable to schedule work ID %s", kVar.f5170a), new Throwable[0]);
                if (kVar.f5186q && kVar.f5187r == l.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    kVar.f5186q = false;
                    i.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", kVar.f5170a), new Throwable[0]);
                    j(kVar, i6);
                }
            }
        } catch (IllegalStateException e6) {
            List g6 = g(this.f5060b, this.f5061e);
            if (g6 != null) {
                i7 = g6.size();
            } else {
                i7 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(i7), Integer.valueOf(this.f5062f.q().B().h().size()), Integer.valueOf(this.f5062f.k().h()));
            i.c().b(f5059h, format, new Throwable[0]);
            throw new IllegalStateException(format, e6);
        } catch (Throwable th) {
            i.c().b(f5059h, String.format("Unable to schedule %s", kVar), th);
        }
    }

    public d(Context context, g gVar, JobScheduler jobScheduler, c cVar) {
        this.f5060b = context;
        this.f5062f = gVar;
        this.f5061e = jobScheduler;
        this.f5063g = cVar;
    }
}
