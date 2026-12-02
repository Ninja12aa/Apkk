package m5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends n {

    /* renamed from: d, reason: collision with root package name */
    public final JobInfo f11793d;

    /* renamed from: e, reason: collision with root package name */
    public final JobScheduler f11794e;

    public m(Context context, ComponentName componentName, int i6) {
        super(componentName);
        b(i6);
        this.f11793d = new JobInfo.Builder(i6, componentName).setOverrideDeadline(0L).build();
        this.f11794e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // m5.n
    public final void a(Intent intent) {
        this.f11794e.enqueue(this.f11793d, new JobWorkItem(intent));
    }
}
