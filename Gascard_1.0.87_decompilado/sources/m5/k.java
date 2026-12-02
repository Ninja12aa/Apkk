package m5;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: a, reason: collision with root package name */
    public final JobWorkItem f11788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11789b;

    public k(l lVar, JobWorkItem jobWorkItem) {
        this.f11789b = lVar;
        this.f11788a = jobWorkItem;
    }

    @Override // m5.j
    public final void a() {
        synchronized (this.f11789b.f11791b) {
            JobParameters jobParameters = this.f11789b.f11792c;
            if (jobParameters != null) {
                try {
                    jobParameters.completeWork(this.f11788a);
                } catch (IllegalArgumentException e5) {
                    Log.e("JobServiceEngineImpl", "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!", e5);
                } catch (SecurityException e6) {
                    Log.e("JobServiceEngineImpl", "SecurityException: Failed to run mParams.completeWork(mJobWork)!", e6);
                }
            }
        }
    }

    @Override // m5.j
    public final Intent getIntent() {
        return this.f11788a.getIntent();
    }
}
