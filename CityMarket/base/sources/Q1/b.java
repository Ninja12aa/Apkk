package Q1;

import N1.C;
import N1.s;
import V1.k;
import V1.r;
import V1.u;
import W1.h;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f6106e = l.g("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JobScheduler f6108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f6109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f6110d;

    public b(@NonNull Context context, @NonNull C c10) {
        this(context, c10, (JobScheduler) context.getSystemService("jobscheduler"), new a(context));
    }

    public b(@NonNull Context context, @NonNull C c10, @NonNull JobScheduler jobScheduler, @NonNull a aVar) {
        this.f6107a = context;
        this.f6109c = c10;
        this.f6108b = jobScheduler;
        this.f6110d = aVar;
    }

    public static void b(@NonNull JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            l.e().d(f6106e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    public static ArrayList d(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            l.e().d(f6106e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static k e(@NonNull JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // N1.s
    public final boolean a() {
        return true;
    }

    @Override // N1.s
    public final void c(@NonNull String str) {
        ArrayList arrayList;
        Context context = this.f6107a;
        JobScheduler jobScheduler = this.f6108b;
        ArrayList<JobInfo> arrayListD = d(context, jobScheduler);
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListD) {
                k kVarE = e(jobInfo);
                if (kVarE != null && str.equals(kVarE.f8436a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b(jobScheduler, ((Integer) it.next()).intValue());
        }
        this.f6109c.f4883c.s().e(str);
    }

    @Override // N1.s
    public final void f(@NonNull r... rVarArr) {
        int iIntValue;
        C c10 = this.f6109c;
        WorkDatabase workDatabase = c10.f4883c;
        final h hVar = new h(workDatabase);
        for (r rVar : rVarArr) {
            workDatabase.c();
            try {
                r rVarQ = workDatabase.v().q(rVar.f8449a);
                String str = f6106e;
                String str2 = rVar.f8449a;
                if (rVarQ == null) {
                    l.e().h(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.o();
                } else if (rVarQ.f8450b != WorkInfo$State.ENQUEUED) {
                    l.e().h(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.o();
                } else {
                    k generationalId = u.a(rVar);
                    V1.h hVarC = workDatabase.s().c(generationalId);
                    if (hVarC != null) {
                        iIntValue = hVarC.f8431c;
                    } else {
                        androidx.work.b bVar = c10.f4882b;
                        bVar.getClass();
                        final int i10 = bVar.f16050g;
                        Object objN = hVar.f8759a.n(new Callable() { // from class: W1.g
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                h this$0 = hVar;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                WorkDatabase workDatabase2 = this$0.f8759a;
                                Long lA = workDatabase2.r().a("next_job_scheduler_id");
                                int i11 = 0;
                                int iLongValue = lA != null ? (int) lA.longValue() : 0;
                                workDatabase2.r().b(new V1.d("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                                if (iLongValue < 0 || iLongValue > i10) {
                                    this$0.f8759a.r().b(new V1.d("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i11 = iLongValue;
                                }
                                return Integer.valueOf(i11);
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(objN, "workDatabase.runInTransa…            id\n        })");
                        iIntValue = ((Number) objN).intValue();
                    }
                    if (hVarC == null) {
                        Intrinsics.checkNotNullParameter(generationalId, "generationalId");
                        c10.f4883c.s().b(new V1.h(generationalId.f8436a, generationalId.f8437b, iIntValue));
                    }
                    g(rVar, iIntValue);
                    workDatabase.o();
                }
                workDatabase.f();
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        }
    }

    public final void g(@NonNull r rVar, int i10) {
        int i11;
        JobScheduler jobScheduler = this.f6108b;
        a aVar = this.f6110d;
        aVar.getClass();
        c cVar = rVar.f8458j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = rVar.f8449a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", rVar.f8468t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", rVar.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i10, aVar.f6104a).setRequiresCharging(cVar.f16062b);
        boolean z10 = cVar.f16063c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z10).setExtras(persistableBundle);
        int i12 = Build.VERSION.SDK_INT;
        NetworkType networkType = cVar.f16061a;
        if (i12 < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            int i13 = a.C0089a.f6105a[networkType.ordinal()];
            if (i13 != 1) {
                i11 = 2;
                if (i13 == 2) {
                    i11 = 1;
                } else if (i13 != 3) {
                    i11 = 4;
                    if (i13 == 4) {
                        i11 = 3;
                    } else if (i13 != 5) {
                        l.e().a(a.f6103b, "API version too low. Cannot convert network type value " + networkType);
                        i11 = 1;
                    }
                }
            } else {
                i11 = 0;
            }
            extras.setRequiredNetworkType(i11);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z10) {
            extras.setBackoffCriteria(rVar.f8461m, rVar.f8460l == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(rVar.a() - System.currentTimeMillis(), 0L);
        if (i12 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!rVar.f8465q) {
            extras.setImportantWhileForeground(true);
        }
        Set<c.C0203c> set = cVar.f16068h;
        if (!set.isEmpty()) {
            for (c.C0203c c0203c : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c0203c.f16077a, c0203c.f16078b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(cVar.f16066f);
            extras.setTriggerContentMaxDelay(cVar.f16067g);
        }
        extras.setPersisted(false);
        int i14 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(cVar.f16064d);
        extras.setRequiresStorageNotLow(cVar.f16065e);
        boolean z11 = rVar.f8459k > 0;
        boolean z12 = jMax > 0;
        if (i14 >= 31 && rVar.f8465q && !z11 && !z12) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        String str2 = f6106e;
        l.e().a(str2, "Scheduling work ID " + str + "Job ID " + i10);
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                l.e().h(str2, "Unable to schedule work ID " + str);
                if (rVar.f8465q && rVar.f8466r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    rVar.f8465q = false;
                    l.e().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    g(rVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            ArrayList arrayListD = d(this.f6107a, jobScheduler);
            int size = arrayListD != null ? arrayListD.size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            C c10 = this.f6109c;
            String str3 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(c10.f4883c.v().i().size()), Integer.valueOf(c10.f4882b.f16051h));
            l.e().c(str2, str3);
            IllegalStateException illegalStateException = new IllegalStateException(str3, e10);
            c10.f4882b.getClass();
            throw illegalStateException;
        } catch (Throwable th) {
            l.e().d(str2, "Unable to schedule " + rVar, th);
        }
    }
}
