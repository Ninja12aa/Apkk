package m5;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.os.IBinder;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends JobServiceEngine {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.plugins.firebase.messaging.a f11790a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11791b;

    /* renamed from: c, reason: collision with root package name */
    public JobParameters f11792c;

    public l(io.flutter.plugins.firebase.messaging.a aVar) {
        super(aVar);
        this.f11791b = new Object();
        this.f11790a = aVar;
    }

    public final IBinder a() {
        return getBinder();
    }

    public final k b() {
        synchronized (this.f11791b) {
            JobParameters jobParameters = this.f11792c;
            if (jobParameters == null) {
                return null;
            }
            try {
                JobWorkItem dequeueWork = jobParameters.dequeueWork();
                if (dequeueWork != null) {
                    dequeueWork.getIntent().setExtrasClassLoader(this.f11790a.getClassLoader());
                    return new k(this, dequeueWork);
                }
            } catch (SecurityException e5) {
                Log.e("JobServiceEngineImpl", "Failed to run mParams.dequeueWork()!", e5);
            }
            return null;
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f11792c = jobParameters;
        this.f11790a.a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        e3.m mVar = this.f11790a.f8003M;
        if (mVar != null) {
            ((io.flutter.plugins.firebase.messaging.a) mVar.f7336L).c();
        }
        synchronized (this.f11791b) {
            this.f11792c = null;
        }
        return true;
    }
}
