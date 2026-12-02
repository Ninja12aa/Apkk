package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.zzbs;
import com.google.android.gms.internal.measurement.zzbt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g9 extends i9 {

    /* renamed from: d, reason: collision with root package name */
    private final AlarmManager f8291d;

    /* renamed from: e, reason: collision with root package name */
    private o f8292e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f8293f;

    /* JADX INFO: Access modifiers changed from: protected */
    public g9(u9 u9Var) {
        super(u9Var);
        this.f8291d = (AlarmManager) this.f8546a.f().getSystemService("alarm");
    }

    private final int o() {
        if (this.f8293f == null) {
            this.f8293f = Integer.valueOf("measurement".concat(String.valueOf(this.f8546a.f().getPackageName())).hashCode());
        }
        return this.f8293f.intValue();
    }

    private final PendingIntent p() {
        Context f6 = this.f8546a.f();
        return PendingIntent.getBroadcast(f6, 0, new Intent().setClassName(f6, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzbs.zza);
    }

    private final o q() {
        if (this.f8292e == null) {
            this.f8292e = new f9(this, this.f8317b.c0());
        }
        return this.f8292e;
    }

    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.f8546a.f().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        AlarmManager alarmManager = this.f8291d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT >= 24) {
            r();
            return false;
        }
        return false;
    }

    public final void m() {
        i();
        this.f8546a.b().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.f8291d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j6) {
        i();
        this.f8546a.d();
        Context f6 = this.f8546a.f();
        if (!ba.Y(f6)) {
            this.f8546a.b().q().a("Receiver not registered/enabled");
        }
        if (!ba.Z(f6, false)) {
            this.f8546a.b().q().a("Service not registered/enabled");
        }
        m();
        this.f8546a.b().v().b("Scheduling upload, millis", Long.valueOf(j6));
        long b7 = this.f8546a.c().b() + j6;
        this.f8546a.z();
        if (j6 < Math.max(0L, ((Long) b3.f8110y.a(null)).longValue()) && !q().e()) {
            q().d(j6);
        }
        this.f8546a.d();
        if (Build.VERSION.SDK_INT >= 24) {
            Context f7 = this.f8546a.f();
            ComponentName componentName = new ComponentName(f7, "com.google.android.gms.measurement.AppMeasurementJobService");
            int o6 = o();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
            zzbt.zza(f7, new JobInfo.Builder(o6, componentName).setMinimumLatency(j6).setOverrideDeadline(j6 + j6).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
            return;
        }
        AlarmManager alarmManager = this.f8291d;
        if (alarmManager != null) {
            this.f8546a.z();
            alarmManager.setInexactRepeating(2, b7, Math.max(((Long) b3.f8100t.a(null)).longValue(), j6), p());
        }
    }
}
