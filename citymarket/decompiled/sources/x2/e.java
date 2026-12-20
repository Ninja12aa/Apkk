package x2;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class e {
    public static f0 a(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        return b(h1Var, aVar, gVar, z10, false);
    }

    public static f0 b(h1 h1Var, e3.a aVar, g gVar, boolean z10, boolean z11) {
        if (gVar == null) {
            gVar = g.f35929b;
        }
        g gVar2 = gVar;
        f0 f0Var = new f0(h1Var, aVar, gVar2, z10);
        f(f0Var, h1Var, aVar, gVar2, true, z10, z11);
        return f0Var;
    }

    public static f0 c(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        return d(h1Var, aVar, gVar, z10, false);
    }

    public static f0 d(h1 h1Var, e3.a aVar, g gVar, boolean z10, boolean z11) {
        f0 f0Var = new f0(h1Var, aVar, gVar, z10);
        Iterator it = aVar.V0().iterator();
        while (it.hasNext()) {
            f0Var.L(e(h1Var, (e3.a) it.next(), gVar, z10, z11));
        }
        return f0Var;
    }

    private static b e(h1 h1Var, e3.a aVar, g gVar, boolean z10, boolean z11) {
        if (c1.L(aVar)) {
            return new c1(h1Var, aVar, gVar);
        }
        if (t0.L(aVar)) {
            return new t0(h1Var, aVar, gVar);
        }
        if (h0.L(aVar)) {
            return new h0(h1Var, aVar, gVar);
        }
        if (n.f35987l.a(aVar)) {
            return new n(h1Var, aVar, gVar);
        }
        if (e0.N(aVar)) {
            return new e0(h1Var, aVar, gVar);
        }
        if (q0.N(aVar)) {
            return new q0(h1Var, aVar, gVar, z10);
        }
        if (z0.O(aVar)) {
            return new z0(h1Var, aVar, gVar);
        }
        if (w0.f36021i.a(aVar)) {
            return new w0(h1Var, aVar, gVar);
        }
        if (x0.f36024l.a(aVar)) {
            return new x0(h1Var, aVar, gVar);
        }
        if (i0.L(aVar)) {
            return new i0(h1Var, aVar, gVar);
        }
        if (b1.L(aVar)) {
            return new b1(h1Var, aVar, gVar);
        }
        if (g1.L(aVar)) {
            return new g1(h1Var, aVar, gVar);
        }
        if (y0.L(aVar)) {
            return new y0(h1Var, aVar, gVar);
        }
        if (s0.O(aVar)) {
            return new s0(h1Var, aVar, gVar, z10);
        }
        if (g0.L(aVar)) {
            return new g0(h1Var, aVar, gVar);
        }
        if (k0.L(aVar)) {
            return new k0(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 10) {
            return new j0(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 2) {
            return new p(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 1 || aVar.T0() == 7) {
            return z11 ? new d1(h1Var, aVar, gVar) : new r(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 3) {
            return new d0(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 5) {
            return new q(h1Var, aVar, gVar);
        }
        if (aVar.T0() == 4) {
            return z11 ? new f1(h1Var, aVar, gVar) : new i1(h1Var, aVar, gVar);
        }
        if (aVar.T0() != 6) {
            throw new IllegalArgumentException(String.format("Unknown action %s", aVar.z0()));
        }
        if (z11) {
            return new e1(h1Var, aVar, gVar, z10);
        }
        m mVar = new m(h1Var, aVar, gVar, z10);
        return mVar.S() ? new s(h1Var, aVar, gVar) : mVar.T() ? new c0(h1Var, aVar, gVar) : mVar;
    }

    private static void f(f0 f0Var, h1 h1Var, e3.a aVar, g gVar, boolean z10, boolean z11, boolean z12) {
        c cVar = (c) n5.d.a(c.class, aVar);
        if (cVar != null) {
            aVar = cVar.g1();
        }
        if (cVar != null && cVar.i1() != null) {
            f0Var.L(new a1(h1Var, cVar.i1(), aVar, gVar));
        }
        f0Var.L(e(h1Var, aVar, gVar, z11, z12));
        if (z10) {
            Iterator it = aVar.Z0().iterator();
            while (it.hasNext()) {
                f(f0Var, h1Var, (e3.a) it.next(), gVar, false, z11, z12);
            }
        }
        if (cVar == null || cVar.h1() == null) {
            return;
        }
        f0Var.L(new a1(h1Var, cVar.h1(), aVar, gVar));
    }
}
