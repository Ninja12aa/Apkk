package androidx.work.impl.background.systemjob;

import N1.C;
import N1.InterfaceC0917e;
import N1.u;
import N1.v;
import V1.k;
import W1.p;
import W1.q;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.l;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC0917e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f16106d = l.g("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f16107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16108b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f16109c = new v();

    public static class a {
        private a() {
        }

        public static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        public static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    public static class b {
        private b() {
        }

        public static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    public static k a(@NonNull JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull k kVar, boolean z10) {
        JobParameters jobParameters;
        l.e().a(f16106d, kVar.f8436a + " executed on JobScheduler");
        synchronized (this.f16108b) {
            jobParameters = (JobParameters) this.f16108b.remove(kVar);
        }
        this.f16109c.b(kVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C cB = C.b(getApplicationContext());
            this.f16107a = cB;
            cB.f4886f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            l.e().h(f16106d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C c10 = this.f16107a;
        if (c10 != null) {
            c10.f4886f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NonNull JobParameters jobParameters) {
        if (this.f16107a == null) {
            l.e().a(f16106d, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        k kVarA = a(jobParameters);
        if (kVarA == null) {
            l.e().c(f16106d, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f16108b) {
            try {
                if (this.f16108b.containsKey(kVarA)) {
                    l.e().a(f16106d, "Job is already being executed by SystemJobService: " + kVarA);
                    return false;
                }
                l.e().a(f16106d, "onStartJob for " + kVarA);
                this.f16108b.put(kVarA, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (a.b(jobParameters) != null) {
                    aVar.f16040b = Arrays.asList(a.b(jobParameters));
                }
                if (a.a(jobParameters) != null) {
                    aVar.f16039a = Arrays.asList(a.a(jobParameters));
                }
                if (i10 >= 28) {
                    aVar.f16041c = b.a(jobParameters);
                }
                C c10 = this.f16107a;
                c10.f4884d.a(new p(c10, this.f16109c.d(kVarA), aVar));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(@NonNull JobParameters jobParameters) {
        boolean zContains;
        if (this.f16107a == null) {
            l.e().a(f16106d, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        k kVarA = a(jobParameters);
        if (kVarA == null) {
            l.e().c(f16106d, "WorkSpec id not found!");
            return false;
        }
        l.e().a(f16106d, "onStopJob for " + kVarA);
        synchronized (this.f16108b) {
            this.f16108b.remove(kVarA);
        }
        u uVarB = this.f16109c.b(kVarA);
        if (uVarB != null) {
            C c10 = this.f16107a;
            c10.f4884d.a(new q(c10, uVarB, false));
        }
        N1.q qVar = this.f16107a.f4886f;
        String str = kVarA.f8436a;
        synchronized (qVar.f4953l) {
            zContains = qVar.f4951j.contains(str);
        }
        return !zContains;
    }
}
