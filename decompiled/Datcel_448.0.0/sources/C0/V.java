package C0;

import S0.AbstractC0251a;
import S0.C0252b;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.AbstractC1352O;
import v0.C1340C;
import v0.C1342E;
import v0.C1344G;
import v0.C1349L;
import v0.C1350M;
import v0.C1351N;
import v0.C1361d;
import v0.C1372o;
import v0.C1377t;
import v0.C1381x;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.C1448I;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1510e;
import y0.C1523r;
import y0.C1524s;
import y0.C1525t;

/* loaded from: classes.dex */
public final class V implements Handler.Callback, S0.G, o0, Y0.t {

    /* renamed from: r0, reason: collision with root package name */
    public static final long f724r0 = AbstractC1527v.Y(10000);

    /* renamed from: A, reason: collision with root package name */
    public final C0019l f725A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f726B;

    /* renamed from: C, reason: collision with root package name */
    public final C1523r f727C;

    /* renamed from: D, reason: collision with root package name */
    public final D f728D;

    /* renamed from: E, reason: collision with root package name */
    public final c0 f729E;

    /* renamed from: F, reason: collision with root package name */
    public final m0 f730F;

    /* renamed from: G, reason: collision with root package name */
    public final C0016i f731G;

    /* renamed from: H, reason: collision with root package name */
    public final long f732H;

    /* renamed from: I, reason: collision with root package name */
    public final D0.o f733I;

    /* renamed from: J, reason: collision with root package name */
    public final D0.f f734J;

    /* renamed from: K, reason: collision with root package name */
    public final C1525t f735K;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f736L;

    /* renamed from: M, reason: collision with root package name */
    public final C0012e f737M;

    /* renamed from: N, reason: collision with root package name */
    public z0 f738N;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f740Q;

    /* renamed from: R, reason: collision with root package name */
    public U f741R;

    /* renamed from: S, reason: collision with root package name */
    public n0 f742S;

    /* renamed from: T, reason: collision with root package name */
    public S f743T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f744U;

    /* renamed from: W, reason: collision with root package name */
    public boolean f746W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f747X;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f749Z;

    /* renamed from: a, reason: collision with root package name */
    public final w0[] f750a;

    /* renamed from: a0, reason: collision with root package name */
    public int f751a0;

    /* renamed from: b, reason: collision with root package name */
    public final u0[] f752b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f753b0;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f754c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f755c0;

    /* renamed from: d, reason: collision with root package name */
    public final V0.t f756d;
    public boolean d0;

    /* renamed from: e, reason: collision with root package name */
    public final V0.u f757e;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f758e0;

    /* renamed from: f, reason: collision with root package name */
    public final C0018k f759f;

    /* renamed from: f0, reason: collision with root package name */
    public int f760f0;

    /* renamed from: g0, reason: collision with root package name */
    public U f761g0;

    /* renamed from: h0, reason: collision with root package name */
    public long f762h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f763i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f764j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f765k0;

    /* renamed from: l0, reason: collision with root package name */
    public C0023p f766l0;

    /* renamed from: n0, reason: collision with root package name */
    public C0027u f768n0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f770p0;

    /* renamed from: t, reason: collision with root package name */
    public final W0.d f772t;

    /* renamed from: u, reason: collision with root package name */
    public final C1525t f773u;

    /* renamed from: v, reason: collision with root package name */
    public final t3.o f774v;

    /* renamed from: w, reason: collision with root package name */
    public final Looper f775w;

    /* renamed from: x, reason: collision with root package name */
    public final C1351N f776x;

    /* renamed from: y, reason: collision with root package name */
    public final C1350M f777y;

    /* renamed from: z, reason: collision with root package name */
    public final long f778z;

    /* renamed from: o0, reason: collision with root package name */
    public long f769o0 = -9223372036854775807L;

    /* renamed from: V, reason: collision with root package name */
    public boolean f745V = false;

    /* renamed from: q0, reason: collision with root package name */
    public float f771q0 = 1.0f;

    /* renamed from: O, reason: collision with root package name */
    public y0 f739O = y0.f1040b;

    /* renamed from: m0, reason: collision with root package name */
    public long f767m0 = -9223372036854775807L;

    /* renamed from: Y, reason: collision with root package name */
    public long f748Y = -9223372036854775807L;

