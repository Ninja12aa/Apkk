package i7;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.util.Log;

/* renamed from: i7.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0829l implements InterfaceC0828k {

    /* renamed from: a, reason: collision with root package name */
    public final JobWorkItem f12632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JobServiceEngineC0830m f12633b;

    public C0829l(JobServiceEngineC0830m jobServiceEngineC0830m, JobWorkItem jobWorkItem) {
        this.f12633b = jobServiceEngineC0830m;
        this.f12632a = jobWorkItem;
    }

    @Override // i7.InterfaceC0828k
    public final void a() {
        synchronized (this.f12633b.f12635b) {
            JobParameters jobParameters = this.f12633b.f12636c;
            if (jobParameters != null) {
                try {
                    jobParameters.completeWork(this.f12632a);
                } catch (IllegalArgumentException e9) {
                    Log.e("JobServiceEngineImpl", "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!", e9);
                } catch (SecurityException e10) {
                    Log.e("JobServiceEngineImpl", "SecurityException: Failed to run mParams.completeWork(mJobWork)!", e10);
                }
            }
        }
    }

    @Override // i7.InterfaceC0828k
    public final Intent getIntent() {
        Intent intent;
        intent = this.f12632a.getIntent();
        return intent;
    }
}
