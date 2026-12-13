package D0;

import C0.C0023p;
import C0.C0025s;
import C0.C0030x;
import C0.H;
import C0.L;
import S0.B;
import S0.J;
import S0.P;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.crypto.tink.internal.r;
import java.io.IOException;
import java.util.List;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.AbstractC1343F;
import v0.AbstractC1352O;
import v0.C1338A;
import v0.C1340C;
import v0.C1344G;
import v0.C1345H;
import v0.C1347J;
import v0.C1350M;
import v0.C1351N;
import v0.C1361d;
import v0.C1381x;
import v0.InterfaceC1346I;
import v0.W;
import v0.a0;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import x4.n0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1517l;
import y0.C1523r;
import y0.C1525t;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final class f implements InterfaceC1346I, P, H0.g {

    /* renamed from: a, reason: collision with root package name */
    public final C1523r f1256a;

    /* renamed from: b, reason: collision with root package name */
    public final C1350M f1257b;

    /* renamed from: c, reason: collision with root package name */
    public final C1351N f1258c;

    /* renamed from: d, reason: collision with root package name */
    public final r f1259d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f1260e;

    /* renamed from: f, reason: collision with root package name */
    public C1517l f1261f;

    /* renamed from: t, reason: collision with root package name */
    public L f1262t;

    /* renamed from: u, reason: collision with root package name */
    public C1525t f1263u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f1264v;

    public f(C1523r c1523r) {
        c1523r.getClass();
        this.f1256a = c1523r;
        String str = AbstractC1527v.f17731a;
        Looper myLooper = Looper.myLooper();
        this.f1261f = new C1517l(myLooper == null ? Looper.getMainLooper() : myLooper, c1523r, new C0025s(20));
        C1350M c1350m = new C1350M();
        this.f1257b = c1350m;
        this.f1258c = new C1351N();
        r rVar = new r();
        rVar.f10776a = c1350m;
        C1448I c1448i = AbstractC1451L.f17499b;
        rVar.f10777b = i0.f17552e;
        rVar.f10778c = n0.f17576t;
        this.f1259d = rVar;
        this.f1260e = new SparseArray();
    }

    @Override // v0.InterfaceC1346I
    public final void A(AbstractC1343F abstractC1343F) {
        J j9;
        M((!(abstractC1343F instanceof C0023p) || (j9 = ((C0023p) abstractC1343F).f984u) == null) ? H() : I(j9), 10, new C0025s(16));
    }

    @Override // v0.InterfaceC1346I
    public final void B(W w9) {
        M(H(), 2, new C0025s(14));
    }

    @Override // v0.InterfaceC1346I
    public final void C(C1338A c1338a) {
        M(H(), 14, new c(1));
    }

    @Override // S0.P
    public final void D(int i9, J j9, B b9, P0.g gVar) {
        M(K(i9, j9), 1002, new c(6));
    }

    @Override // v0.InterfaceC1346I
    public final void E(C1381x c1381x, int i9) {
        M(H(), 1, new c(23));
    }

    @Override // v0.InterfaceC1346I
    public final void F(C1345H c1345h) {
        M(H(), 13, new c(21));
    }

    @Override // v0.InterfaceC1346I
    public final void G(boolean z8) {
        M(H(), 7, new C0025s(11));
    }

    public final a H() {
        return I((J) this.f1259d.f10779d);
    }

    public final a I(J j9) {
        this.f1262t.getClass();
        AbstractC1352O abstractC1352O = j9 == null ? null : (AbstractC1352O) ((n0) this.f1259d.f10778c).get(j9);
        if (j9 != null && abstractC1352O != null) {
            return J(abstractC1352O, abstractC1352O.g(j9.f5898a, this.f1257b).f16782c, j9);
        }
        int s5 = this.f1262t.s();
        AbstractC1352O v9 = this.f1262t.v();
        if (s5 >= v9.o()) {
            v9 = AbstractC1352O.f16803a;
        }
        return J(v9, s5, null);
    }

    public final a J(AbstractC1352O abstractC1352O, int i9, J j9) {
        J j10 = abstractC1352O.p() ? null : j9;
        this.f1256a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z8 = abstractC1352O.equals(this.f1262t.v()) && i9 == this.f1262t.s();
        long j11 = 0;
        if (j10 == null || !j10.b()) {
            if (z8) {
                L l = this.f1262t;
                l.Y();
                j11 = l.p(l.f673e0);
            } else if (!abstractC1352O.p()) {
                j11 = AbstractC1527v.Y(abstractC1352O.m(i9, this.f1258c, 0L).l);
            }
        } else if (z8 && this.f1262t.q() == j10.f5899b && this.f1262t.r() == j10.f5900c) {
            j11 = this.f1262t.t();
        }
        J j12 = (J) this.f1259d.f10779d;
        AbstractC1352O v9 = this.f1262t.v();
        int s5 = this.f1262t.s();
        long t5 = this.f1262t.t();
        L l8 = this.f1262t;
        l8.Y();
        return new a(elapsedRealtime, abstractC1352O, i9, j10, j11, v9, s5, j12, t5, AbstractC1527v.Y(l8.f673e0.f976r));
    }

    public final a K(int i9, J j9) {
        this.f1262t.getClass();
        if (j9 != null) {
            return ((AbstractC1352O) ((n0) this.f1259d.f10778c).get(j9)) != null ? I(j9) : J(AbstractC1352O.f16803a, i9, j9);
        }
        AbstractC1352O v9 = this.f1262t.v();
        if (i9 >= v9.o()) {
            v9 = AbstractC1352O.f16803a;
        }
        return J(v9, i9, null);
    }

    public final a L() {
        return I((J) this.f1259d.f10781f);
    }

    public final void M(a aVar, int i9, InterfaceC1514i interfaceC1514i) {
        this.f1260e.put(i9, aVar);
        this.f1261f.e(i9, interfaceC1514i);
    }

    public final void N(L l, Looper looper) {
        AbstractC1506a.i(this.f1262t == null || ((AbstractC1451L) this.f1259d.f10777b).isEmpty());
        l.getClass();
        this.f1262t = l;
        this.f1263u = this.f1256a.a(looper, null);
        C1517l c1517l = this.f1261f;
        this.f1261f = new C1517l(c1517l.f17698d, looper, c1517l.f17695a, new b(0, this, l), c1517l.f17703i);
    }

    @Override // v0.InterfaceC1346I
    public final void a(a0 a0Var) {
        a L8 = L();
        M(L8, 25, new H(L8, a0Var));
    }

    @Override // v0.InterfaceC1346I
    public final void b(int i9) {
        M(H(), 6, new C0025s(13));
    }

    @Override // v0.InterfaceC1346I
    public final void c(int i9) {
        L l = this.f1262t;
        l.getClass();
        r rVar = this.f1259d;
        rVar.f10779d = r.h(l, (AbstractC1451L) rVar.f10777b, (J) rVar.f10780e, (C1350M) rVar.f10776a);
        rVar.o(l.v());
        M(H(), 0, new c(22));
    }

    @Override // S0.P
    public final void d(int i9, J j9, B b9, P0.g gVar) {
        M(K(i9, j9), 1001, new c(8));
    }

    @Override // v0.InterfaceC1346I
    public final void e(C1344G c1344g) {
        M(H(), 12, new C0025s(4));
    }

    @Override // S0.P
    public final void f(int i9, J j9, B b9, P0.g gVar, IOException iOException, boolean z8) {
        a K8 = K(i9, j9);
        M(K8, 1003, new C0030x(K8, b9, gVar, iOException, z8));
    }

    @Override // v0.InterfaceC1346I
    public final void g(int i9) {
        M(H(), 8, new C0025s(24));
    }

    @Override // v0.InterfaceC1346I
    public final void h(AbstractC1343F abstractC1343F) {
        J j9;
        a H8 = (!(abstractC1343F instanceof C0023p) || (j9 = ((C0023p) abstractC1343F).f984u) == null) ? H() : I(j9);
        M(H8, 10, new C0030x(H8, abstractC1343F, 7));
    }

    @Override // v0.InterfaceC1346I
    public final void i(V0.j jVar) {
        a H8 = H();
        M(H8, 19, new c(H8, jVar));
    }

    @Override // v0.InterfaceC1346I
    public final void j(boolean z8) {
        M(H(), 3, new c(19));
    }

    @Override // v0.InterfaceC1346I
    public final void k(int i9, C1347J c1347j, C1347J c1347j2) {
        if (i9 == 1) {
            this.f1264v = false;
        }
        L l = this.f1262t;
        l.getClass();
        r rVar = this.f1259d;
        rVar.f10779d = r.h(l, (AbstractC1451L) rVar.f10777b, (J) rVar.f10780e, (C1350M) rVar.f10776a);
        a H8 = H();
        M(H8, 11, new C0.B(H8, i9, c1347j, c1347j2));
    }

    @Override // v0.InterfaceC1346I
    public final void l(boolean z8) {
        M(L(), 23, new C0025s(5));
    }

    @Override // v0.InterfaceC1346I
    public final void m(List list) {
        a H8 = H();
        M(H8, 27, new C0025s(H8, (i0) list));
    }

    @Override // S0.P
    public final void n(int i9, J j9, B b9, P0.g gVar, int i10) {
        M(K(i9, j9), PipesIterator.DEFAULT_QUEUE_SIZE, new C0025s(29));
    }

    @Override // v0.InterfaceC1346I
    public final void o(int i9, boolean z8) {
        M(H(), -1, new C0025s(8));
    }

    @Override // v0.InterfaceC1346I
    public final void p(int i9, boolean z8) {
        M(H(), 5, new C0025s(17));
    }

    @Override // v0.InterfaceC1346I
    public final void q(float f9) {
        M(L(), 22, new C0025s(6));
    }

    @Override // v0.InterfaceC1346I
    public final void r(int i9) {
        M(L(), 21, new c(10));
    }

    @Override // v0.InterfaceC1346I
    public final void s(int i9) {
        M(H(), 4, new C0025s(21));
    }

    @Override // v0.InterfaceC1346I
    public final void t(C1361d c1361d) {
        M(L(), 20, new C0025s(9));
    }

    @Override // S0.P
    public final void u(int i9, J j9, P0.g gVar) {
        a K8 = K(i9, j9);
        M(K8, 1004, new b(1, K8, gVar));
    }

    @Override // S0.P
    public final void v(int i9, J j9, P0.g gVar) {
        M(K(i9, j9), 1005, new c(14));
    }

    @Override // v0.InterfaceC1346I
    public final void w(C1340C c1340c) {
        M(H(), 28, new C0025s(10));
    }

    @Override // v0.InterfaceC1346I
    public final void x(boolean z8) {
        M(H(), 9, new C0025s(27));
    }

    @Override // v0.InterfaceC1346I
    public final void y(x0.c cVar) {
        M(H(), 27, new C0025s(23));
    }

    @Override // v0.InterfaceC1346I
    public final void z(int i9, int i10) {
        M(L(), 24, new C0025s(28));
    }
}
