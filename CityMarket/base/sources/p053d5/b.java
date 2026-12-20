package p053d5;

import X4.n;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.zip.Adler32;
import p069e5.d;
import p116h5.a;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f26455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SchedulerConfig f26456c;

    public b(Context context, d dVar, SchedulerConfig schedulerConfig) {
        this.f26454a = context;
        this.f26455b = dVar;
        this.f26456c = schedulerConfig;
    }

    @Override // p053d5.h
    public final void a(n nVar, int i10, boolean z10) {
        Context context = this.f26454a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(nVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(a.a(nVar.d())).array());
        if (nVar.c() != null) {
            adler32.update(nVar.c());
        }
        int value = (int) adler32.getValue();
        if (!z10) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i11 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i11 < i10) {
                        break;
                    }
                    p021b5.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", nVar);
                    return;
                }
            }
        }
        d dVar = this.f26455b;
        long jO0 = dVar.O0(nVar);
        boolean z11 = z10 && dVar.z0(nVar);
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        Priority priorityD = nVar.d();
        SchedulerConfig schedulerConfig = this.f26456c;
        builder.setMinimumLatency(schedulerConfig.b(priorityD, jO0, i10, z11));
        Set<SchedulerConfig.Flag> setB = schedulerConfig.c().get(priorityD).b();
        if (setB.contains(SchedulerConfig.Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (setB.contains(SchedulerConfig.Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (setB.contains(SchedulerConfig.Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", nVar.b());
        persistableBundle.putInt("priority", a.a(nVar.d()));
        if (nVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(nVar.c(), 0));
        }
        builder.setExtras(persistableBundle);
        p021b5.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", nVar, Integer.valueOf(value), Long.valueOf(this.f26456c.b(nVar.d(), jO0, i10, z11)), Long.valueOf(jO0), Integer.valueOf(i10));
        jobScheduler.schedule(builder.build());
    }

    @Override // p053d5.h
    public final void b(n nVar, int i10) {
        a(nVar, i10, false);
    }
}
