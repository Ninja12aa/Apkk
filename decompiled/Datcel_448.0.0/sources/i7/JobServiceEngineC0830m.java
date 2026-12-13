package i7;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;

/* renamed from: i7.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class JobServiceEngineC0830m extends JobServiceEngine {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.plugins.firebase.messaging.a f12634a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12635b;

    /* renamed from: c, reason: collision with root package name */
    public JobParameters f12636c;

    public JobServiceEngineC0830m(io.flutter.plugins.firebase.messaging.a aVar) {
        super(aVar);
        this.f12635b = new Object();
        this.f12634a = aVar;
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f12636c = jobParameters;
        this.f12634a.a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        s3.k kVar = this.f12634a.f12872c;
        if (kVar != null) {
            ((io.flutter.plugins.firebase.messaging.a) kVar.f16023d).c();
        }
        synchronized (this.f12635b) {
            this.f12636c = null;
        }
        return true;
    }
}
