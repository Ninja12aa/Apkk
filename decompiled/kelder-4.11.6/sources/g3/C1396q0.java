package g3;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0846h3;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: g3.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1396q0 implements InterfaceC1418y0 {

    /* renamed from: x0, reason: collision with root package name */
    public static volatile C1396q0 f9707x0;

    /* renamed from: S, reason: collision with root package name */
    public final Context f9708S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f9709T;

    /* renamed from: U, reason: collision with root package name */
    public final I3.a f9710U;

    /* renamed from: V, reason: collision with root package name */
    public final C1365g f9711V;

    /* renamed from: W, reason: collision with root package name */
    public final C1366g0 f9712W;

    /* renamed from: X, reason: collision with root package name */
    public final X f9713X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1390o0 f9714Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1414w1 f9715Z;

    /* renamed from: a0, reason: collision with root package name */
    public final T1 f9716a0;

    /* renamed from: b0, reason: collision with root package name */
    public final S f9717b0;

    /* renamed from: c0, reason: collision with root package name */
    public final L2.c f9718c0;

    /* renamed from: d0, reason: collision with root package name */
    public final C1361e1 f9719d0;

    /* renamed from: e0, reason: collision with root package name */
    public final T0 f9720e0;

    /* renamed from: f0, reason: collision with root package name */
    public final C1417y f9721f0;

    /* renamed from: g0, reason: collision with root package name */
    public final X0 f9722g0;

    /* renamed from: h0, reason: collision with root package name */
    public final String f9723h0;

    /* renamed from: i0, reason: collision with root package name */
    public Q f9724i0;

    /* renamed from: j0, reason: collision with root package name */
    public C1391o1 f9725j0;

    /* renamed from: k0, reason: collision with root package name */
    public C1392p f9726k0;

    /* renamed from: l0, reason: collision with root package name */
    public O f9727l0;
    public Y0 m0;

    /* renamed from: o0, reason: collision with root package name */
    public Boolean f9729o0;
    public long p0;
    public volatile Boolean q0;

    /* renamed from: r0, reason: collision with root package name */
    public volatile boolean f9730r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f9731s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f9732t0;

    /* renamed from: v0, reason: collision with root package name */
    public final long f9734v0;

    /* renamed from: w0, reason: collision with root package name */
    public final long f9735w0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f9728n0 = false;

    /* renamed from: u0, reason: collision with root package name */
    public final AtomicInteger f9733u0 = new AtomicInteger(0);

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1396q0(g3.G0 r11) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1396q0.<init>(g3.G0):void");
    }

    public static final void e(E e6) {
        if (e6 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void g(K3.e eVar) {
        if (eVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void h(I i5) {
        if (i5 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!i5.f9183T) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(i5.getClass())));
        }
    }

    public static final void i(AbstractC1416x0 abstractC1416x0) {
        if (abstractC1416x0 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1416x0.f9805T) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1416x0.getClass())));
        }
    }

    public static C1396q0 r(Context context, C0846h3 c0846h3, Long l6, Long l7) {
        Bundle bundle;
        if (c0846h3 != null) {
            Bundle bundle2 = c0846h3.f7353V;
            c0846h3 = new C0846h3(c0846h3.f7350S, c0846h3.f7351T, c0846h3.f7352U, bundle2, null);
        }
        F2.C.h(context);
        F2.C.h(context.getApplicationContext());
        if (f9707x0 == null) {
            synchronized (C1396q0.class) {
                try {
                    if (f9707x0 == null) {
                        f9707x0 = new C1396q0(new G0(context, c0846h3, l6, l7));
                    }
                } finally {
                }
            }
        } else if (c0846h3 != null && (bundle = c0846h3.f7353V) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            F2.C.h(f9707x0);
            f9707x0.q0 = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        F2.C.h(f9707x0);
        return f9707x0;
    }

    public final boolean a() {
        return c() == 0;
    }

    @Override // g3.InterfaceC1418y0
    public final I3.a b() {
        return this.f9710U;
    }

    public final int c() {
        C1390o0 c1390o0 = this.f9714Y;
        i(c1390o0);
        c1390o0.C();
        C1365g c1365g = this.f9711V;
        if (c1365g.Q()) {
            return 1;
        }
        i(c1390o0);
        c1390o0.C();
        if (!this.f9730r0) {
            return 8;
        }
        C1366g0 c1366g0 = this.f9712W;
        g(c1366g0);
        c1366g0.C();
        Boolean valueOf = c1366g0.G().contains("measurement_enabled") ? Boolean.valueOf(c1366g0.G().getBoolean("measurement_enabled", true)) : null;
        if (valueOf != null) {
            return valueOf.booleanValue() ? 0 : 3;
        }
        I3.a aVar = ((C1396q0) c1365g.f2277S).f9710U;
        Boolean P5 = c1365g.P("firebase_analytics_collection_enabled");
        return P5 != null ? P5.booleanValue() ? 0 : 4 : (this.q0 == null || this.q0.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r6.p0) > 1000) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d() {
        /*
            r6 = this;
            boolean r0 = r6.f9728n0
            if (r0 == 0) goto L96
            g3.o0 r0 = r6.f9714Y
            i(r0)
            r0.C()
            java.lang.Boolean r0 = r6.f9729o0
            L2.c r1 = r6.f9718c0
            if (r0 == 0) goto L34
            long r2 = r6.p0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L34
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L8f
            r1.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.p0
            long r2 = r2 - r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L8f
        L34:
            r1.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6.p0 = r0
            g3.T1 r0 = r6.f9716a0
            g(r0)
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r0.f0(r1)
            r2 = 0
            if (r1 == 0) goto L75
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r0.f0(r1)
            if (r1 == 0) goto L75
            android.content.Context r1 = r6.f9708S
            H0.l r3 = N2.b.a(r1)
            boolean r3 = r3.e()
            r4 = 1
            if (r3 != 0) goto L74
            g3.g r3 = r6.f9711V
            boolean r3 = r3.F()
            if (r3 != 0) goto L74
            boolean r3 = g3.T1.x0(r1)
            if (r3 == 0) goto L75
            boolean r1 = g3.T1.X(r1)
            if (r1 == 0) goto L75
        L74:
            r2 = r4
        L75:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r6.f9729o0 = r1
            if (r2 == 0) goto L8f
            g3.O r1 = r6.q()
            java.lang.String r1 = r1.J()
            boolean r0 = r0.I(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.f9729o0 = r0
        L8f:
            java.lang.Boolean r0 = r6.f9729o0
            boolean r0 = r0.booleanValue()
            return r0
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1396q0.d():boolean");
    }

    @Override // g3.InterfaceC1418y0
    public final X f() {
        X x6 = this.f9713X;
        i(x6);
        return x6;
    }

    public final S j() {
        return this.f9717b0;
    }

    @Override // g3.InterfaceC1418y0
    public final C1390o0 k() {
        C1390o0 c1390o0 = this.f9714Y;
        i(c1390o0);
        return c1390o0;
    }

    public final Q l() {
        h(this.f9724i0);
        return this.f9724i0;
    }

    public final C1391o1 m() {
        h(this.f9725j0);
        return this.f9725j0;
    }

    @Override // g3.InterfaceC1418y0
    public final Context n() {
        return this.f9708S;
    }

    @Override // g3.InterfaceC1418y0
    public final L2.b o() {
        return this.f9718c0;
    }

    public final C1392p p() {
        i(this.f9726k0);
        return this.f9726k0;
    }

    public final O q() {
        h(this.f9727l0);
        return this.f9727l0;
    }
}
