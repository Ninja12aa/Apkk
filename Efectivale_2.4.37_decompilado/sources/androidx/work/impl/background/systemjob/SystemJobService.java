package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RequiresApi
@RestrictTo
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements ExecutionListener {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5053f = i.f("SystemJobService");

    /* renamed from: b, reason: collision with root package name */
    private g f5054b;

    /* renamed from: e, reason: collision with root package name */
    private final Map f5055e = new HashMap();

    private static String a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        JobParameters jobParameters;
        i.c().a(f5053f, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f5055e) {
            jobParameters = (JobParameters) this.f5055e.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z6);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            g m6 = g.m(getApplicationContext());
            this.f5054b = m6;
            m6.o().c(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                i.c().h(f5053f, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        g gVar = this.f5054b;
        if (gVar != null) {
            gVar.o().i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        if (this.f5054b == null) {
            i.c().a(f5053f, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String a7 = a(jobParameters);
        if (TextUtils.isEmpty(a7)) {
            i.c().b(f5053f, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f5055e) {
            try {
                if (this.f5055e.containsKey(a7)) {
                    i.c().a(f5053f, String.format("Job is already being executed by SystemJobService: %s", a7), new Throwable[0]);
                    return false;
                }
                i.c().a(f5053f, String.format("onStartJob for %s", a7), new Throwable[0]);
                this.f5055e.put(a7, jobParameters);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 24) {
                    aVar = new WorkerParameters.a();
                    if (jobParameters.getTriggeredContentUris() != null) {
                        aVar.f4947b = Arrays.asList(jobParameters.getTriggeredContentUris());
                    }
                    if (jobParameters.getTriggeredContentAuthorities() != null) {
                        aVar.f4946a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                    }
                    if (i6 >= 28) {
                        aVar.f4948c = jobParameters.getNetwork();
                    }
                } else {
                    aVar = null;
                }
                this.f5054b.x(a7, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f5054b == null) {
            i.c().a(f5053f, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String a7 = a(jobParameters);
        if (TextUtils.isEmpty(a7)) {
            i.c().b(f5053f, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        i.c().a(f5053f, String.format("onStopJob for %s", a7), new Throwable[0]);
        synchronized (this.f5055e) {
            this.f5055e.remove(a7);
        }
        this.f5054b.z(a7);
        return !this.f5054b.o().f(a7);
    }
}
