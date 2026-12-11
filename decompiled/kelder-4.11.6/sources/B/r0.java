package B;

import D.C0091l;
import D.C0100p0;
import D.C0111v0;
import D.C0117y0;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.M0;
import D.N0;
import D.Z0;
import D.a1;
import D.d1;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import t.C1737a;

/* loaded from: classes.dex */
public final class r0 extends G0 {

    /* renamed from: v, reason: collision with root package name */
    public static final p0 f259v = new p0();

    /* renamed from: w, reason: collision with root package name */
    public static final G.e f260w = AbstractC0329u.d();

    /* renamed from: o, reason: collision with root package name */
    public q0 f261o;

    /* renamed from: p, reason: collision with root package name */
    public G.e f262p;

    /* renamed from: q, reason: collision with root package name */
    public M0 f263q;

    /* renamed from: r, reason: collision with root package name */
    public A0 f264r;

    /* renamed from: s, reason: collision with root package name */
    public M.n f265s;

    /* renamed from: t, reason: collision with root package name */
    public E0 f266t;

    /* renamed from: u, reason: collision with root package name */
    public N0 f267u;

    @Override // B.G0
    public final void B(Rect rect) {
        this.f106i = rect;
        D.F d4 = d();
        M.n nVar = this.f265s;
        if (d4 == null || nVar == null) {
            return;
        }
        AbstractC0294o.c(new M.k(nVar, i(d4, m(d4)), b()));
    }

    public final void E() {
        N0 n02 = this.f267u;
        if (n02 != null) {
            n02.b();
            this.f267u = null;
        }
        A0 a02 = this.f264r;
        if (a02 != null) {
            a02.a();
            this.f264r = null;
        }
        M.n nVar = this.f265s;
        if (nVar != null) {
            nVar.c();
            this.f265s = null;
        }
        this.f266t = null;
    }

    public final void F(q0 q0Var) {
        AbstractC0294o.a();
        this.f261o = q0Var;
        this.f262p = f260w;
        if (c() != null) {
            G((C0117y0) this.f103f, this.f104g);
            p();
        }
        o();
    }

    public final void G(C0117y0 c0117y0, C0091l c0091l) {
        AbstractC0294o.a();
        D.F d4 = d();
        Objects.requireNonNull(d4);
        E();
        v0.e.g(this.f265s == null, null);
        Matrix matrix = this.j;
        boolean i5 = d4.i();
        Size size = c0091l.f1131a;
        Rect rect = this.f106i;
        if (rect == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        M.n nVar = new M.n(1, 34, c0091l, matrix, i5, rect, i(d4, m(d4)), b(), d4.i() && m(d4));
        this.f265s = nVar;
        nVar.a(new A.b(2, this));
        E0 d6 = this.f265s.d(d4, true);
        this.f266t = d6;
        this.f264r = d6.f90l;
        if (this.f261o != null) {
            D.F d7 = d();
            M.n nVar2 = this.f265s;
            if (d7 != null && nVar2 != null) {
                AbstractC0294o.c(new M.k(nVar2, i(d7, m(d7)), b()));
            }
            q0 q0Var = this.f261o;
            q0Var.getClass();
            E0 e02 = this.f266t;
            e02.getClass();
            this.f262p.execute(new RunnableC0008c(3, q0Var, e02));
        }
        M0 e6 = M0.e(c0117y0, c0091l.f1131a);
        D.N n4 = e6.f932b;
        n4.getClass();
        ((C0100p0) n4.f944e).x(D.O.f951k, c0091l.f1133c);
        int r6 = c0117y0.r();
        if (r6 != 0) {
            n4.getClass();
            if (r6 != 0) {
                ((C0100p0) n4.f944e).x(a1.f1047B, Integer.valueOf(r6));
            }
        }
        C1737a c1737a = c0091l.f1134d;
        if (c1737a != null) {
            n4.c(c1737a);
        }
        if (this.f261o != null) {
            e6.c(this.f264r, c0091l.f1132b, ((Integer) ((InterfaceC0084h0) this.f103f).g(InterfaceC0084h0.f1116l, -1)).intValue());
        }
        N0 n02 = this.f267u;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new K(2, this));
        this.f267u = n03;
        e6.f936f = n03;
        this.f263q = e6;
        Object[] objArr = {e6.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
    }

    @Override // B.G0
    public final a1 g(boolean z2, d1 d1Var) {
        f259v.getClass();
        C0117y0 c0117y0 = p0.f256a;
        D.S a3 = d1Var.a(c0117y0.i(), 1);
        if (z2) {
            a3 = D.S.o(a3, c0117y0);
        }
        if (a3 == null) {
            return null;
        }
        return new C0117y0(C0111v0.q(((M) l(a3)).f122b));
    }

    @Override // B.G0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // B.G0
    public final Z0 l(D.S s6) {
        return new M(C0100p0.v(s6), 2);
    }

    @Override // B.G0
    public final a1 t(D.D d4, Z0 z02) {
        ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 34);
        return z02.b();
    }

    public final String toString() {
        return "Preview:".concat(h());
    }

    @Override // B.G0
    public final C0091l w(C1737a c1737a) {
        this.f263q.b(c1737a);
        Object[] objArr = {this.f263q.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        C.l a3 = this.f104g.a();
        a3.f429S = c1737a;
        return a3.c();
    }

    @Override // B.G0
    public final C0091l x(C0091l c0091l, C0091l c0091l2) {
        G((C0117y0) this.f103f, c0091l);
        return c0091l;
    }

    @Override // B.G0
    public final void y() {
        E();
    }
}
