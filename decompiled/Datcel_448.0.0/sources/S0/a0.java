package S0;

import C0.z0;
import a1.C0348A;
import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n1.C1004b;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1353P;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1510e;
import z5.C1563d;

/* loaded from: classes.dex */
public final class a0 implements H, a1.s, W0.i, W0.l, h0 {

    /* renamed from: c0, reason: collision with root package name */
    public static final Map f5968c0;
    public static final C1372o d0;

    /* renamed from: A, reason: collision with root package name */
    public final C1510e f5969A;

    /* renamed from: B, reason: collision with root package name */
    public final V f5970B;

    /* renamed from: C, reason: collision with root package name */
    public final V f5971C;

    /* renamed from: D, reason: collision with root package name */
    public final Handler f5972D;

    /* renamed from: E, reason: collision with root package name */
    public G f5973E;

    /* renamed from: F, reason: collision with root package name */
    public C1004b f5974F;

    /* renamed from: G, reason: collision with root package name */
    public i0[] f5975G;

    /* renamed from: H, reason: collision with root package name */
    public Z[] f5976H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f5977I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5978J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f5979K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5980L;

    /* renamed from: M, reason: collision with root package name */
    public J5.B f5981M;

    /* renamed from: N, reason: collision with root package name */
    public a1.C f5982N;

    /* renamed from: O, reason: collision with root package name */
    public long f5983O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public int f5984Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f5985R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f5986S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f5987T;

    /* renamed from: U, reason: collision with root package name */
    public int f5988U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f5989V;

    /* renamed from: W, reason: collision with root package name */
    public long f5990W;

    /* renamed from: X, reason: collision with root package name */
    public long f5991X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f5992Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f5993Z;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f5994a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5995a0;

    /* renamed from: b, reason: collision with root package name */
    public final A0.h f5996b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5997b0;

    /* renamed from: c, reason: collision with root package name */
    public final H0.j f5998c;

    /* renamed from: d, reason: collision with root package name */
    public final C1563d f5999d;

    /* renamed from: e, reason: collision with root package name */
    public final H0.f f6000e;

    /* renamed from: f, reason: collision with root package name */
    public final H0.f f6001f;

    /* renamed from: t, reason: collision with root package name */
    public final c0 f6002t;

    /* renamed from: u, reason: collision with root package name */
    public final W0.e f6003u;

    /* renamed from: v, reason: collision with root package name */
    public final long f6004v;

    /* renamed from: w, reason: collision with root package name */
    public final C1372o f6005w;

    /* renamed from: x, reason: collision with root package name */
    public final long f6006x;

    /* renamed from: y, reason: collision with root package name */
    public final W0.n f6007y;

