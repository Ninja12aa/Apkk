package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements WorkScheduler {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6830a;

    /* renamed from: b, reason: collision with root package name */
    private final EventStore f6831b;

    /* renamed from: c, reason: collision with root package name */
    private final f f6832c;

    public d(Context context, EventStore eventStore, f fVar) {
        this.f6830a = context;
        this.f6831b = eventStore;
        this.f6832c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i6, int i7) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i8 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i6) {
                if (i8 >= i7) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void a(com.google.android.datatransport.runtime.k kVar, int i6) {
        b(kVar, i6, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void b(com.google.android.datatransport.runtime.k kVar, int i6, boolean z6) {
        ComponentName componentName = new ComponentName(this.f6830a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f6830a.getSystemService("jobscheduler");
        int c7 = c(kVar);
        if (!z6 && d(jobScheduler, c7, i6)) {
            f1.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", kVar);
            return;
        }
        long h02 = this.f6831b.h0(kVar);
        JobInfo.Builder c8 = this.f6832c.c(new JobInfo.Builder(c7, componentName), kVar.d(), h02, i6);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i6);
        persistableBundle.putString("backendName", kVar.b());
        persistableBundle.putInt("priority", k1.a.a(kVar.d()));
        if (kVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(kVar.c(), 0));
        }
        c8.setExtras(persistableBundle);
        f1.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", kVar, Integer.valueOf(c7), Long.valueOf(this.f6832c.g(kVar.d(), h02, i6)), Long.valueOf(h02), Integer.valueOf(i6));
        jobScheduler.schedule(c8.build());
    }

    int c(com.google.android.datatransport.runtime.k kVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f6830a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(kVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(k1.a.a(kVar.d())).array());
        if (kVar.c() != null) {
            adler32.update(kVar.c());
        }
        return (int) adler32.getValue();
    }
}
