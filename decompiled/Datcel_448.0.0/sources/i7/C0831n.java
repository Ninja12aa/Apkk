package i7;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* renamed from: i7.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0831n extends AbstractC0832o {

    /* renamed from: d, reason: collision with root package name */
    public final JobInfo f12637d;

    /* renamed from: e, reason: collision with root package name */
    public final JobScheduler f12638e;

    public C0831n(Context context, ComponentName componentName, int i9) {
        super(componentName);
        b(i9);
        this.f12637d = new JobInfo.Builder(i9, componentName).setOverrideDeadline(0L).build();
        this.f12638e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // i7.AbstractC0832o
    public final void a(Intent intent) {
        this.f12638e.enqueue(this.f12637d, f8.a.c(intent));
    }
}
