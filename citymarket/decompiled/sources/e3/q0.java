package e3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class q0 extends s {

    /* renamed from: o, reason: collision with root package name */
    private final t f27184o;

    /* renamed from: p, reason: collision with root package name */
    private final List f27185p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private final List f27186q = new ArrayList();

    public q0(t tVar) {
        this.f27184o = tVar;
    }

    private void R0(t0 t0Var) {
        k3.v P0;
        k3.v P02;
        if (this.f27185p.size() == 0 && (P02 = P0("View")) != null) {
            S0(t0Var, P02, this.f27185p);
        }
        if (this.f27186q.size() != 0 || (P0 = P0("Edit")) == null) {
            return;
        }
        S0(t0Var, P0, this.f27186q);
    }

    private void S0(t0 t0Var, k3.v vVar, List list) {
        if (vVar == null) {
            throw new IllegalArgumentException("null layout in generateItemsForLayout");
        }
        vVar.l(null, list);
        b1(t0Var, list);
    }

    private String V0() {
        return z() != null ? z().q() : super.k("BC");
    }

    private k3.w X0(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k3.w wVar = (k3.w) it.next();
            String Y0 = wVar.Y0();
            if (Y0 != null && Y0.equalsIgnoreCase(str)) {
                return wVar;
            }
        }
        return null;
    }

    private boolean a1(p0 p0Var) {
        Iterator it = p0Var.c().iterator();
        while (it.hasNext()) {
            if (O0((String) it.next()) == null) {
                return false;
            }
        }
        return true;
    }

    private void b1(t0 t0Var, List list) {
        t0 f10;
        if (t0Var == null) {
            return;
        }
        for (int i10 = 0; i10 < t0Var.f27215d.size(); i10++) {
            p0 p0Var = (p0) t0Var.f27215d.get(i10);
            if (a1(p0Var) && (f10 = u3.g0.f34456a.getDefinition().f(p0Var.a())) != null) {
                h d10 = f10.d();
                k3.w X0 = d10 != null ? X0(list, d10.getName()) : null;
                if (X0 == null) {
                    int size = p0Var.c().size();
                    if (size > 0) {
                        X0 = X0(list, (String) p0Var.c().get(size - 1));
                        if (X0 == null) {
                            int size2 = p0Var.b().size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                k3.w X02 = X0(list, (String) p0Var.b().get(i11));
                                if (X02 != null) {
                                    X02.G1(p0Var);
                                }
                            }
                        }
                    }
                }
                X0.G1(p0Var);
            }
        }
    }

    public t0 T0() {
        return u3.g0.f34456a.getDefinition().f(V0());
    }

    public String W0() {
        return super.k("@code");
    }

    public String Y0() {
        return l3.i.g(k("@unselectedImage"));
    }

    public List Z0(String str) {
        R0(i());
        return str.equals("View") ? this.f27185p : this.f27186q;
    }

    @Override // e3.c0
    public x0 g() {
        return this.f27184o.R0().c();
    }

    @Override // e3.d0
    public String getName() {
        return String.format("%s.%s", this.f27184o.getName(), W0());
    }

    public String k0() {
        return l3.i.g(k("@image"));
    }
}
