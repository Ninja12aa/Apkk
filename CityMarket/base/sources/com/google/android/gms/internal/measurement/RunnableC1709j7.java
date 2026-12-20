package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import S5.C1198v2;
import S5.RunnableC1092g5;
import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1709j7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1743l7 f18092b;

    public RunnableC1709j7(C1743l7 c1743l7, long j10) {
        this.f18091a = j10;
        Objects.requireNonNull(c1743l7);
        this.f18092b = c1743l7;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x009a  */
    @Override // java.lang.Runnable
    public final void run() {
        C1743l7 c1743l7 = this.f18092b;
        c1743l7.g();
        c1743l7.k();
        C1178s3 c1178s3 = c1743l7.f7124a;
        S5.N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        long j10 = this.f18091a;
        n10.f7003n.b(Long.valueOf(j10), "Activity resumed, time");
        if (c1178s3.f7578d.u() || c1743l7.f18136d) {
            C1557a7 c1557a7 = c1743l7.f18138f;
            c1557a7.g();
            c1557a7.f17878d.d();
            c1557a7.f17876b = j10;
            c1557a7.f17877c = j10;
        }
        Y6 y10 = c1743l7.f18139g;
        y10.g();
        X6 x10 = y10.f17836b;
        C1178s3 c1178s4 = y10.f7124a;
        if (x10 != null) {
            C1743l7 c1743l8 = c1178s4.f7582h;
            C1178s3.l(c1743l8);
            c1743l8.g();
            c1743l8.k();
            c1743l8.f18135c.removeCallbacks(y10.f17836b);
        }
        C1743l7 c1743l9 = c1178s4.f7582h;
        C1178s3.l(c1743l9);
        c1743l9.g();
        c1743l9.f18136d = false;
        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
            S5.R4 r10 = c1178s4.f7587m;
            C1178s3.l(r10);
            r10.g();
            r10.h();
            C1178s3 c1178s5 = r10.f7124a;
            S5.H5 h5Q = c1178s5.q();
            h5Q.g();
            h5Q.h();
            if (h5Q.n()) {
                S5.z6 z6Var = h5Q.f7124a.f7583i;
                C1178s3.k(z6Var);
                if (z6Var.U() >= 262300) {
                    S5.H5 h5Q2 = c1178s5.q();
                    h5Q2.g();
                    h5Q2.h();
                    h5Q2.v(new RunnableC1092g5(h5Q2, h5Q2.x(true)));
                }
            } else {
                S5.H5 h5Q3 = c1178s5.q();
                h5Q3.g();
                h5Q3.h();
                h5Q3.v(new RunnableC1092g5(h5Q3, h5Q3.x(true)));
            }
        }
        C1760m7 c1760m7 = c1743l7.f18137e;
        c1760m7.g();
        C1178s3 c1178s6 = c1760m7.f7124a;
        if (c1178s6.g()) {
            p370x5.b bVar = c1178s6.f7585k;
            bVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            bVar.getClass();
            c1760m7.i(jCurrentTimeMillis, SystemClock.elapsedRealtime(), false);
        }
    }
}