    /* renamed from: z, reason: collision with root package name */
    public final s3.k f6008z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f5968c0 = Collections.unmodifiableMap(hashMap);
        C1371n c1371n = new C1371n();
        c1371n.f16920a = "icy";
        c1371n.m = AbstractC1341D.n("application/x-icy");
        d0 = new C1372o(c1371n);
    }

    public a0(Uri uri, A0.h hVar, s3.k kVar, H0.j jVar, H0.f fVar, C1563d c1563d, H0.f fVar2, c0 c0Var, W0.e eVar, int i9, C1372o c1372o, long j9, X0.a aVar) {
        this.f5994a = uri;
        this.f5996b = hVar;
        this.f5998c = jVar;
        this.f6001f = fVar;
        this.f5999d = c1563d;
        this.f6000e = fVar2;
        this.f6002t = c0Var;
        this.f6003u = eVar;
        this.f6004v = i9;
        this.f6005w = c1372o;
        this.f6007y = aVar != null ? new W0.n(aVar) : new W0.n("ProgressiveMediaPeriod");
        this.f6008z = kVar;
        this.f6006x = j9;
        this.f5969A = new C1510e();
        this.f5970B = new V(this, 1);
        this.f5971C = new V(this, 2);
        this.f5972D = AbstractC1527v.n(null);
        this.f5976H = new Z[0];
        this.f5975G = new i0[0];
        this.f5991X = -9223372036854775807L;
        this.f5984Q = 1;
    }

    public final void A() {
        long j9;
        int i9;
        if (this.f5997b0 || this.f5978J || !this.f5977I || this.f5982N == null) {
            return;
        }
        for (i0 i0Var : this.f5975G) {
            if (i0Var.t() == null) {
                return;
            }
        }
        C1510e c1510e = this.f5969A;
        synchronized (c1510e) {
            c1510e.f17683b = false;
        }
        int length = this.f5975G.length;
        C1353P[] c1353pArr = new C1353P[length];
        boolean[] zArr = new boolean[length];
        int i10 = 0;
        while (true) {
            j9 = this.f6006x;
            if (i10 >= length) {
                break;
            }
            C1372o t5 = this.f5975G[i10].t();
            t5.getClass();
            String str = t5.f16970n;
            boolean i11 = AbstractC1341D.i(str);
            boolean z8 = i11 || AbstractC1341D.m(str);
            zArr[i10] = z8;
            this.f5979K = z8 | this.f5979K;
            this.f5980L = j9 != -9223372036854775807L && length == 1 && AbstractC1341D.k(str);
            C1004b c1004b = this.f5974F;
            if (c1004b != null) {
                if (i11 || this.f5976H[i10].f5960b) {
                    C1340C c1340c = t5.l;
                    C1340C c1340c2 = c1340c == null ? new C1340C(c1004b) : c1340c.a(c1004b);
                    C1371n a2 = t5.a();
                    a2.f16930k = c1340c2;
                    t5 = new C1372o(a2);
                }
                if (i11 && t5.f16966h == -1 && t5.f16967i == -1 && (i9 = c1004b.f14336a) != -1) {
                    C1371n a4 = t5.a();
                    a4.f16927h = i9;
                    t5 = new C1372o(a4);
                }
            }
            int c3 = this.f5998c.c(t5);
            C1371n a6 = t5.a();
            a6.f16919N = c3;
            C1372o c1372o = new C1372o(a6);
            c1353pArr[i10] = new C1353P(Integer.toString(i10), c1372o);
            this.f5987T = c1372o.f16976t | this.f5987T;
            i10++;
        }
        this.f5981M = new J5.B(new t0(c1353pArr), zArr);
        if (this.f5980L && this.f5983O == -9223372036854775807L) {
            this.f5983O = j9;
            this.f5982N = new W(this, this.f5982N);
        }
        this.f6002t.y(this.f5983O, this.f5982N, this.P);
        this.f5978J = true;
        G g2 = this.f5973E;
        g2.getClass();
        g2.f(this);
    }

    public final void B(int i9) {
        f();
        J5.B b9 = this.f5981M;
        boolean[] zArr = (boolean[]) b9.f3833e;
        if (zArr[i9]) {
            return;
        }
        C1372o c1372o = ((t0) b9.f3830b).a(i9).f16807d[0];
        this.f6000e.b(AbstractC1341D.h(c1372o.f16970n), c1372o, 0, null, this.f5990W);
        zArr[i9] = true;
    }

    public final void C(int i9) {
        f();
        if (this.f5992Y) {
            if ((!this.f5979K || ((boolean[]) this.f5981M.f3831c)[i9]) && !this.f5975G[i9].u(false)) {
                this.f5991X = 0L;
                this.f5992Y = false;
                this.f5986S = true;
                this.f5990W = 0L;
                this.f5993Z = 0;
                for (i0 i0Var : this.f5975G) {
                    i0Var.B(false);
                }
                G g2 = this.f5973E;
                g2.getClass();
                g2.i(this);
            }
        }
    }

    public final a1.I D(Z z8) {
        int length = this.f5975G.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (z8.equals(this.f5976H[i9])) {
                return this.f5975G[i9];
            }
        }
        if (this.f5977I) {
            AbstractC1506a.A("ProgressiveMediaPeriod", "Extractor added new track (id=" + z8.f5959a + ") after finishing tracks.");
            return new a1.p();
        }
        H0.f fVar = this.f6001f;
        H0.j jVar = this.f5998c;
        jVar.getClass();
        i0 i0Var = new i0(this.f6003u, jVar, fVar);
        i0Var.f6082f = this;
        int i10 = length + 1;
        Z[] zArr = (Z[]) Arrays.copyOf(this.f5976H, i10);
        zArr[length] = z8;
        String str = AbstractC1527v.f17731a;
        this.f5976H = zArr;
        i0[] i0VarArr = (i0[]) Arrays.copyOf(this.f5975G, i10);
        i0VarArr[length] = i0Var;
        this.f5975G = i0VarArr;
        return i0Var;
    }

    public final void E(a1.C c3) {
        this.f5982N = this.f5974F == null ? c3 : new a1.v(-9223372036854775807L);
        this.f5983O = c3.k();
        boolean z8 = !this.f5989V && c3.k() == -9223372036854775807L;
        this.P = z8;
        this.f5984Q = z8 ? 7 : 1;
        if (this.f5978J) {
            this.f6002t.y(this.f5983O, c3, z8);
        } else {
            A();
        }
    }

    public final void F() {
        X x8 = new X(this, this.f5994a, this.f5996b, this.f6008z, this, this.f5969A);
        if (this.f5978J) {
            AbstractC1506a.i(z());
            long j9 = this.f5983O;
            if (j9 != -9223372036854775807L && this.f5991X > j9) {
                this.f5995a0 = true;
                this.f5991X = -9223372036854775807L;
                return;
            }
            a1.C c3 = this.f5982N;
            c3.getClass();
            long j10 = c3.h(this.f5991X).f8255a.f8259b;
            long j11 = this.f5991X;
            x8.f5949f.f8384a = j10;
            x8.f5952v = j11;
            x8.f5951u = true;
            x8.f5955y = false;
            for (i0 i0Var : this.f5975G) {
                i0Var.f6094t = this.f5991X;
            }
            this.f5991X = -9223372036854775807L;
        }
        this.f5993Z = g();
        this.f6007y.f(x8, this, this.f5999d.k(this.f5984Q));
    }

    public final boolean G() {
        return this.f5986S || z();
    }

    @Override // S0.h0
    public final void a() {
        this.f5972D.post(this.f5970B);
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        f();
        if (!this.f5982N.g()) {
            return 0L;
        }
        a1.B h9 = this.f5982N.h(j9);
        return z0Var.a(j9, h9.f8255a.f8258a, h9.f8256b.f8258a);
    }

    @Override // S0.l0
    public final boolean c() {
        boolean z8;
        if (!this.f6007y.d()) {
            return false;
        }
        C1510e c1510e = this.f5969A;
        synchronized (c1510e) {
            z8 = c1510e.f17683b;
        }
        return z8;
    }

    @Override // W0.i
    public final void d(W0.k kVar, long j9, long j10, int i9) {
        B b9;
        X x8 = (X) kVar;
        A0.A a2 = x8.f5945b;
        if (i9 == 0) {
            b9 = new B(x8.f5953w);
        } else {
            Uri uri = a2.f3c;
            b9 = new B(j10);
        }
        this.f6000e.h(b9, 1, -1, null, 0, null, x8.f5952v, this.f5983O, i9);
    }

    @Override // W0.l
    public final void e() {
        for (i0 i0Var : this.f5975G) {
            i0Var.A();
        }
        s3.k kVar = this.f6008z;
        a1.q qVar = (a1.q) kVar.f16022c;
        if (qVar != null) {
            qVar.release();
            kVar.f16022c = null;
        }
        kVar.f16023d = null;
    }

    public final void f() {
        AbstractC1506a.i(this.f5978J);
        this.f5981M.getClass();
        this.f5982N.getClass();
    }

    public final int g() {
        int i9 = 0;
        for (i0 i0Var : this.f5975G) {
            i9 += i0Var.f6091q + i0Var.f6090p;
        }
        return i9;
    }

    @Override // a1.s
    public final void h(a1.C c3) {
        this.f5972D.post(new A6.l(23, this, c3));
    }

    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        X x8 = (X) kVar;
        Uri uri = x8.f5945b.f3c;
        B b9 = new B(j10);
        this.f5999d.getClass();
        this.f6000e.c(b9, 1, -1, null, 0, null, x8.f5952v, this.f5983O);
        if (z8) {
            return;
        }
        for (i0 i0Var : this.f5975G) {
            i0Var.B(false);
        }
        if (this.f5988U > 0) {
            G g2 = this.f5973E;
            g2.getClass();
            g2.i(this);
        }
    }

    @Override // a1.s
    public final void j() {
        this.f5977I = true;
        this.f5972D.post(this.f5970B);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f5973E = g2;
        C1372o c1372o = this.f6005w;
        if (c1372o == null) {
            this.f5969A.c();
            F();
        } else {
            w(0, 3).c(c1372o);
            E(new C0348A(new long[]{0}, new long[]{0}, -9223372036854775807L));
            j();
            this.f5991X = j9;
        }
    }

    @Override // S0.l0
    public final long l() {
        return s();
    }

    @Override // S0.H
    public final long m() {
        if (this.f5987T) {
            this.f5987T = false;
            return this.f5990W;
        }
        if (!this.f5986S) {
            return -9223372036854775807L;
        }
        if (!this.f5995a0 && g() <= this.f5993Z) {
            return -9223372036854775807L;
        }
        this.f5986S = false;
        return this.f5990W;
    }

    @Override // S0.H
    public final t0 n() {
        f();
        return (t0) this.f5981M.f3830b;
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        if (this.f5995a0) {
            return false;
        }
        W0.n nVar = this.f6007y;
        if (nVar.c() || this.f5992Y) {
            return false;
        }
        if ((this.f5978J || this.f6005w != null) && this.f5988U == 0) {
            return false;
        }
        boolean c3 = this.f5969A.c();
        if (nVar.d()) {
            return c3;
        }
        F();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // W0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        long j11;
        I1.f fVar;
        a1.C c3;
        X x8 = (X) kVar;
        Uri uri = x8.f5945b.f3c;
        B b9 = new B(j10);
        String str = AbstractC1527v.f17731a;
        this.f5999d.getClass();
        if (!(iOException instanceof C1342E) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof A0.t) && !(iOException instanceof W0.m)) {
            int i10 = A0.i.f32b;
            for (Throwable th = iOException; th != null; th = th.getCause()) {
                if (!(th instanceof A0.i) || ((A0.i) th).f33a != 2008) {
                }
            }
            j11 = Math.min((i9 - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
            if (j11 != -9223372036854775807L) {
                fVar = W0.n.f7221f;
            } else {
                int g2 = g();
                int i11 = g2 > this.f5993Z ? 1 : 0;
                if (this.f5989V || !((c3 = this.f5982N) == null || c3.k() == -9223372036854775807L)) {
                    this.f5993Z = g2;
                } else if (!this.f5978J || G()) {
                    this.f5986S = this.f5978J;
                    this.f5990W = 0L;
                    this.f5993Z = 0;
                    for (i0 i0Var : this.f5975G) {
                        i0Var.B(false);
                    }
                    x8.f5949f.f8384a = 0L;
                    x8.f5952v = 0L;
                    x8.f5951u = true;
                    x8.f5955y = false;
                } else {
                    this.f5992Y = true;
                    fVar = W0.n.f7220e;
                }
                fVar = new I1.f(i11, j11, false);
            }
            I1.f fVar2 = fVar;
            this.f6000e.f(b9, 1, -1, null, 0, null, x8.f5952v, this.f5983O, iOException, !fVar2.a());
            return fVar2;
        }
        j11 = -9223372036854775807L;
        if (j11 != -9223372036854775807L) {
        }
        I1.f fVar22 = fVar;
        this.f6000e.f(b9, 1, -1, null, 0, null, x8.f5952v, this.f5983O, iOException, !fVar22.a());
        return fVar22;
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        V0.r rVar;
        f();
        J5.B b9 = this.f5981M;
        t0 t0Var = (t0) b9.f3830b;
        boolean[] zArr3 = (boolean[]) b9.f3832d;
        int i9 = this.f5988U;
        int i10 = 0;
        for (int i11 = 0; i11 < rVarArr.length; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var != null && (rVarArr[i11] == null || !zArr[i11])) {
                int i12 = ((Y) j0Var).f5957a;
                AbstractC1506a.i(zArr3[i12]);
                this.f5988U--;
                zArr3[i12] = false;
                j0VarArr[i11] = null;
            }
        }
        boolean z8 = !this.f5985R ? j9 == 0 || this.f5980L : i9 != 0;
        for (int i13 = 0; i13 < rVarArr.length; i13++) {
            if (j0VarArr[i13] == null && (rVar = rVarArr[i13]) != null) {
                AbstractC1506a.i(rVar.length() == 1);
                AbstractC1506a.i(rVar.f(0) == 0);
                int b10 = t0Var.b(rVar.h());
                AbstractC1506a.i(!zArr3[b10]);
                this.f5988U++;
                zArr3[b10] = true;
                this.f5987T = rVar.j().f16976t | this.f5987T;
                j0VarArr[i13] = new Y(this, b10);
                zArr2[i13] = true;
                if (!z8) {
                    i0 i0Var = this.f5975G[b10];
                    z8 = (i0Var.q() == 0 || i0Var.D(j9, true)) ? false : true;
                }
            }
        }
        if (this.f5988U == 0) {
            this.f5992Y = false;
            this.f5986S = false;
            this.f5987T = false;
            W0.n nVar = this.f6007y;
            if (nVar.d()) {
                i0[] i0VarArr = this.f5975G;
                int length = i0VarArr.length;
                while (i10 < length) {
                    i0VarArr[i10].h();
                    i10++;
                }
                nVar.b();
            } else {
                this.f5995a0 = false;
                for (i0 i0Var2 : this.f5975G) {
                    i0Var2.B(false);
                }
            }
        } else if (z8) {
            j9 = u(j9);
            while (i10 < j0VarArr.length) {
                if (j0VarArr[i10] != null) {
                    zArr2[i10] = true;
                }
                i10++;
            }
        }
        this.f5985R = true;
        return j9;
    }

    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        X x8 = (X) kVar;
        if (this.f5983O == -9223372036854775807L && this.f5982N != null) {
            long y8 = y(true);
            long j11 = y8 == Long.MIN_VALUE ? 0L : y8 + 10000;
            this.f5983O = j11;
            this.f6002t.y(j11, this.f5982N, this.P);
        }
        Uri uri = x8.f5945b.f3c;
        B b9 = new B(j10);
        this.f5999d.getClass();
        this.f6000e.e(b9, 1, -1, null, 0, null, x8.f5952v, this.f5983O);
        this.f5995a0 = true;
        G g2 = this.f5973E;
        g2.getClass();
        g2.i(this);
    }

    @Override // S0.l0
    public final long s() {
        long j9;
        boolean z8;
        f();
        if (this.f5995a0 || this.f5988U == 0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.f5991X;
        }
        if (this.f5979K) {
            int length = this.f5975G.length;
            j9 = Long.MAX_VALUE;
            for (int i9 = 0; i9 < length; i9++) {
                J5.B b9 = this.f5981M;
                if (((boolean[]) b9.f3831c)[i9] && ((boolean[]) b9.f3832d)[i9]) {
                    i0 i0Var = this.f5975G[i9];
                    synchronized (i0Var) {
                        z8 = i0Var.f6097w;
                    }
                    if (!z8) {
                        j9 = Math.min(j9, this.f5975G[i9].n());
                    }
                }
            }
        } else {
            j9 = Long.MAX_VALUE;
        }
        if (j9 == Long.MAX_VALUE) {
            j9 = y(false);
        }
        return j9 == Long.MIN_VALUE ? this.f5990W : j9;
    }

    @Override // S0.H
    public final void t() {
        int k2 = this.f5999d.k(this.f5984Q);
        W0.n nVar = this.f6007y;
        IOException iOException = nVar.f7224c;
        if (iOException != null) {
            throw iOException;
        }
        W0.j jVar = nVar.f7223b;
        if (jVar != null) {
            if (k2 == Integer.MIN_VALUE) {
                k2 = jVar.f7209a;
            }
            IOException iOException2 = jVar.f7213e;
            if (iOException2 != null && jVar.f7214f > k2) {
                throw iOException2;
            }
        }
        if (this.f5995a0 && !this.f5978J) {
            throw C1342E.a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        if (r3 != false) goto L49;
     */
    @Override // S0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u(long j9) {
        f();
        boolean[] zArr = (boolean[]) this.f5981M.f3831c;
        if (!this.f5982N.g()) {
            j9 = 0;
        }
        this.f5986S = false;
        boolean z8 = true;
        boolean z9 = this.f5990W == j9;
        this.f5990W = j9;
        if (z()) {
            this.f5991X = j9;
            return j9;
        }
        int i9 = this.f5984Q;
        W0.n nVar = this.f6007y;
        if (i9 != 7 && (this.f5995a0 || nVar.d())) {
            int length = this.f5975G.length;
            for (int i10 = 0; i10 < length; i10++) {
                i0 i0Var = this.f5975G[i10];
                if (i0Var.q() != 0 || !z9) {
                    if (!(this.f5980L ? i0Var.C(i0Var.f6091q) : i0Var.D(j9, this.f5995a0)) && (zArr[i10] || !this.f5979K)) {
                        z8 = false;
                        break;
                    }
                }
            }
        }
        this.f5992Y = false;
        this.f5991X = j9;
        this.f5995a0 = false;
        this.f5987T = false;
        if (nVar.d()) {
            for (i0 i0Var2 : this.f5975G) {
                i0Var2.h();
            }
            nVar.b();
            return j9;
        }
        nVar.f7224c = null;
        for (i0 i0Var3 : this.f5975G) {
            i0Var3.B(false);
        }
        return j9;
    }

    @Override // S0.H
    public final void v(long j9) {
        if (this.f5980L) {
            return;
        }
        f();
        if (z()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f5981M.f3832d;
        int length = this.f5975G.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f5975G[i9].g(j9, zArr[i9]);
        }
    }

    @Override // a1.s
    public final a1.I w(int i9, int i10) {
        return D(new Z(i9, false));
    }

    public final long y(boolean z8) {
        int i9;
        long j9 = Long.MIN_VALUE;
        while (i9 < this.f5975G.length) {
            if (!z8) {
                J5.B b9 = this.f5981M;
                b9.getClass();
                i9 = ((boolean[]) b9.f3832d)[i9] ? 0 : i9 + 1;
            }
            j9 = Math.max(j9, this.f5975G[i9].n());
        }
        return j9;
    }

    public final boolean z() {
        return this.f5991X != -9223372036854775807L;
    }

    @Override // S0.l0
    public final void x(long j9) {
    }
}
