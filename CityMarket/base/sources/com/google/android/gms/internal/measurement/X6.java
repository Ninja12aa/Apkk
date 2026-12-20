package com.google.android.gms.internal.measurement;

import S5.C1133m;
import S5.C1178s3;
import S5.C1198v2;
import S5.RunnableC1084f5;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y6 f17822c;

    public X6(Y6 y10, long j10, long j11) {
        Objects.requireNonNull(y10);
        this.f17822c = y10;
        this.f17820a = j10;
        this.f17821b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17822c.e().q(new Runnable() { // from class: com.google.android.gms.internal.measurement.W6
            /* JADX WARN: Code duplicated, block: B:9:0x007a  */
            @Override // java.lang.Runnable
            public final void run() {
                X6 x10 = this.f17796a;
                Y6 y10 = x10.f17822c;
                y10.g();
                C1178s3 c1178s3 = y10.f7124a;
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7002m.a("Application going to the background");
                C1743l7 c1743l7 = c1178s3.f7582h;
                C1178s3.l(c1743l7);
                c1743l7.g();
                c1743l7.f18136d = true;
                C1133m c1133m = c1178s3.f7578d;
                if (!c1133m.u()) {
                    C1178s3.l(c1743l7);
                    long j10 = x10.f17821b;
                    C1557a7 c1557a7 = c1743l7.f18138f;
                    c1557a7.h(j10, false, false);
                    C1178s3.l(c1743l7);
                    c1557a7.f17878d.d();
                }
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f7001l.b(Long.valueOf(x10.f17820a), "Application backgrounded at: timestamp_millis");
                S5.R4 r10 = c1178s3.f7587m;
                C1178s3.l(r10);
                r10.g();
                r10.h();
                C1178s3 c1178s4 = r10.f7124a;
                S5.H5 h5Q = c1178s4.q();
                h5Q.g();
                h5Q.h();
                if (h5Q.n()) {
                    S5.z6 z6Var = h5Q.f7124a.f7583i;
                    C1178s3.k(z6Var);
                    if (z6Var.U() >= 242600) {
                        S5.H5 h5Q2 = c1178s4.q();
                        h5Q2.g();
                        h5Q2.h();
                        h5Q2.v(new RunnableC1084f5(h5Q2, h5Q2.x(true)));
                    }
                } else {
                    S5.H5 h5Q3 = c1178s4.q();
                    h5Q3.g();
                    h5Q3.h();
                    h5Q3.v(new RunnableC1084f5(h5Q3, h5Q3.x(true)));
                }
                zzkp zzkpVarN = c1178s3.t().n();
                zzkp zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
                if (zzkpVarN == zzkpVar) {
                    S5.z6 z6Var2 = c1178s3.f7583i;
                    C1178s3.k(z6Var2);
                    Context context = c1178s3.f7575a;
                    long jN = z6Var2.O(context.getPackageName(), c1133m.f7438c) ? 10000L : c1133m.n(context.getPackageName(), C1198v2.f7676H);
                    C1844r7 c1844r7T = c1178s3.t();
                    c1844r7T.h();
                    c1844r7T.g();
                    zzkp zzkpVarN2 = c1844r7T.n();
                    C1178s3 c1178s5 = c1844r7T.f7124a;
                    if (zzkpVarN2 != zzkpVar) {
                        S5.N2 n12 = c1178s5.f7580f;
                        C1178s3.m(n12);
                        n12.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                        return;
                    }
                    JobScheduler jobScheduler = c1844r7T.f18303c;
                    if (jobScheduler != null && jobScheduler.getPendingJob(c1844r7T.m() + 1) != null) {
                        S5.N2 n13 = c1178s5.f7580f;
                        C1178s3.m(n13);
                        n13.f7003n.a("[sgtm] There's a pending background upload job, override it.");
                    }
                    S5.N2 n14 = c1178s5.f7580f;
                    C1178s3.m(n14);
                    n14.f7003n.c(Long.valueOf(jN), Integer.valueOf(c1844r7T.m() + 1), "[sgtm] Scheduling background upload: delay millis, jobId");
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                    JobInfo jobInfoBuild = new JobInfo.Builder(c1844r7T.m() + 1, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(jN).setExtras(persistableBundle).build();
                    JobScheduler jobScheduler2 = c1844r7T.f18303c;
                    C3247p.h(jobScheduler2);
                    int iSchedule = jobScheduler2.schedule(jobInfoBuild);
                    S5.N2 n15 = c1178s5.f7580f;
                    C1178s3.m(n15);
                    n15.f7003n.b(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Background upload job scheduled with result");
                }
            }
        });
    }
}
