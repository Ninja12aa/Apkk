package F0;

import G0.t;
import G0.u;
import J5.B;
import S0.AbstractC0251a;
import S0.C0252b;
import S0.H;
import S0.J;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.pipes.PipesConfigBase;
import v0.AbstractC1382y;
import v0.C1377t;
import v0.C1378u;
import v0.C1381x;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class j extends AbstractC0251a {

    /* renamed from: A, reason: collision with root package name */
    public final B f2144A;

    /* renamed from: B, reason: collision with root package name */
    public final long f2145B;

    /* renamed from: C, reason: collision with root package name */
    public final long f2146C;

    /* renamed from: D, reason: collision with root package name */
    public final H0.f f2147D;

    /* renamed from: E, reason: collision with root package name */
    public final W0.p f2148E;

    /* renamed from: F, reason: collision with root package name */
    public final D0.n f2149F;

    /* renamed from: G, reason: collision with root package name */
    public final Object f2150G;

    /* renamed from: H, reason: collision with root package name */
    public final SparseArray f2151H;

    /* renamed from: I, reason: collision with root package name */
    public final e f2152I;

    /* renamed from: J, reason: collision with root package name */
    public final e f2153J;

    /* renamed from: K, reason: collision with root package name */
    public final L5.c f2154K;

    /* renamed from: L, reason: collision with root package name */
    public final W0.o f2155L;

    /* renamed from: M, reason: collision with root package name */
    public A0.h f2156M;

    /* renamed from: N, reason: collision with root package name */
    public W0.n f2157N;

    /* renamed from: O, reason: collision with root package name */
    public A0.B f2158O;
    public b P;

    /* renamed from: Q, reason: collision with root package name */
    public Handler f2159Q;

    /* renamed from: R, reason: collision with root package name */
    public C1377t f2160R;

    /* renamed from: S, reason: collision with root package name */
    public Uri f2161S;

    /* renamed from: T, reason: collision with root package name */
    public final Uri f2162T;

    /* renamed from: U, reason: collision with root package name */
    public G0.c f2163U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f2164V;

    /* renamed from: W, reason: collision with root package name */
    public long f2165W;

    /* renamed from: X, reason: collision with root package name */
    public long f2166X;

    /* renamed from: Y, reason: collision with root package name */
    public long f2167Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f2168Z;

    /* renamed from: a0, reason: collision with root package name */
    public long f2169a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f2170b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1381x f2171c0;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f2172u;

    /* renamed from: v, reason: collision with root package name */
    public final A0.g f2173v;

    /* renamed from: w, reason: collision with root package name */
    public final D0.k f2174w;

    /* renamed from: x, reason: collision with root package name */
    public final i4.e f2175x;

    /* renamed from: y, reason: collision with root package name */
    public final H0.j f2176y;

    /* renamed from: z, reason: collision with root package name */
    public final C1563d f2177z;

    static {
        AbstractC1382y.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [F0.e] */
    /* JADX WARN: Type inference failed for: r2v12, types: [F0.e] */
    public j(C1381x c1381x, A0.g gVar, W0.p pVar, D0.k kVar, i4.e eVar, H0.j jVar, C1563d c1563d, long j9, long j10) {
        this.f2171c0 = c1381x;
        this.f2160R = c1381x.f17011c;
        C1378u c1378u = c1381x.f17010b;
        c1378u.getClass();
        Uri uri = c1378u.f17002a;
        this.f2161S = uri;
        this.f2162T = uri;
        this.f2163U = null;
        this.f2173v = gVar;
        this.f2148E = pVar;
        this.f2174w = kVar;
        this.f2176y = jVar;
        this.f2177z = c1563d;
        this.f2145B = j9;
        this.f2146C = j10;
        this.f2175x = eVar;
        this.f2144A = new B(5);
        this.f2172u = false;
        this.f2147D = a(null);
        this.f2150G = new Object();
        this.f2151H = new SparseArray();
        this.f2154K = new L5.c(this);
        this.f2169a0 = -9223372036854775807L;
        this.f2167Y = -9223372036854775807L;
        this.f2149F = new D0.n(this, 2);
        this.f2155L = new f(this);
        final int i9 = 0;
        this.f2152I = new Runnable(this) { // from class: F0.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f2129b;

            {
                this.f2129b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        this.f2129b.D();
                        break;
                    default:
                        this.f2129b.B(false);
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f2153J = new Runnable(this) { // from class: F0.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f2129b;

            {
                this.f2129b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f2129b.D();
                        break;
                    default:
                        this.f2129b.B(false);
                        break;
                }
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(G0.h hVar) {
        int i9 = 0;
        while (true) {
            List list = hVar.f2337c;
            if (i9 >= list.size()) {
                return false;
            }
            int i10 = ((G0.a) list.get(i9)).f2294b;
            if (i10 == 1 || i10 == 2) {
                break;
            }
            i9++;
        }
    }

    public final void A(IOException iOException) {
        AbstractC1506a.n("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f2167Y = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        B(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0380, code lost:
    
        if (r15.f2372a == (-9223372036854775807L)) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0174, code lost:
    
        r11 = r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01db A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [int] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24, types: [V0.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(boolean z8) {
        long j9;
        long j10;
        List list;
        long j11;
        boolean z9;
        G0.c cVar;
        boolean z10;
        long j12;
        long j13;
        long j14;
        k d4;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        float f9;
        float f10;
        float f11;
        float f12;
        long M8;
        long min;
        boolean z11;
        k d7;
        boolean z12;
        boolean z13 = false;
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f2151H;
            if (i9 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i9);
            if (keyAt >= this.f2170b0) {
                d dVar = (d) sparseArray.valueAt(i9);
                G0.c cVar2 = this.f2163U;
                int i10 = keyAt - this.f2170b0;
                dVar.f2110H = cVar2;
                dVar.f2111I = i10;
                s sVar = dVar.f2127z;
                sVar.f2223u = z13;
                sVar.f2221f = cVar2;
                Iterator it = sVar.f2220e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < sVar.f2221f.f2310h) {
                        it.remove();
                    }
                }
                T0.g[] gVarArr = dVar.f2107E;
                if (gVarArr != null) {
                    int length = gVarArr.length;
                    for (?? r10 = z13; r10 < length; r10++) {
                        o oVar = (o) gVarArr[r10].f6406e;
                        m[] mVarArr = oVar.f2197i;
                        try {
                            oVar.f2199k = cVar2;
                            oVar.l = i10;
                            long d9 = cVar2.d(i10);
                            ArrayList h9 = oVar.h();
                            for (?? r15 = z13; r15 < mVarArr.length; r15++) {
                                try {
                                    mVarArr[r15] = mVarArr[r15].a(d9, (G0.m) h9.get(oVar.f2198j.f(r15)));
                                } catch (C0252b e9) {
                                    e = e9;
                                    oVar.m = e;
                                    z13 = false;
                                }
                            }
                        } catch (C0252b e10) {
                            e = e10;
                        }
                        z13 = false;
                    }
                    z12 = true;
                    dVar.f2106D.i(dVar);
                } else {
                    z12 = true;
                }
                dVar.f2112J = cVar2.b(i10).f2338d;
                for (p pVar : dVar.f2108F) {
                    Iterator it2 = dVar.f2112J.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            G0.g gVar = (G0.g) it2.next();
                            if (gVar.a().equals(pVar.f2205e.a())) {
                                pVar.b(gVar, (cVar2.f2306d && i10 == cVar2.m.size() + (-1)) ? z12 : false);
                            }
                        }
                    }
                }
            }
            i9++;
            z13 = false;
        }
        int i11 = 1;
        G0.h b9 = this.f2163U.b(0);
        int size = this.f2163U.m.size() - 1;
        G0.h b10 = this.f2163U.b(size);
        long d10 = this.f2163U.d(size);
        long M9 = AbstractC1527v.M(AbstractC1527v.z(this.f2167Y));
        long d11 = this.f2163U.d(0);
        long M10 = AbstractC1527v.M(b9.f2336b);
        boolean x8 = x(b9);
        long j20 = M10;
        int i12 = 0;
        while (true) {
            List list2 = b9.f2337c;
            boolean z14 = x8;
            long j21 = M10;
            if (i12 >= list2.size()) {
                j9 = 0;
                j10 = j20;
                break;
            }
            G0.a aVar = (G0.a) list2.get(i12);
            List list3 = aVar.f2295c;
            int i13 = aVar.f2294b;
            j9 = 0;
            boolean z15 = (i13 == i11 || i13 == 2) ? false : true;
            if ((!z14 || !z15) && !list3.isEmpty()) {
                k d12 = ((G0.m) list3.get(0)).d();
                if (d12 != null && d12.D(d11, M9) != 0) {
                    j20 = Math.max(j20, d12.b(d12.k(d11, M9)) + j21);
                }
            }
            i12++;
            x8 = z14;
            M10 = j21;
            i11 = 1;
        }
        long M11 = AbstractC1527v.M(b10.f2336b);
        boolean x9 = x(b10);
        long j22 = Long.MAX_VALUE;
        int i14 = 0;
        while (true) {
            list = b10.f2337c;
            boolean z16 = x9;
            if (i14 >= list.size()) {
                j11 = j22;
                break;
            }
            G0.a aVar2 = (G0.a) list.get(i14);
            G0.h hVar = b10;
            List list4 = aVar2.f2295c;
            int i15 = aVar2.f2294b;
            long j23 = M11;
            if (i15 != 1 && i15 != 2) {
                z11 = true;
                if ((z16 || !z11) && !list4.isEmpty()) {
                    d7 = ((G0.m) list4.get(0)).d();
                    if (d7 != null) {
                        j11 = j23 + d10;
                        break;
                    }
                    long D8 = d7.D(d10, M9);
                    if (D8 == j9) {
                        j11 = j23;
                        break;
                    } else {
                        long k2 = (d7.k(d10, M9) + D8) - 1;
                        j22 = Math.min(j22, d7.e(k2, d10) + d7.b(k2) + j23);
                    }
                }
                i14++;
                x9 = z16;
                b10 = hVar;
                M11 = j23;
            }
            z11 = false;
            if (z16) {
            }
            d7 = ((G0.m) list4.get(0)).d();
            if (d7 != null) {
            }
        }
        if (this.f2163U.f2306d) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                k d13 = ((G0.m) ((G0.a) list.get(i16)).f2295c.get(0)).d();
                if (d13 != null && !d13.q()) {
                }
            }
            z9 = true;
            if (z9) {
                long j24 = this.f2163U.f2308f;
                if (j24 != -9223372036854775807L) {
                    j10 = Math.max(j10, j11 - AbstractC1527v.M(j24));
                }
            }
            long j25 = j11 - j10;
            cVar = this.f2163U;
            if (cVar.f2306d) {
                z10 = z9;
                j12 = -9223372036854775807L;
                j13 = -9223372036854775807L;
                j14 = j9;
            } else {
                AbstractC1506a.i(cVar.f2303a != -9223372036854775807L);
                long M12 = (M9 - AbstractC1527v.M(this.f2163U.f2303a)) - j10;
                C1377t c1377t = j().f17011c;
                long Y3 = AbstractC1527v.Y(M12);
                long j26 = c1377t.f16999c;
                if (j26 != -9223372036854775807L) {
                    j15 = Math.min(Y3, j26);
                } else {
                    t tVar = this.f2163U.f2312j;
                    if (tVar != null) {
                        long j27 = tVar.f2374c;
                        if (j27 != -9223372036854775807L) {
                            j15 = Math.min(Y3, j27);
                        }
                    }
                    j15 = Y3;
                }
                long Y8 = AbstractC1527v.Y(M12 - j25);
                if (Y8 < j9 && j15 > j9) {
                    Y8 = j9;
                }
                j12 = -9223372036854775807L;
                long j28 = this.f2163U.f2305c;
                if (j28 != -9223372036854775807L) {
                    Y8 = Math.min(Y8 + j28, Y3);
                }
                long j29 = Y8;
                long j30 = c1377t.f16998b;
                if (j30 != -9223372036854775807L) {
                    j29 = AbstractC1527v.j(j30, j29, Y3);
                } else {
                    t tVar2 = this.f2163U.f2312j;
                    if (tVar2 != null) {
                        long j31 = tVar2.f2373b;
                        if (j31 != -9223372036854775807L) {
                            j29 = AbstractC1527v.j(j31, j29, Y3);
                        }
                    }
                }
                long j32 = j29;
                long j33 = j32 > j15 ? j32 : j15;
                long j34 = this.f2160R.f16997a;
                if (j34 == -9223372036854775807L) {
                    G0.c cVar3 = this.f2163U;
                    t tVar3 = cVar3.f2312j;
                    if (tVar3 != null) {
                        long j35 = tVar3.f2372a;
                        if (j35 != -9223372036854775807L) {
                            j34 = j35;
                        }
                    }
                    j34 = cVar3.f2309g;
                    if (j34 == -9223372036854775807L) {
                        j34 = this.f2145B;
                    }
                }
                if (j34 < j32) {
                    j34 = j32;
                }
                long j36 = this.f2146C;
                if (j34 > j33) {
                    j16 = 2;
                    j17 = j32;
                    j18 = M12;
                    j19 = AbstractC1527v.j(AbstractC1527v.Y(M12 - Math.min(j36, j25 / 2)), j32, j33);
                } else {
                    j16 = 2;
                    j17 = j32;
                    j18 = M12;
                    j19 = j34;
                }
                z10 = z9;
                long j37 = j33;
                float f13 = c1377t.f17000d;
                if (f13 == -3.4028235E38f) {
                    t tVar4 = this.f2163U.f2312j;
                    f13 = tVar4 != null ? tVar4.f2375d : -3.4028235E38f;
                }
                float f14 = c1377t.f17001e;
                if (f14 == -3.4028235E38f) {
                    t tVar5 = this.f2163U.f2312j;
                    f14 = tVar5 != null ? tVar5.f2376e : -3.4028235E38f;
                }
                if (f13 == -3.4028235E38f && f14 == -3.4028235E38f) {
                    t tVar6 = this.f2163U.f2312j;
                    if (tVar6 != null) {
                        f9 = f13;
                        f10 = f14;
                    }
                    f12 = 1.0f;
                    f11 = 1.0f;
                    t tVar7 = new t();
                    tVar7.f2372a = j19;
                    tVar7.f2373b = j17;
                    tVar7.f2374c = j37;
                    tVar7.f2375d = f12;
                    tVar7.f2376e = f11;
                    this.f2160R = new C1377t(tVar7);
                    long Y9 = AbstractC1527v.Y(j10) + this.f2163U.f2303a;
                    M8 = j18 - AbstractC1527v.M(this.f2160R.f16997a);
                    min = Math.min(j36, j25 / j16);
                    if (M8 >= min) {
                        j14 = min;
                        j13 = Y9;
                    } else {
                        j13 = Y9;
                        j14 = M8;
                    }
                } else {
                    f9 = f13;
                    f10 = f14;
                }
                f12 = f9;
                f11 = f10;
                t tVar72 = new t();
                tVar72.f2372a = j19;
                tVar72.f2373b = j17;
                tVar72.f2374c = j37;
                tVar72.f2375d = f12;
                tVar72.f2376e = f11;
                this.f2160R = new C1377t(tVar72);
                long Y92 = AbstractC1527v.Y(j10) + this.f2163U.f2303a;
                M8 = j18 - AbstractC1527v.M(this.f2160R.f16997a);
                min = Math.min(j36, j25 / j16);
                if (M8 >= min) {
                }
            }
            long M13 = j10 - AbstractC1527v.M(b9.f2336b);
            G0.c cVar4 = this.f2163U;
            o(new g(cVar4.f2303a, j13, this.f2167Y, this.f2170b0, M13, j25, j14, cVar4, j(), !this.f2163U.f2306d ? this.f2160R : null));
            if (this.f2172u) {
                Handler handler = this.f2159Q;
                e eVar = this.f2153J;
                handler.removeCallbacks(eVar);
                if (z10) {
                    Handler handler2 = this.f2159Q;
                    G0.c cVar5 = this.f2163U;
                    long z17 = AbstractC1527v.z(this.f2167Y);
                    int size2 = cVar5.m.size() - 1;
                    G0.h b11 = cVar5.b(size2);
                    long M14 = AbstractC1527v.M(b11.f2336b);
                    long d14 = cVar5.d(size2);
                    long M15 = AbstractC1527v.M(z17);
                    long M16 = AbstractC1527v.M(cVar5.f2303a);
                    long M17 = AbstractC1527v.M(cVar5.f2307e);
                    if (M17 == j12 || M17 >= 5000000) {
                        M17 = 5000000;
                    }
                    int i17 = 0;
                    while (true) {
                        List list5 = b11.f2337c;
                        G0.h hVar2 = b11;
                        if (i17 >= list5.size()) {
                            break;
                        }
                        List list6 = ((G0.a) list5.get(i17)).f2295c;
                        if (!list6.isEmpty() && (d4 = ((G0.m) list6.get(0)).d()) != null) {
                            long m = (d4.m(d14, M15) + (M16 + M14)) - M15;
                            if (m > j9 && (m < M17 - PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH || (m > M17 && m < M17 + PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH))) {
                                M17 = m;
                            }
                        }
                        i17++;
                        b11 = hVar2;
                    }
                    handler2.postDelayed(eVar, D2.e.i(M17, 1000L, RoundingMode.CEILING));
                }
                if (this.f2164V) {
                    D();
                    return;
                }
                if (z8) {
                    G0.c cVar6 = this.f2163U;
                    if (cVar6.f2306d) {
                        long j38 = cVar6.f2307e;
                        if (j38 != j12) {
                            if (j38 == j9) {
                                j38 = 5000;
                            }
                            this.f2159Q.postDelayed(this.f2152I, Math.max(j9, (this.f2165W + j38) - SystemClock.elapsedRealtime()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        z9 = false;
        if (z9) {
        }
        long j252 = j11 - j10;
        cVar = this.f2163U;
        if (cVar.f2306d) {
        }
        long M132 = j10 - AbstractC1527v.M(b9.f2336b);
        G0.c cVar42 = this.f2163U;
        o(new g(cVar42.f2303a, j13, this.f2167Y, this.f2170b0, M132, j252, j14, cVar42, j(), !this.f2163U.f2306d ? this.f2160R : null));
        if (this.f2172u) {
        }
    }

    public final void C(u uVar, W0.p pVar) {
        A0.h hVar = this.f2156M;
        Uri parse = Uri.parse(uVar.f2379c);
        Map map = Collections.EMPTY_MAP;
        AbstractC1506a.k(parse, "The uri must be set.");
        this.f2157N.f(new W0.q(hVar, new A0.k(parse, 1, null, map, 0L, -1L, null, 1), 5, pVar), new i(this, 0), 1);
    }

    public final void D() {
        Uri uri;
        this.f2159Q.removeCallbacks(this.f2152I);
        if (this.f2157N.c()) {
            return;
        }
        if (this.f2157N.d()) {
            this.f2164V = true;
            return;
        }
        synchronized (this.f2150G) {
            uri = this.f2161S;
        }
        this.f2164V = false;
        Map map = Collections.EMPTY_MAP;
        AbstractC1506a.k(uri, "The uri must be set.");
        W0.q qVar = new W0.q(this.f2156M, new A0.k(uri, 1, null, map, 0L, -1L, null, 1), 4, this.f2148E);
        D0.n nVar = this.f2149F;
        this.f2177z.getClass();
        this.f2157N.f(qVar, nVar, 3);
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        int intValue = ((Integer) j9.f5898a).intValue() - this.f2170b0;
        H0.f a2 = a(j9);
        H0.f fVar = new H0.f(this.f5964d.f2489c, 0, j9);
        int i9 = this.f2170b0 + intValue;
        G0.c cVar = this.f2163U;
        A0.B b9 = this.f2158O;
        long j11 = this.f2167Y;
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        d dVar = new d(i9, cVar, this.f2144A, intValue, this.f2174w, b9, this.f2176y, fVar, this.f2177z, a2, j11, this.f2155L, eVar, this.f2175x, this.f2154K, oVar);
        this.f2151H.put(i9, dVar);
        return dVar;
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f2171c0;
    }

    @Override // S0.AbstractC0251a
    public final void l() {
        this.f2155L.a();
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        this.f2158O = b9;
        Looper myLooper = Looper.myLooper();
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        H0.j jVar = this.f2176y;
        jVar.d(myLooper, oVar);
        jVar.a();
        if (this.f2172u) {
            B(false);
            return;
        }
        this.f2156M = this.f2173v.t();
        this.f2157N = new W0.n("DashMediaSource");
        this.f2159Q = AbstractC1527v.n(null);
        D();
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        d dVar = (d) h9;
        s sVar = dVar.f2127z;
        sVar.f2224v = true;
        sVar.f2219d.removeCallbacksAndMessages(null);
        for (T0.g gVar : dVar.f2107E) {
            gVar.C(dVar);
        }
        dVar.f2106D = null;
        this.f2151H.remove(dVar.f2115a);
    }

    @Override // S0.AbstractC0251a
    public final void t() {
        this.f2164V = false;
        this.f2156M = null;
        W0.n nVar = this.f2157N;
        if (nVar != null) {
            nVar.e(null);
            this.f2157N = null;
        }
        this.f2165W = 0L;
        this.f2166X = 0L;
        this.f2161S = this.f2162T;
        this.P = null;
        Handler handler = this.f2159Q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f2159Q = null;
        }
        this.f2167Y = -9223372036854775807L;
        this.f2168Z = 0;
        this.f2169a0 = -9223372036854775807L;
        this.f2151H.clear();
        B b9 = this.f2144A;
        ((HashMap) b9.f3830b).clear();
        ((HashMap) b9.f3831c).clear();
        ((HashMap) b9.f3832d).clear();
        this.f2176y.release();
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f2171c0 = c1381x;
    }

    public final void y() {
        boolean z8;
        W0.n nVar = this.f2157N;
        f fVar = new f(this);
        synchronized (X0.b.f7334b) {
            z8 = X0.b.f7335c;
        }
        if (z8) {
            fVar.b();
            return;
        }
        if (nVar == null) {
            nVar = new W0.n("SntpClient");
        }
        nVar.f(new C1563d(26), new i(fVar, 3), 1);
    }

    public final void z(W0.q qVar, long j9) {
        long j10 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j9);
        this.f2177z.getClass();
        this.f2147D.c(b9, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
