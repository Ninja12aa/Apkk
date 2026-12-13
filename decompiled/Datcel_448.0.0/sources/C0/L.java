package C0;

import S0.AbstractC0251a;
import a7.C0363a;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import v0.AbstractC1352O;
import v0.AbstractC1382y;
import v0.C1338A;
import v0.C1340C;
import v0.C1344G;
import v0.C1345H;
import v0.C1347J;
import v0.C1350M;
import v0.C1351N;
import v0.C1361d;
import v0.C1366i;
import v0.C1370m;
import v0.C1372o;
import v0.C1381x;
import v0.C1383z;
import v0.InterfaceC1339B;
import v0.InterfaceC1346I;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.C1483s;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1510e;
import y0.C1517l;
import y0.C1522q;
import y0.C1523r;
import y0.C1524s;
import y0.C1525t;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final class L extends com.google.crypto.tink.internal.g implements InterfaceC0028v {

    /* renamed from: A, reason: collision with root package name */
    public final B0 f641A;

    /* renamed from: B, reason: collision with root package name */
    public final long f642B;

    /* renamed from: C, reason: collision with root package name */
    public final D2.n f643C;

    /* renamed from: D, reason: collision with root package name */
    public int f644D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f645E;

    /* renamed from: F, reason: collision with root package name */
    public int f646F;

    /* renamed from: G, reason: collision with root package name */
    public int f647G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f648H;

    /* renamed from: I, reason: collision with root package name */
    public final y0 f649I;

    /* renamed from: J, reason: collision with root package name */
    public final z0 f650J;

    /* renamed from: K, reason: collision with root package name */
    public S0.m0 f651K;

    /* renamed from: L, reason: collision with root package name */
    public final C0027u f652L;

    /* renamed from: M, reason: collision with root package name */
    public C1345H f653M;

    /* renamed from: N, reason: collision with root package name */
    public C1338A f654N;

    /* renamed from: O, reason: collision with root package name */
    public C1372o f655O;
    public Surface P;

    /* renamed from: Q, reason: collision with root package name */
    public Surface f656Q;

    /* renamed from: R, reason: collision with root package name */
    public SurfaceHolder f657R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f658S;

    /* renamed from: T, reason: collision with root package name */
    public final int f659T;

    /* renamed from: U, reason: collision with root package name */
    public C1522q f660U;

    /* renamed from: V, reason: collision with root package name */
    public C1361d f661V;

    /* renamed from: W, reason: collision with root package name */
    public float f662W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f663X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f664Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f665Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f666a0;

    /* renamed from: b, reason: collision with root package name */
    public final V0.u f667b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f668b0;

    /* renamed from: c, reason: collision with root package name */
    public final C1345H f669c;

    /* renamed from: c0, reason: collision with root package name */
    public v0.a0 f670c0;

    /* renamed from: d, reason: collision with root package name */
    public final C1510e f671d;
    public C1338A d0;

    /* renamed from: e, reason: collision with root package name */
    public final Context f672e;

    /* renamed from: e0, reason: collision with root package name */
    public n0 f673e0;

    /* renamed from: f, reason: collision with root package name */
    public final L f674f;

    /* renamed from: f0, reason: collision with root package name */
    public int f675f0;

    /* renamed from: g, reason: collision with root package name */
    public final t0[] f676g;

    /* renamed from: g0, reason: collision with root package name */
    public long f677g0;

    /* renamed from: h, reason: collision with root package name */
    public final t0[] f678h;

    /* renamed from: i, reason: collision with root package name */
    public final V0.t f679i;

    /* renamed from: j, reason: collision with root package name */
    public final C1525t f680j;

    /* renamed from: k, reason: collision with root package name */
    public final D f681k;
    public final V l;
    public final C1517l m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet f682n;

    /* renamed from: o, reason: collision with root package name */
    public final C1350M f683o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f684p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f685q;

    /* renamed from: r, reason: collision with root package name */
    public final S0.I f686r;

    /* renamed from: s, reason: collision with root package name */
    public final D0.f f687s;

    /* renamed from: t, reason: collision with root package name */
    public final Looper f688t;

    /* renamed from: u, reason: collision with root package name */
    public final W0.d f689u;

    /* renamed from: v, reason: collision with root package name */
    public final C1523r f690v;

    /* renamed from: w, reason: collision with root package name */
    public final I f691w;

    /* renamed from: x, reason: collision with root package name */
    public final J f692x;

    /* renamed from: y, reason: collision with root package name */
    public final C0010c f693y;

    /* renamed from: z, reason: collision with root package name */
    public final B0 f694z;

    static {
        AbstractC1382y.a("media3.exoplayer");
    }

    public L(C0026t c0026t) {
        super(4);
        this.f671d = new C1510e();
        try {
            AbstractC1506a.r("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + AbstractC1527v.f17731a + "]");
            Context context = c0026t.f1005a;
            Looper looper = c0026t.f1013i;
            this.f672e = context.getApplicationContext();
            C0025s c0025s = c0026t.f1012h;
            C1523r c1523r = c0026t.f1006b;
            c0025s.getClass();
            this.f687s = new D0.f(c1523r);
            this.f666a0 = c0026t.f1014j;
            this.f661V = c0026t.f1015k;
            this.f659T = c0026t.l;
            this.f663X = false;
            this.f642B = c0026t.f1020r;
            I i9 = new I(this);
            this.f691w = i9;
            this.f692x = new J();
            Handler handler = new Handler(looper);
            x0 x0Var = (x0) c0026t.f1007c.get();
            t0[] a2 = x0Var.a(handler, i9, i9, i9, i9);
            this.f676g = a2;
            AbstractC1506a.i(a2.length > 0);
            this.f678h = new t0[a2.length];
            int i10 = 0;
            while (true) {
                t0[] t0VarArr = this.f678h;
                if (i10 >= t0VarArr.length) {
                    break;
                }
                x0Var.b(this.f676g[i10]);
                t0VarArr[i10] = null;
                i10++;
            }
            this.f679i = (V0.t) c0026t.f1009e.get();
            this.f686r = (S0.I) c0026t.f1008d.get();
            this.f689u = (W0.d) c0026t.f1011g.get();
            this.f685q = c0026t.m;
            this.f650J = c0026t.f1016n;
            this.f649I = c0026t.f1017o;
            this.f688t = looper;
            this.f690v = c1523r;
            this.f674f = this;
            this.m = new C1517l(looper, c1523r, new D(this));
            this.f682n = new CopyOnWriteArraySet();
            this.f684p = new ArrayList();
            this.f651K = new S0.m0();
            this.f652L = C0027u.f1024a;
            t0[] t0VarArr2 = this.f676g;
            this.f667b = new V0.u(new v0[t0VarArr2.length], new V0.r[t0VarArr2.length], v0.W.f16854b, null);
            this.f683o = new C1350M();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i11 = 0; i11 < 20; i11++) {
                int i12 = iArr[i11];
                AbstractC1506a.i(!false);
                sparseBooleanArray.append(i12, true);
            }
            this.f679i.getClass();
            AbstractC1506a.i(!false);
            sparseBooleanArray.append(29, true);
            AbstractC1506a.i(!false);
            C1370m c1370m = new C1370m(sparseBooleanArray);
            this.f669c = new C1345H(c1370m);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i13 = 0; i13 < c1370m.f16905a.size(); i13++) {
                int a4 = c1370m.a(i13);
                AbstractC1506a.i(!false);
                sparseBooleanArray2.append(a4, true);
            }
            AbstractC1506a.i(!false);
            sparseBooleanArray2.append(4, true);
            AbstractC1506a.i(!false);
            sparseBooleanArray2.append(10, true);
            AbstractC1506a.i(!false);
            this.f653M = new C1345H(new C1370m(sparseBooleanArray2));
            this.f680j = this.f690v.a(this.f688t, null);
            D d4 = new D(this);
            this.f681k = d4;
            this.f673e0 = n0.k(this.f667b);
            this.f687s.N(this.f674f, this.f688t);
            D0.o oVar = new D0.o(c0026t.f1023u);
            V v9 = new V(this.f672e, this.f676g, this.f678h, this.f679i, this.f667b, (C0018k) c0026t.f1010f.get(), this.f689u, this.f644D, this.f645E, this.f687s, this.f650J, c0026t.f1018p, c0026t.f1019q, this.f688t, this.f690v, d4, oVar, this.f652L, this.f692x);
            C1525t c1525t = v9.f773u;
            this.l = v9;
            Looper looper2 = v9.f775w;
            this.f662W = 1.0f;
            this.f644D = 0;
            C1338A c1338a = C1338A.f16729B;
            this.f654N = c1338a;
            this.d0 = c1338a;
            this.f675f0 = -1;
            C1483s c1483s = x0.c.f17419b;
            this.f664Y = true;
            D0.f fVar = this.f687s;
            fVar.getClass();
            this.m.a(fVar);
            W0.d dVar = this.f689u;
            Handler handler2 = new Handler(this.f688t);
            D0.f fVar2 = this.f687s;
            W0.g gVar = (W0.g) dVar;
            gVar.getClass();
            fVar2.getClass();
            E0.x xVar = gVar.f7194c;
            xVar.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) xVar.f2012b;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                W0.c cVar = (W0.c) it.next();
                if (cVar.f7176b == fVar2) {
                    cVar.f7177c = true;
                    copyOnWriteArrayList.remove(cVar);
                }
            }
            copyOnWriteArrayList.add(new W0.c(handler2, fVar2));
            this.f682n.add(this.f691w);
            if (Build.VERSION.SDK_INT >= 31) {
                this.f690v.a(v9.f775w, null).c(new G(this.f672e, c0026t.f1021s, this, oVar));
            }
            D2.n nVar = new D2.n((Object) 0, looper2, this.f688t, this.f690v, new D(this));
            this.f643C = nVar;
            nVar.i(new A6.m(this, 3));
            C0010c c0010c = new C0010c(c0026t.f1005a, looper2, c0026t.f1013i, this.f691w, this.f690v);
            this.f693y = c0010c;
            c0010c.r();
            this.f694z = new B0(context, looper2, this.f690v, 0);
            this.f641A = new B0(context, looper2, this.f690v, 1);
            int i14 = C1366i.f16892c;
            this.f670c0 = v0.a0.f16865d;
            this.f660U = C1522q.f17720c;
            c1525t.a(38, this.f649I).b();
            C1361d c1361d = this.f661V;
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(31, 0, 0, c1361d);
            b9.b();
            K(this.f661V, 1, 3);
            K(Integer.valueOf(this.f659T), 2, 4);
            K(0, 2, 5);
            K(Boolean.valueOf(this.f663X), 1, 9);
            K(this.f692x, 6, 8);
            K(Integer.valueOf(this.f666a0), -1, 16);
            this.f671d.c();
        } catch (Throwable th) {
            this.f671d.c();
            throw th;
        }
    }

    public static long A(n0 n0Var) {
        C1351N c1351n = new C1351N();
        C1350M c1350m = new C1350M();
        n0Var.f961a.g(n0Var.f962b.f5898a, c1350m);
        long j9 = n0Var.f963c;
        if (j9 != -9223372036854775807L) {
            return c1350m.f16784e + j9;
        }
        return n0Var.f961a.m(c1350m.f16782c, c1351n, 0L).l;
    }

    public static n0 C(n0 n0Var, int i9) {
        n0 h9 = n0Var.h(i9);
        return (i9 == 1 || i9 == 4) ? h9.b(false) : h9;
    }

    public final boolean B() {
        Y();
        return this.f673e0.f962b.b();
    }

    public final n0 D(n0 n0Var, AbstractC1352O abstractC1352O, Pair pair) {
        List list;
        AbstractC1506a.c(abstractC1352O.p() || pair != null);
        AbstractC1352O abstractC1352O2 = n0Var.f961a;
        long p9 = p(n0Var);
        n0 j9 = n0Var.j(abstractC1352O);
        if (abstractC1352O.p()) {
            S0.J j10 = n0.f960u;
            long M8 = AbstractC1527v.M(this.f677g0);
            n0 c3 = j9.d(j10, M8, M8, M8, 0L, S0.t0.f6165d, this.f667b, x4.i0.f17552e).c(j10);
            c3.f975q = c3.f977s;
            return c3;
        }
        Object obj = j9.f962b.f5898a;
        boolean equals = obj.equals(pair.first);
        S0.J j11 = !equals ? new S0.J(pair.first) : j9.f962b;
        long longValue = ((Long) pair.second).longValue();
        long M9 = AbstractC1527v.M(p9);
        if (!abstractC1352O2.p()) {
            M9 -= abstractC1352O2.g(obj, this.f683o).f16784e;
        }
        if (!equals || longValue < M9) {
            S0.J j12 = j11;
            AbstractC1506a.i(!j12.b());
            S0.t0 t0Var = !equals ? S0.t0.f6165d : j9.f968h;
            V0.u uVar = !equals ? this.f667b : j9.f969i;
            if (equals) {
                list = j9.f970j;
            } else {
                C1448I c1448i = AbstractC1451L.f17499b;
                list = x4.i0.f17552e;
            }
            n0 c9 = j9.d(j12, longValue, longValue, longValue, 0L, t0Var, uVar, list).c(j12);
            c9.f975q = longValue;
            return c9;
        }
        if (longValue != M9) {
            S0.J j13 = j11;
            AbstractC1506a.i(!j13.b());
            long max = Math.max(0L, j9.f976r - (longValue - M9));
            long j14 = j9.f975q;
            if (j9.f971k.equals(j9.f962b)) {
                j14 = longValue + max;
            }
            n0 d4 = j9.d(j13, longValue, longValue, longValue, max, j9.f968h, j9.f969i, j9.f970j);
            d4.f975q = j14;
            return d4;
        }
        int b9 = abstractC1352O.b(j9.f971k.f5898a);
        if (b9 != -1 && abstractC1352O.f(b9, this.f683o, false).f16782c == abstractC1352O.g(j11.f5898a, this.f683o).f16782c) {
            return j9;
        }
        abstractC1352O.g(j11.f5898a, this.f683o);
        long a2 = j11.b() ? this.f683o.a(j11.f5899b, j11.f5900c) : this.f683o.f16783d;
        S0.J j15 = j11;
        n0 c10 = j9.d(j15, j9.f977s, j9.f977s, j9.f964d, a2 - j9.f977s, j9.f968h, j9.f969i, j9.f970j).c(j15);
        c10.f975q = a2;
        return c10;
    }

    public final Pair E(AbstractC1352O abstractC1352O, int i9, long j9) {
        if (abstractC1352O.p()) {
            this.f675f0 = i9;
            if (j9 == -9223372036854775807L) {
                j9 = 0;
            }
            this.f677g0 = j9;
            return null;
        }
        if (i9 == -1 || i9 >= abstractC1352O.o()) {
            i9 = abstractC1352O.a(this.f645E);
            j9 = AbstractC1527v.Y(abstractC1352O.m(i9, (C1351N) this.f10757a, 0L).l);
        }
        return abstractC1352O.i((C1351N) this.f10757a, this.f683o, i9, AbstractC1527v.M(j9));
    }

    public final void F(final int i9, final int i10) {
        C1522q c1522q = this.f660U;
        if (i9 == c1522q.f17721a && i10 == c1522q.f17722b) {
            return;
        }
        this.f660U = new C1522q(i9, i10);
        this.m.e(24, new InterfaceC1514i() { // from class: C0.A
            @Override // y0.InterfaceC1514i
            public final void invoke(Object obj) {
                ((InterfaceC1346I) obj).z(i9, i10);
            }
        });
        K(new C1522q(i9, i10), 2, 14);
    }

    public final void G() {
        Y();
        n0 n0Var = this.f673e0;
        if (n0Var.f965e != 1) {
            return;
        }
        n0 f9 = n0Var.f(null);
        n0 C8 = C(f9, f9.f961a.p() ? 4 : 2);
        this.f646F++;
        C1525t c1525t = this.l.f773u;
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(29);
        b9.b();
        W(C8, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void H() {
        String str;
        boolean z8;
        int i9 = 1;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.8.0] [");
        sb.append(AbstractC1527v.f17731a);
        sb.append("] [");
        HashSet hashSet = AbstractC1382y.f17015a;
        synchronized (AbstractC1382y.class) {
            str = AbstractC1382y.f17016b;
        }
        sb.append(str);
        sb.append("]");
        AbstractC1506a.r("ExoPlayerImpl", sb.toString());
        Y();
        this.f693y.r();
        this.f694z.q(false);
        this.f641A.q(false);
        V v9 = this.l;
        if (v9.f744U || !v9.f775w.getThread().isAlive()) {
            z8 = true;
        } else {
            v9.f744U = true;
            C1510e c1510e = new C1510e(v9.f727C);
            v9.f773u.a(7, c1510e).b();
            z8 = c1510e.b(v9.f732H);
        }
        if (!z8) {
            this.m.e(10, new C0025s(i9));
        }
        this.m.d();
        this.f680j.f17726a.removeCallbacksAndMessages(null);
        W0.d dVar = this.f689u;
        D0.f fVar = this.f687s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((W0.g) dVar).f7194c.f2012b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            W0.c cVar = (W0.c) it.next();
            if (cVar.f7176b == fVar) {
                cVar.f7177c = true;
                copyOnWriteArrayList.remove(cVar);
            }
        }
        n0 n0Var = this.f673e0;
        if (n0Var.f974p) {
            this.f673e0 = n0Var.a();
        }
        n0 C8 = C(this.f673e0, 1);
        this.f673e0 = C8;
        n0 c3 = C8.c(C8.f962b);
        this.f673e0 = c3;
        c3.f975q = c3.f977s;
        this.f673e0.f976r = 0L;
        D0.f fVar2 = this.f687s;
        C1525t c1525t = fVar2.f1263u;
        AbstractC1506a.j(c1525t);
        c1525t.c(new A6.m(fVar2, 6));
        J();
        Surface surface = this.f656Q;
        if (surface != null) {
            surface.release();
            this.f656Q = null;
        }
        C1483s c1483s = x0.c.f17419b;
        this.f668b0 = true;
    }

    public final void I(int i9, int i10) {
        Y();
        AbstractC1506a.c(i9 >= 0 && i10 >= i9);
        ArrayList arrayList = this.f684p;
        int size = arrayList.size();
        int min = Math.min(i10, size);
        if (i9 >= size || i9 == min) {
            return;
        }
        n0 n0Var = this.f673e0;
        int w9 = w(n0Var);
        long p9 = p(n0Var);
        int size2 = arrayList.size();
        this.f646F++;
        for (int i11 = min - 1; i11 >= i9; i11--) {
            arrayList.remove(i11);
        }
        this.f651K = this.f651K.c(i9, min);
        s0 s0Var = new s0(arrayList, this.f651K);
        n0 D8 = D(n0Var, s0Var, y(n0Var.f961a, s0Var, w9, p9));
        int i12 = D8.f965e;
        if (i12 != 1 && i12 != 4 && i9 < min && min == size2 && w9 >= D8.f961a.o()) {
            D8 = C(D8, 4);
        }
        S0.m0 m0Var = this.f651K;
        C1525t c1525t = this.l.f773u;
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(20, i9, min, m0Var);
        b9.b();
        W(D8, 0, !D8.f962b.f5898a.equals(this.f673e0.f962b.f5898a), 4, u(D8), -1, false);
    }

    public final void J() {
        SurfaceHolder surfaceHolder = this.f657R;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f691w);
            this.f657R = null;
        }
    }

    public final void K(Object obj, int i9, int i10) {
        V v9;
        t0[] t0VarArr = this.f676g;
        int length = t0VarArr.length;
        int i11 = 0;
        while (true) {
            v9 = this.l;
            if (i11 >= length) {
                break;
            }
            t0 t0Var = t0VarArr[i11];
            if (i9 == -1 || t0Var.g() == i9) {
                int w9 = w(this.f673e0);
                AbstractC1352O abstractC1352O = this.f673e0.f961a;
                if (w9 == -1) {
                    w9 = 0;
                }
                q0 q0Var = new q0(v9, t0Var, abstractC1352O, w9, v9.f775w);
                AbstractC1506a.i(!q0Var.f993f);
                q0Var.f990c = i10;
                AbstractC1506a.i(!q0Var.f993f);
                q0Var.f991d = obj;
                q0Var.b();
            }
            i11++;
        }
        for (t0 t0Var2 : this.f678h) {
            if (t0Var2 != null && (i9 == -1 || t0Var2.g() == i9)) {
                int w10 = w(this.f673e0);
                AbstractC1352O abstractC1352O2 = this.f673e0.f961a;
                if (w10 == -1) {
                    w10 = 0;
                }
                q0 q0Var2 = new q0(v9, t0Var2, abstractC1352O2, w10, v9.f775w);
                AbstractC1506a.i(!q0Var2.f993f);
                q0Var2.f990c = i10;
                AbstractC1506a.i(!q0Var2.f993f);
                q0Var2.f991d = obj;
                q0Var2.b();
            }
        }
    }

    public final void L(C1361d c1361d, boolean z8) {
        Y();
        if (this.f668b0) {
            return;
        }
        boolean equals = Objects.equals(this.f661V, c1361d);
        C1517l c1517l = this.m;
        if (!equals) {
            this.f661V = c1361d;
            K(c1361d, 1, 3);
            c1517l.c(20, new C0030x(c1361d, 1));
        }
        C1361d c1361d2 = this.f661V;
        C1525t c1525t = this.l.f773u;
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(31, z8 ? 1 : 0, 0, c1361d2);
        b9.b();
        c1517l.b();
    }

    public final void M(List list, int i9, long j9, boolean z8) {
        long j10;
        int i10;
        int i11;
        int i12 = i9;
        int w9 = w(this.f673e0);
        long t5 = t();
        this.f646F++;
        ArrayList arrayList = this.f684p;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i13 = size - 1; i13 >= 0; i13--) {
                arrayList.remove(i13);
            }
            this.f651K = this.f651K.c(0, size);
        }
        ArrayList l = l(0, list);
        s0 s0Var = new s0(arrayList, this.f651K);
        boolean p9 = s0Var.p();
        int i14 = s0Var.f998e;
        if (!p9 && i12 >= i14) {
            throw new S7.m();
        }
        if (z8) {
            i12 = s0Var.a(this.f645E);
            j10 = -9223372036854775807L;
        } else {
            if (i12 == -1) {
                i10 = w9;
                j10 = t5;
                n0 D8 = D(this.f673e0, s0Var, E(s0Var, i10, j10));
                i11 = D8.f965e;
                if (i10 != -1 && i11 != 1) {
                    i11 = (!s0Var.p() || i10 >= i14) ? 4 : 2;
                }
                n0 C8 = C(D8, i11);
                this.l.f773u.a(17, new P(l, this.f651K, i10, AbstractC1527v.M(j10))).b();
                W(C8, 0, this.f673e0.f962b.f5898a.equals(C8.f962b.f5898a) && !this.f673e0.f961a.p(), 4, u(C8), -1, false);
            }
            j10 = j9;
        }
        i10 = i12;
        n0 D82 = D(this.f673e0, s0Var, E(s0Var, i10, j10));
        i11 = D82.f965e;
        if (i10 != -1) {
            if (s0Var.p()) {
            }
        }
        n0 C82 = C(D82, i11);
        this.l.f773u.a(17, new P(l, this.f651K, i10, AbstractC1527v.M(j10))).b();
        W(C82, 0, this.f673e0.f962b.f5898a.equals(C82.f962b.f5898a) && !this.f673e0.f961a.p(), 4, u(C82), -1, false);
    }

    public final void N(C1344G c1344g) {
        Y();
        if (this.f673e0.f973o.equals(c1344g)) {
            return;
        }
        n0 g2 = this.f673e0.g(c1344g);
        this.f646F++;
        this.l.f773u.a(4, c1344g).b();
        W(g2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void O(int i9) {
        Y();
        if (this.f644D != i9) {
            this.f644D = i9;
            C1525t c1525t = this.l.f773u;
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(11, i9, 0);
            b9.b();
            B b10 = new B(i9, 0);
            C1517l c1517l = this.m;
            c1517l.c(8, b10);
            U();
            c1517l.b();
        }
    }

    public final void P(S0.m0 m0Var) {
        Y();
        int length = m0Var.f6114b.length;
        ArrayList arrayList = this.f684p;
        AbstractC1506a.c(length == arrayList.size());
        this.f651K = m0Var;
        s0 s0Var = new s0(arrayList, this.f651K);
        n0 D8 = D(this.f673e0, s0Var, E(s0Var, s(), t()));
        this.f646F++;
        this.l.f773u.a(21, m0Var).b();
        W(D8, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void Q(Surface surface) {
        Surface surface2 = this.P;
        boolean z8 = true;
        boolean z9 = (surface2 == null || surface2 == surface) ? false : true;
        long j9 = z9 ? this.f642B : -9223372036854775807L;
        V v9 = this.l;
        if (!v9.f744U && v9.f775w.getThread().isAlive()) {
            C1510e c1510e = new C1510e(v9.f727C);
            v9.f773u.a(30, new Pair(surface, c1510e)).b();
            if (j9 != -9223372036854775807L) {
                z8 = c1510e.b(j9);
            }
        }
        if (z9) {
            Surface surface3 = this.P;
            Surface surface4 = this.f656Q;
            if (surface3 == surface4) {
                surface4.release();
                this.f656Q = null;
            }
        }
        this.P = surface;
        if (z8) {
            return;
        }
        T(new C0023p(2, new B6.b("Detaching surface timed out."), 1003));
    }

    public final void R(Surface surface) {
        Y();
        J();
        Q(surface);
        int i9 = surface == null ? 0 : -1;
        F(i9, i9);
    }

    public final void S(float f9) {
        Y();
        final float h9 = AbstractC1527v.h(f9, 0.0f, 1.0f);
        if (this.f662W == h9) {
            return;
        }
        this.f662W = h9;
        this.l.f773u.a(32, Float.valueOf(h9)).b();
        this.m.e(22, new InterfaceC1514i() { // from class: C0.z
            @Override // y0.InterfaceC1514i
            public final void invoke(Object obj) {
                ((InterfaceC1346I) obj).q(h9);
            }
        });
    }

    public final void T(C0023p c0023p) {
        n0 n0Var = this.f673e0;
        n0 c3 = n0Var.c(n0Var.f962b);
        c3.f975q = c3.f977s;
        c3.f976r = 0L;
        n0 C8 = C(c3, 1);
        if (c0023p != null) {
            C8 = C8.f(c0023p);
        }
        n0 n0Var2 = C8;
        this.f646F++;
        C1525t c1525t = this.l.f773u;
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(6);
        b9.b();
        W(n0Var2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void U() {
        int k2;
        int e9;
        C1345H c1345h = this.f653M;
        String str = AbstractC1527v.f17731a;
        L l = this.f674f;
        boolean B8 = l.B();
        AbstractC1352O v9 = l.v();
        boolean p9 = v9.p();
        C1351N c1351n = (C1351N) l.f10757a;
        boolean z8 = !p9 && v9.m(l.s(), c1351n, 0L).f16796h;
        AbstractC1352O v10 = l.v();
        if (v10.p()) {
            k2 = -1;
        } else {
            int s5 = l.s();
            l.Y();
            int i9 = l.f644D;
            if (i9 == 1) {
                i9 = 0;
            }
            l.Y();
            k2 = v10.k(s5, i9, l.f645E);
        }
        boolean z9 = k2 != -1;
        AbstractC1352O v11 = l.v();
        if (v11.p()) {
            e9 = -1;
        } else {
            int s9 = l.s();
            l.Y();
            int i10 = l.f644D;
            if (i10 == 1) {
                i10 = 0;
            }
            l.Y();
            e9 = v11.e(s9, i10, l.f645E);
        }
        boolean z10 = e9 != -1;
        AbstractC1352O v12 = l.v();
        boolean z11 = !v12.p() && v12.m(l.s(), c1351n, 0L).a();
        AbstractC1352O v13 = l.v();
        boolean z12 = !v13.p() && v13.m(l.s(), c1351n, 0L).f16797i;
        boolean p10 = l.v().p();
        C0363a c0363a = new C0363a(29);
        C1370m c1370m = this.f669c.f16767a;
        D2.p pVar = (D2.p) c0363a.f8461b;
        pVar.getClass();
        for (int i11 = 0; i11 < c1370m.f16905a.size(); i11++) {
            pVar.a(c1370m.a(i11));
        }
        boolean z13 = !B8;
        c0363a.i(4, z13);
        c0363a.i(5, z8 && !B8);
        c0363a.i(6, z9 && !B8);
        c0363a.i(7, !p10 && (z9 || !z11 || z8) && !B8);
        c0363a.i(8, z10 && !B8);
        c0363a.i(9, !p10 && (z10 || (z11 && z12)) && !B8);
        c0363a.i(10, z13);
        c0363a.i(11, z8 && !B8);
        c0363a.i(12, z8 && !B8);
        C1345H c1345h2 = new C1345H(pVar.c());
        this.f653M = c1345h2;
        if (c1345h2.equals(c1345h)) {
            return;
        }
        this.m.c(13, new D(this));
    }

    public final void V(int i9, boolean z8) {
        n0 n0Var = this.f673e0;
        int i10 = n0Var.f972n;
        int i11 = (i10 != 1 || z8) ? 0 : 1;
        if (n0Var.l == z8 && i10 == i11 && n0Var.m == i9) {
            return;
        }
        this.f646F++;
        if (n0Var.f974p) {
            n0Var = n0Var.a();
        }
        n0 e9 = n0Var.e(i9, i11, z8);
        C1525t c1525t = this.l.f773u;
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(1, z8 ? 1 : 0, i9 | (i11 << 4));
        b9.b();
        W(e9, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03d2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(final n0 n0Var, int i9, boolean z8, int i10, long j9, int i11, boolean z9) {
        int i12;
        int i13;
        int i14;
        Pair pair;
        int i15;
        boolean booleanValue;
        C1381x c1381x;
        List list;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        int i20;
        V0.u uVar;
        V0.u uVar2;
        int i21;
        Object obj;
        C1381x c1381x2;
        Object obj2;
        int i22;
        long j10;
        long j11;
        long j12;
        long A8;
        Object obj3;
        C1381x c1381x3;
        Object obj4;
        int i23;
        n0 n0Var2 = this.f673e0;
        this.f673e0 = n0Var;
        boolean equals = n0Var2.f961a.equals(n0Var.f961a);
        AbstractC1352O abstractC1352O = n0Var2.f961a;
        AbstractC1352O abstractC1352O2 = n0Var.f961a;
        if (abstractC1352O2.p() && abstractC1352O.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i12 = 3;
        } else {
            i12 = 3;
            if (abstractC1352O2.p() == abstractC1352O.p()) {
                S0.J j13 = n0Var2.f962b;
                Object obj5 = j13.f5898a;
                i13 = 2;
                C1350M c1350m = this.f683o;
                int i24 = abstractC1352O.g(obj5, c1350m).f16782c;
                C1351N c1351n = (C1351N) this.f10757a;
                Object obj6 = abstractC1352O.m(i24, c1351n, 0L).f16789a;
                S0.J j14 = n0Var.f962b;
                i14 = 0;
                if (obj6.equals(abstractC1352O2.m(abstractC1352O2.g(j14.f5898a, c1350m).f16782c, c1351n, 0L).f16789a)) {
                    pair = (z8 && i10 == 0 && j13.f5901d < j14.f5901d) ? new Pair(Boolean.TRUE, 0) : (z8 && i10 == 1 && z9) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
                } else {
                    if (z8 && i10 == 0) {
                        i15 = 1;
                    } else if (z8 && i10 == 1) {
                        i15 = 2;
                    } else {
                        if (equals) {
                            throw new IllegalStateException();
                        }
                        i15 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i15));
                }
                booleanValue = ((Boolean) pair.first).booleanValue();
                int intValue = ((Integer) pair.second).intValue();
                if (booleanValue) {
                    c1381x = null;
                } else {
                    c1381x = !n0Var.f961a.p() ? n0Var.f961a.m(n0Var.f961a.g(n0Var.f962b.f5898a, this.f683o).f16782c, (C1351N) this.f10757a, 0L).f16791c : null;
                    this.d0 = C1338A.f16729B;
                }
                if (!booleanValue || !n0Var2.f970j.equals(n0Var.f970j)) {
                    C1383z a2 = this.d0.a();
                    list = n0Var.f970j;
                    for (i16 = i14; i16 < list.size(); i16++) {
                        C1340C c1340c = (C1340C) list.get(i16);
                        int i25 = i14;
                        while (true) {
                            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
                            if (i25 < interfaceC1339BArr.length) {
                                interfaceC1339BArr[i25].c(a2);
                                i25++;
                            }
                        }
                    }
                    this.d0 = new C1338A(a2);
                }
                C1338A n2 = n();
                boolean equals2 = n2.equals(this.f654N);
                this.f654N = n2;
                i17 = n0Var2.l == n0Var.l ? 1 : i14;
                i18 = n0Var2.f965e == n0Var.f965e ? 1 : i14;
                if (i18 == 0 || i17 != 0) {
                    X();
                }
                i19 = n0Var2.f967g == n0Var.f967g ? 1 : i14;
                if (!equals) {
                    this.m.c(i14, new C(n0Var, i9, 0));
                }
                if (z8) {
                    z10 = booleanValue;
                    z11 = equals2;
                    i20 = i18;
                } else {
                    C1350M c1350m2 = new C1350M();
                    if (n0Var2.f961a.p()) {
                        z10 = booleanValue;
                        z11 = equals2;
                        i20 = i18;
                        i21 = i11;
                        obj = null;
                        c1381x2 = null;
                        obj2 = null;
                        i22 = -1;
                    } else {
                        Object obj7 = n0Var2.f962b.f5898a;
                        n0Var2.f961a.g(obj7, c1350m2);
                        int i26 = c1350m2.f16782c;
                        int b9 = n0Var2.f961a.b(obj7);
                        z10 = booleanValue;
                        z11 = equals2;
                        i20 = i18;
                        obj = n0Var2.f961a.m(i26, (C1351N) this.f10757a, 0L).f16789a;
                        c1381x2 = ((C1351N) this.f10757a).f16791c;
                        obj2 = obj7;
                        i21 = i26;
                        i22 = b9;
                    }
                    if (i10 == 0) {
                        if (n0Var2.f962b.b()) {
                            S0.J j15 = n0Var2.f962b;
                            j12 = c1350m2.a(j15.f5899b, j15.f5900c);
                            A8 = A(n0Var2);
                        } else if (n0Var2.f962b.f5902e != -1) {
                            j12 = A(this.f673e0);
                            A8 = j12;
                        } else {
                            j10 = c1350m2.f16784e;
                            j11 = c1350m2.f16783d;
                            j12 = j10 + j11;
                            A8 = j12;
                        }
                    } else if (n0Var2.f962b.b()) {
                        j12 = n0Var2.f977s;
                        A8 = A(n0Var2);
                    } else {
                        j10 = c1350m2.f16784e;
                        j11 = n0Var2.f977s;
                        j12 = j10 + j11;
                        A8 = j12;
                    }
                    long Y3 = AbstractC1527v.Y(j12);
                    long Y8 = AbstractC1527v.Y(A8);
                    S0.J j16 = n0Var2.f962b;
                    C1347J c1347j = new C1347J(obj, i21, c1381x2, obj2, i22, Y3, Y8, j16.f5899b, j16.f5900c);
                    int s5 = s();
                    if (this.f673e0.f961a.p()) {
                        obj3 = null;
                        c1381x3 = null;
                        obj4 = null;
                        i23 = -1;
                    } else {
                        n0 n0Var3 = this.f673e0;
                        Object obj8 = n0Var3.f962b.f5898a;
                        n0Var3.f961a.g(obj8, this.f683o);
                        int b10 = this.f673e0.f961a.b(obj8);
                        AbstractC1352O abstractC1352O3 = this.f673e0.f961a;
                        C1351N c1351n2 = (C1351N) this.f10757a;
                        i23 = b10;
                        obj4 = obj8;
                        obj3 = abstractC1352O3.m(s5, c1351n2, 0L).f16789a;
                        c1381x3 = c1351n2.f16791c;
                    }
                    long Y9 = AbstractC1527v.Y(j9);
                    long Y10 = this.f673e0.f962b.b() ? AbstractC1527v.Y(A(this.f673e0)) : Y9;
                    S0.J j17 = this.f673e0.f962b;
                    this.m.c(11, new F(i10, c1347j, new C1347J(obj3, s5, c1381x3, obj4, i23, Y9, Y10, j17.f5899b, j17.f5900c)));
                }
                if (z10) {
                    this.m.c(1, new C(c1381x, intValue, 1));
                }
                if (n0Var2.f966f != n0Var.f966f) {
                    final int i27 = 8;
                    this.m.c(10, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i27) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                    if (n0Var.f966f != null) {
                        final int i28 = 9;
                        this.m.c(10, new InterfaceC1514i() { // from class: C0.w
                            @Override // y0.InterfaceC1514i
                            public final void invoke(Object obj9) {
                                InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                                switch (i28) {
                                    case 0:
                                        interfaceC1346I.B(n0Var.f969i.f7022d);
                                        break;
                                    case 1:
                                        n0 n0Var4 = n0Var;
                                        boolean z12 = n0Var4.f967g;
                                        interfaceC1346I.getClass();
                                        interfaceC1346I.j(n0Var4.f967g);
                                        break;
                                    case 2:
                                        n0 n0Var5 = n0Var;
                                        interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                        break;
                                    case 3:
                                        interfaceC1346I.s(n0Var.f965e);
                                        break;
                                    case 4:
                                        n0 n0Var6 = n0Var;
                                        interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                        break;
                                    case 5:
                                        interfaceC1346I.b(n0Var.f972n);
                                        break;
                                    case 6:
                                        interfaceC1346I.G(n0Var.m());
                                        break;
                                    case 7:
                                        interfaceC1346I.e(n0Var.f973o);
                                        break;
                                    case 8:
                                        interfaceC1346I.A(n0Var.f966f);
                                        break;
                                    default:
                                        interfaceC1346I.h(n0Var.f966f);
                                        break;
                                }
                            }
                        });
                    }
                }
                uVar = n0Var2.f969i;
                uVar2 = n0Var.f969i;
                if (uVar != uVar2) {
                    V0.t tVar = this.f679i;
                    D2.n nVar = uVar2.f7023e;
                    tVar.getClass();
                    final int i29 = 0;
                    this.m.c(i13, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i29) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (!z11) {
                    this.m.c(14, new C0030x(this.f654N, 0));
                }
                if (i19 != 0) {
                    final int i30 = 1;
                    this.m.c(i12, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i30) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (i20 == 0 || i17 != 0) {
                    final int i31 = 2;
                    this.m.c(-1, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i31) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (i20 != 0) {
                    final int i32 = 3;
                    this.m.c(4, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i32) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (i17 == 0 || n0Var2.m != n0Var.m) {
                    final int i33 = 4;
                    this.m.c(5, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i33) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (n0Var2.f972n != n0Var.f972n) {
                    final int i34 = 5;
                    this.m.c(6, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i34) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (n0Var2.m() != n0Var.m()) {
                    final int i35 = 6;
                    this.m.c(7, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i35) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                if (!n0Var2.f973o.equals(n0Var.f973o)) {
                    final int i36 = 7;
                    this.m.c(12, new InterfaceC1514i() { // from class: C0.w
                        @Override // y0.InterfaceC1514i
                        public final void invoke(Object obj9) {
                            InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                            switch (i36) {
                                case 0:
                                    interfaceC1346I.B(n0Var.f969i.f7022d);
                                    break;
                                case 1:
                                    n0 n0Var4 = n0Var;
                                    boolean z12 = n0Var4.f967g;
                                    interfaceC1346I.getClass();
                                    interfaceC1346I.j(n0Var4.f967g);
                                    break;
                                case 2:
                                    n0 n0Var5 = n0Var;
                                    interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                                    break;
                                case 3:
                                    interfaceC1346I.s(n0Var.f965e);
                                    break;
                                case 4:
                                    n0 n0Var6 = n0Var;
                                    interfaceC1346I.p(n0Var6.m, n0Var6.l);
                                    break;
                                case 5:
                                    interfaceC1346I.b(n0Var.f972n);
                                    break;
                                case 6:
                                    interfaceC1346I.G(n0Var.m());
                                    break;
                                case 7:
                                    interfaceC1346I.e(n0Var.f973o);
                                    break;
                                case 8:
                                    interfaceC1346I.A(n0Var.f966f);
                                    break;
                                default:
                                    interfaceC1346I.h(n0Var.f966f);
                                    break;
                            }
                        }
                    });
                }
                U();
                this.m.b();
                if (n0Var2.f974p == n0Var.f974p) {
                    Iterator it = this.f682n.iterator();
                    while (it.hasNext()) {
                        ((I) it.next()).f636a.X();
                    }
                    return;
                }
                return;
            }
            pair = new Pair(Boolean.TRUE, 3);
        }
        i13 = 2;
        i14 = 0;
        booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue2 = ((Integer) pair.second).intValue();
        if (booleanValue) {
        }
        if (!booleanValue) {
        }
        C1383z a22 = this.d0.a();
        list = n0Var.f970j;
        while (i16 < list.size()) {
        }
        this.d0 = new C1338A(a22);
        C1338A n22 = n();
        boolean equals22 = n22.equals(this.f654N);
        this.f654N = n22;
        if (n0Var2.l == n0Var.l) {
        }
        if (n0Var2.f965e == n0Var.f965e) {
        }
        if (i18 == 0) {
        }
        X();
        if (n0Var2.f967g == n0Var.f967g) {
        }
        if (!equals) {
        }
        if (z8) {
        }
        if (z10) {
        }
        if (n0Var2.f966f != n0Var.f966f) {
        }
        uVar = n0Var2.f969i;
        uVar2 = n0Var.f969i;
        if (uVar != uVar2) {
        }
        if (!z11) {
        }
        if (i19 != 0) {
        }
        if (i20 == 0) {
        }
        final int i312 = 2;
        this.m.c(-1, new InterfaceC1514i() { // from class: C0.w
            @Override // y0.InterfaceC1514i
            public final void invoke(Object obj9) {
                InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                switch (i312) {
                    case 0:
                        interfaceC1346I.B(n0Var.f969i.f7022d);
                        break;
                    case 1:
                        n0 n0Var4 = n0Var;
                        boolean z12 = n0Var4.f967g;
                        interfaceC1346I.getClass();
                        interfaceC1346I.j(n0Var4.f967g);
                        break;
                    case 2:
                        n0 n0Var5 = n0Var;
                        interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                        break;
                    case 3:
                        interfaceC1346I.s(n0Var.f965e);
                        break;
                    case 4:
                        n0 n0Var6 = n0Var;
                        interfaceC1346I.p(n0Var6.m, n0Var6.l);
                        break;
                    case 5:
                        interfaceC1346I.b(n0Var.f972n);
                        break;
                    case 6:
                        interfaceC1346I.G(n0Var.m());
                        break;
                    case 7:
                        interfaceC1346I.e(n0Var.f973o);
                        break;
                    case 8:
                        interfaceC1346I.A(n0Var.f966f);
                        break;
                    default:
                        interfaceC1346I.h(n0Var.f966f);
                        break;
                }
            }
        });
        if (i20 != 0) {
        }
        if (i17 == 0) {
        }
        final int i332 = 4;
        this.m.c(5, new InterfaceC1514i() { // from class: C0.w
            @Override // y0.InterfaceC1514i
            public final void invoke(Object obj9) {
                InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj9;
                switch (i332) {
                    case 0:
                        interfaceC1346I.B(n0Var.f969i.f7022d);
                        break;
                    case 1:
                        n0 n0Var4 = n0Var;
                        boolean z12 = n0Var4.f967g;
                        interfaceC1346I.getClass();
                        interfaceC1346I.j(n0Var4.f967g);
                        break;
                    case 2:
                        n0 n0Var5 = n0Var;
                        interfaceC1346I.o(n0Var5.f965e, n0Var5.l);
                        break;
                    case 3:
                        interfaceC1346I.s(n0Var.f965e);
                        break;
                    case 4:
                        n0 n0Var6 = n0Var;
                        interfaceC1346I.p(n0Var6.m, n0Var6.l);
                        break;
                    case 5:
                        interfaceC1346I.b(n0Var.f972n);
                        break;
                    case 6:
                        interfaceC1346I.G(n0Var.m());
                        break;
                    case 7:
                        interfaceC1346I.e(n0Var.f973o);
                        break;
                    case 8:
                        interfaceC1346I.A(n0Var.f966f);
                        break;
                    default:
                        interfaceC1346I.h(n0Var.f966f);
                        break;
                }
            }
        });
        if (n0Var2.f972n != n0Var.f972n) {
        }
        if (n0Var2.m() != n0Var.m()) {
        }
        if (!n0Var2.f973o.equals(n0Var.f973o)) {
        }
        U();
        this.m.b();
        if (n0Var2.f974p == n0Var.f974p) {
        }
    }

    public final void X() {
        Y();
        int i9 = this.f673e0.f965e;
        B0 b02 = this.f641A;
        B0 b03 = this.f694z;
        if (i9 != 1) {
            if (i9 == 2 || i9 == 3) {
                Y();
                b03.q(z() && !this.f673e0.f974p);
                b02.q(z());
                return;
            } else if (i9 != 4) {
                throw new IllegalStateException();
            }
        }
        b03.q(false);
        b02.q(false);
    }

    public final void Y() {
        this.f671d.a();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f688t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            String l = B2.v.l("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f664Y) {
                throw new IllegalStateException(l);
            }
            AbstractC1506a.B("ExoPlayerImpl", l, this.f665Z ? null : new IllegalStateException());
            this.f665Z = true;
        }
    }

    @Override // com.google.crypto.tink.internal.g
    public final void h(int i9, long j9, boolean z8) {
        Y();
        if (i9 == -1) {
            return;
        }
        AbstractC1506a.c(i9 >= 0);
        AbstractC1352O abstractC1352O = this.f673e0.f961a;
        if (abstractC1352O.p() || i9 < abstractC1352O.o()) {
            D0.f fVar = this.f687s;
            if (!fVar.f1264v) {
                D0.a H8 = fVar.H();
                fVar.f1264v = true;
                fVar.M(H8, -1, new C0025s(22));
            }
            this.f646F++;
            if (B()) {
                AbstractC1506a.A("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                S s5 = new S(this.f673e0);
                s5.f(1);
                L l = this.f681k.f624a;
                l.f680j.c(new A6.l(1, l, s5));
                return;
            }
            n0 n0Var = this.f673e0;
            int i10 = n0Var.f965e;
            if (i10 == 3 || (i10 == 4 && !abstractC1352O.p())) {
                n0Var = this.f673e0.h(2);
            }
            int s9 = s();
            n0 D8 = D(n0Var, abstractC1352O, E(abstractC1352O, i9, j9));
            this.l.f773u.a(3, new U(abstractC1352O, i9, AbstractC1527v.M(j9))).b();
            W(D8, 0, true, 1, u(D8), s9, z8);
        }
    }

    public final ArrayList l(int i9, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            l0 l0Var = new l0((AbstractC0251a) list.get(i10), this.f685q);
            arrayList.add(l0Var);
            this.f684p.add(i10 + i9, new K(l0Var.f943b, l0Var.f942a));
        }
        this.f651K = this.f651K.b(i9, arrayList.size());
        return arrayList;
    }

    public final void m(int i9, ArrayList arrayList) {
        Y();
        AbstractC1506a.c(i9 >= 0);
        ArrayList arrayList2 = this.f684p;
        int min = Math.min(i9, arrayList2.size());
        if (arrayList2.isEmpty()) {
            boolean z8 = this.f675f0 == -1;
            Y();
            M(arrayList, -1, -9223372036854775807L, z8);
            return;
        }
        n0 n0Var = this.f673e0;
        AbstractC1352O abstractC1352O = n0Var.f961a;
        this.f646F++;
        ArrayList l = l(min, arrayList);
        s0 s0Var = new s0(arrayList2, this.f651K);
        n0 D8 = D(n0Var, s0Var, y(abstractC1352O, s0Var, w(n0Var), p(n0Var)));
        S0.m0 m0Var = this.f651K;
        C1525t c1525t = this.l.f773u;
        P p9 = new P(l, m0Var, -1, -9223372036854775807L);
        c1525t.getClass();
        C1524s b9 = C1525t.b();
        b9.f17724a = c1525t.f17726a.obtainMessage(18, min, 0, p9);
        b9.b();
        W(D8, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final C1338A n() {
        AbstractC1352O v9 = v();
        if (v9.p()) {
            return this.d0;
        }
        C1381x c1381x = v9.m(s(), (C1351N) this.f10757a, 0L).f16791c;
        C1383z a2 = this.d0.a();
        C1338A c1338a = c1381x.f17012d;
        if (c1338a != null) {
            CharSequence charSequence = c1338a.f16731a;
            if (charSequence != null) {
                a2.f17017a = charSequence;
            }
            CharSequence charSequence2 = c1338a.f16732b;
            if (charSequence2 != null) {
                a2.f17018b = charSequence2;
            }
            CharSequence charSequence3 = c1338a.f16733c;
            if (charSequence3 != null) {
                a2.f17019c = charSequence3;
            }
            CharSequence charSequence4 = c1338a.f16734d;
            if (charSequence4 != null) {
                a2.f17020d = charSequence4;
            }
            CharSequence charSequence5 = c1338a.f16735e;
            if (charSequence5 != null) {
                a2.f17021e = charSequence5;
            }
            byte[] bArr = c1338a.f16736f;
            if (bArr != null) {
                a2.f17022f = bArr == null ? null : (byte[]) bArr.clone();
                a2.f17023g = c1338a.f16737g;
            }
            Integer num = c1338a.f16738h;
            if (num != null) {
                a2.f17024h = num;
            }
            Integer num2 = c1338a.f16739i;
            if (num2 != null) {
                a2.f17025i = num2;
            }
            Integer num3 = c1338a.f16740j;
            if (num3 != null) {
                a2.f17026j = num3;
            }
            Boolean bool = c1338a.f16741k;
            if (bool != null) {
                a2.f17027k = bool;
            }
            Integer num4 = c1338a.l;
            if (num4 != null) {
                a2.l = num4;
            }
            Integer num5 = c1338a.m;
            if (num5 != null) {
                a2.l = num5;
            }
            Integer num6 = c1338a.f16742n;
            if (num6 != null) {
                a2.m = num6;
            }
            Integer num7 = c1338a.f16743o;
            if (num7 != null) {
                a2.f17028n = num7;
            }
            Integer num8 = c1338a.f16744p;
            if (num8 != null) {
                a2.f17029o = num8;
            }
            Integer num9 = c1338a.f16745q;
            if (num9 != null) {
                a2.f17030p = num9;
            }
            Integer num10 = c1338a.f16746r;
            if (num10 != null) {
                a2.f17031q = num10;
            }
            CharSequence charSequence6 = c1338a.f16747s;
            if (charSequence6 != null) {
                a2.f17032r = charSequence6;
            }
            CharSequence charSequence7 = c1338a.f16748t;
            if (charSequence7 != null) {
                a2.f17033s = charSequence7;
            }
            CharSequence charSequence8 = c1338a.f16749u;
            if (charSequence8 != null) {
                a2.f17034t = charSequence8;
            }
            Integer num11 = c1338a.f16750v;
            if (num11 != null) {
                a2.f17035u = num11;
            }
            Integer num12 = c1338a.f16751w;
            if (num12 != null) {
                a2.f17036v = num12;
            }
            CharSequence charSequence9 = c1338a.f16752x;
            if (charSequence9 != null) {
                a2.f17037w = charSequence9;
            }
            CharSequence charSequence10 = c1338a.f16753y;
            if (charSequence10 != null) {
                a2.f17038x = charSequence10;
            }
            Integer num13 = c1338a.f16754z;
            if (num13 != null) {
                a2.f17039y = num13;
            }
            AbstractC1451L abstractC1451L = c1338a.f16730A;
            if (!abstractC1451L.isEmpty()) {
                a2.f17040z = AbstractC1451L.D(abstractC1451L);
            }
        }
        return new C1338A(a2);
    }

    public final long o() {
        Y();
        if (B()) {
            n0 n0Var = this.f673e0;
            return n0Var.f971k.equals(n0Var.f962b) ? AbstractC1527v.Y(this.f673e0.f975q) : x();
        }
        Y();
        if (this.f673e0.f961a.p()) {
            return this.f677g0;
        }
        n0 n0Var2 = this.f673e0;
        long j9 = 0;
        if (n0Var2.f971k.f5901d != n0Var2.f962b.f5901d) {
            return AbstractC1527v.Y(n0Var2.f961a.m(s(), (C1351N) this.f10757a, 0L).m);
        }
        long j10 = n0Var2.f975q;
        if (this.f673e0.f971k.b()) {
            n0 n0Var3 = this.f673e0;
            n0Var3.f961a.g(n0Var3.f971k.f5898a, this.f683o).d(this.f673e0.f971k.f5899b);
        } else {
            j9 = j10;
        }
        n0 n0Var4 = this.f673e0;
        AbstractC1352O abstractC1352O = n0Var4.f961a;
        Object obj = n0Var4.f971k.f5898a;
        C1350M c1350m = this.f683o;
        abstractC1352O.g(obj, c1350m);
        return AbstractC1527v.Y(j9 + c1350m.f16784e);
    }

    public final long p(n0 n0Var) {
        if (!n0Var.f962b.b()) {
            return AbstractC1527v.Y(u(n0Var));
        }
        Object obj = n0Var.f962b.f5898a;
        AbstractC1352O abstractC1352O = n0Var.f961a;
        C1350M c1350m = this.f683o;
        abstractC1352O.g(obj, c1350m);
        long j9 = n0Var.f963c;
        if (j9 == -9223372036854775807L) {
            return AbstractC1527v.Y(abstractC1352O.m(w(n0Var), (C1351N) this.f10757a, 0L).l);
        }
        return AbstractC1527v.Y(j9) + AbstractC1527v.Y(c1350m.f16784e);
    }

    public final int q() {
        Y();
        if (B()) {
            return this.f673e0.f962b.f5899b;
        }
        return -1;
    }

    public final int r() {
        Y();
        if (B()) {
            return this.f673e0.f962b.f5900c;
        }
        return -1;
    }

    public final int s() {
        Y();
        int w9 = w(this.f673e0);
        if (w9 == -1) {
            return 0;
        }
        return w9;
    }

    public final long t() {
        Y();
        return AbstractC1527v.Y(u(this.f673e0));
    }

    public final long u(n0 n0Var) {
        if (n0Var.f961a.p()) {
            return AbstractC1527v.M(this.f677g0);
        }
        long l = n0Var.f974p ? n0Var.l() : n0Var.f977s;
        if (n0Var.f962b.b()) {
            return l;
        }
        AbstractC1352O abstractC1352O = n0Var.f961a;
        Object obj = n0Var.f962b.f5898a;
        C1350M c1350m = this.f683o;
        abstractC1352O.g(obj, c1350m);
        return l + c1350m.f16784e;
    }

    public final AbstractC1352O v() {
        Y();
        return this.f673e0.f961a;
    }

    public final int w(n0 n0Var) {
        if (n0Var.f961a.p()) {
            return this.f675f0;
        }
        return n0Var.f961a.g(n0Var.f962b.f5898a, this.f683o).f16782c;
    }

    public final long x() {
        Y();
        if (!B()) {
            AbstractC1352O v9 = v();
            if (v9.p()) {
                return -9223372036854775807L;
            }
            return AbstractC1527v.Y(v9.m(s(), (C1351N) this.f10757a, 0L).m);
        }
        n0 n0Var = this.f673e0;
        S0.J j9 = n0Var.f962b;
        AbstractC1352O abstractC1352O = n0Var.f961a;
        Object obj = j9.f5898a;
        C1350M c1350m = this.f683o;
        abstractC1352O.g(obj, c1350m);
        return AbstractC1527v.Y(c1350m.a(j9.f5899b, j9.f5900c));
    }

    public final Pair y(AbstractC1352O abstractC1352O, s0 s0Var, int i9, long j9) {
        if (abstractC1352O.p() || s0Var.p()) {
            boolean z8 = !abstractC1352O.p() && s0Var.p();
            return E(s0Var, z8 ? -1 : i9, z8 ? -9223372036854775807L : j9);
        }
        Pair i10 = abstractC1352O.i((C1351N) this.f10757a, this.f683o, i9, AbstractC1527v.M(j9));
        Object obj = i10.first;
        if (s0Var.b(obj) != -1) {
            return i10;
        }
        int S8 = V.S((C1351N) this.f10757a, this.f683o, this.f644D, this.f645E, obj, abstractC1352O, s0Var);
        if (S8 == -1) {
            return E(s0Var, -1, -9223372036854775807L);
        }
        C1351N c1351n = (C1351N) this.f10757a;
        s0Var.m(S8, c1351n, 0L);
        return E(s0Var, S8, AbstractC1527v.Y(c1351n.l));
    }

    public final boolean z() {
        Y();
        return this.f673e0.l;
    }
}
