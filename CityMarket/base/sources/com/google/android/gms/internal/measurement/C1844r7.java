package com.google.android.gms.internal.measurement;

import S5.AbstractC1174s;
import S5.C1133m;
import S5.C1178s3;
import S5.C1198v2;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1844r7 extends S5.G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobScheduler f18303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1811p7 f18304d;

    public C1844r7(C1178s3 c1178s3) {
        super(c1178s3);
    }

    @Override // S5.G1
    public final boolean j() {
        return true;
    }

    public final AbstractC1174s k() {
        if (this.f18304d == null) {
            this.f18304d = new C1811p7(this, this.f7124a);
        }
        return this.f18304d;
    }

    public final void l(long j10) {
        h();
        g();
        C1178s3 c1178s3 = this.f7124a;
        boolean zQ = c1178s3.f7578d.q(null, C1198v2.f7684L);
        Context context = c1178s3.f7575a;
        S5.N2 n10 = c1178s3.f7580f;
        if (!zQ) {
            JobScheduler jobScheduler = this.f18303c;
            if (jobScheduler != null && jobScheduler.getPendingJob(m()) != null) {
                C1178s3.m(n10);
                n10.f7003n.a("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
            zzkp zzkpVarN = n();
            if (zzkpVarN != zzkp.CLIENT_UPLOAD_ELIGIBLE) {
                C1178s3.m(n10);
                n10.f7003n.b(zzkpVarN.name(), "[sgtm] Not eligible for Scion upload");
                return;
            }
            if (c1178s3.f7578d.q(null, C1198v2.f7682K) && j10 < C1133m.j() && !k().c()) {
                k().b(j10);
            }
            C1178s3.m(n10);
            Long lValueOf = Long.valueOf(j10);
            Integer numValueOf = Integer.valueOf(m());
            S5.L2 l9 = n10.f7003n;
            l9.c(lValueOf, numValueOf, "[sgtm] Scheduling Scion upload: delay millis, jobId");
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
            JobInfo jobInfoBuild = new JobInfo.Builder(m(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 + j10).setExtras(persistableBundle).build();
            JobScheduler jobScheduler2 = this.f18303c;
            C3247p.h(jobScheduler2);
            int iSchedule = jobScheduler2.schedule(jobInfoBuild);
            C1178s3.m(n10);
            l9.b(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
            return;
        }
        h();
        g();
        zzkp zzkpVarN2 = n();
        if (zzkpVarN2 != zzkp.CLIENT_UPLOAD_ELIGIBLE) {
            C1178s3.m(n10);
            n10.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
            return;
        }
        if (j10 < C1133m.j() && !k().c()) {
            S5.W4 w10 = c1178s3.f7589o;
            C1178s3.m(w10);
            if (w10.k()) {
                k().b(j10);
            }
        }
        JobScheduler jobScheduler3 = this.f18303c;
        if (jobScheduler3 != null && jobScheduler3.getPendingJob(m()) != null) {
            C1178s3.m(n10);
            n10.f7003n.a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        C1178s3.m(n10);
        Long lValueOf2 = Long.valueOf(j10);
        Integer numValueOf2 = Integer.valueOf(m());
        S5.L2 l10 = n10.f7003n;
        l10.c(lValueOf2, numValueOf2, "[sgtm] Scheduling Scion upload: delay millis, jobId");
        PersistableBundle persistableBundle2 = new PersistableBundle();
        persistableBundle2.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild2 = new JobInfo.Builder(m(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 + j10).setExtras(persistableBundle2).build();
        JobScheduler jobScheduler4 = this.f18303c;
        C3247p.h(jobScheduler4);
        int iSchedule2 = jobScheduler4.schedule(jobInfoBuild2);
        C1178s3.m(n10);
        l10.b(iSchedule2 == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int m() {
        return "measurement-client".concat(String.valueOf(this.f7124a.f7575a.getPackageName())).hashCode();
    }

    public final zzkp n() {
        h();
        g();
        if (this.f18303c == null) {
            return zzkp.MISSING_JOB_SCHEDULER;
        }
        C1178s3 c1178s3 = this.f7124a;
        Boolean boolS = c1178s3.f7578d.s("google_analytics_sgtm_upload_enabled");
        if (!(boolS == null ? false : boolS.booleanValue())) {
            return zzkp.NOT_ENABLED_IN_MANIFEST;
        }
        if (c1178s3.s().f6796j < 119000) {
            return zzkp.SDK_TOO_OLD;
        }
        if (S5.z6.D(c1178s3.f7575a)) {
            return !c1178s3.q().n() ? zzkp.NON_PLAY_MODE : zzkp.CLIENT_UPLOAD_ELIGIBLE;
        }
        return zzkp.MEASUREMENT_SERVICE_NOT_ENABLED;
    }
}
