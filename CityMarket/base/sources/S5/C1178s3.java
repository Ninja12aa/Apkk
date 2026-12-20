package S5;

import W5.C1246k;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.C1746la;
import com.google.android.gms.internal.measurement.C1763ma;
import com.google.android.gms.internal.measurement.C1844r7;
import com.google.android.gms.internal.measurement.C1898ua;
import com.google.android.gms.internal.measurement.C1978z5;
import com.google.android.gms.internal.measurement.Ga;
import com.google.android.gms.internal.measurement.I9;
import com.google.android.gms.internal.measurement.Ka;
import com.google.android.gms.internal.measurement.La;
import com.google.android.gms.internal.measurement.V6;
import com.google.android.gms.internal.measurement.W9;
import com.google.common.base.Suppliers;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1178s3 implements X3 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static volatile C1178s3 f7568G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public volatile boolean f7569A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f7570B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f7571C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f7573E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final long f7574F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1078f f7577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1133m f7578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1042a3 f7579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N2 f7580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V6 f7581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1743l7 f7582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z6 f7583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F2 f7584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p370x5.b f7585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C1693i7 f7586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final R4 f7587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final E0 f7588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final W4 f7589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f7590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.K6 f7591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public H5 f7592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C1195v f7593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public D2 f7594t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C1844r7 f7595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C1161q f7596v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Boolean f7598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f7599y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile Boolean f7600z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7597w = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final AtomicInteger f7572D = new AtomicInteger(0);

    public C1178s3(C1067d4 c1067d4) {
        Context applicationContext;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        final int i10 = 0;
        C3247p.h(c1067d4);
        Context context = c1067d4.f7257a;
        C1078f c1078f = new C1078f(context);
        this.f7577c = c1078f;
        C1043a4.f7213e = c1078f;
        this.f7575a = context;
        this.f7576b = c1067d4.f7261e;
        this.f7600z = c1067d4.f7258b;
        this.f7590p = c1067d4.f7264h;
        this.f7569A = true;
        final byte[] bArr = null;
        if (Ga.f17446b == null && context != null) {
            Object obj = Ga.f17445a;
            synchronized (obj) {
                try {
                    if (Ga.f17446b == null) {
                        synchronized (obj) {
                            try {
                                C1746la c1746la = Ga.f17446b;
                                final Context applicationContext2 = context.getApplicationContext();
                                if (applicationContext2 == null) {
                                    applicationContext2 = context;
                                }
                                if (c1746la == null || c1746la.f18140a != applicationContext2) {
                                    if (c1746la != null) {
                                        Iterator it = C1763ma.f18160a.values().iterator();
                                        if (it.hasNext()) {
                                            throw null;
                                        }
                                        La.a();
                                    }
                                    Ga.f17446b = new C1746la(applicationContext2, Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.Fa
                                        @Override // com.google.common.base.A
                                        public final /* synthetic */ Object get() {
                                            Object obj2 = Ga.f17445a;
                                            return C1797oa.a(applicationContext2);
                                        }
                                    }));
                                    Ga.f17447c.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f7585k = p370x5.b.f37341a;
        p243p5.a aVar = I9.f17487a;
        W9 w10 = new W9(context);
        final String[] strArr = new String[0];
        final String strConcat = "com.google.android.gms.measurement#".concat(String.valueOf(context.getPackageName()));
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q(strConcat, i10, strArr, bArr) { // from class: com.google.android.gms.internal.measurement.U9

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f17742a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String[] f17743b;

            {
                this.f17743b = strArr;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                int i11 = W9.f17797k;
                V9 v10 = new V9(c1246k, null);
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                Parcel parcelM3 = c1594ca.M3();
                Q4.c(parcelM3, v10);
                parcelM3.writeString(this.f17742a);
                parcelM3.writeInt(0);
                parcelM3.writeStringArray(this.f17743b);
                parcelM3.writeByteArray(null);
                c1594ca.T3(1, parcelM3);
            }
        };
        w10.h(0, aVarA.a());
        AtomicReference atomicReference = C1898ua.f18412k;
        if (atomicReference.get() == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (NullPointerException unused) {
                C1898ua.b();
                Ka.a(Level.WARNING, (Executor) C1898ua.f18414m.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                applicationContext = null;
            }
            if (applicationContext != null) {
                while (!atomicReference.compareAndSet(null, applicationContext) && atomicReference.get() == null) {
                }
            }
        }
        Long l9 = c1067d4.f7262f;
        if (l9 != null) {
            jCurrentTimeMillis = l9.longValue();
        } else {
            this.f7585k.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.f7573E = jCurrentTimeMillis;
        Long l10 = c1067d4.f7263g;
        if (l10 != null) {
            jElapsedRealtime = l10.longValue();
        } else {
            this.f7585k.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f7574F = jElapsedRealtime;
        this.f7578d = new C1133m(this);
        C1042a3 c1042a3 = new C1042a3(this);
        c1042a3.j();
        this.f7579e = c1042a3;
        N2 n10 = new N2(this);
        n10.j();
        this.f7580f = n10;
        z6 z6Var = new z6(this);
        z6Var.j();
        this.f7583i = z6Var;
        this.f7584j = new F2(new C1059c4(c1067d4, this));
        this.f7588n = new E0(this);
        C1693i7 c1693i7 = new C1693i7(this);
        c1693i7.i();
        this.f7586l = c1693i7;
        R4 r10 = new R4(this);
        r10.i();
        this.f7587m = r10;
        C1743l7 c1743l7 = new C1743l7(this);
        c1743l7.i();
        this.f7582h = c1743l7;
        W4 w11 = new W4(this);
        w11.j();
        this.f7589o = w11;
        V6 v10 = new V6(this);
        v10.j();
        this.f7581g = v10;
        C1978z5 c1978z5 = c1067d4.f7260d;
        i10 = (c1978z5 == null || c1978z5.f18524b == 0) ? 1 : 0;
        if (this.f7575a.getApplicationContext() instanceof Application) {
            l(r10);
            if (r10.f7124a.f7575a.getApplicationContext() instanceof Application) {
                Application application = (Application) r10.f7124a.f7575a.getApplicationContext();
                if (r10.f7061c == null) {
                    r10.f7061c = new E4(r10);
                }
                if (i10 != 0) {
                    application.unregisterActivityLifecycleCallbacks(r10.f7061c);
                    application.registerActivityLifecycleCallbacks(r10.f7061c);
                    N2 n11 = r10.f7124a.f7580f;
                    m(n11);
                    n11.f7003n.a("Registered activity lifecycle callback");
                }
            }
        } else {
            m(n10);
            n10.f6998i.a("Application context is not an Application");
        }
        v10.q(new RunnableC1165q3(this, c1067d4));
    }

    public static C1178s3 a(Context context, C1978z5 c1978z5, Long l9, Long l10) {
        Bundle bundle;
        if (c1978z5 != null) {
            Bundle bundle2 = c1978z5.f18526d;
            c1978z5 = new C1978z5(c1978z5.f18523a, c1978z5.f18524b, c1978z5.f18525c, bundle2, null);
        }
        C3247p.h(context);
        C3247p.h(context.getApplicationContext());
        if (f7568G == null) {
            synchronized (C1178s3.class) {
                try {
                    if (f7568G == null) {
                        f7568G = new C1178s3(new C1067d4(context, c1978z5, l9, l10));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (c1978z5 != null && (bundle = c1978z5.f18526d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C3247p.h(f7568G);
            f7568G.f7600z = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        C3247p.h(f7568G);
        return f7568G;
    }

    public static final void j(C1080f1 c1080f1) {
        if (c1080f1 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void k(V3 v10) {
        if (v10 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void l(G1 g10) {
        if (g10 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!g10.f6880b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(g10.getClass())));
        }
    }

    public static final void m(W3 w10) {
        if (w10 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!w10.f7139b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(w10.getClass())));
        }
    }

    @Override // S5.X3
    public final C1078f b() {
        return this.f7577c;
    }

    @Override // S5.X3
    public final N2 c() {
        N2 n10 = this.f7580f;
        m(n10);
        return n10;
    }

    @Override // S5.X3
    public final p370x5.b d() {
        return this.f7585k;
    }

    @Override // S5.X3
    public final V6 e() {
        V6 v10 = this.f7581g;
        m(v10);
        return v10;
    }

    @Override // S5.X3
    public final Context f() {
        return this.f7575a;
    }

    public final boolean g() {
        return h() == 0;
    }

    public final int h() {
        V6 v10 = this.f7581g;
        m(v10);
        v10.g();
        C1133m c1133m = this.f7578d;
        if (c1133m.t()) {
            return 1;
        }
        m(v10);
        v10.g();
        if (!this.f7569A) {
            return 8;
        }
        C1042a3 c1042a3 = this.f7579e;
        k(c1042a3);
        c1042a3.g();
        Boolean boolValueOf = c1042a3.l().contains("measurement_enabled") ? Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        C1078f c1078f = c1133m.f7124a.f7577c;
        Boolean boolS = c1133m.s("firebase_analytics_collection_enabled");
        if (boolS != null) {
            return boolS.booleanValue() ? 0 : 4;
        }
        return (this.f7600z == null || this.f7600z.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    public final boolean i() {
        z6 z6Var;
        boolean z10;
        Context context;
        if (!this.f7597w) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        V6 v10 = this.f7581g;
        m(v10);
        v10.g();
        Boolean bool = this.f7598x;
        p370x5.b bVar = this.f7585k;
        if (bool == null || this.f7599y == 0) {
            bVar.getClass();
            this.f7599y = SystemClock.elapsedRealtime();
            z6Var = this.f7583i;
            k(z6Var);
            z10 = false;
            if (z6Var.F("android.permission.INTERNET") && z6Var.F("android.permission.ACCESS_NETWORK_STATE")) {
                context = this.f7575a;
                if (p402z5.d.a(context).c() || this.f7578d.i() || (z6.h0(context) && z6.D(context))) {
                    z10 = true;
                }
            }
            this.f7598x = Boolean.valueOf(z10);
            if (z10) {
                this.f7598x = Boolean.valueOf(z6Var.p(s().n()));
            }
        } else if (!bool.booleanValue()) {
            bVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.f7599y) > 1000) {
                bVar.getClass();
                this.f7599y = SystemClock.elapsedRealtime();
                z6Var = this.f7583i;
                k(z6Var);
                z10 = false;
                if (z6Var.F("android.permission.INTERNET")) {
                    context = this.f7575a;
                    if (p402z5.d.a(context).c()) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                }
                this.f7598x = Boolean.valueOf(z10);
                if (z10) {
                    this.f7598x = Boolean.valueOf(z6Var.p(s().n()));
                }
            }
        }
        return this.f7598x.booleanValue();
    }

    public final C1133m n() {
        return this.f7578d;
    }

    public final F2 o() {
        return this.f7584j;
    }

    public final com.google.android.gms.internal.measurement.K6 p() {
        l(this.f7591q);
        return this.f7591q;
    }

    public final H5 q() {
        l(this.f7592r);
        return this.f7592r;
    }

    public final C1195v r() {
        m(this.f7593s);
        return this.f7593s;
    }

    public final D2 s() {
        l(this.f7594t);
        return this.f7594t;
    }

    public final C1844r7 t() {
        j(this.f7595u);
        return this.f7595u;
    }
}
