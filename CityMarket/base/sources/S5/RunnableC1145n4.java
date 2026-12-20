package S5;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1557a7;
import com.google.android.gms.internal.measurement.C1743l7;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: S5.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1145n4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7456b;

    public RunnableC1145n4(R4 r10, long j10) {
        this.f7455a = j10;
        Objects.requireNonNull(r10);
        this.f7456b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f7456b;
        r10.g();
        r10.h();
        C1178s3 c1178s3 = r10.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.a("Resetting analytics data (FE)");
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        c1743l7.g();
        C1557a7 c1557a7 = c1743l7.f18138f;
        c1557a7.f17878d.d();
        c1557a7.f7124a.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c1557a7.f17876b = jElapsedRealtime;
        c1557a7.f17877c = jElapsedRealtime;
        c1178s3.s().l();
        boolean z10 = !c1178s3.g();
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        c1042a3.f7191f.b(this.f7455a);
        C1178s3 c1178s4 = c1042a3.f7124a;
        C1042a3 c1042a4 = c1178s4.f7579e;
        C1178s3.k(c1042a4);
        if (!TextUtils.isEmpty(c1042a4.f7205t.a())) {
            c1042a3.f7205t.b(null);
        }
        c1042a3.f7200o.b(0L);
        c1042a3.f7201p.b(0L);
        if (!c1178s4.f7578d.t()) {
            c1042a3.o(z10);
        }
        c1042a3.f7206u.b(null);
        c1042a3.f7207v.b(0L);
        c1042a3.f7208w.b(null);
        H5 h5Q = c1178s3.q();
        h5Q.g();
        h5Q.h();
        E6 e6X = h5Q.x(false);
        h5Q.t();
        h5Q.f7124a.p().k();
        h5Q.v(new RunnableC1052b5(h5Q, e6X));
        C1178s3.l(c1743l7);
        c1743l7.f18137e.h();
        r10.f7072n = z10;
        c1178s3.q().k(new AtomicReference());
    }
}
