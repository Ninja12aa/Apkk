package k3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class e0 extends w {
    private ArrayList C;
    private a D;
    private Boolean E;
    private Integer F;

    public enum a {
        Fixed,
        Scrollable
    }

    public e0(v vVar, w wVar) {
        super(vVar, wVar);
    }

    public static int N1(p3.j jVar, boolean z10) {
        int Q1 = Q1(jVar);
        if (Q1 > 0) {
            return Q1;
        }
        return u3.g0.f34458c.f(z10 ? 72 : 48);
    }

    private static int Q1(p3.j jVar) {
        if (jVar == null) {
            u3.g0.f34465j.d("TabControlDefinition getTabStripHeight theme class not found");
            return 0;
        }
        int e10 = p3.h.e(jVar);
        if (e10 > 0) {
            return e10;
        }
        return 0;
    }

    public void A(float f10, float f11) {
        float P1 = f11 - P1();
        if (P1 < 0.0f) {
            P1 = 0.0f;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        Iterator it = O1().iterator();
        while (it.hasNext()) {
            ((f0) it.next()).Q1().A(f10, P1);
        }
    }

    public boolean M1() {
        if (this.E == null) {
            this.E = Boolean.valueOf(y0("@tabsNavigation", true));
        }
        return this.E.booleanValue();
    }

    public List O1() {
        if (this.C == null) {
            ArrayList arrayList = new ArrayList();
            for (w wVar : V0()) {
                if (wVar instanceof f0) {
                    arrayList.add((f0) wVar);
                }
            }
            this.C = arrayList;
        }
        return this.C;
    }

    public int P1() {
        int i10;
        if (this.F == null) {
            int Q1 = Q1(getThemeClass());
            if (Q1 > 0) {
                this.F = Integer.valueOf(Q1);
                return Q1;
            }
            Iterator it = O1().iterator();
            while (true) {
                i10 = 48;
                if (!it.hasNext()) {
                    break;
                }
                f0 f0Var = (f0) it.next();
                boolean d10 = x3.v.d(f0Var.getCaption());
                boolean z10 = true;
                boolean z11 = x3.v.d(f0Var.k0()) || x3.v.d(f0Var.N1());
                if (f0Var.M1() != 48 && f0Var.M1() != 80) {
                    z10 = false;
                }
                if (d10 && z11 && z10) {
                    i10 = 72;
                    break;
                }
            }
            this.F = Integer.valueOf(u3.g0.f34458c.f(i10));
        }
        return this.F.intValue();
    }

    public a R1() {
        if (this.D == null) {
            String k10 = k("@TabsBehavior");
            this.D = (!(x3.v.d(k10) && k10.equalsIgnoreCase("Show More Button")) && ((x3.v.d(k10) && k10.equalsIgnoreCase("Scroll")) || O1().size() > 3)) ? a.Scrollable : a.Fixed;
        }
        return this.D;
    }
}
