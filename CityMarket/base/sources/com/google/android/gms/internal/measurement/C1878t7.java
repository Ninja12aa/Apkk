package com.google.android.gms.internal.measurement;

import S5.AbstractC1174s;
import S5.C1178s3;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1878t7 extends S5.Z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlarmManager f18391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1861s7 f18392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f18393f;

    public C1878t7(S5.p6 p6Var) {
        super(p6Var);
        this.f18391d = (AlarmManager) this.f7124a.f7575a.getSystemService("alarm");
    }

    @Override // S5.Z5
    public final void k() {
        C1178s3 c1178s3 = this.f7124a;
        AlarmManager alarmManager = this.f18391d;
        if (alarmManager != null) {
            Context context = c1178s3.f7575a;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i10 = C1623e5.f17977a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        JobScheduler jobScheduler = (JobScheduler) c1178s3.f7575a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(n());
        }
    }

    public final AbstractC1174s l() {
        if (this.f18392e == null) {
            this.f18392e = new C1861s7(this, this.f7088b.f7517m);
        }
        return this.f18392e;
    }

    public final void m() {
        i();
        C1178s3 c1178s3 = this.f7124a;
        S5.N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7003n.a("Unscheduling upload");
        AlarmManager alarmManager = this.f18391d;
        if (alarmManager != null) {
            Context context = c1178s3.f7575a;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i10 = C1623e5.f17977a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        l().d();
        JobScheduler jobScheduler = (JobScheduler) c1178s3.f7575a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(n());
        }
    }

    public final int n() {
        if (this.f18393f == null) {
            this.f18393f = Integer.valueOf("measurement".concat(String.valueOf(this.f7124a.f7575a.getPackageName())).hashCode());
        }
        return this.f18393f.intValue();
    }
}