    public V(Context context, t0[] t0VarArr, t0[] t0VarArr2, V0.t tVar, V0.u uVar, C0018k c0018k, W0.d dVar, int i9, boolean z8, D0.f fVar, z0 z0Var, C0016i c0016i, long j9, Looper looper, C1523r c1523r, D d4, D0.o oVar, C0027u c0027u, final Y0.t tVar2) {
        Looper looper2;
        this.f728D = d4;
        this.f756d = tVar;
        this.f757e = uVar;
        this.f759f = c0018k;
        this.f772t = dVar;
        this.f751a0 = i9;
        this.f753b0 = z8;
        this.f738N = z0Var;
        this.f731G = c0016i;
        this.f732H = j9;
        boolean z9 = false;
        this.f727C = c1523r;
        this.f733I = oVar;
        this.f768n0 = c0027u;
        this.f734J = fVar;
        this.f778z = c0018k.f930h;
        C1349L c1349l = AbstractC1352O.f16803a;
        n0 k2 = n0.k(uVar);
        this.f742S = k2;
        this.f743T = new S(k2);
        this.f752b = new u0[t0VarArr.length];
        this.f754c = new boolean[t0VarArr.length];
        V0.p pVar = (V0.p) tVar;
        pVar.getClass();
        this.f750a = new w0[t0VarArr.length];
        boolean z10 = false;
        for (int i10 = 0; i10 < t0VarArr.length; i10++) {
            t0VarArr[i10].B(i10, oVar, c1523r);
            this.f752b[i10] = t0VarArr[i10].E();
            this.f752b[i10].j(pVar);
            t0 t0Var = t0VarArr2[i10];
            if (t0Var != null) {
                t0Var.B(i10, oVar, c1523r);
                z10 = true;
            }
            w0[] w0VarArr = this.f750a;
            t0 t0Var2 = t0VarArr[i10];
            t0 t0Var3 = t0VarArr2[i10];
            w0 w0Var = new w0();
            w0Var.f1034e = t0Var2;
            w0Var.f1032c = i10;
            w0Var.f1035f = t0Var3;
            w0Var.f1033d = 0;
            w0Var.f1030a = false;
            w0Var.f1031b = false;
            w0VarArr[i10] = w0Var;
        }
        this.f736L = z10;
        this.f725A = new C0019l(this, c1523r);
        this.f726B = new ArrayList();
        this.f776x = new C1351N();
        this.f777y = new C1350M();
        AbstractC1506a.i(tVar.f7017a == null);
        tVar.f7017a = this;
        tVar.f7018b = dVar;
        this.f765k0 = true;
        C1525t a2 = c1523r.a(looper, null);
        this.f735K = a2;
        this.f729E = new c0(fVar, a2, new C0030x(this, 6), c0027u);
        this.f730F = new m0(this, fVar, a2, oVar);
        t3.o oVar2 = new t3.o();
        this.f774v = oVar2;
        synchronized (oVar2.f16299c) {
            try {
                if (((Looper) oVar2.f16300d) == null) {
                    if (oVar2.f16298b == 0 && ((HandlerThread) oVar2.f16301e) == null) {
                        z9 = true;
                    }
                    AbstractC1506a.i(z9);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    oVar2.f16301e = handlerThread;
                    handlerThread.start();
                    oVar2.f16300d = ((HandlerThread) oVar2.f16301e).getLooper();
                }
                oVar2.f16298b++;
                looper2 = (Looper) oVar2.f16300d;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f775w = looper2;
        C1525t a4 = c1523r.a(looper2, this);
        this.f773u = a4;
        this.f737M = new C0012e(context, looper2, this);
        a4.a(35, new Y0.t() { // from class: C0.N
            @Override // Y0.t
            public final void e(long j10, long j11, C1372o c1372o, MediaFormat mediaFormat) {
                V v9 = V.this;
                v9.getClass();
                tVar2.e(j10, j11, c1372o, mediaFormat);
                v9.e(j10, j11, c1372o, mediaFormat);
            }
        }).b();
    }

    public static Pair R(AbstractC1352O abstractC1352O, U u6, boolean z8, int i9, boolean z9, C1351N c1351n, C1350M c1350m) {
        int S8;
        AbstractC1352O abstractC1352O2 = u6.f721a;
        if (abstractC1352O.p()) {
            return null;
        }
        AbstractC1352O abstractC1352O3 = abstractC1352O2.p() ? abstractC1352O : abstractC1352O2;
        try {
            Pair i10 = abstractC1352O3.i(c1351n, c1350m, u6.f722b, u6.f723c);
            if (!abstractC1352O.equals(abstractC1352O3)) {
                if (abstractC1352O.b(i10.first) == -1) {
                    if (!z8 || (S8 = S(c1351n, c1350m, i9, z9, i10.first, abstractC1352O3, abstractC1352O)) == -1) {
                        return null;
                    }
                    return abstractC1352O.i(c1351n, c1350m, S8, -9223372036854775807L);
                }
                if (abstractC1352O3.g(i10.first, c1350m).f16785f && abstractC1352O3.m(c1350m.f16782c, c1351n, 0L).f16800n == abstractC1352O3.b(i10.first)) {
                    return abstractC1352O.i(c1351n, c1350m, abstractC1352O.g(i10.first, c1350m).f16782c, u6.f723c);
                }
            }
            return i10;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int S(C1351N c1351n, C1350M c1350m, int i9, boolean z8, Object obj, AbstractC1352O abstractC1352O, AbstractC1352O abstractC1352O2) {
        C1351N c1351n2 = c1351n;
        AbstractC1352O abstractC1352O3 = abstractC1352O;
        Object obj2 = abstractC1352O3.m(abstractC1352O3.g(obj, c1350m).f16782c, c1351n, 0L).f16789a;
        for (int i10 = 0; i10 < abstractC1352O2.o(); i10++) {
            if (abstractC1352O2.m(i10, c1351n, 0L).f16789a.equals(obj2)) {
                return i10;
            }
        }
        int b9 = abstractC1352O3.b(obj);
        int h9 = abstractC1352O3.h();
        int i11 = -1;
        int i12 = 0;
        while (i12 < h9 && i11 == -1) {
            AbstractC1352O abstractC1352O4 = abstractC1352O3;
            int d4 = abstractC1352O4.d(b9, c1350m, c1351n2, i9, z8);
            if (d4 == -1) {
                break;
            }
            i11 = abstractC1352O2.b(abstractC1352O4.l(d4));
            i12++;
            abstractC1352O3 = abstractC1352O4;
            b9 = d4;
            c1351n2 = c1351n;
        }
        if (i11 == -1) {
            return -1;
        }
        return abstractC1352O2.f(i11, c1350m, false).f16782c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S0.H, S0.l0, java.lang.Object] */
    public static boolean z(C0007a0 c0007a0) {
        if (c0007a0 != null) {
            try {
                ?? r12 = c0007a0.f791a;
                if (c0007a0.f795e) {
                    for (S0.j0 j0Var : c0007a0.f793c) {
                        if (j0Var != null) {
                            j0Var.a();
                        }
                    }
                } else {
                    r12.t();
                }
                if ((!c0007a0.f795e ? 0L : r12.l()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i9, S0.J j9) {
        c0 c0Var = this.f729E;
        C0007a0 c0007a0 = c0Var.f832k;
        if (c0007a0 != null && c0007a0.f797g.f808a.equals(j9)) {
            w0 w0Var = this.f750a[i9];
            C0007a0 c0007a02 = c0Var.f832k;
            int i10 = w0Var.f1033d;
            boolean z8 = (i10 == 2 || i10 == 4) && w0Var.c(c0007a02) == ((t0) w0Var.f1034e);
            boolean z9 = w0Var.f1033d == 3 && w0Var.c(c0007a02) == ((t0) w0Var.f1035f);
            if (z8 || z9) {
                return true;
            }
        }
        return false;
    }

    public final void A0(boolean z8, boolean z9) {
        long j9;
        this.f747X = z8;
        if (!z8 || z9) {
            j9 = -9223372036854775807L;
        } else {
            this.f727C.getClass();
            j9 = SystemClock.elapsedRealtime();
        }
        this.f748Y = j9;
    }

    public final boolean B() {
        C0007a0 c0007a0 = this.f729E.f830i;
        long j9 = c0007a0.f797g.f812e;
        if (c0007a0.f795e) {
            return j9 == -9223372036854775807L || this.f742S.f977s < j9 || !p0();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23, types: [S0.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [S0.l0, java.lang.Object] */
    public final void C() {
        boolean c3;
        if (z(this.f729E.l)) {
            C0007a0 c0007a0 = this.f729E.l;
            long p9 = p(!c0007a0.f795e ? 0L : c0007a0.f791a.l());
            C0007a0 c0007a02 = this.f729E.f830i;
            long j9 = q0(this.f742S.f961a, c0007a0.f797g.f808a) ? this.f731G.m : -9223372036854775807L;
            D0.o oVar = this.f733I;
            AbstractC1352O abstractC1352O = this.f742S.f961a;
            float f9 = this.f725A.z().f16764a;
            boolean z8 = this.f742S.l;
            W w9 = new W(oVar, p9, f9, this.f747X, j9);
            c3 = this.f759f.c(w9);
            C0007a0 c0007a03 = this.f729E.f830i;
            if (!c3 && c0007a03.f795e && p9 < 500000 && this.f778z > 0) {
                c0007a03.f791a.v(this.f742S.f977s);
                c3 = this.f759f.c(w9);
            }
        } else {
            c3 = false;
        }
        this.f749Z = c3;
        if (c3) {
            C0007a0 c0007a04 = this.f729E.l;
            c0007a04.getClass();
            X x8 = new X();
            x8.f782a = this.f762h0 - c0007a04.f804p;
            float f10 = this.f725A.z().f16764a;
            AbstractC1506a.c(f10 > 0.0f || f10 == -3.4028235E38f);
            x8.f783b = f10;
            long j10 = this.f748Y;
            AbstractC1506a.c(j10 >= 0 || j10 == -9223372036854775807L);
            x8.f784c = j10;
            Y y8 = new Y(x8);
            AbstractC1506a.i(c0007a04.m == null);
            c0007a04.f791a.o(y8);
        }
        u0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [S0.H, S0.l0, java.lang.Object] */
    public final void D() {
        c0 c0Var = this.f729E;
        c0Var.k();
        C0007a0 c0007a0 = c0Var.m;
        if (c0007a0 != null) {
            if (!c0007a0.f794d || c0007a0.f795e) {
                ?? r12 = c0007a0.f791a;
                if (r12.c()) {
                    return;
                }
                AbstractC1352O abstractC1352O = this.f742S.f961a;
                if (c0007a0.f795e) {
                    r12.s();
                }
                Iterator it = this.f759f.f931i.values().iterator();
                while (it.hasNext()) {
                    if (((C0017j) it.next()).f919a) {
                        return;
                    }
                }
                if (!c0007a0.f794d) {
                    C0009b0 c0009b0 = c0007a0.f797g;
                    c0007a0.f794d = true;
                    r12.k(this, c0009b0.f809b);
                    return;
                }
                X x8 = new X();
                x8.f782a = this.f762h0 - c0007a0.f804p;
                float f9 = this.f725A.z().f16764a;
                AbstractC1506a.c(f9 > 0.0f || f9 == -3.4028235E38f);
                x8.f783b = f9;
                long j9 = this.f748Y;
                AbstractC1506a.c(j9 >= 0 || j9 == -9223372036854775807L);
                x8.f784c = j9;
                Y y8 = new Y(x8);
                AbstractC1506a.i(c0007a0.m == null);
                r12.o(y8);
            }
        }
    }

    public final void E() {
        S s5 = this.f743T;
        n0 n0Var = this.f742S;
        boolean z8 = s5.f711c | (((n0) s5.f714f) != n0Var);
        s5.f711c = z8;
        s5.f714f = n0Var;
        if (z8) {
            L l = this.f728D.f624a;
            l.f680j.c(new A6.l(1, l, s5));
            this.f743T = new S(this.f742S);
        }
    }

    public final void F(int i9) {
        w0 w0Var = this.f750a[i9];
        try {
            C0007a0 c0007a0 = this.f729E.f830i;
            c0007a0.getClass();
            t0 c3 = w0Var.c(c0007a0);
            c3.getClass();
            c3.v();
        } catch (IOException | RuntimeException e9) {
            int g2 = ((t0) w0Var.f1034e).g();
            if (g2 != 3 && g2 != 5) {
                throw e9;
            }
            V0.u uVar = this.f729E.f830i.f803o;
            AbstractC1506a.n("ExoPlayerImplInternal", "Disabling track due to error: " + C1372o.c(uVar.f7021c[i9].j()), e9);
            V0.u uVar2 = new V0.u((v0[]) uVar.f7020b.clone(), (V0.r[]) uVar.f7021c.clone(), uVar.f7022d, uVar.f7023e);
            uVar2.f7020b[i9] = null;
            uVar2.f7021c[i9] = null;
            h(i9);
            C0007a0 c0007a02 = this.f729E.f830i;
            c0007a02.a(uVar2, this.f742S.f977s, false, new boolean[c0007a02.f800j.length]);
        }
    }

    public final void G(int i9, boolean z8) {
        boolean[] zArr = this.f754c;
        if (zArr[i9] != z8) {
            zArr[i9] = z8;
            this.f735K.c(new M(this, i9, z8));
        }
    }

    public final void H() {
        v(this.f730F.c(), true);
    }

    public final void I(Q q4) {
        AbstractC1352O c3;
        this.f743T.f(1);
        int i9 = q4.f705a;
        m0 m0Var = this.f730F;
        m0Var.getClass();
        ArrayList arrayList = (ArrayList) m0Var.f951c;
        int i10 = q4.f706b;
        int i11 = q4.f707c;
        AbstractC1506a.c(i9 >= 0 && i9 <= i10 && i10 <= arrayList.size() && i11 >= 0);
        m0Var.f959k = q4.f708d;
        if (i9 == i10 || i9 == i11) {
            c3 = m0Var.c();
        } else {
            int min = Math.min(i9, i11);
            int max = Math.max(((i10 - i9) + i11) - 1, i10 - 1);
            int i12 = ((l0) arrayList.get(min)).f945d;
            AbstractC1527v.L(arrayList, i9, i10, i11);
            while (min <= max) {
                l0 l0Var = (l0) arrayList.get(min);
                l0Var.f945d = i12;
                i12 += l0Var.f942a.f5891B.f6200b.o();
                min++;
            }
            c3 = m0Var.c();
        }
        v(c3, false);
    }

    public final void J() {
        this.f743T.f(1);
        int i9 = 0;
        N(false, false, false, true);
        C0018k c0018k = this.f759f;
        c0018k.getClass();
        long id = Thread.currentThread().getId();
        long j9 = c0018k.f932j;
        AbstractC1506a.h("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j9 == -1 || j9 == id);
        c0018k.f932j = id;
        HashMap hashMap = c0018k.f931i;
        D0.o oVar = this.f733I;
        if (!hashMap.containsKey(oVar)) {
            hashMap.put(oVar, new C0017j());
        }
        C0017j c0017j = (C0017j) hashMap.get(oVar);
        c0017j.getClass();
        int i10 = c0018k.f928f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        c0017j.f920b = i10;
        c0017j.f919a = false;
        l0(this.f742S.f961a.p() ? 4 : 2);
        n0 n0Var = this.f742S;
        boolean z8 = n0Var.l;
        x0(this.f737M.d(n0Var.f965e, z8), n0Var.f972n, n0Var.m, z8);
        W0.g gVar = (W0.g) this.f772t;
        gVar.getClass();
        m0 m0Var = this.f730F;
        AbstractC1506a.i(!m0Var.f949a);
        m0Var.l = gVar;
        while (true) {
            ArrayList arrayList = (ArrayList) m0Var.f951c;
            if (i9 >= arrayList.size()) {
                m0Var.f949a = true;
                this.f773u.e(2);
                return;
            } else {
                l0 l0Var = (l0) arrayList.get(i9);
                m0Var.g(l0Var);
                ((HashSet) m0Var.f956h).add(l0Var);
                i9++;
            }
        }
    }

    public final void K(C1510e c1510e) {
        t3.o oVar = this.f774v;
        C1525t c1525t = this.f773u;
        try {
            N(true, false, true, false);
            int i9 = 0;
            while (true) {
                w0[] w0VarArr = this.f750a;
                if (i9 >= w0VarArr.length) {
                    break;
                }
                this.f752b[i9].h();
                w0 w0Var = w0VarArr[i9];
                ((t0) w0Var.f1034e).release();
                w0Var.f1030a = false;
                t0 t0Var = (t0) w0Var.f1035f;
                if (t0Var != null) {
                    t0Var.release();
                    w0Var.f1031b = false;
                }
                i9++;
            }
            C0018k c0018k = this.f759f;
            if (c0018k.f931i.remove(this.f733I) != null) {
                c0018k.d();
            }
            if (c0018k.f931i.isEmpty()) {
                c0018k.f932j = -1L;
            }
            C0012e c0012e = this.f737M;
            c0012e.f841c = null;
            c0012e.a();
            c0012e.c(0);
            this.f756d.a();
            l0(1);
        } finally {
            c1525t.f17726a.removeCallbacksAndMessages(null);
            oVar.d();
            c1510e.c();
        }
    }

    public final void L(int i9, int i10, S0.m0 m0Var) {
        this.f743T.f(1);
        m0 m0Var2 = this.f730F;
        m0Var2.getClass();
        AbstractC1506a.c(i9 >= 0 && i9 <= i10 && i10 <= ((ArrayList) m0Var2.f951c).size());
        m0Var2.f959k = m0Var;
        m0Var2.i(i9, i10);
        v(m0Var2.c(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        int i9;
        int i10;
        float f9 = this.f725A.z().f16764a;
        c0 c0Var = this.f729E;
        C0007a0 c0007a0 = c0Var.f830i;
        C0007a0 c0007a02 = c0Var.f831j;
        V0.u uVar = null;
        C0007a0 c0007a03 = c0007a0;
        boolean z8 = true;
        while (c0007a03 != null && c0007a03.f795e) {
            n0 n0Var = this.f742S;
            V0.u j9 = c0007a03.j(f9, n0Var.f961a, n0Var.l);
            V0.u uVar2 = c0007a03 == this.f729E.f830i ? j9 : uVar;
            V0.u uVar3 = c0007a03.f803o;
            if (uVar3 != null) {
                int length = uVar3.f7021c.length;
                V0.r[] rVarArr = j9.f7021c;
                if (length == rVarArr.length) {
                    for (int i11 = 0; i11 < rVarArr.length; i11++) {
                        if (j9.a(uVar3, i11)) {
                        }
                    }
                    if (c0007a03 == c0007a02) {
                        z8 = false;
                    }
                    c0007a03 = c0007a03.m;
                    uVar = uVar2;
                }
            }
            if (z8) {
                c0 c0Var2 = this.f729E;
                C0007a0 c0007a04 = c0Var2.f830i;
                boolean z9 = (c0Var2.n(c0007a04) & 1) != 0;
                boolean[] zArr = new boolean[this.f750a.length];
                uVar2.getClass();
                long a2 = c0007a04.a(uVar2, this.f742S.f977s, z9, zArr);
                n0 n0Var2 = this.f742S;
                boolean z10 = (n0Var2.f965e == 4 || a2 == n0Var2.f977s) ? false : true;
                n0 n0Var3 = this.f742S;
                i9 = 4;
                this.f742S = y(n0Var3.f962b, a2, n0Var3.f963c, n0Var3.f964d, z10, 5);
                if (z10) {
                    P(a2);
                }
                g();
                boolean[] zArr2 = new boolean[this.f750a.length];
                int i12 = 0;
                while (true) {
                    w0[] w0VarArr = this.f750a;
                    if (i12 >= w0VarArr.length) {
                        break;
                    }
                    int b9 = w0VarArr[i12].b();
                    zArr2[i12] = this.f750a[i12].f();
                    w0 w0Var = this.f750a[i12];
                    S0.j0 j0Var = c0007a04.f793c[i12];
                    C0019l c0019l = this.f725A;
                    long j10 = this.f762h0;
                    boolean z11 = zArr[i12];
                    t0 t0Var = (t0) w0Var.f1034e;
                    if (w0.g(t0Var)) {
                        if (j0Var != t0Var.r()) {
                            w0Var.a(t0Var, c0019l);
                        } else if (z11) {
                            t0Var.x(j10);
                        }
                    }
                    t0 t0Var2 = (t0) w0Var.f1035f;
                    if (t0Var2 != null && w0.g(t0Var2)) {
                        if (j0Var != t0Var2.r()) {
                            w0Var.a(t0Var2, c0019l);
                        } else if (z11) {
                            t0Var2.x(j10);
                        }
                    }
                    if (b9 - this.f750a[i12].b() > 0) {
                        G(i12, false);
                    }
                    this.f760f0 -= b9 - this.f750a[i12].b();
                    i12++;
                }
                l(zArr2, this.f762h0);
                c0007a04.f798h = true;
            } else {
                i9 = 4;
                this.f729E.n(c0007a03);
                if (c0007a03.f795e) {
                    long max = Math.max(c0007a03.f797g.f809b, this.f762h0 - c0007a03.f804p);
                    if (this.f736L && c() && this.f729E.f832k == c0007a03) {
                        g();
                    }
                    i10 = 4;
                    c0007a03.a(j9, max, false, new boolean[c0007a03.f800j.length]);
                    u(true);
                    if (this.f742S.f965e == i10) {
                        C();
                        y0();
                        this.f773u.e(2);
                        return;
                    }
                    return;
                }
            }
            i10 = i9;
            u(true);
            if (this.f742S.f965e == i10) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z8, boolean z9, boolean z10, boolean z11) {
        long j9;
        long j10;
        long j11;
        boolean z12;
        AbstractC1352O abstractC1352O;
        S0.J j12;
        AbstractC1352O abstractC1352O2;
        List list;
        this.f773u.d(2);
        this.f740Q = false;
        this.f741R = null;
        this.f766l0 = null;
        boolean z13 = true;
        A0(false, true);
        C0019l c0019l = this.f725A;
        c0019l.f937b = false;
        A0 a02 = (A0) c0019l.f938c;
        if (a02.f613b) {
            a02.a(a02.F());
            a02.f613b = false;
        }
        this.f762h0 = 1000000000000L;
        for (int i9 = 0; i9 < this.f750a.length; i9++) {
            try {
                h(i9);
            } catch (C0023p | RuntimeException e9) {
                AbstractC1506a.n("ExoPlayerImplInternal", "Disable failed.", e9);
            }
        }
        this.f769o0 = -9223372036854775807L;
        if (z8) {
            for (w0 w0Var : this.f750a) {
                try {
                    w0Var.j();
                } catch (RuntimeException e10) {
                    AbstractC1506a.n("ExoPlayerImplInternal", "Reset failed.", e10);
                }
            }
        }
        this.f760f0 = 0;
        n0 n0Var = this.f742S;
        S0.J j13 = n0Var.f962b;
        long j14 = n0Var.f977s;
        if (!this.f742S.f962b.b()) {
            n0 n0Var2 = this.f742S;
            C1350M c1350m = this.f777y;
            S0.J j15 = n0Var2.f962b;
            AbstractC1352O abstractC1352O3 = n0Var2.f961a;
            if (!abstractC1352O3.p() && !abstractC1352O3.g(j15.f5898a, c1350m).f16785f) {
                j9 = this.f742S.f977s;
                if (z9) {
                    j10 = j14;
                    j11 = j9;
                    z12 = false;
                } else {
                    this.f761g0 = null;
                    Pair o8 = o(this.f742S.f961a);
                    j13 = (S0.J) o8.first;
                    long longValue = ((Long) o8.second).longValue();
                    z12 = !j13.equals(this.f742S.f962b);
                    j10 = longValue;
                    j11 = -9223372036854775807L;
                }
                this.f729E.b();
                this.f749Z = false;
                abstractC1352O = this.f742S.f961a;
                if (z10 || !(abstractC1352O instanceof s0)) {
                    j12 = j13;
                    abstractC1352O2 = abstractC1352O;
                } else {
                    s0 s0Var = (s0) abstractC1352O;
                    S0.m0 m0Var = (S0.m0) this.f730F.f959k;
                    AbstractC1352O[] abstractC1352OArr = s0Var.f1002i;
                    AbstractC1352O[] abstractC1352OArr2 = new AbstractC1352O[abstractC1352OArr.length];
                    int i10 = 0;
                    while (i10 < abstractC1352OArr.length) {
                        abstractC1352OArr2[i10] = new r0(abstractC1352OArr[i10]);
                        i10++;
                        z13 = z13;
                    }
                    s0 s0Var2 = new s0(abstractC1352OArr2, s0Var.f1003j, m0Var);
                    if (j13.f5899b != -1) {
                        s0Var2.g(j13.f5898a, this.f777y);
                        int i11 = this.f777y.f16782c;
                        C1351N c1351n = this.f776x;
                        s0Var2.m(i11, c1351n, 0L);
                        if (c1351n.a()) {
                            abstractC1352O2 = s0Var2;
                            j12 = new S0.J(j13.f5898a, j13.f5901d);
                        }
                    }
                    j12 = j13;
                    abstractC1352O2 = s0Var2;
                }
                n0 n0Var3 = this.f742S;
                int i12 = n0Var3.f965e;
                C0023p c0023p = !z11 ? null : n0Var3.f966f;
                S0.t0 t0Var = !z12 ? S0.t0.f6165d : n0Var3.f968h;
                V0.u uVar = !z12 ? this.f757e : n0Var3.f969i;
                if (z12) {
                    list = n0Var3.f970j;
                } else {
                    C1448I c1448i = AbstractC1451L.f17499b;
                    list = x4.i0.f17552e;
                }
                this.f742S = new n0(abstractC1352O2, j12, j11, j10, i12, c0023p, false, t0Var, uVar, list, j12, n0Var3.l, n0Var3.m, n0Var3.f972n, n0Var3.f973o, j10, 0L, j10, 0L, false);
                if (z10) {
                    return;
                }
                c0 c0Var = this.f729E;
                if (!c0Var.f836q.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i13 = 0; i13 < c0Var.f836q.size(); i13++) {
                        ((C0007a0) c0Var.f836q.get(i13)).i();
                    }
                    c0Var.f836q = arrayList;
                    c0Var.m = null;
                    c0Var.k();
                }
                m0 m0Var2 = this.f730F;
                HashMap hashMap = (HashMap) m0Var2.f954f;
                for (k0 k0Var : hashMap.values()) {
                    try {
                        k0Var.f933a.s(k0Var.f934b);
                    } catch (RuntimeException e11) {
                        AbstractC1506a.n("MediaSourceList", "Failed to release child source.", e11);
                    }
                    AbstractC0251a abstractC0251a = k0Var.f933a;
                    j0 j0Var = k0Var.f935c;
                    abstractC0251a.v(j0Var);
                    k0Var.f933a.u(j0Var);
                }
                hashMap.clear();
                ((HashSet) m0Var2.f956h).clear();
                m0Var2.f949a = false;
                return;
            }
        }
        j9 = this.f742S.f963c;
        if (z9) {
        }
        this.f729E.b();
        this.f749Z = false;
        abstractC1352O = this.f742S.f961a;
        if (z10) {
        }
        j12 = j13;
        abstractC1352O2 = abstractC1352O;
        n0 n0Var32 = this.f742S;
        int i122 = n0Var32.f965e;
        if (!z11) {
        }
        S0.t0 t0Var2 = !z12 ? S0.t0.f6165d : n0Var32.f968h;
        V0.u uVar2 = !z12 ? this.f757e : n0Var32.f969i;
        if (z12) {
        }
        this.f742S = new n0(abstractC1352O2, j12, j11, j10, i122, c0023p, false, t0Var2, uVar2, list, j12, n0Var32.l, n0Var32.m, n0Var32.f972n, n0Var32.f973o, j10, 0L, j10, 0L, false);
        if (z10) {
        }
    }

    public final void O() {
        C0007a0 c0007a0 = this.f729E.f830i;
        this.f746W = c0007a0 != null && c0007a0.f797g.f816i && this.f745V;
    }

    public final void P(long j9) {
        C0007a0 c0007a0 = this.f729E.f830i;
        long j10 = j9 + (c0007a0 == null ? 1000000000000L : c0007a0.f804p);
        this.f762h0 = j10;
        ((A0) this.f725A.f938c).a(j10);
        for (w0 w0Var : this.f750a) {
            long j11 = this.f762h0;
            t0 c3 = w0Var.c(c0007a0);
            if (c3 != null) {
                c3.x(j11);
            }
        }
        for (C0007a0 c0007a02 = r0.f830i; c0007a02 != null; c0007a02 = c0007a02.m) {
            for (V0.r rVar : c0007a02.f803o.f7021c) {
                if (rVar != null) {
                    rVar.p();
                }
            }
        }
    }

    public final void Q(AbstractC1352O abstractC1352O, AbstractC1352O abstractC1352O2) {
        if (abstractC1352O.p() && abstractC1352O2.p()) {
            return;
        }
        ArrayList arrayList = this.f726B;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            U4.e.n(arrayList.get(size));
            throw null;
        }
    }

    public final void T(long j9) {
        boolean z8;
        if (this.P) {
            this.f739O.getClass();
            z8 = true;
        } else {
            z8 = false;
        }
        long j10 = f724r0;
        if (z8) {
            r3 = this.f742S.f965e != 3 ? j10 : 1000L;
            for (w0 w0Var : this.f750a) {
                long j11 = this.f762h0;
                long j12 = this.f763i0;
                t0 t0Var = (t0) w0Var.f1034e;
                long k2 = w0.g(t0Var) ? t0Var.k(j11, j12) : Long.MAX_VALUE;
                t0 t0Var2 = (t0) w0Var.f1035f;
                if (t0Var2 != null && t0Var2.getState() != 0) {
                    k2 = Math.min(k2, t0Var2.k(j11, j12));
                }
                r3 = Math.min(r3, AbstractC1527v.Y(k2));
            }
            if (this.f742S.m()) {
                C0007a0 c0007a0 = this.f729E.f830i;
                if ((c0007a0 != null ? c0007a0.m : null) != null) {
                    if ((AbstractC1527v.M(r3) * this.f742S.f973o.f16764a) + this.f762h0 >= r1.e()) {
                        r3 = Math.min(r3, j10);
                    }
                }
            }
        } else if (this.f742S.f965e != 3 || p0()) {
            r3 = j10;
        }
        this.f773u.f17726a.sendEmptyMessageAtTime(2, j9 + r3);
    }

    public final void U(boolean z8) {
        S0.J j9 = this.f729E.f830i.f797g.f808a;
        long W7 = W(j9, this.f742S.f977s, true, false);
        if (W7 != this.f742S.f977s) {
            n0 n0Var = this.f742S;
            this.f742S = y(j9, W7, n0Var.f963c, n0Var.f964d, z8, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:25|(10:(10:27|28|29|(1:94)(3:35|(1:39)|40)|41|(1:50)|48|49|17|18)(1:98)|67|68|69|70|71|72|16|17|18)|51|52|(1:54)(1:91)|55|56|(1:58)(1:87)|59|60|(1:62)(1:85)|63|64|65|66) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0170, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0172, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0177, code lost:
    
        r5 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0174, code lost:
    
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0176, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a7 A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #6 {all -> 0x00aa, blocks: (B:14:0x00a7, B:21:0x00b4, B:23:0x00ba, B:24:0x00bd, B:27:0x00d0, B:31:0x00d6, B:35:0x00de, B:39:0x00ec, B:40:0x00f1, B:41:0x00f9, B:43:0x0109, B:48:0x0117), top: B:12:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Type inference failed for: r0v32, types: [S0.H, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(U u6, boolean z8) {
        long longValue;
        long j9;
        S0.J p9;
        long j10;
        boolean z9;
        boolean z10;
        S0.J j11;
        long j12;
        long j13;
        long j14;
        long j15;
        boolean z11;
        long W7;
        n0 n0Var;
        S0.J j16;
        AbstractC1352O abstractC1352O;
        long j17;
        S0.J j18;
        long j19;
        long j20;
        n0 n0Var2;
        int i9;
        int i10;
        long j21;
        V v9 = this;
        v9.f743T.f(z8 ? 1 : 0);
        if (v9.f740Q) {
            v9.f741R = u6;
            return;
        }
        Pair R8 = R(v9.f742S.f961a, u6, true, v9.f751a0, v9.f753b0, v9.f776x, v9.f777y);
        try {
            try {
                if (R8 == null) {
                    Pair o8 = v9.o(v9.f742S.f961a);
                    p9 = (S0.J) o8.first;
                    longValue = ((Long) o8.second).longValue();
                    z9 = !v9.f742S.f961a.p();
                    j9 = -9223372036854775807L;
                } else {
                    Object obj = R8.first;
                    longValue = ((Long) R8.second).longValue();
                    j9 = u6.f723c == -9223372036854775807L ? -9223372036854775807L : longValue;
                    p9 = v9.f729E.p(v9.f742S.f961a, obj, longValue);
                    if (!p9.b()) {
                        j10 = 0;
                        z9 = u6.f723c == -9223372036854775807L;
                        if (!v9.f742S.f961a.p()) {
                            v9.f761g0 = u6;
                        } else if (R8 == null) {
                            if (v9.f742S.f965e != 1) {
                                v9.l0(4);
                            }
                            v9.N(false, true, false, true);
                        } else {
                            try {
                                try {
                                    if (p9.equals(v9.f742S.f962b)) {
                                        try {
                                            C0007a0 c0007a0 = v9.f729E.f830i;
                                            if (c0007a0 == null || !c0007a0.f795e || longValue == j10) {
                                                j14 = longValue;
                                            } else {
                                                ?? r02 = c0007a0.f791a;
                                                long j22 = v9.f776x.m;
                                                if (v9.P && j22 != -9223372036854775807L) {
                                                    v9.f739O.getClass();
                                                }
                                                j14 = r02.b(longValue, v9.f738N);
                                            }
                                            if (AbstractC1527v.Y(j14) != AbstractC1527v.Y(v9.f742S.f977s) || ((i9 = (n0Var2 = v9.f742S).f965e) != 2 && i9 != 3)) {
                                                z10 = z9;
                                                j11 = p9;
                                            }
                                            j20 = n0Var2.f977s;
                                            i10 = 2;
                                            j21 = j20;
                                            z10 = z9;
                                            j18 = p9;
                                            j19 = j9;
                                            v9.f742S = v9.y(j18, j20, j19, j21, z10, i10);
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            z10 = z9;
                                            j11 = p9;
                                            j13 = longValue;
                                            j12 = j9;
                                            v9.f742S = v9.y(j11, j13, j12, j13, z10, 2);
                                            throw th;
                                        }
                                    }
                                    z10 = z9;
                                    j11 = p9;
                                    j14 = longValue;
                                    v9.z0(abstractC1352O, j16, abstractC1352O, n0Var.f962b, j17, true);
                                    j18 = j16;
                                    j19 = j17;
                                    j20 = W7;
                                    i10 = 2;
                                    j21 = j20;
                                    v9 = this;
                                    v9.f742S = v9.y(j18, j20, j19, j21, z10, i10);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j11 = j16;
                                    j12 = j17;
                                    j13 = W7;
                                    v9.f742S = v9.y(j11, j13, j12, j13, z10, 2);
                                    throw th;
                                }
                                abstractC1352O = n0Var.f961a;
                                j17 = j9;
                            } catch (Throwable th3) {
                                th = th3;
                                j11 = j16;
                                j12 = j9;
                                j13 = W7;
                                v9.f742S = v9.y(j11, j13, j12, j13, z10, 2);
                                throw th;
                            }
                            v9.f740Q = v9.P;
                            boolean z12 = v9.f742S.f965e == 4;
                            c0 c0Var = v9.f729E;
                            if (c0Var.f830i != c0Var.f831j) {
                                j15 = j14;
                                z11 = true;
                            } else {
                                j15 = j14;
                                z11 = false;
                            }
                            W7 = v9.W(j11, j15, z11, z12);
                            z10 |= longValue != W7;
                            n0Var = v9.f742S;
                            j16 = j11;
                        }
                        z10 = z9;
                        j18 = p9;
                        j20 = longValue;
                        j19 = j9;
                        i10 = 2;
                        j21 = j20;
                        v9 = this;
                        v9.f742S = v9.y(j18, j20, j19, j21, z10, i10);
                        return;
                    }
                    v9.f742S.f961a.g(p9.f5898a, v9.f777y);
                    if (v9.f777y.e(p9.f5899b) == p9.f5900c) {
                        v9.f777y.f16786g.getClass();
                    }
                    z9 = true;
                    longValue = 0;
                }
                if (!v9.f742S.f961a.p()) {
                }
                z10 = z9;
                j18 = p9;
                j20 = longValue;
                j19 = j9;
                i10 = 2;
                j21 = j20;
                v9 = this;
                v9.f742S = v9.y(j18, j20, j19, j21, z10, i10);
                return;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            z10 = z9;
            j11 = p9;
        }
        j10 = 0;
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [S0.H, java.lang.Object] */
    public final long W(S0.J j9, long j10, boolean z8, boolean z9) {
        w0[] w0VarArr;
        t0();
        A0(false, true);
        if (z9 || this.f742S.f965e == 3) {
            l0(2);
        }
        c0 c0Var = this.f729E;
        C0007a0 c0007a0 = c0Var.f830i;
        C0007a0 c0007a02 = c0007a0;
        while (c0007a02 != null && !j9.equals(c0007a02.f797g.f808a)) {
            c0007a02 = c0007a02.m;
        }
        if (z8 || c0007a0 != c0007a02 || (c0007a02 != null && c0007a02.f804p + j10 < 0)) {
            int i9 = 0;
            while (true) {
                w0VarArr = this.f750a;
                if (i9 >= w0VarArr.length) {
                    break;
                }
                h(i9);
                i9++;
            }
            this.f769o0 = -9223372036854775807L;
            if (c0007a02 != null) {
                while (c0Var.f830i != c0007a02) {
                    c0Var.a();
                }
                c0Var.n(c0007a02);
                c0007a02.f804p = 1000000000000L;
                l(new boolean[w0VarArr.length], c0Var.f831j.e());
                c0007a02.f798h = true;
            }
        }
        g();
        if (c0007a02 != null) {
            c0Var.n(c0007a02);
            if (!c0007a02.f795e) {
                c0007a02.f797g = c0007a02.f797g.b(j10);
            } else if (c0007a02.f796f) {
                ?? r10 = c0007a02.f791a;
                j10 = r10.u(j10);
                r10.v(j10 - this.f778z);
            }
            P(j10);
            C();
        } else {
            c0Var.b();
            P(j10);
        }
        u(false);
        this.f773u.e(2);
        return j10;
    }

    public final void X(q0 q0Var) {
        q0Var.getClass();
        Looper looper = q0Var.f992e;
        Looper looper2 = this.f775w;
        C1525t c1525t = this.f773u;
        if (looper != looper2) {
            c1525t.a(15, q0Var).b();
            return;
        }
        synchronized (q0Var) {
        }
        try {
            q0Var.f988a.q(q0Var.f990c, q0Var.f991d);
            q0Var.a(true);
            int i9 = this.f742S.f965e;
            if (i9 == 3 || i9 == 2) {
                c1525t.e(2);
            }
        } catch (Throwable th) {
            q0Var.a(true);
            throw th;
        }
    }

    public final void Y(q0 q0Var) {
        Looper looper = q0Var.f992e;
        if (looper.getThread().isAlive()) {
            this.f727C.a(looper, null).c(new A6.l(2, this, q0Var));
        } else {
            AbstractC1506a.A("TAG", "Trying to send message on a dead thread.");
            q0Var.a(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        if (r7.f16875a == 1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(C1361d c1361d, boolean z8) {
        int i9;
        V0.p pVar = (V0.p) this.f756d;
        if (!pVar.f7013i.equals(c1361d)) {
            pVar.f7013i = c1361d;
            pVar.f();
        }
        if (!z8) {
            c1361d = null;
        }
        C0012e c0012e = this.f737M;
        if (!Objects.equals(c0012e.f842d, c1361d)) {
            c0012e.f842d = c1361d;
            if (c1361d != null) {
                i9 = 3;
                int i10 = c1361d.f16877c;
                switch (i10) {
                    case 0:
                        AbstractC1506a.A("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i9 = 1;
                        break;
                    case 1:
                    case 14:
                        i9 = 1;
                        break;
                    case 2:
                    case 4:
                        i9 = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        break;
                    case 15:
                    default:
                        AbstractC1330t.i("Unidentified audio usage: ", i10, "AudioFocusManager");
                        break;
                    case 16:
                        i9 = 4;
                        break;
                }
                c0012e.f844f = i9;
                AbstractC1506a.b("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i9 != 1 || i9 == 0);
            }
            i9 = 0;
            c0012e.f844f = i9;
            AbstractC1506a.b("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i9 != 1 || i9 == 0);
        }
        n0 n0Var = this.f742S;
        boolean z9 = n0Var.l;
        x0(c0012e.d(n0Var.f965e, z9), n0Var.f972n, n0Var.m, z9);
    }

    public final void a(P p9, int i9) {
        this.f743T.f(1);
        m0 m0Var = this.f730F;
        if (i9 == -1) {
            i9 = ((ArrayList) m0Var.f951c).size();
        }
        v(m0Var.a(i9, p9.f701a, p9.f702b), false);
    }

    public final void a0(boolean z8, C1510e c1510e) {
        if (this.f755c0 != z8) {
            this.f755c0 = z8;
            if (!z8) {
                for (w0 w0Var : this.f750a) {
                    w0Var.j();
                }
            }
        }
        if (c1510e != null) {
            c1510e.c();
        }
    }

    public final void b() {
        for (w0 w0Var : this.f750a) {
            y0 y0Var = this.P ? this.f739O : null;
            ((t0) w0Var.f1034e).q(18, y0Var);
            t0 t0Var = (t0) w0Var.f1035f;
            if (t0Var != null) {
                t0Var.q(18, y0Var);
            }
        }
    }

    public final void b0(P p9) {
        this.f743T.f(1);
        int i9 = p9.f703c;
        ArrayList arrayList = p9.f701a;
        S0.m0 m0Var = p9.f702b;
        if (i9 != -1) {
            this.f761g0 = new U(new s0(arrayList, m0Var), p9.f703c, p9.f704d);
        }
        m0 m0Var2 = this.f730F;
        ArrayList arrayList2 = (ArrayList) m0Var2.f951c;
        m0Var2.i(0, arrayList2.size());
        v(m0Var2.a(arrayList2.size(), arrayList, m0Var), false);
    }

    public final boolean c() {
        if (!this.f736L) {
            return false;
        }
        for (w0 w0Var : this.f750a) {
            if (w0Var.e()) {
                return true;
            }
        }
        return false;
    }

    public final void c0(boolean z8) {
        this.f745V = z8;
        O();
        if (this.f746W) {
            c0 c0Var = this.f729E;
            if (c0Var.f831j != c0Var.f830i) {
                U(true);
                u(false);
            }
        }
    }

    public final void d() {
        M();
        U(true);
    }

    public final void d0(C1344G c1344g) {
        this.f773u.d(16);
        C0019l c0019l = this.f725A;
        c0019l.D(c1344g);
        C1344G z8 = c0019l.z();
        x(z8, z8.f16764a, true, true);
    }

    @Override // Y0.t
    public final void e(long j9, long j10, C1372o c1372o, MediaFormat mediaFormat) {
        if (this.f740Q) {
            C1525t c1525t = this.f773u;
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(37);
            b9.b();
        }
    }

    public final void e0(C0027u c0027u) {
        this.f768n0 = c0027u;
        AbstractC1352O abstractC1352O = this.f742S.f961a;
        c0 c0Var = this.f729E;
        c0Var.getClass();
        c0027u.getClass();
        if (c0Var.f836q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < c0Var.f836q.size(); i9++) {
            ((C0007a0) c0Var.f836q.get(i9)).i();
        }
        c0Var.f836q = arrayList;
        c0Var.m = null;
        c0Var.k();
    }

    @Override // S0.G
    public final void f(S0.H h9) {
        this.f773u.a(8, h9).b();
    }

    public final void f0(int i9) {
        this.f751a0 = i9;
        AbstractC1352O abstractC1352O = this.f742S.f961a;
        c0 c0Var = this.f729E;
        c0Var.f828g = i9;
        int r9 = c0Var.r(abstractC1352O);
        if ((r9 & 1) != 0) {
            U(true);
        } else if ((r9 & 2) != 0) {
            g();
        }
        u(false);
    }

    public final void g() {
        t0 t0Var;
        if (this.f736L && c()) {
            for (w0 w0Var : this.f750a) {
                int b9 = w0Var.b();
                if (w0Var.e()) {
                    int i9 = w0Var.f1033d;
                    boolean z8 = i9 == 4 || i9 == 2;
                    int i10 = i9 != 4 ? 0 : 1;
                    if (z8) {
                        t0Var = (t0) w0Var.f1034e;
                    } else {
                        t0Var = (t0) w0Var.f1035f;
                        t0Var.getClass();
                    }
                    w0Var.a(t0Var, this.f725A);
                    w0Var.h(z8);
                    w0Var.f1033d = i10;
                }
                this.f760f0 -= b9 - w0Var.b();
            }
            this.f769o0 = -9223372036854775807L;
        }
    }

    public final void g0(boolean z8) {
        if (!z8) {
            this.f740Q = false;
            this.f773u.d(37);
            U u6 = this.f741R;
            if (u6 != null) {
                V(u6, false);
                this.f741R = null;
            }
        }
        this.P = z8;
        b();
    }

    public final void h(int i9) {
        w0[] w0VarArr = this.f750a;
        int b9 = w0VarArr[i9].b();
        w0 w0Var = w0VarArr[i9];
        t0 t0Var = (t0) w0Var.f1034e;
        C0019l c0019l = this.f725A;
        w0Var.a(t0Var, c0019l);
        t0 t0Var2 = (t0) w0Var.f1035f;
        if (t0Var2 != null) {
            boolean z8 = (t0Var2.getState() != 0) && w0Var.f1033d != 3;
            w0Var.a(t0Var2, c0019l);
            w0Var.h(false);
            if (z8) {
                t0Var2.getClass();
                t0Var2.q(17, (t0) w0Var.f1034e);
            }
        }
        w0Var.f1033d = 0;
        G(i9, false);
        this.f760f0 -= b9;
    }

    public final void h0(y0 y0Var) {
        this.f739O = y0Var;
        b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9;
        int i10;
        C0007a0 c0007a0;
        S0.J j9;
        C0007a0 c0007a02;
        int i11 = PipesIterator.DEFAULT_QUEUE_SIZE;
        try {
            switch (message.what) {
                case 1:
                    boolean z8 = message.arg1 != 0;
                    int i12 = message.arg2;
                    this.f743T.f(1);
                    x0(this.f737M.d(this.f742S.f965e, z8), i12 >> 4, i12 & 15, z8);
                    break;
                case 2:
                    j();
                    break;
                case 3:
                    V((U) message.obj, true);
                    break;
                case 4:
                    d0((C1344G) message.obj);
                    break;
                case 5:
                    i0((z0) message.obj);
                    break;
                case 6:
                    s0(false, true);
                    break;
                case 7:
                    K((C1510e) message.obj);
                    return true;
                case 8:
                    w((S0.H) message.obj);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    s((S0.H) message.obj);
                    break;
                case 10:
                    M();
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    f0(message.arg1);
                    break;
                case 12:
                    j0(message.arg1 != 0);
                    break;
                case 13:
                    a0(message.arg1 != 0, (C1510e) message.obj);
                    break;
                case 14:
                    X((q0) message.obj);
                    break;
                case 15:
                    Y((q0) message.obj);
                    break;
                case 16:
                    C1344G c1344g = (C1344G) message.obj;
                    x(c1344g, c1344g.f16764a, true, false);
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    b0((P) message.obj);
                    break;
                case 18:
                    a((P) message.obj, message.arg1);
                    break;
                case 19:
                    I((Q) message.obj);
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    L(message.arg1, message.arg2, (S0.m0) message.obj);
                    break;
                case 21:
                    k0((S0.m0) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    c0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    d();
                    break;
                case 26:
                    M();
                    U(true);
                    break;
                case 27:
                    w0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    e0((C0027u) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    n0(pair.first, (C1510e) pair.second);
                    break;
                case 31:
                    Z((C1361d) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    o0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    q(message.arg1);
                    break;
                case 34:
                    r();
                    break;
                case 35:
                    m0((Y0.t) message.obj);
                    break;
                case 36:
                    g0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f740Q = false;
                    U u6 = this.f741R;
                    if (u6 != null) {
                        V(u6, false);
                        this.f741R = null;
                        break;
                    }
                    break;
                case 38:
                    h0((y0) message.obj);
                    break;
            }
        } catch (A0.i e9) {
            t(e9, e9.f33a);
        } catch (C0023p e10) {
            e = e10;
            int i13 = e.f979c;
            c0 c0Var = this.f729E;
            if (i13 == 1 && (c0007a02 = c0Var.f831j) != null && e.f984u == null) {
                e = e.a(c0007a02.f797g.f808a);
            }
            int i14 = e.f979c;
            C1525t c1525t = this.f773u;
            if (i14 == 1 && (j9 = e.f984u) != null && A(e.f981e, j9)) {
                this.f770p0 = true;
                g();
                C0007a0 g2 = c0Var.g();
                C0007a0 c0007a03 = c0Var.f830i;
                if (c0007a03 != g2) {
                    while (c0007a03 != null) {
                        C0007a0 c0007a04 = c0007a03.m;
                        if (c0007a04 == g2) {
                            break;
                        }
                        c0007a03 = c0007a04;
                    }
                }
                c0Var.n(c0007a03);
                if (this.f742S.f965e != 4) {
                    C();
                    c1525t.e(2);
                }
            } else {
                C0023p c0023p = this.f766l0;
                if (c0023p != null) {
                    c0023p.addSuppressed(e);
                    e = this.f766l0;
                }
                if (e.f979c == 1 && c0Var.f830i != c0Var.f831j) {
                    while (true) {
                        c0007a0 = c0Var.f830i;
                        if (c0007a0 == c0Var.f831j) {
                            break;
                        }
                        c0Var.a();
                    }
                    AbstractC1506a.g(c0007a0);
                    E();
                    C0009b0 c0009b0 = c0007a0.f797g;
                    S0.J j10 = c0009b0.f808a;
                    long j11 = c0009b0.f809b;
                    this.f742S = y(j10, j11, c0009b0.f810c, j11, true, 0);
                }
                if (e.f985v && (this.f766l0 == null || (i10 = e.f16761a) == 5004 || i10 == 5003)) {
                    AbstractC1506a.B("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f766l0 == null) {
                        this.f766l0 = e;
                    }
                    C1524s a2 = c1525t.a(25, e);
                    c1525t.getClass();
                    Message message2 = a2.f17724a;
                    message2.getClass();
                    c1525t.f17726a.sendMessageAtFrontOfQueue(message2);
                    a2.a();
                } else {
                    AbstractC1506a.n("ExoPlayerImplInternal", "Playback error", e);
                    s0(true, false);
                    this.f742S = this.f742S.f(e);
                }
            }
        } catch (H0.d e11) {
            t(e11, e11.f2485a);
        } catch (C0252b e12) {
            t(e12, 1002);
        } catch (IOException e13) {
            t(e13, 2000);
        } catch (RuntimeException e14) {
            if ((e14 instanceof IllegalStateException) || (e14 instanceof IllegalArgumentException)) {
                i11 = 1004;
            }
            C0023p c0023p2 = new C0023p(2, e14, i11);
            AbstractC1506a.n("ExoPlayerImplInternal", "Playback error", c0023p2);
            s0(true, false);
            this.f742S = this.f742S.f(c0023p2);
        } catch (C1342E e15) {
            boolean z9 = e15.f16759a;
            int i15 = e15.f16760b;
            if (i15 == 1) {
                i9 = z9 ? 3001 : 3003;
            } else {
                if (i15 == 4) {
                    i9 = z9 ? 3002 : 3004;
                }
                t(e15, i11);
            }
            i11 = i9;
            t(e15, i11);
        }
        E();
        return true;
    }

    @Override // S0.k0
    public final void i(S0.l0 l0Var) {
        this.f773u.a(9, (S0.H) l0Var).b();
    }

    public final void i0(z0 z0Var) {
        this.f738N = z0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x03a3, code lost:
    
        if (C0.w0.g(r10) == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x07be, code lost:
    
        if (r4 >= r9.b()) goto L465;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0228  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v108, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v98, types: [S0.H, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int i9;
        ?? r15;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        n0 n0Var;
        int i10;
        boolean z13;
        boolean z14;
        long j9;
        long j10;
        C0007a0 c0007a0;
        C0007a0 c0007a02;
        C0007a0 c0007a03;
        boolean z15;
        boolean z16;
        c0 c0Var;
        C0007a0 c0007a04;
        C0007a0 c0007a05;
        C0007a0 a2;
        boolean z17;
        boolean c3;
        w0[] w0VarArr;
        int i11;
        w0[] w0VarArr2;
        boolean z18;
        int i12;
        char c9;
        boolean z19;
        int i13;
        c0 c0Var2;
        C0007a0 c0007a06;
        C0007a0 c0007a07;
        C0007a0 c0007a08;
        int i14;
        this.f727C.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.f773u.d(2);
        if (this.f742S.f961a.p() || !this.f730F.f949a) {
            i9 = 4;
            r15 = 0;
        } else {
            this.f729E.m(this.f762h0);
            c0 c0Var3 = this.f729E;
            C0007a0 c0007a09 = c0Var3.l;
            if (c0007a09 == null || (!c0007a09.f797g.f817j && c0007a09.g() && c0Var3.l.f797g.f812e != -9223372036854775807L && c0Var3.f833n < 100)) {
                c0 c0Var4 = this.f729E;
                long j11 = this.f762h0;
                n0 n0Var2 = this.f742S;
                C0007a0 c0007a010 = c0Var4.l;
                C0009b0 d4 = c0007a010 == null ? c0Var4.d(n0Var2.f961a, n0Var2.f962b, n0Var2.f963c, n0Var2.f977s) : c0Var4.c(n0Var2.f961a, c0007a010, j11);
                if (d4 != null) {
                    c0 c0Var5 = this.f729E;
                    C0007a0 c0007a011 = c0Var5.l;
                    if (c0007a011 == null) {
                        j10 = 1000000000000L;
                        j9 = -9223372036854775807L;
                    } else {
                        j9 = -9223372036854775807L;
                        j10 = (c0007a011.f804p + c0007a011.f797g.f812e) - d4.f809b;
                    }
                    long j12 = j10;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= c0Var5.f836q.size()) {
                            c0007a0 = null;
                            break;
                        }
                        C0009b0 c0009b0 = ((C0007a0) c0Var5.f836q.get(i15)).f797g;
                        long j13 = c0009b0.f812e;
                        if ((j13 == j9 || j13 == d4.f812e) && c0009b0.f809b == d4.f809b && c0009b0.f808a.equals(d4.f808a)) {
                            c0007a0 = (C0007a0) c0Var5.f836q.remove(i15);
                            break;
                        }
                        i15++;
                    }
                    if (c0007a0 == null) {
                        V v9 = (V) c0Var5.f826e.f1037b;
                        W0.e eVar = v9.f759f.f923a;
                        v9.f768n0.getClass();
                        c0007a0 = new C0007a0(v9.f752b, j12, v9.f756d, eVar, v9.f730F, d4, v9.f757e);
                    } else {
                        c0007a0.f797g = d4;
                        c0007a0.f804p = j12;
                    }
                    C0007a0 c0007a012 = c0Var5.l;
                    if (c0007a012 == null) {
                        c0Var5.f830i = c0007a0;
                        c0Var5.f831j = c0007a0;
                        c0Var5.f832k = c0007a0;
                    } else if (c0007a0 != c0007a012.m) {
                        c0007a012.b();
                        c0007a012.m = c0007a0;
                        c0007a012.c();
                    }
                    c0Var5.f834o = null;
                    c0Var5.l = c0007a0;
                    c0Var5.f833n++;
                    c0Var5.l();
                    if (!c0007a0.f794d) {
                        long j14 = d4.f809b;
                        c0007a0.f794d = true;
                        c0007a0.f791a.k(this, j14);
                    } else if (c0007a0.f795e) {
                        this.f773u.a(8, c0007a0.f791a).b();
                    }
                    if (this.f729E.f830i == c0007a0) {
                        P(d4.f809b);
                    }
                    u(false);
                    if (this.f749Z) {
                        C();
                    } else {
                        this.f749Z = z(this.f729E.l);
                        u0();
                    }
                    if (!this.f746W && this.f736L && !this.f770p0 && !c() && (c0007a06 = (c0Var2 = this.f729E).f832k) != null && c0007a06 == c0Var2.f831j && (c0007a07 = c0007a06.m) != null && c0007a07.f795e) {
                        c0Var2.f832k = c0007a07;
                        c0Var2.l();
                        AbstractC1506a.j(c0Var2.f832k);
                        c0007a08 = c0Var2.f832k;
                        if (c0007a08 != null) {
                            V0.u uVar = c0007a08.f803o;
                            int i16 = 0;
                            while (true) {
                                w0[] w0VarArr3 = this.f750a;
                                if (i16 >= w0VarArr3.length) {
                                    break;
                                }
                                if (uVar.b(i16)) {
                                    w0 w0Var = w0VarArr3[i16];
                                    if (((t0) w0Var.f1035f) != null && !w0Var.e()) {
                                        w0 w0Var2 = w0VarArr3[i16];
                                        AbstractC1506a.i(!w0Var2.e());
                                        if (w0.g((t0) w0Var2.f1034e)) {
                                            i14 = 3;
                                        } else {
                                            t0 t0Var = (t0) w0Var2.f1035f;
                                            i14 = (t0Var == null || t0Var.getState() == 0) ? 2 : 4;
                                        }
                                        w0Var2.f1033d = i14;
                                        k(c0007a08, i16, false, c0007a08.e());
                                        i16++;
                                    }
                                }
                                i16++;
                            }
                            if (c()) {
                                this.f769o0 = c0007a08.f791a.m();
                                if (!c0007a08.g()) {
                                    c0Var2.n(c0007a08);
                                    u(false);
                                    C();
                                }
                            }
                            c0 c0Var6 = this.f729E;
                            c0007a02 = c0Var6.f831j;
                            if (c0007a02 != null) {
                                C0007a0 c0007a013 = c0007a02.m;
                                w0[] w0VarArr4 = this.f750a;
                                if (c0007a013 == null || this.f746W) {
                                    if (c0007a02.f797g.f817j || this.f746W) {
                                        for (w0 w0Var3 : w0VarArr4) {
                                            if (w0Var3.c(c0007a02) != null) {
                                                t0 c10 = w0Var3.c(c0007a02);
                                                c10.getClass();
                                                if (c10.i()) {
                                                    long j15 = c0007a02.f797g.f812e;
                                                    long j16 = (j15 == -9223372036854775807L || j15 == Long.MIN_VALUE) ? -9223372036854775807L : j15 + c0007a02.f804p;
                                                    t0 c11 = w0Var3.c(c0007a02);
                                                    c11.getClass();
                                                    w0.k(c11, j16);
                                                }
                                            }
                                        }
                                    }
                                } else if (c0007a02.f795e) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < w0VarArr4.length) {
                                            w0 w0Var4 = w0VarArr4[i17];
                                            if (!w0Var4.d(c0007a02, (t0) w0Var4.f1034e) || !w0Var4.d(c0007a02, (t0) w0Var4.f1035f)) {
                                                break;
                                            } else {
                                                i17++;
                                            }
                                        } else if (!c() || c0Var6.f832k != c0Var6.f831j) {
                                            C0007a0 c0007a014 = c0007a02.m;
                                            if (c0007a014.f795e || this.f762h0 >= c0007a014.e()) {
                                                V0.u uVar2 = c0007a02.f803o;
                                                C0007a0 c0007a015 = c0Var6.f832k;
                                                C0007a0 c0007a016 = c0Var6.f831j;
                                                if (c0007a015 == c0007a016) {
                                                    AbstractC1506a.j(c0007a016);
                                                    c0Var6.f832k = c0007a016.m;
                                                }
                                                C0007a0 c0007a017 = c0Var6.f831j;
                                                AbstractC1506a.j(c0007a017);
                                                c0Var6.f831j = c0007a017.m;
                                                c0Var6.l();
                                                C0007a0 c0007a018 = c0Var6.f831j;
                                                AbstractC1506a.j(c0007a018);
                                                V0.u uVar3 = c0007a018.f803o;
                                                AbstractC1352O abstractC1352O = this.f742S.f961a;
                                                z0(abstractC1352O, c0007a018.f797g.f808a, abstractC1352O, c0007a02.f797g.f808a, -9223372036854775807L, false);
                                                if (c0007a018.f795e && (((z19 = this.f736L) && this.f769o0 != j9) || c0007a018.f791a.m() != j9)) {
                                                    this.f769o0 = j9;
                                                    boolean z20 = z19 && !this.f770p0;
                                                    if (z20) {
                                                        int i18 = 0;
                                                        while (true) {
                                                            if (i18 >= w0VarArr4.length) {
                                                                break;
                                                            }
                                                            if (uVar3.b(i18) && ((t0) w0VarArr4[i18].f1034e).g() != -2) {
                                                                V0.r[] rVarArr = uVar3.f7021c;
                                                                if (!AbstractC1341D.a(rVarArr[i18].j().f16970n, rVarArr[i18].j().f16969k) && !w0VarArr4[i18].e()) {
                                                                    z20 = false;
                                                                    break;
                                                                }
                                                            }
                                                            i18++;
                                                        }
                                                    }
                                                    if (!z20) {
                                                        long e9 = c0007a018.e();
                                                        for (w0 w0Var5 : w0VarArr4) {
                                                            t0 t0Var2 = (t0) w0Var5.f1034e;
                                                            if (w0.g(t0Var2) && (i13 = w0Var5.f1033d) != 4 && i13 != 2) {
                                                                w0.k(t0Var2, e9);
                                                            }
                                                            t0 t0Var3 = (t0) w0Var5.f1035f;
                                                            if (t0Var3 != null) {
                                                                if ((t0Var3.getState() != 0) && w0Var5.f1033d != 3) {
                                                                    w0.k(t0Var3, e9);
                                                                }
                                                            }
                                                        }
                                                        if (!c0007a018.g()) {
                                                            c0Var6.n(c0007a018);
                                                            u(false);
                                                            C();
                                                        }
                                                    }
                                                }
                                                int length = w0VarArr4.length;
                                                int i19 = 0;
                                                while (i19 < length) {
                                                    w0 w0Var6 = w0VarArr4[i19];
                                                    long e10 = c0007a018.e();
                                                    int i20 = w0Var6.f1032c;
                                                    boolean b9 = uVar2.b(i20);
                                                    boolean b10 = uVar3.b(i20);
                                                    t0 t0Var4 = (t0) w0Var6.f1034e;
                                                    t0 t0Var5 = (t0) w0Var6.f1035f;
                                                    int i21 = length;
                                                    if (t0Var5 != null) {
                                                        int i22 = w0Var6.f1033d;
                                                        i12 = i19;
                                                        if (i22 != 3) {
                                                            if (i22 == 0) {
                                                            }
                                                            if (b9 || t0Var5.y()) {
                                                                c9 = 65534;
                                                            } else {
                                                                c9 = 65534;
                                                                boolean z21 = t0Var4.g() == -2;
                                                                v0 v0Var = uVar2.f7020b[i20];
                                                                v0 v0Var2 = uVar3.f7020b[i20];
                                                                if (!b10 || !Objects.equals(v0Var2, v0Var) || z21 || w0Var6.e()) {
                                                                    w0.k(t0Var5, e10);
                                                                }
                                                            }
                                                            i19 = i12 + 1;
                                                            length = i21;
                                                        }
                                                    } else {
                                                        i12 = i19;
                                                    }
                                                    t0Var5 = t0Var4;
                                                    if (b9) {
                                                    }
                                                    c9 = 65534;
                                                    i19 = i12 + 1;
                                                    length = i21;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            c0 c0Var7 = this.f729E;
                            c0007a03 = c0Var7.f831j;
                            if (c0007a03 != null || c0Var7.f830i == c0007a03 || c0007a03.f798h) {
                                z15 = true;
                            } else {
                                V0.u uVar4 = c0007a03.f803o;
                                int i23 = 0;
                                boolean z22 = true;
                                while (true) {
                                    w0VarArr2 = this.f750a;
                                    if (i23 >= w0VarArr2.length) {
                                        break;
                                    }
                                    int b11 = w0VarArr2[i23].b();
                                    w0 w0Var7 = w0VarArr2[i23];
                                    t0 t0Var6 = (t0) w0Var7.f1034e;
                                    C0019l c0019l = this.f725A;
                                    int i24 = w0Var7.i(t0Var6, c0007a03, uVar4, c0019l);
                                    int i25 = w0Var7.i((t0) w0Var7.f1035f, c0007a03, uVar4, c0019l);
                                    if (i24 == 1) {
                                        i24 = i25;
                                    }
                                    if ((i24 & 2) != 0 && (z18 = this.f758e0) && z18) {
                                        this.f758e0 = false;
                                        if (this.f742S.f974p) {
                                            this.f773u.e(2);
                                        }
                                    }
                                    this.f760f0 -= b11 - w0VarArr2[i23].b();
                                    z22 &= (i24 & 1) != 0;
                                    i23++;
                                }
                                z15 = true;
                                if (z22) {
                                    for (int i26 = 0; i26 < w0VarArr2.length; i26++) {
                                        if (uVar4.b(i26)) {
                                            if (!(w0VarArr2[i26].c(c0007a03) != null)) {
                                                k(c0007a03, i26, false, c0007a03.e());
                                            }
                                        }
                                    }
                                }
                                if (z22) {
                                    c0Var7.f831j.f798h = true;
                                }
                            }
                            z16 = false;
                            while (p0() && !this.f746W && (c0007a04 = (c0Var = this.f729E).f830i) != null && (c0007a05 = c0007a04.m) != null && this.f762h0 >= c0007a05.e() && c0007a05.f798h) {
                                if (z16) {
                                    E();
                                }
                                this.f770p0 = false;
                                a2 = c0Var.a();
                                a2.getClass();
                                if (this.f742S.f962b.f5898a.equals(a2.f797g.f808a.f5898a)) {
                                    S0.J j17 = this.f742S.f962b;
                                    if (j17.f5899b == -1) {
                                        S0.J j18 = a2.f797g.f808a;
                                        if (j18.f5899b == -1 && j17.f5902e != j18.f5902e) {
                                            z17 = z15;
                                            C0009b0 c0009b02 = a2.f797g;
                                            S0.J j19 = c0009b02.f808a;
                                            long j20 = c0009b02.f809b;
                                            this.f742S = y(j19, j20, c0009b02.f810c, j20, !z17, 0);
                                            O();
                                            y0();
                                            c3 = c();
                                            w0VarArr = this.f750a;
                                            if (c3 && a2 == c0Var.f832k) {
                                                for (w0 w0Var8 : w0VarArr) {
                                                    int i27 = w0Var8.f1033d;
                                                    if (i27 == 3 || i27 == 4) {
                                                        boolean z23 = i27 == 4;
                                                        t0 t0Var7 = (t0) w0Var8.f1034e;
                                                        t0 t0Var8 = (t0) w0Var8.f1035f;
                                                        if (z23) {
                                                            t0Var8.getClass();
                                                            t0Var8.q(17, t0Var7);
                                                        } else {
                                                            t0Var8.getClass();
                                                            t0Var7.q(17, t0Var8);
                                                        }
                                                        w0Var8.f1033d = w0Var8.f1033d == 4 ? 0 : 1;
                                                    } else if (i27 == 2) {
                                                        w0Var8.f1033d = 0;
                                                    }
                                                }
                                            }
                                            if (this.f742S.f965e == 3) {
                                                r0();
                                            }
                                            V0.u uVar5 = c0Var.f830i.f803o;
                                            for (i11 = 0; i11 < w0VarArr.length; i11++) {
                                                if (uVar5.b(i11)) {
                                                    w0 w0Var9 = w0VarArr[i11];
                                                    t0 t0Var9 = (t0) w0Var9.f1034e;
                                                    if (w0.g(t0Var9)) {
                                                        t0Var9.s();
                                                    } else {
                                                        t0 t0Var10 = (t0) w0Var9.f1035f;
                                                        if (t0Var10 != null) {
                                                            if (t0Var10.getState() != 0) {
                                                                t0Var10.s();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z16 = true;
                                            z15 = true;
                                        }
                                    }
                                }
                                z17 = false;
                                C0009b0 c0009b022 = a2.f797g;
                                S0.J j192 = c0009b022.f808a;
                                long j202 = c0009b022.f809b;
                                this.f742S = y(j192, j202, c0009b022.f810c, j202, !z17, 0);
                                O();
                                y0();
                                c3 = c();
                                w0VarArr = this.f750a;
                                if (c3) {
                                    while (r10 < r2) {
                                    }
                                }
                                if (this.f742S.f965e == 3) {
                                }
                                V0.u uVar52 = c0Var.f830i.f803o;
                                while (i11 < w0VarArr.length) {
                                }
                                z16 = true;
                                z15 = true;
                            }
                            i9 = 4;
                            r15 = 0;
                            this.f768n0.getClass();
                        }
                    }
                    c0 c0Var62 = this.f729E;
                    c0007a02 = c0Var62.f831j;
                    if (c0007a02 != null) {
                    }
                    c0 c0Var72 = this.f729E;
                    c0007a03 = c0Var72.f831j;
                    if (c0007a03 != null) {
                    }
                    z15 = true;
                    z16 = false;
                    while (p0()) {
                        if (z16) {
                        }
                        this.f770p0 = false;
                        a2 = c0Var.a();
                        a2.getClass();
                        if (this.f742S.f962b.f5898a.equals(a2.f797g.f808a.f5898a)) {
                        }
                        z17 = false;
                        C0009b0 c0009b0222 = a2.f797g;
                        S0.J j1922 = c0009b0222.f808a;
                        long j2022 = c0009b0222.f809b;
                        this.f742S = y(j1922, j2022, c0009b0222.f810c, j2022, !z17, 0);
                        O();
                        y0();
                        c3 = c();
                        w0VarArr = this.f750a;
                        if (c3) {
                        }
                        if (this.f742S.f965e == 3) {
                        }
                        V0.u uVar522 = c0Var.f830i.f803o;
                        while (i11 < w0VarArr.length) {
                        }
                        z16 = true;
                        z15 = true;
                    }
                    i9 = 4;
                    r15 = 0;
                    this.f768n0.getClass();
                }
            }
            j9 = -9223372036854775807L;
            if (this.f749Z) {
            }
            if (!this.f746W) {
                c0Var2.f832k = c0007a07;
                c0Var2.l();
                AbstractC1506a.j(c0Var2.f832k);
                c0007a08 = c0Var2.f832k;
                if (c0007a08 != null) {
                }
            }
            c0 c0Var622 = this.f729E;
            c0007a02 = c0Var622.f831j;
            if (c0007a02 != null) {
            }
            c0 c0Var722 = this.f729E;
            c0007a03 = c0Var722.f831j;
            if (c0007a03 != null) {
            }
            z15 = true;
            z16 = false;
            while (p0()) {
            }
            i9 = 4;
            r15 = 0;
            this.f768n0.getClass();
        }
        int i28 = this.f742S.f965e;
        if (i28 == 1 || i28 == i9) {
            return;
        }
        C0007a0 c0007a019 = this.f729E.f830i;
        if (c0007a019 == null) {
            T(uptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        y0();
        if (c0007a019.f795e) {
            this.f727C.getClass();
            this.f763i0 = AbstractC1527v.M(SystemClock.elapsedRealtime());
            c0007a019.f791a.v(this.f742S.f977s - this.f778z);
            int i29 = r15;
            z8 = true;
            z9 = true;
            while (true) {
                w0[] w0VarArr5 = this.f750a;
                if (i29 >= w0VarArr5.length) {
                    break;
                }
                w0 w0Var10 = w0VarArr5[i29];
                if (w0Var10.b() == 0) {
                    G(i29, r15);
                } else {
                    long j21 = this.f762h0;
                    long j22 = this.f763i0;
                    t0 t0Var11 = (t0) w0Var10.f1034e;
                    if (w0.g(t0Var11)) {
                        t0Var11.c(j21, j22);
                    }
                    t0 t0Var12 = (t0) w0Var10.f1035f;
                    if (t0Var12 != null) {
                        if (t0Var12.getState() != 0 ? true : r15) {
                            t0Var12.c(j21, j22);
                        }
                    }
                    if (z9) {
                        t0 t0Var13 = (t0) w0Var10.f1034e;
                        boolean b12 = w0.g(t0Var13) ? t0Var13.b() : true;
                        t0 t0Var14 = (t0) w0Var10.f1035f;
                        if (t0Var14 != null) {
                            if (t0Var14.getState() != 0 ? true : r15) {
                                b12 &= t0Var14.b();
                            }
                        }
                        if (b12) {
                            z13 = true;
                            t0 c12 = w0Var10.c(c0007a019);
                            z14 = (c12 != null || c12.i() || c12.f() || c12.b()) ? true : r15;
                            G(i29, z14);
                            z8 = (z8 || !z14) ? r15 : true;
                            if (!z14) {
                                F(i29);
                            }
                            z9 = z13;
                        }
                    }
                    z13 = r15;
                    t0 c122 = w0Var10.c(c0007a019);
                    if (c122 != null) {
                    }
                    G(i29, z14);
                    if (z8) {
                    }
                    if (!z14) {
                    }
                    z9 = z13;
                }
                i29++;
            }
        } else {
            c0007a019.f791a.t();
            z8 = true;
            z9 = true;
        }
        long j23 = c0007a019.f797g.f812e;
        boolean z24 = (z9 && c0007a019.f795e && (j23 == -9223372036854775807L || j23 <= this.f742S.f977s)) ? true : r15;
        if (z24 && this.f746W) {
            this.f746W = r15;
            int i30 = this.f742S.f972n;
            this.f743T.f(r15);
            x0(this.f737M.d(this.f742S.f965e, r15), i30, 5, r15);
        }
        if (!z24 || !c0007a019.f797g.f817j) {
            n0 n0Var3 = this.f742S;
            if (n0Var3.f965e == 2) {
                if (this.f760f0 == 0) {
                    z11 = B();
                } else {
                    if (z8) {
                        if (n0Var3.f967g) {
                            c0 c0Var8 = this.f729E;
                            long j24 = q0(n0Var3.f961a, c0Var8.f830i.f797g.f808a) ? this.f731G.m : -9223372036854775807L;
                            C0007a0 c0007a020 = c0Var8.l;
                            boolean z25 = (c0007a020.g() && c0007a020.f797g.f817j) ? true : r15;
                            boolean z26 = (!c0007a020.f797g.f808a.b() || c0007a020.f795e) ? r15 : true;
                            if (!z25 && !z26) {
                                long p9 = p(c0007a020.d());
                                AbstractC1352O abstractC1352O2 = this.f742S.f961a;
                                float f9 = this.f725A.z().f16764a;
                                boolean z27 = this.f742S.l;
                                boolean z28 = this.f747X;
                                C0018k c0018k = this.f759f;
                                c0018k.getClass();
                                long B8 = AbstractC1527v.B(p9, f9);
                                long j25 = z28 ? c0018k.f927e : c0018k.f926d;
                                if (j24 != -9223372036854775807L) {
                                    j25 = Math.min(j24 / 2, j25);
                                }
                                if (j25 > 0 && B8 < j25) {
                                    if (!c0018k.f929g) {
                                        W0.e eVar2 = c0018k.f923a;
                                        synchronized (eVar2) {
                                            int i31 = eVar2.f7181d * eVar2.f7179b;
                                        }
                                    }
                                }
                            }
                        }
                        z11 = true;
                    }
                    z11 = r15;
                }
                if (z11) {
                    l0(3);
                    this.f766l0 = null;
                    if (p0()) {
                        A0(r15, r15);
                        C0019l c0019l2 = this.f725A;
                        z10 = true;
                        c0019l2.f937b = true;
                        ((A0) c0019l2.f938c).b();
                        r0();
                        if (this.f742S.f965e == 2) {
                            int i32 = r15;
                            while (true) {
                                w0[] w0VarArr6 = this.f750a;
                                if (i32 >= w0VarArr6.length) {
                                    break;
                                }
                                if (w0VarArr6[i32].c(c0007a019) != null ? z10 : r15) {
                                    F(i32);
                                }
                                i32++;
                            }
                            n0 n0Var4 = this.f742S;
                            if (!n0Var4.f967g && n0Var4.f976r < 500000 && z(this.f729E.l) && p0()) {
                                z12 = z10;
                                if (z12) {
                                    this.f767m0 = -9223372036854775807L;
                                } else if (this.f767m0 == -9223372036854775807L) {
                                    this.f727C.getClass();
                                    this.f767m0 = SystemClock.elapsedRealtime();
                                } else {
                                    this.f727C.getClass();
                                    if (SystemClock.elapsedRealtime() - this.f767m0 >= 4000) {
                                        throw new IllegalStateException("Playback stuck buffering and not loading");
                                    }
                                }
                                boolean z29 = (p0() || this.f742S.f965e != 3) ? r15 : z10;
                                if (this.f758e0 || !this.d0 || !z29) {
                                    z10 = r15;
                                }
                                n0Var = this.f742S;
                                if (n0Var.f974p != z10) {
                                    this.f742S = n0Var.i(z10);
                                }
                                this.d0 = r15;
                                if (!z10 && (i10 = this.f742S.f965e) != i9 && (z29 || i10 == 2 || (i10 == 3 && this.f760f0 != 0))) {
                                    T(uptimeMillis);
                                }
                                Trace.endSection();
                            }
                        }
                        z12 = r15;
                        if (z12) {
                        }
                        if (p0()) {
                        }
                        if (this.f758e0) {
                        }
                        z10 = r15;
                        n0Var = this.f742S;
                        if (n0Var.f974p != z10) {
                        }
                        this.d0 = r15;
                        if (!z10) {
                            T(uptimeMillis);
                        }
                        Trace.endSection();
                    }
                }
            }
            z10 = true;
            if (this.f742S.f965e == 3 && (this.f760f0 != 0 ? !z8 : !B())) {
                A0(p0(), r15);
                l0(2);
                if (this.f747X) {
                    for (C0007a0 c0007a021 = this.f729E.f830i; c0007a021 != null; c0007a021 = c0007a021.m) {
                        V0.r[] rVarArr2 = c0007a021.f803o.f7021c;
                        int length2 = rVarArr2.length;
                        for (int i33 = r15; i33 < length2; i33++) {
                            V0.r rVar = rVarArr2[i33];
                            if (rVar != null) {
                                rVar.s();
                            }
                        }
                    }
                    C0016i c0016i = this.f731G;
                    long j26 = c0016i.m;
                    if (j26 != -9223372036854775807L) {
                        long j27 = j26 + c0016i.f901f;
                        c0016i.m = j27;
                        long j28 = c0016i.l;
                        if (j28 != -9223372036854775807L && j27 > j28) {
                            c0016i.m = j28;
                        }
                        c0016i.f910q = -9223372036854775807L;
                    }
                }
                t0();
            }
            if (this.f742S.f965e == 2) {
            }
            z12 = r15;
            if (z12) {
            }
            if (p0()) {
            }
            if (this.f758e0) {
            }
            z10 = r15;
            n0Var = this.f742S;
            if (n0Var.f974p != z10) {
            }
            this.d0 = r15;
            if (!z10) {
            }
            Trace.endSection();
        }
        l0(i9);
        t0();
        z10 = true;
        if (this.f742S.f965e == 2) {
        }
        z12 = r15;
        if (z12) {
        }
        if (p0()) {
        }
        if (this.f758e0) {
        }
        z10 = r15;
        n0Var = this.f742S;
        if (n0Var.f974p != z10) {
        }
        this.d0 = r15;
        if (!z10) {
        }
        Trace.endSection();
    }

    public final void j0(boolean z8) {
        this.f753b0 = z8;
        AbstractC1352O abstractC1352O = this.f742S.f961a;
        c0 c0Var = this.f729E;
        c0Var.f829h = z8;
        int r9 = c0Var.r(abstractC1352O);
        if ((r9 & 1) != 0) {
            U(true);
        } else if ((r9 & 2) != 0) {
            g();
        }
        u(false);
    }

    public final void k(C0007a0 c0007a0, int i9, boolean z8, long j9) {
        w0 w0Var = this.f750a[i9];
        if (w0Var.f()) {
            return;
        }
        boolean z9 = c0007a0 == this.f729E.f830i;
        V0.u uVar = c0007a0.f803o;
        v0 v0Var = uVar.f7020b[i9];
        V0.r rVar = uVar.f7021c[i9];
        boolean z10 = p0() && this.f742S.f965e == 3;
        boolean z11 = !z8 && z10;
        this.f760f0++;
        S0.j0 j0Var = c0007a0.f793c[i9];
        long j10 = c0007a0.f804p;
        C0009b0 c0009b0 = c0007a0.f797g;
        int length = rVar != null ? rVar.length() : 0;
        C1372o[] c1372oArr = new C1372o[length];
        for (int i10 = 0; i10 < length; i10++) {
            rVar.getClass();
            c1372oArr[i10] = rVar.c(i10);
        }
        int i11 = w0Var.f1033d;
        S0.J j11 = c0009b0.f808a;
        C0019l c0019l = this.f725A;
        if (i11 == 0 || i11 == 2 || i11 == 4) {
            w0Var.f1030a = true;
            ((t0) w0Var.f1034e).n(v0Var, c1372oArr, j0Var, z11, z9, j9, j10, j11);
            c0019l.a((t0) w0Var.f1034e);
        } else {
            w0Var.f1031b = true;
            t0 t0Var = (t0) w0Var.f1035f;
            t0Var.getClass();
            t0Var.n(v0Var, c1372oArr, j0Var, z11, z9, j9, j10, j11);
            c0019l.a(t0Var);
        }
        O o8 = new O(this);
        t0 c3 = w0Var.c(c0007a0);
        c3.getClass();
        c3.q(11, o8);
        if (z10 && z9) {
            w0Var.l();
        }
    }

    public final void k0(S0.m0 m0Var) {
        this.f743T.f(1);
        m0 m0Var2 = this.f730F;
        int size = ((ArrayList) m0Var2.f951c).size();
        if (m0Var.f6114b.length != size) {
            m0Var = m0Var.a().b(0, size);
        }
        m0Var2.f959k = m0Var;
        v(m0Var2.c(), false);
    }

    public final void l(boolean[] zArr, long j9) {
        w0[] w0VarArr;
        long j10;
        C0007a0 c0007a0 = this.f729E.f831j;
        V0.u uVar = c0007a0.f803o;
        int i9 = 0;
        while (true) {
            w0VarArr = this.f750a;
            if (i9 >= w0VarArr.length) {
                break;
            }
            if (!uVar.b(i9)) {
                w0VarArr[i9].j();
            }
            i9++;
        }
        int i10 = 0;
        while (i10 < w0VarArr.length) {
            if (uVar.b(i10) && w0VarArr[i10].c(c0007a0) == null) {
                j10 = j9;
                k(c0007a0, i10, zArr[i10], j10);
            } else {
                j10 = j9;
            }
            i10++;
            j9 = j10;
        }
    }

    public final void l0(int i9) {
        n0 n0Var = this.f742S;
        if (n0Var.f965e != i9) {
            if (i9 != 2) {
                this.f767m0 = -9223372036854775807L;
            }
            if (i9 != 3 && n0Var.f974p) {
                this.f742S = n0Var.i(false);
            }
            this.f742S = this.f742S.h(i9);
        }
    }

    public final long m(AbstractC1352O abstractC1352O, Object obj, long j9) {
        C1350M c1350m = this.f777y;
        int i9 = abstractC1352O.g(obj, c1350m).f16782c;
        C1351N c1351n = this.f776x;
        abstractC1352O.n(i9, c1351n);
        if (c1351n.f16794f != -9223372036854775807L && c1351n.a() && c1351n.f16797i) {
            return AbstractC1527v.M(AbstractC1527v.z(c1351n.f16795g) - c1351n.f16794f) - (j9 + c1350m.f16784e);
        }
        return -9223372036854775807L;
    }

    public final void m0(Y0.t tVar) {
        for (w0 w0Var : this.f750a) {
            t0 t0Var = (t0) w0Var.f1034e;
            if (t0Var.g() == 2) {
                t0Var.q(7, tVar);
                t0 t0Var2 = (t0) w0Var.f1035f;
                if (t0Var2 != null) {
                    t0Var2.q(7, tVar);
                }
            }
        }
    }

    public final long n(C0007a0 c0007a0) {
        if (c0007a0 == null) {
            return 0L;
        }
        long j9 = c0007a0.f804p;
        if (!c0007a0.f795e) {
            return j9;
        }
        int i9 = 0;
        while (true) {
            w0[] w0VarArr = this.f750a;
            if (i9 >= w0VarArr.length) {
                return j9;
            }
            if (w0VarArr[i9].c(c0007a0) != null) {
                t0 c3 = w0VarArr[i9].c(c0007a0);
                Objects.requireNonNull(c3);
                long w9 = c3.w();
                if (w9 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j9 = Math.max(w9, j9);
            }
            i9++;
        }
    }

    public final void n0(Object obj, C1510e c1510e) {
        for (w0 w0Var : this.f750a) {
            t0 t0Var = (t0) w0Var.f1034e;
            if (t0Var.g() == 2) {
                int i9 = w0Var.f1033d;
                if (i9 == 4 || i9 == 1) {
                    t0 t0Var2 = (t0) w0Var.f1035f;
                    t0Var2.getClass();
                    t0Var2.q(1, obj);
                } else {
                    t0Var.q(1, obj);
                }
            }
        }
        int i10 = this.f742S.f965e;
        if (i10 == 3 || i10 == 2) {
            this.f773u.e(2);
        }
        if (c1510e != null) {
            c1510e.c();
        }
    }

    public final Pair o(AbstractC1352O abstractC1352O) {
        long j9 = 0;
        if (abstractC1352O.p()) {
            return Pair.create(n0.f960u, 0L);
        }
        Pair i9 = abstractC1352O.i(this.f776x, this.f777y, abstractC1352O.a(this.f753b0), -9223372036854775807L);
        S0.J p9 = this.f729E.p(abstractC1352O, i9.first, 0L);
        long longValue = ((Long) i9.second).longValue();
        if (p9.b()) {
            Object obj = p9.f5898a;
            C1350M c1350m = this.f777y;
            abstractC1352O.g(obj, c1350m);
            if (p9.f5900c == c1350m.e(p9.f5899b)) {
                c1350m.f16786g.getClass();
            }
        } else {
            j9 = longValue;
        }
        return Pair.create(p9, Long.valueOf(j9));
    }

    public final void o0(float f9) {
        this.f771q0 = f9;
        float f10 = f9 * this.f737M.f845g;
        for (w0 w0Var : this.f750a) {
            t0 t0Var = (t0) w0Var.f1034e;
            if (t0Var.g() == 1) {
                t0Var.q(2, Float.valueOf(f10));
                t0 t0Var2 = (t0) w0Var.f1035f;
                if (t0Var2 != null) {
                    t0Var2.q(2, Float.valueOf(f10));
                }
            }
        }
    }

    public final long p(long j9) {
        C0007a0 c0007a0 = this.f729E.l;
        if (c0007a0 == null) {
            return 0L;
        }
        return Math.max(0L, j9 - (this.f762h0 - c0007a0.f804p));
    }

    public final boolean p0() {
        n0 n0Var = this.f742S;
        return n0Var.l && n0Var.f972n == 0;
    }

    public final void q(int i9) {
        n0 n0Var = this.f742S;
        x0(i9, n0Var.f972n, n0Var.m, n0Var.l);
    }

    public final boolean q0(AbstractC1352O abstractC1352O, S0.J j9) {
        if (j9.b() || abstractC1352O.p()) {
            return false;
        }
        int i9 = abstractC1352O.g(j9.f5898a, this.f777y).f16782c;
        C1351N c1351n = this.f776x;
        abstractC1352O.n(i9, c1351n);
        return c1351n.a() && c1351n.f16797i && c1351n.f16794f != -9223372036854775807L;
    }

    public final void r() {
        o0(this.f771q0);
    }

    public final void r0() {
        C0007a0 c0007a0 = this.f729E.f830i;
        if (c0007a0 == null) {
            return;
        }
        V0.u uVar = c0007a0.f803o;
        int i9 = 0;
        while (true) {
            w0[] w0VarArr = this.f750a;
            if (i9 >= w0VarArr.length) {
                return;
            }
            if (uVar.b(i9)) {
                w0VarArr[i9].l();
            }
            i9++;
        }
    }

    public final void s(S0.H h9) {
        c0 c0Var = this.f729E;
        C0007a0 c0007a0 = c0Var.l;
        if (c0007a0 != null && c0007a0.f791a == h9) {
            c0Var.m(this.f762h0);
            C();
            return;
        }
        C0007a0 c0007a02 = c0Var.m;
        if (c0007a02 == null || c0007a02.f791a != h9) {
            return;
        }
        D();
    }

    public final void s0(boolean z8, boolean z9) {
        N(z8 || !this.f755c0, false, true, false);
        this.f743T.f(z9 ? 1 : 0);
        C0018k c0018k = this.f759f;
        if (c0018k.f931i.remove(this.f733I) != null) {
            c0018k.d();
        }
        this.f737M.d(1, this.f742S.l);
        l0(1);
    }

    public final void t(IOException iOException, int i9) {
        C0023p c0023p = new C0023p(0, iOException, i9);
        C0007a0 c0007a0 = this.f729E.f830i;
        if (c0007a0 != null) {
            c0023p = c0023p.a(c0007a0.f797g.f808a);
        }
        AbstractC1506a.n("ExoPlayerImplInternal", "Playback error", c0023p);
        s0(false, false);
        this.f742S = this.f742S.f(c0023p);
    }

    public final void t0() {
        C0019l c0019l = this.f725A;
        c0019l.f937b = false;
        A0 a02 = (A0) c0019l.f938c;
        if (a02.f613b) {
            a02.a(a02.F());
            a02.f613b = false;
        }
        for (w0 w0Var : this.f750a) {
            t0 t0Var = (t0) w0Var.f1034e;
            if (w0.g(t0Var) && t0Var.getState() == 2) {
                t0Var.stop();
            }
            t0 t0Var2 = (t0) w0Var.f1035f;
            if (t0Var2 != null && t0Var2.getState() != 0 && t0Var2.getState() == 2) {
                t0Var2.stop();
            }
        }
    }

    public final void u(boolean z8) {
        C0007a0 c0007a0 = this.f729E.l;
        S0.J j9 = c0007a0 == null ? this.f742S.f962b : c0007a0.f797g.f808a;
        boolean equals = this.f742S.f971k.equals(j9);
        if (!equals) {
            this.f742S = this.f742S.c(j9);
        }
        n0 n0Var = this.f742S;
        n0Var.f975q = c0007a0 == null ? n0Var.f977s : c0007a0.d();
        n0 n0Var2 = this.f742S;
        n0Var2.f976r = p(n0Var2.f975q);
        if ((!equals || z8) && c0007a0 != null && c0007a0.f795e) {
            v0(c0007a0.f803o);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [S0.l0, java.lang.Object] */
    public final void u0() {
        C0007a0 c0007a0 = this.f729E.l;
        boolean z8 = this.f749Z || (c0007a0 != null && c0007a0.f791a.c());
        n0 n0Var = this.f742S;
        if (z8 != n0Var.f967g) {
            this.f742S = n0Var.b(z8);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(4:120|121|(1:123)(1:158)|124)|(8:(11:129|130|131|132|133|134|135|136|137|138|(2:140|141)(2:142|(1:144)))|133|134|135|136|137|138|(0)(0))|156|130|131|132) */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0312, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0313, code lost:
    
        r26 = r3;
        r20 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02fc A[Catch: all -> 0x02f7, TryCatch #4 {all -> 0x02f7, blocks: (B:141:0x02f3, B:142:0x02fc, B:144:0x0300, B:63:0x0322, B:94:0x0330, B:98:0x0336, B:100:0x0340, B:102:0x034d), top: B:61:0x02b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0418 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x037a  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v22, types: [C0.t0] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(AbstractC1352O abstractC1352O, boolean z8) {
        long j9;
        ?? r12;
        S0.J j10;
        C1351N c1351n;
        Object obj;
        boolean z9;
        long j11;
        int i9;
        long j12;
        boolean z10;
        long j13;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        C1350M c1350m;
        boolean z15;
        boolean z16;
        AbstractC1352O abstractC1352O2;
        C1350M c1350m2;
        AbstractC1352O abstractC1352O3;
        long j14;
        long j15;
        long j16;
        T t5;
        int i10;
        long longValue;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        AbstractC1352O abstractC1352O4;
        AbstractC1352O abstractC1352O5;
        boolean z21;
        AbstractC1352O abstractC1352O6;
        U u6;
        S0.J j17;
        boolean z22;
        U u9;
        AbstractC1352O abstractC1352O7;
        long n2;
        long j18;
        int s5;
        C0007a0 c0007a0;
        U u10;
        n0 n0Var = this.f742S;
        U u11 = this.f761g0;
        c0 c0Var = this.f729E;
        int i11 = this.f751a0;
        boolean z23 = this.f753b0;
        C1351N c1351n2 = this.f776x;
        C1350M c1350m3 = this.f777y;
        if (abstractC1352O.p()) {
            abstractC1352O5 = abstractC1352O;
            t5 = new T(n0.f960u, 0L, -9223372036854775807L, false, true, false);
            j9 = -9223372036854775807L;
            abstractC1352O4 = c1350m3;
        } else {
            S0.J j19 = n0Var.f962b;
            j9 = -9223372036854775807L;
            Object obj2 = j19.f5898a;
            AbstractC1352O abstractC1352O8 = n0Var.f961a;
            r12 = (abstractC1352O8.p() || abstractC1352O8.g(j19.f5898a, c1350m3).f16785f) ? 1 : 0;
            long j20 = (n0Var.f962b.b() || r12 != 0) ? n0Var.f963c : n0Var.f977s;
            if (u11 != null) {
                j10 = j19;
                AbstractC1352O abstractC1352O9 = abstractC1352O;
                Pair R8 = R(abstractC1352O9, u11, true, i11, z23, c1351n2, c1350m3);
                if (R8 == null) {
                    i9 = abstractC1352O9.a(z23);
                    longValue = j20;
                    z20 = true;
                    z18 = false;
                    z19 = false;
                } else {
                    if (u11.f723c == -9223372036854775807L) {
                        i9 = abstractC1352O9.g(R8.first, c1350m3).f16782c;
                        longValue = j20;
                        z17 = false;
                    } else {
                        obj2 = R8.first;
                        longValue = ((Long) R8.second).longValue();
                        i9 = -1;
                        z17 = true;
                    }
                    z18 = n0Var.f965e == 4;
                    z19 = z17;
                    z20 = false;
                }
                j12 = longValue;
                z12 = z20;
                c1351n = c1351n2;
                z11 = z18;
                obj = obj2;
                z13 = z19;
                z10 = r12;
                j11 = 0;
                abstractC1352O3 = abstractC1352O9;
                c1350m2 = c1350m3;
            } else {
                j10 = j19;
                AbstractC1352O abstractC1352O10 = abstractC1352O;
                if (n0Var.f961a.p()) {
                    i9 = abstractC1352O10.a(z23);
                    c1351n = c1351n2;
                    z14 = r12;
                    obj = obj2;
                } else if (abstractC1352O10.b(obj2) == -1) {
                    obj = obj2;
                    int S8 = S(c1351n2, c1350m3, i11, z23, obj, n0Var.f961a, abstractC1352O10);
                    c1351n = c1351n2;
                    AbstractC1352O abstractC1352O11 = abstractC1352O10;
                    c1350m = c1350m3;
                    if (S8 == -1) {
                        i9 = abstractC1352O11.a(z23);
                        z15 = true;
                    } else {
                        i9 = S8;
                        z15 = false;
                    }
                    z12 = z15;
                    z16 = r12;
                    j12 = j20;
                    j11 = 0;
                    z11 = false;
                    abstractC1352O2 = abstractC1352O11;
                    z13 = false;
                    abstractC1352O3 = abstractC1352O2;
                    c1350m2 = c1350m;
                    z10 = z16;
                } else {
                    c1351n = c1351n2;
                    obj = obj2;
                    if (j20 == -9223372036854775807L) {
                        i9 = abstractC1352O10.g(obj, c1350m3).f16782c;
                        z14 = r12;
                    } else if (r12 != 0) {
                        n0Var.f961a.g(j10.f5898a, c1350m3);
                        z10 = r12;
                        j11 = 0;
                        if (n0Var.f961a.m(c1350m3.f16782c, c1351n, 0L).f16800n == n0Var.f961a.b(j10.f5898a)) {
                            Pair i12 = abstractC1352O10.i(c1351n, c1350m3, abstractC1352O10.g(obj, c1350m3).f16782c, j20 + c1350m3.f16784e);
                            obj = i12.first;
                            j13 = ((Long) i12.second).longValue();
                        } else {
                            j13 = abstractC1352O10.g(obj, c1350m3).f16783d != -9223372036854775807L ? AbstractC1527v.j(j20, 0L, c1350m3.f16783d - 1) : j20;
                        }
                        j12 = j13;
                        i9 = -1;
                        z11 = false;
                        z12 = false;
                        z13 = true;
                        abstractC1352O3 = abstractC1352O10;
                        c1350m2 = c1350m3;
                    } else {
                        z9 = r12;
                        j11 = 0;
                        i9 = -1;
                        j12 = j20;
                        z11 = false;
                        z12 = false;
                        abstractC1352O2 = abstractC1352O10;
                        c1350m = c1350m3;
                        z16 = z9;
                        z13 = false;
                        abstractC1352O3 = abstractC1352O2;
                        c1350m2 = c1350m;
                        z10 = z16;
                    }
                }
                j12 = j20;
                j11 = 0;
                z9 = z14;
                z11 = false;
                z12 = false;
                abstractC1352O2 = abstractC1352O10;
                c1350m = c1350m3;
                z16 = z9;
                z13 = false;
                abstractC1352O3 = abstractC1352O2;
                c1350m2 = c1350m;
                z10 = z16;
            }
            if (i9 != -1) {
                Pair i13 = abstractC1352O3.i(c1351n, c1350m2, i9, -9223372036854775807L);
                obj = i13.first;
                j12 = ((Long) i13.second).longValue();
                j15 = -9223372036854775807L;
                j14 = j12;
            } else {
                j14 = j12;
                j15 = j14;
            }
            S0.J p9 = c0Var.p(abstractC1352O3, obj, j14);
            int i14 = p9.f5902e;
            boolean z24 = j10.f5898a.equals(obj) && !j10.b() && !p9.b() && (i14 == -1 || ((i10 = j10.f5902e) != -1 && i14 >= i10));
            C1350M g2 = abstractC1352O3.g(obj, c1350m2);
            if (!z10 && j20 == j15 && j10.f5898a.equals(p9.f5898a)) {
                if (j10.b()) {
                    g2.g(j10.f5899b);
                }
                if (p9.b()) {
                    g2.g(p9.f5899b);
                }
            }
            S0.J j21 = !z24 ? p9 : j10;
            if (j21.b()) {
                if (j21.equals(j10)) {
                    j14 = n0Var.f977s;
                } else {
                    abstractC1352O3.g(j21.f5898a, c1350m2);
                    if (j21.f5900c == c1350m2.e(j21.f5899b)) {
                        c1350m2.f16786g.getClass();
                    }
                    j16 = j11;
                    t5 = new T(j21, j16, j15, z11, z12, z13);
                    abstractC1352O5 = abstractC1352O3;
                    abstractC1352O4 = c1350m2;
                }
            }
            j16 = j14;
            t5 = new T(j21, j16, j15, z11, z12, z13);
            abstractC1352O5 = abstractC1352O3;
            abstractC1352O4 = c1350m2;
        }
        S0.J j22 = t5.f715a;
        long j23 = t5.f717c;
        boolean z25 = t5.f718d;
        long j24 = t5.f716b;
        boolean z26 = (this.f742S.f962b.equals(j22) && j24 == this.f742S.f977s) ? false : true;
        try {
            if (t5.f719e) {
                try {
                    z22 = true;
                    if (this.f742S.f965e != 1) {
                        try {
                            l0(4);
                        } catch (Throwable th) {
                            th = th;
                            abstractC1352O6 = abstractC1352O5;
                            j17 = j22;
                            j16 = j23;
                            j12 = j24;
                            z21 = z22;
                            u6 = null;
                            n0 n0Var2 = this.f742S;
                            AbstractC1352O abstractC1352O12 = n0Var2.f961a;
                            S0.J j25 = n0Var2.f962b;
                            S0.J j26 = j17;
                            z0(abstractC1352O6, j26, abstractC1352O12, j25, t5.f720f ? j12 : j9, false);
                            if (!z26) {
                            }
                            n0 n0Var3 = this.f742S;
                            Object obj3 = n0Var3.f962b.f5898a;
                            AbstractC1352O abstractC1352O13 = n0Var3.f961a;
                            if (z26) {
                            }
                            this.f742S = y(j26, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O13.p() || abstractC1352O13.g(obj3, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj3) == -1 ? 4 : 3);
                            O();
                            Q(abstractC1352O6, this.f742S.f961a);
                            this.f742S = this.f742S.j(abstractC1352O6);
                            if (!abstractC1352O6.p()) {
                            }
                            u(false);
                            this.f773u.e(2);
                            throw th;
                        }
                    }
                    N(false, false, false, true);
                } catch (Throwable th2) {
                    th = th2;
                    z22 = true;
                    abstractC1352O6 = abstractC1352O5;
                    j17 = j22;
                    j16 = j23;
                    j12 = j24;
                    z21 = z22;
                    u6 = null;
                    n0 n0Var22 = this.f742S;
                    AbstractC1352O abstractC1352O122 = n0Var22.f961a;
                    S0.J j252 = n0Var22.f962b;
                    S0.J j262 = j17;
                    z0(abstractC1352O6, j262, abstractC1352O122, j252, t5.f720f ? j12 : j9, false);
                    if (!z26) {
                    }
                    n0 n0Var32 = this.f742S;
                    Object obj32 = n0Var32.f962b.f5898a;
                    AbstractC1352O abstractC1352O132 = n0Var32.f961a;
                    if (z26) {
                    }
                    this.f742S = y(j262, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O132.p() || abstractC1352O132.g(obj32, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj32) == -1 ? 4 : 3);
                    O();
                    Q(abstractC1352O6, this.f742S.f961a);
                    this.f742S = this.f742S.j(abstractC1352O6);
                    if (!abstractC1352O6.p()) {
                    }
                    u(false);
                    this.f773u.e(2);
                    throw th;
                }
            } else {
                z22 = true;
            }
            w0[] w0VarArr = this.f750a;
            int length = w0VarArr.length;
            int i15 = 0;
            U u12 = r12;
            while (i15 < length) {
                try {
                    w0 w0Var = w0VarArr[i15];
                    ((t0) w0Var.f1034e).l(abstractC1352O5);
                    ?? r122 = (t0) w0Var.f1035f;
                    if (r122 != 0) {
                        r122.l(abstractC1352O5);
                    }
                    i15++;
                    u12 = r122;
                } catch (Throwable th3) {
                    th = th3;
                    abstractC1352O6 = abstractC1352O5;
                    j17 = j22;
                    j16 = j23;
                    j12 = j24;
                    u6 = null;
                    z21 = true;
                    n0 n0Var222 = this.f742S;
                    AbstractC1352O abstractC1352O1222 = n0Var222.f961a;
                    S0.J j2522 = n0Var222.f962b;
                    S0.J j2622 = j17;
                    z0(abstractC1352O6, j2622, abstractC1352O1222, j2522, t5.f720f ? j12 : j9, false);
                    if (!z26) {
                    }
                    n0 n0Var322 = this.f742S;
                    Object obj322 = n0Var322.f962b.f5898a;
                    AbstractC1352O abstractC1352O1322 = n0Var322.f961a;
                    if (z26) {
                    }
                    this.f742S = y(j2622, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O1322.p() || abstractC1352O1322.g(obj322, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj322) == -1 ? 4 : 3);
                    O();
                    Q(abstractC1352O6, this.f742S.f961a);
                    this.f742S = this.f742S.j(abstractC1352O6);
                    if (!abstractC1352O6.p()) {
                    }
                    u(false);
                    this.f773u.e(2);
                    throw th;
                }
            }
            try {
                if (z26) {
                    j16 = j23;
                    j12 = j24;
                    u10 = null;
                    u10 = null;
                    u9 = null;
                    u12 = null;
                    z21 = true;
                    abstractC1352O4 = abstractC1352O5;
                    if (!abstractC1352O4.p()) {
                        try {
                            for (C0007a0 c0007a02 = this.f729E.f830i; c0007a02 != null; c0007a02 = c0007a02.m) {
                                if (c0007a02.f797g.f808a.equals(j22)) {
                                    c0007a02.f797g = this.f729E.h(abstractC1352O4, c0007a02.f797g);
                                    c0007a02.k();
                                }
                            }
                            c0 c0Var2 = this.f729E;
                            j17 = j22;
                            try {
                                j12 = W(j17, j12, c0Var2.f830i != c0Var2.f831j, z25);
                                n0 n0Var4 = this.f742S;
                                S0.J j27 = j17;
                                z0(abstractC1352O, j27, n0Var4.f961a, n0Var4.f962b, !t5.f720f ? j12 : j9, false);
                                if (!z26 || j16 != this.f742S.f963c) {
                                    n0 n0Var5 = this.f742S;
                                    Object obj4 = n0Var5.f962b.f5898a;
                                    AbstractC1352O abstractC1352O14 = n0Var5.f961a;
                                    this.f742S = y(j27, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O14.p() || abstractC1352O14.g(obj4, this.f777y).f16785f) ? false : z21, abstractC1352O.b(obj4) != -1 ? 4 : 3);
                                }
                                O();
                                Q(abstractC1352O, this.f742S.f961a);
                                this.f742S = this.f742S.j(abstractC1352O);
                                if (!abstractC1352O.p()) {
                                    this.f761g0 = u10;
                                }
                                u(false);
                                this.f773u.e(2);
                            } catch (Throwable th4) {
                                th = th4;
                                j12 = j12;
                                abstractC1352O7 = abstractC1352O4;
                                abstractC1352O6 = abstractC1352O7;
                                u6 = u9;
                                n0 n0Var2222 = this.f742S;
                                AbstractC1352O abstractC1352O12222 = n0Var2222.f961a;
                                S0.J j25222 = n0Var2222.f962b;
                                S0.J j26222 = j17;
                                z0(abstractC1352O6, j26222, abstractC1352O12222, j25222, t5.f720f ? j12 : j9, false);
                                if (!z26) {
                                }
                                n0 n0Var3222 = this.f742S;
                                Object obj3222 = n0Var3222.f962b.f5898a;
                                AbstractC1352O abstractC1352O13222 = n0Var3222.f961a;
                                if (z26) {
                                }
                                this.f742S = y(j26222, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O13222.p() || abstractC1352O13222.g(obj3222, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj3222) == -1 ? 4 : 3);
                                O();
                                Q(abstractC1352O6, this.f742S.f961a);
                                this.f742S = this.f742S.j(abstractC1352O6);
                                if (!abstractC1352O6.p()) {
                                }
                                u(false);
                                this.f773u.e(2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j17 = j22;
                            abstractC1352O7 = abstractC1352O4;
                            u9 = u12;
                            abstractC1352O6 = abstractC1352O7;
                            u6 = u9;
                            n0 n0Var22222 = this.f742S;
                            AbstractC1352O abstractC1352O122222 = n0Var22222.f961a;
                            S0.J j252222 = n0Var22222.f962b;
                            S0.J j262222 = j17;
                            z0(abstractC1352O6, j262222, abstractC1352O122222, j252222, t5.f720f ? j12 : j9, false);
                            if (!z26) {
                            }
                            n0 n0Var32222 = this.f742S;
                            Object obj32222 = n0Var32222.f962b.f5898a;
                            AbstractC1352O abstractC1352O132222 = n0Var32222.f961a;
                            if (z26) {
                            }
                            this.f742S = y(j262222, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O132222.p() || abstractC1352O132222.g(obj32222, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj32222) == -1 ? 4 : 3);
                            O();
                            Q(abstractC1352O6, this.f742S.f961a);
                            this.f742S = this.f742S.j(abstractC1352O6);
                            if (!abstractC1352O6.p()) {
                            }
                            u(false);
                            this.f773u.e(2);
                            throw th;
                        }
                    }
                } else {
                    try {
                        C0007a0 c0007a03 = this.f729E.f831j;
                        n2 = c0007a03 == null ? 0L : n(c0007a03);
                    } catch (Throwable th6) {
                        th = th6;
                        j16 = j23;
                        j12 = j24;
                        u12 = null;
                        z21 = true;
                        abstractC1352O4 = abstractC1352O5;
                    }
                    try {
                        try {
                            if (c() && (c0007a0 = this.f729E.f832k) != null) {
                                j18 = n(c0007a0);
                                j16 = j23;
                                long j28 = j18;
                                j12 = j24;
                                u12 = null;
                                u10 = null;
                                u10 = null;
                                u10 = null;
                                z21 = true;
                                s5 = this.f729E.s(abstractC1352O, this.f762h0, n2, j28);
                                if ((s5 & 1) == 0) {
                                    U(false);
                                } else if ((s5 & 2) != 0) {
                                    g();
                                }
                            }
                            s5 = this.f729E.s(abstractC1352O, this.f762h0, n2, j28);
                            if ((s5 & 1) == 0) {
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            abstractC1352O4 = abstractC1352O;
                            j17 = j22;
                            abstractC1352O7 = abstractC1352O4;
                            u9 = u12;
                            abstractC1352O6 = abstractC1352O7;
                            u6 = u9;
                            n0 n0Var222222 = this.f742S;
                            AbstractC1352O abstractC1352O1222222 = n0Var222222.f961a;
                            S0.J j2522222 = n0Var222222.f962b;
                            S0.J j2622222 = j17;
                            z0(abstractC1352O6, j2622222, abstractC1352O1222222, j2522222, t5.f720f ? j12 : j9, false);
                            if (!z26 || j16 != this.f742S.f963c) {
                                n0 n0Var322222 = this.f742S;
                                Object obj322222 = n0Var322222.f962b.f5898a;
                                AbstractC1352O abstractC1352O1322222 = n0Var322222.f961a;
                                this.f742S = y(j2622222, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O1322222.p() || abstractC1352O1322222.g(obj322222, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj322222) == -1 ? 4 : 3);
                            }
                            O();
                            Q(abstractC1352O6, this.f742S.f961a);
                            this.f742S = this.f742S.j(abstractC1352O6);
                            if (!abstractC1352O6.p()) {
                                this.f761g0 = u6;
                            }
                            u(false);
                            this.f773u.e(2);
                            throw th;
                        }
                        long j282 = j18;
                        j12 = j24;
                        u12 = null;
                        u10 = null;
                        u10 = null;
                        u10 = null;
                        z21 = true;
                    } catch (Throwable th8) {
                        th = th8;
                        j12 = j24;
                        u12 = null;
                        z21 = true;
                        abstractC1352O4 = abstractC1352O;
                        j17 = j22;
                        abstractC1352O7 = abstractC1352O4;
                        u9 = u12;
                        abstractC1352O6 = abstractC1352O7;
                        u6 = u9;
                        n0 n0Var2222222 = this.f742S;
                        AbstractC1352O abstractC1352O12222222 = n0Var2222222.f961a;
                        S0.J j25222222 = n0Var2222222.f962b;
                        S0.J j26222222 = j17;
                        z0(abstractC1352O6, j26222222, abstractC1352O12222222, j25222222, t5.f720f ? j12 : j9, false);
                        if (!z26) {
                        }
                        n0 n0Var3222222 = this.f742S;
                        Object obj3222222 = n0Var3222222.f962b.f5898a;
                        AbstractC1352O abstractC1352O13222222 = n0Var3222222.f961a;
                        if (z26) {
                        }
                        this.f742S = y(j26222222, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O13222222.p() || abstractC1352O13222222.g(obj3222222, this.f777y).f16785f) ? false : z21, abstractC1352O6.b(obj3222222) == -1 ? 4 : 3);
                        O();
                        Q(abstractC1352O6, this.f742S.f961a);
                        this.f742S = this.f742S.j(abstractC1352O6);
                        if (!abstractC1352O6.p()) {
                        }
                        u(false);
                        this.f773u.e(2);
                        throw th;
                    }
                    j18 = 0;
                    j16 = j23;
                }
                j17 = j22;
                n0 n0Var42 = this.f742S;
                S0.J j272 = j17;
                z0(abstractC1352O, j272, n0Var42.f961a, n0Var42.f962b, !t5.f720f ? j12 : j9, false);
                if (!z26) {
                }
                n0 n0Var52 = this.f742S;
                Object obj42 = n0Var52.f962b.f5898a;
                AbstractC1352O abstractC1352O142 = n0Var52.f961a;
                if (z26) {
                }
                this.f742S = y(j272, j12, j16, this.f742S.f964d, (z26 || !z8 || abstractC1352O142.p() || abstractC1352O142.g(obj42, this.f777y).f16785f) ? false : z21, abstractC1352O.b(obj42) != -1 ? 4 : 3);
                O();
                Q(abstractC1352O, this.f742S.f961a);
                this.f742S = this.f742S.j(abstractC1352O);
                if (!abstractC1352O.p()) {
                }
                u(false);
                this.f773u.e(2);
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void v0(V0.u uVar) {
        C0007a0 c0007a0 = this.f729E.l;
        c0007a0.getClass();
        p(c0007a0.d());
        if (q0(this.f742S.f961a, c0007a0.f797g.f808a)) {
            long j9 = this.f731G.m;
        }
        AbstractC1352O abstractC1352O = this.f742S.f961a;
        float f9 = this.f725A.z().f16764a;
        boolean z8 = this.f742S.l;
        V0.r[] rVarArr = uVar.f7021c;
        C0018k c0018k = this.f759f;
        C0017j c0017j = (C0017j) c0018k.f931i.get(this.f733I);
        c0017j.getClass();
        int i9 = c0018k.f928f;
        if (i9 == -1) {
            int length = rVarArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = 13107200;
                if (i10 < length) {
                    V0.r rVar = rVarArr[i10];
                    if (rVar != null) {
                        switch (rVar.h().f16806c) {
                            case -2:
                                i12 = 0;
                                i11 += i12;
                                break;
                            case -1:
                            case 1:
                                i11 += i12;
                                break;
                            case 0:
                                i12 = 144310272;
                                i11 += i12;
                                break;
                            case 2:
                                i12 = 131072000;
                                i11 += i12;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i12 = 131072;
                                i11 += i12;
                                break;
                            case 4:
                                i12 = 26214400;
                                i11 += i12;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i10++;
                } else {
                    i9 = Math.max(13107200, i11);
                }
            }
        }
        c0017j.f920b = i9;
        c0018k.d();
    }

    public final void w(S0.H h9) {
        C0007a0 c0007a0;
        c0 c0Var = this.f729E;
        C0007a0 c0007a02 = c0Var.l;
        int i9 = 0;
        boolean z8 = c0007a02 != null && c0007a02.f791a == h9;
        C0019l c0019l = this.f725A;
        if (z8) {
            c0007a02.getClass();
            if (!c0007a02.f795e) {
                float f9 = c0019l.z().f16764a;
                n0 n0Var = this.f742S;
                c0007a02.f(f9, n0Var.f961a, n0Var.l);
            }
            v0(c0007a02.f803o);
            if (c0007a02 == c0Var.f830i) {
                P(c0007a02.f797g.f809b);
                l(new boolean[this.f750a.length], c0Var.f831j.e());
                c0007a02.f798h = true;
                n0 n0Var2 = this.f742S;
                S0.J j9 = n0Var2.f962b;
                C0009b0 c0009b0 = c0007a02.f797g;
                long j10 = n0Var2.f963c;
                long j11 = c0009b0.f809b;
                this.f742S = y(j9, j11, j10, j11, false, 5);
            }
            C();
            return;
        }
        while (true) {
            if (i9 >= c0Var.f836q.size()) {
                c0007a0 = null;
                break;
            }
            c0007a0 = (C0007a0) c0Var.f836q.get(i9);
            if (c0007a0.f791a == h9) {
                break;
            } else {
                i9++;
            }
        }
        if (c0007a0 != null) {
            AbstractC1506a.i(!c0007a0.f795e);
            float f10 = c0019l.z().f16764a;
            n0 n0Var3 = this.f742S;
            c0007a0.f(f10, n0Var3.f961a, n0Var3.l);
            C0007a0 c0007a03 = c0Var.m;
            if (c0007a03 == null || c0007a03.f791a != h9) {
                return;
            }
            D();
        }
    }

    public final void w0(int i9, int i10, List list) {
        this.f743T.f(1);
        m0 m0Var = this.f730F;
        m0Var.getClass();
        ArrayList arrayList = (ArrayList) m0Var.f951c;
        AbstractC1506a.c(i9 >= 0 && i9 <= i10 && i10 <= arrayList.size());
        AbstractC1506a.c(list.size() == i10 - i9);
        for (int i11 = i9; i11 < i10; i11++) {
            ((l0) arrayList.get(i11)).f942a.w((C1381x) list.get(i11 - i9));
        }
        v(m0Var.c(), false);
    }

    public final void x(C1344G c1344g, float f9, boolean z8, boolean z9) {
        int i9;
        if (z8) {
            if (z9) {
                this.f743T.f(1);
            }
            this.f742S = this.f742S.g(c1344g);
        }
        float f10 = c1344g.f16764a;
        C0007a0 c0007a0 = this.f729E.f830i;
        while (true) {
            i9 = 0;
            if (c0007a0 == null) {
                break;
            }
            V0.r[] rVarArr = c0007a0.f803o.f7021c;
            int length = rVarArr.length;
            while (i9 < length) {
                V0.r rVar = rVarArr[i9];
                if (rVar != null) {
                    rVar.n(f10);
                }
                i9++;
            }
            c0007a0 = c0007a0.m;
        }
        w0[] w0VarArr = this.f750a;
        int length2 = w0VarArr.length;
        while (i9 < length2) {
            w0 w0Var = w0VarArr[i9];
            t0 t0Var = (t0) w0Var.f1034e;
            float f11 = c1344g.f16764a;
            t0Var.G(f9, f11);
            t0 t0Var2 = (t0) w0Var.f1035f;
            if (t0Var2 != null) {
                t0Var2.G(f9, f11);
            }
            i9++;
        }
    }

    public final void x0(int i9, int i10, int i11, boolean z8) {
        boolean z9 = z8 && i9 != -1;
        if (i9 == -1) {
            i11 = 2;
        } else if (i11 == 2) {
            i11 = 1;
        }
        if (i9 == 0) {
            i10 = 1;
        } else if (i10 == 1) {
            i10 = 0;
        }
        n0 n0Var = this.f742S;
        if (n0Var.l == z9 && n0Var.f972n == i10 && n0Var.m == i11) {
            return;
        }
        this.f742S = n0Var.e(i11, i10, z9);
        A0(false, false);
        c0 c0Var = this.f729E;
        for (C0007a0 c0007a0 = c0Var.f830i; c0007a0 != null; c0007a0 = c0007a0.m) {
            for (V0.r rVar : c0007a0.f803o.f7021c) {
                if (rVar != null) {
                    rVar.a(z9);
                }
            }
        }
        if (!p0()) {
            t0();
            y0();
            n0 n0Var2 = this.f742S;
            if (n0Var2.f974p) {
                this.f742S = n0Var2.i(false);
            }
            c0Var.m(this.f762h0);
            return;
        }
        int i12 = this.f742S.f965e;
        C1525t c1525t = this.f773u;
        if (i12 != 3) {
            if (i12 == 2) {
                c1525t.e(2);
            }
        } else {
            C0019l c0019l = this.f725A;
            c0019l.f937b = true;
            ((A0) c0019l.f938c).b();
            r0();
            c1525t.e(2);
        }
    }

    public final n0 y(S0.J j9, long j10, long j11, long j12, boolean z8, int i9) {
        x4.i0 i0Var;
        boolean z9;
        int i10;
        this.f765k0 = (!this.f765k0 && j10 == this.f742S.f977s && j9.equals(this.f742S.f962b)) ? false : true;
        O();
        n0 n0Var = this.f742S;
        S0.t0 t0Var = n0Var.f968h;
        V0.u uVar = n0Var.f969i;
        List list = n0Var.f970j;
        if (this.f730F.f949a) {
            C0007a0 c0007a0 = this.f729E.f830i;
            t0Var = c0007a0 == null ? S0.t0.f6165d : c0007a0.f802n;
            uVar = c0007a0 == null ? this.f757e : c0007a0.f803o;
            V0.r[] rVarArr = uVar.f7021c;
            C1447H c1447h = new C1447H(4);
            boolean z10 = false;
            for (V0.r rVar : rVarArr) {
                if (rVar != null) {
                    C1340C c1340c = rVar.c(0).l;
                    if (c1340c == null) {
                        c1447h.a(new C1340C(new InterfaceC1339B[0]));
                    } else {
                        c1447h.a(c1340c);
                        z10 = true;
                    }
                }
            }
            int i11 = 1;
            if (z10) {
                i0Var = c1447h.f();
            } else {
                C1448I c1448i = AbstractC1451L.f17499b;
                i0Var = x4.i0.f17552e;
            }
            list = i0Var;
            if (c0007a0 != null) {
                C0009b0 c0009b0 = c0007a0.f797g;
                if (c0009b0.f810c != j11) {
                    c0007a0.f797g = c0009b0.a(j11);
                }
            }
            c0 c0Var = this.f729E;
            C0007a0 c0007a02 = c0Var.f830i;
            if (c0007a02 == c0Var.f831j && c0007a02 != null) {
                V0.u uVar2 = c0007a02.f803o;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    w0[] w0VarArr = this.f750a;
                    if (i12 >= w0VarArr.length) {
                        z9 = true;
                        break;
                    }
                    if (uVar2.b(i12)) {
                        i10 = i11;
                        if (((t0) w0VarArr[i12].f1034e).g() != i10) {
                            z9 = false;
                            break;
                        }
                        if (uVar2.f7020b[i12].f1026a != 0) {
                            i13 = i10;
                        }
                    } else {
                        i10 = i11;
                    }
                    i12 += i10;
                    i11 = i10;
                }
                boolean z11 = i13 != 0 && z9;
                if (z11 != this.f758e0) {
                    this.f758e0 = z11;
                    if (!z11 && this.f742S.f974p) {
                        this.f773u.e(2);
                    }
                }
            }
        } else if (!j9.equals(n0Var.f962b)) {
            t0Var = S0.t0.f6165d;
            uVar = this.f757e;
            list = x4.i0.f17552e;
        }
        S0.t0 t0Var2 = t0Var;
        V0.u uVar3 = uVar;
        List list2 = list;
        if (z8) {
            S s5 = this.f743T;
            if (!s5.f712d || s5.f713e == 5) {
                s5.f711c = true;
                s5.f712d = true;
                s5.f713e = i9;
            } else {
                AbstractC1506a.c(i9 == 5);
            }
        }
        n0 n0Var2 = this.f742S;
        return n0Var2.d(j9, j10, j11, j12, p(n0Var2.f975q), t0Var2, uVar3, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r2v21, types: [S0.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final void y0() {
        long j9;
        ?? r82;
        boolean z8;
        ?? r12;
        C0007a0 c0007a0 = this.f729E.f830i;
        if (c0007a0 == null) {
            return;
        }
        long m = c0007a0.f795e ? c0007a0.f791a.m() : -9223372036854775807L;
        if (m != -9223372036854775807L) {
            if (!c0007a0.g()) {
                this.f729E.n(c0007a0);
                u(false);
                C();
            }
            P(m);
            if (m != this.f742S.f977s) {
                n0 n0Var = this.f742S;
                j9 = -9223372036854775807L;
                this.f742S = y(n0Var.f962b, m, n0Var.f963c, m, true, 5);
            } else {
                j9 = -9223372036854775807L;
            }
        } else {
            j9 = -9223372036854775807L;
            C0019l c0019l = this.f725A;
            ?? r32 = c0007a0 != this.f729E.f831j;
            t0 t0Var = (t0) c0019l.f940e;
            A0 a02 = (A0) c0019l.f938c;
            if (t0Var == null || t0Var.b() || ((r32 == true && ((t0) c0019l.f940e).getState() != 2) || (!((t0) c0019l.f940e).f() && (r32 == true || ((t0) c0019l.f940e).i())))) {
                c0019l.f936a = true;
                if (c0019l.f937b) {
                    a02.b();
                }
            } else {
                Z z9 = (Z) c0019l.f941f;
                z9.getClass();
                long F5 = z9.F();
                if (c0019l.f936a) {
                    if (F5 >= a02.F()) {
                        c0019l.f936a = false;
                        if (c0019l.f937b) {
                            a02.b();
                        }
                    } else if (a02.f613b) {
                        a02.a(a02.F());
                        a02.f613b = false;
                    }
                }
                a02.a(F5);
                C1344G z10 = z9.z();
                if (!z10.equals(a02.f616e)) {
                    a02.D(z10);
                    ((V) c0019l.f939d).f773u.a(16, z10).b();
                }
            }
            long F8 = c0019l.F();
            this.f762h0 = F8;
            long j10 = F8 - c0007a0.f804p;
            long j11 = this.f742S.f977s;
            if (!this.f726B.isEmpty() && !this.f742S.f962b.b()) {
                if (this.f765k0) {
                    this.f765k0 = false;
                }
                n0 n0Var2 = this.f742S;
                n0Var2.f961a.b(n0Var2.f962b.f5898a);
                int min = Math.min(this.f764j0, this.f726B.size());
                if (min > 0 && this.f726B.get(min - 1) != null) {
                    throw new ClassCastException();
                }
                if (min < this.f726B.size() && this.f726B.get(min) != null) {
                    throw new ClassCastException();
                }
                this.f764j0 = min;
            }
            if (this.f725A.m()) {
                boolean z11 = !this.f743T.f712d;
                n0 n0Var3 = this.f742S;
                this.f742S = y(n0Var3.f962b, j10, n0Var3.f963c, j10, z11, 6);
            } else {
                n0 n0Var4 = this.f742S;
                n0Var4.f977s = j10;
                n0Var4.f978t = SystemClock.elapsedRealtime();
            }
        }
        this.f742S.f975q = this.f729E.l.d();
        n0 n0Var5 = this.f742S;
        n0Var5.f976r = p(n0Var5.f975q);
        n0 n0Var6 = this.f742S;
        if (n0Var6.l && n0Var6.f965e == 3 && q0(n0Var6.f961a, n0Var6.f962b)) {
            n0 n0Var7 = this.f742S;
            float f9 = 1.0f;
            if (n0Var7.f973o.f16764a == 1.0f) {
                C0016i c0016i = this.f731G;
                long m2 = m(n0Var7.f961a, n0Var7.f962b.f5898a, n0Var7.f977s);
                long j12 = this.f742S.f976r;
                if (c0016i.f903h == j9) {
                    z8 = false;
                } else {
                    long j13 = m2 - j12;
                    long j14 = c0016i.f911r;
                    if (j14 == j9) {
                        c0016i.f911r = j13;
                        c0016i.f912s = 0L;
                        r82 = 2;
                        z8 = false;
                    } else {
                        float f10 = c0016i.f902g;
                        float f11 = 1.0f - f10;
                        float f12 = (j13 * f11) + (j14 * f10);
                        r82 = 2;
                        z8 = false;
                        c0016i.f911r = Math.max(j13, (long) f12);
                        c0016i.f912s = (long) ((f11 * Math.abs(j13 - r11)) + (f10 * c0016i.f912s));
                    }
                    long j15 = c0016i.f910q;
                    long j16 = c0016i.f898c;
                    if (j15 != j9) {
                        r12 = r82;
                        if (SystemClock.elapsedRealtime() - c0016i.f910q < j16) {
                            f9 = c0016i.f909p;
                        }
                    } else {
                        r12 = r82;
                    }
                    c0016i.f910q = SystemClock.elapsedRealtime();
                    long j17 = (c0016i.f912s * 3) + c0016i.f911r;
                    long j18 = c0016i.m;
                    float f13 = c0016i.f899d;
                    if (j18 > j17) {
                        float M8 = AbstractC1527v.M(j16);
                        long j19 = ((long) ((c0016i.f909p - 1.0f) * M8)) + ((long) ((c0016i.f907n - 1.0f) * M8));
                        long j20 = c0016i.f905j;
                        long j21 = c0016i.m - j19;
                        long[] jArr = new long[3];
                        jArr[z8 ? 1 : 0] = j17;
                        jArr[1] = j20;
                        jArr[r12] = j21;
                        long j22 = jArr[z8 ? 1 : 0];
                        for (int i9 = 1; i9 < 3; i9++) {
                            long j23 = jArr[i9];
                            if (j23 > j22) {
                                j22 = j23;
                            }
                        }
                        c0016i.m = j22;
                    } else {
                        long j24 = AbstractC1527v.j(m2 - ((long) (Math.max(0.0f, c0016i.f909p - 1.0f) / f13)), c0016i.m, j17);
                        c0016i.m = j24;
                        long j25 = c0016i.l;
                        if (j25 != j9 && j24 > j25) {
                            c0016i.m = j25;
                        }
                    }
                    long j26 = m2 - c0016i.m;
                    if (Math.abs(j26) < c0016i.f900e) {
                        c0016i.f909p = 1.0f;
                    } else {
                        c0016i.f909p = AbstractC1527v.h((f13 * j26) + 1.0f, c0016i.f908o, c0016i.f907n);
                    }
                    f9 = c0016i.f909p;
                }
                if (this.f725A.z().f16764a != f9) {
                    C1344G c1344g = new C1344G(f9, this.f742S.f973o.f16765b);
                    this.f773u.d(16);
                    this.f725A.D(c1344g);
                    boolean z12 = z8;
                    x(this.f742S.f973o, this.f725A.z().f16764a, z12, z12);
                }
            }
        }
    }

    public final void z0(AbstractC1352O abstractC1352O, S0.J j9, AbstractC1352O abstractC1352O2, S0.J j10, long j11, boolean z8) {
        if (!q0(abstractC1352O, j9)) {
            C1344G c1344g = j9.b() ? C1344G.f16763d : this.f742S.f973o;
            C0019l c0019l = this.f725A;
            if (c0019l.z().equals(c1344g)) {
                return;
            }
            this.f773u.d(16);
            c0019l.D(c1344g);
            x(this.f742S.f973o, c1344g.f16764a, false, false);
            return;
        }
        Object obj = j9.f5898a;
        C1350M c1350m = this.f777y;
        int i9 = abstractC1352O.g(obj, c1350m).f16782c;
        C1351N c1351n = this.f776x;
        abstractC1352O.n(i9, c1351n);
        C1377t c1377t = c1351n.f16798j;
        C0016i c0016i = this.f731G;
        c0016i.getClass();
        c0016i.f903h = AbstractC1527v.M(c1377t.f16997a);
        c0016i.f906k = AbstractC1527v.M(c1377t.f16998b);
        c0016i.l = AbstractC1527v.M(c1377t.f16999c);
        float f9 = c1377t.f17000d;
        if (f9 == -3.4028235E38f) {
            f9 = c0016i.f896a;
        }
        c0016i.f908o = f9;
        float f10 = c1377t.f17001e;
        if (f10 == -3.4028235E38f) {
            f10 = c0016i.f897b;
        }
        c0016i.f907n = f10;
        if (f9 == 1.0f && f10 == 1.0f) {
            c0016i.f903h = -9223372036854775807L;
        }
        c0016i.a();
        if (j11 != -9223372036854775807L) {
            c0016i.f904i = m(abstractC1352O, obj, j11);
            c0016i.a();
            return;
        }
        if (!Objects.equals(!abstractC1352O2.p() ? abstractC1352O2.m(abstractC1352O2.g(j10.f5898a, c1350m).f16782c, c1351n, 0L).f16789a : null, c1351n.f16789a) || z8) {
            c0016i.f904i = -9223372036854775807L;
            c0016i.a();
        }
    }
}
