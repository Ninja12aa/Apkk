package g3;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.R2;

/* loaded from: classes.dex */
public final class B1 extends G1 {

    /* renamed from: V, reason: collision with root package name */
    public final AlarmManager f9000V;

    /* renamed from: W, reason: collision with root package name */
    public C1408u1 f9001W;

    /* renamed from: X, reason: collision with root package name */
    public Integer f9002X;

    public B1(N1 n12) {
        super(n12);
        this.f9000V = (AlarmManager) ((C1396q0) this.f2277S).f9708S.getSystemService("alarm");
    }

    @Override // g3.G1
    public final void F() {
        AlarmManager alarmManager = this.f9000V;
        if (alarmManager != null) {
            Context context = ((C1396q0) this.f2277S).f9708S;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), R2.f7108a));
        }
        I();
    }

    public final AbstractC1386n G() {
        if (this.f9001W == null) {
            this.f9001W = new C1408u1(this, this.f9019T.f9229d0);
        }
        return this.f9001W;
    }

    public final void H() {
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9403f0.a("Unscheduling upload");
        AlarmManager alarmManager = this.f9000V;
        if (alarmManager != null) {
            Context context = c1396q0.f9708S;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), R2.f7108a));
        }
        G().c();
        I();
    }

    public final void I() {
        JobScheduler jobScheduler = (JobScheduler) ((C1396q0) this.f2277S).f9708S.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(J());
        }
    }

    public final int J() {
        if (this.f9002X == null) {
            this.f9002X = Integer.valueOf("measurement".concat(String.valueOf(((C1396q0) this.f2277S).f9708S.getPackageName())).hashCode());
        }
        return this.f9002X.intValue();
    }
}
