package g3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;

/* loaded from: classes.dex */
public final class Y0 extends I {

    /* renamed from: U, reason: collision with root package name */
    public JobScheduler f9409U;

    @Override // g3.I
    public final boolean F() {
        return true;
    }

    public final void G(long j) {
        D();
        C();
        JobScheduler jobScheduler = this.f9409U;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(c1396q0.f9708S.getPackageName())).hashCode()) != null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        int H5 = H();
        if (H5 != 2) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9403f0.b(android.support.v4.media.session.a.w(H5), "[sgtm] Not eligible for Scion upload");
            return;
        }
        X x8 = c1396q0.f9713X;
        C1396q0.i(x8);
        x8.f9403f0.b(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo build = new JobInfo.Builder("measurement-client".concat(String.valueOf(c1396q0.f9708S.getPackageName())).hashCode(), new ComponentName(c1396q0.f9708S, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.f9409U;
        F2.C.h(jobScheduler2);
        int schedule = jobScheduler2.schedule(build);
        X x9 = c1396q0.f9713X;
        C1396q0.i(x9);
        x9.f9403f0.b(schedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int H() {
        D();
        C();
        if (this.f9409U == null) {
            return 7;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        Boolean P5 = c1396q0.f9711V.P("google_analytics_sgtm_upload_enabled");
        if (!(P5 == null ? false : P5.booleanValue())) {
            return 8;
        }
        if (c1396q0.q().f9256b0 < 119000) {
            return 6;
        }
        if (T1.X(c1396q0.f9708S)) {
            return !c1396q0.m().J() ? 5 : 2;
        }
        return 3;
    }
}
