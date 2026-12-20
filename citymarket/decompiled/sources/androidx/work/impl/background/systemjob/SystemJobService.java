package androidx.work.impl.background.systemjob;

import a1.b;
import a1.j;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import androidx.work.l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements b {

    /* renamed from: c, reason: collision with root package name */
    private static final String f5105c = l.f("SystemJobService");

    /* renamed from: a, reason: collision with root package name */
    private j f5106a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f5107b = new HashMap();

    private static String a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        JobParameters jobParameters;
        l.c().a(f5105c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f5107b) {
            jobParameters = (JobParameters) this.f5107b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            j m10 = j.m(getApplicationContext());
            this.f5106a = m10;
            m10.o().d(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            l.c().h(f5105c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        j jVar = this.f5106a;
        if (jVar != null) {
            jVar.o().i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        Uri[] triggeredContentUris;
        String[] triggeredContentAuthorities;
        Network network;
        String[] triggeredContentAuthorities2;
        Uri[] triggeredContentUris2;
        if (this.f5106a == null) {
            l.c().a(f5105c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String a10 = a(jobParameters);
        if (TextUtils.isEmpty(a10)) {
            l.c().b(f5105c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f5107b) {
            try {
                if (this.f5107b.containsKey(a10)) {
                    l.c().a(f5105c, String.format("Job is already being executed by SystemJobService: %s", a10), new Throwable[0]);
                    return false;
                }
                l.c().a(f5105c, String.format("onStartJob for %s", a10), new Throwable[0]);
                this.f5107b.put(a10, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 24) {
                    aVar = new WorkerParameters.a();
                    triggeredContentUris = jobParameters.getTriggeredContentUris();
                    if (triggeredContentUris != null) {
                        triggeredContentUris2 = jobParameters.getTriggeredContentUris();
                        aVar.f4977b = Arrays.asList(triggeredContentUris2);
                    }
                    triggeredContentAuthorities = jobParameters.getTriggeredContentAuthorities();
                    if (triggeredContentAuthorities != null) {
                        triggeredContentAuthorities2 = jobParameters.getTriggeredContentAuthorities();
                        aVar.f4976a = Arrays.asList(triggeredContentAuthorities2);
                    }
                    if (i10 >= 28) {
                        network = jobParameters.getNetwork();
                        aVar.f4978c = network;
                    }
                } else {
                    aVar = null;
                }
                this.f5106a.x(a10, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f5106a == null) {
            l.c().a(f5105c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String a10 = a(jobParameters);
        if (TextUtils.isEmpty(a10)) {
            l.c().b(f5105c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        l.c().a(f5105c, String.format("onStopJob for %s", a10), new Throwable[0]);
        synchronized (this.f5107b) {
            this.f5107b.remove(a10);
        }
        this.f5106a.z(a10);
        return !this.f5106a.o().f(a10);
    }
}
