package B;

import H.C0075g;
import H.C0085l;
import H.C0090n0;
import H.C0099s0;
import H.C0101t0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.V0;
import H.W0;
import H.Z0;
import O2.O0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t0 extends L0 {

    /* renamed from: w, reason: collision with root package name */
    public static final r0 f306w = new Object();

    /* renamed from: x, reason: collision with root package name */
    public static final J.c f307x = O0.d();

    /* renamed from: p, reason: collision with root package name */
    public s0 f308p;

    /* renamed from: q, reason: collision with root package name */
    public Executor f309q;

    /* renamed from: r, reason: collision with root package name */
    public H.B0 f310r;

    /* renamed from: s, reason: collision with root package name */
    public E0 f311s;

    /* renamed from: t, reason: collision with root package name */
    public P.l f312t;

    /* renamed from: u, reason: collision with root package name */
    public H0 f313u;

    /* renamed from: v, reason: collision with root package name */
    public H.C0 f314v;

    @Override // B.L0
    public final void A(Rect rect) {
        this.j = rect;
        H.E c6 = c();
        P.l lVar = this.f312t;
        if (c6 != null && lVar != null) {
            O2.M0.c(new P.j(lVar, h(c6, m(c6)), ((Integer) ((InterfaceC0076g0) this.f150g).h(InterfaceC0076g0.f1317l, -1)).intValue()));
        }
    }

    public final void D() {
        H.C0 c02 = this.f314v;
        if (c02 != null) {
            c02.b();
            this.f314v = null;
        }
        E0 e02 = this.f311s;
        if (e02 != null) {
            e02.a();
            this.f311s = null;
        }
        P.l lVar = this.f312t;
        if (lVar != null) {
            lVar.b();
            this.f312t = null;
        }
        H0 h0 = this.f313u;
        if (h0 != null) {
            synchronized (h0.f126a) {
                h0.f136l = null;
                h0.f137m = null;
            }
        }
        this.f313u = null;
    }

    public final void E(s0 s0Var) {
        Size size;
        O2.M0.a();
        this.f308p = s0Var;
        this.f309q = f307x;
        C0085l c0085l = this.f151h;
        if (c0085l != null) {
            size = c0085l.f1338a;
        } else {
            size = null;
        }
        if (size != null) {
            F((C0101t0) this.f150g, c0085l);
            p();
        }
        o();
    }

    public final void F(C0101t0 c0101t0, C0085l c0085l) {
        boolean z3;
        Rect rect;
        boolean z4;
        O2.M0.a();
        H.E c6 = c();
        Objects.requireNonNull(c6);
        D();
        if (this.f312t == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Rect rect2 = null;
        AbstractC1394c.f(null, z3);
        Matrix matrix = this.f153k;
        boolean k6 = c6.k();
        Size size = c0085l.f1338a;
        Rect rect3 = this.j;
        if (rect3 != null) {
            rect = rect3;
        } else {
            if (size != null) {
                rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
            }
            rect = rect2;
        }
        Objects.requireNonNull(rect);
        int h6 = h(c6, m(c6));
        InterfaceC0076g0 interfaceC0076g0 = (InterfaceC0076g0) this.f150g;
        C0075g c0075g = InterfaceC0076g0.f1317l;
        int intValue = ((Integer) interfaceC0076g0.h(c0075g, -1)).intValue();
        if (c6.k() && m(c6)) {
            z4 = true;
        } else {
            z4 = false;
        }
        P.l lVar = new P.l(1, 34, c0085l, matrix, k6, rect, h6, intValue, z4);
        this.f312t = lVar;
        A.d dVar = new A.d(3, this);
        O2.M0.a();
        lVar.a();
        lVar.f3380m.add(dVar);
        H0 c7 = this.f312t.c(true);
        this.f313u = c7;
        this.f311s = c7.j;
        if (this.f308p != null) {
            H.E c8 = c();
            P.l lVar2 = this.f312t;
            if (c8 != null && lVar2 != null) {
                O2.M0.c(new P.j(lVar2, h(c8, m(c8)), ((Integer) ((InterfaceC0076g0) this.f150g).h(c0075g, -1)).intValue()));
            }
            s0 s0Var = this.f308p;
            s0Var.getClass();
            H0 h0 = this.f313u;
            h0.getClass();
            this.f309q.execute(new RunnableC0004c(s0Var, 4, h0));
        }
        H.B0 d6 = H.B0.d(c0101t0, c0085l.f1338a);
        w0 w0Var = d6.f1134b;
        d6.f1140h = c0085l.f1341d;
        a(d6, c0085l);
        int D4 = c0101t0.D();
        if (D4 != 0) {
            w0Var.getClass();
            if (D4 != 0) {
                ((C0090n0) w0Var.f328Q).r(W0.f1241E, Integer.valueOf(D4));
            }
        }
        H.U u6 = c0085l.f1343f;
        if (u6 != null) {
            w0Var.c(u6);
        }
        if (this.f308p != null) {
            d6.b(this.f311s, c0085l.f1340c, ((Integer) ((InterfaceC0076g0) this.f150g).h(InterfaceC0076g0.f1318m, -1)).intValue());
        }
        H.C0 c02 = this.f314v;
        if (c02 != null) {
            c02.b();
        }
        H.C0 c03 = new H.C0(new Y(1, this));
        this.f314v = c03;
        d6.f1138f = c03;
        this.f310r = d6;
        Object[] objArr = {d6.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
    }

    @Override // B.L0
    public final W0 f(boolean z3, Z0 z02) {
        f306w.getClass();
        C0101t0 c0101t0 = r0.f302a;
        H.U a6 = z02.a(c0101t0.m(), 1);
        if (z3) {
            a6 = H.U.u(a6, c0101t0);
        }
        if (a6 == null) {
            return null;
        }
        return new C0101t0(C0099s0.c(((A.i) l(a6)).f22b));
    }

    @Override // B.L0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // B.L0
    public final V0 l(H.U u6) {
        return new A.i(C0090n0.p(u6));
    }

    @Override // B.L0
    public final W0 t(H.C c6, V0 v02) {
        ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 34);
        return v02.b();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // B.L0
    public final C0085l w(H.U u6) {
        this.f310r.a(u6);
        Object[] objArr = {this.f310r.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        n.H0 b6 = this.f151h.b();
        b6.f11852Y = u6;
        return b6.b();
    }

    @Override // B.L0
    public final C0085l x(C0085l c0085l, C0085l c0085l2) {
        E1.x.a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + c0085l + ", secondaryStreamSpec " + c0085l2);
        F((C0101t0) this.f150g, c0085l);
        return c0085l;
    }

    @Override // B.L0
    public final void y() {
        D();
    }
}
