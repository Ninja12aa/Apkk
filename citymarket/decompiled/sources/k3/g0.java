package k3;

import e3.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class g0 extends w implements q {
    private e3.u C;
    private e3.u D;
    private int E;
    private int F;
    private float G;
    private float H;
    private float I;
    private float J;
    public List K;
    private List L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private boolean U;
    private y V;
    private transient d0 W;
    private Map X;

    public g0(v vVar, w wVar) {
        super(vVar, wVar);
        this.K = new ArrayList();
    }

    private void O1(float f10, float f11) {
        P1(f10, f11, getThemeClass());
    }

    private void P1(float f10, float f11, p3.j jVar) {
        float d10 = e3.u.d(this.C, f10);
        this.J = d10;
        float f12 = d10 - this.E;
        float d11 = e3.u.d(this.D, f11);
        this.I = d11;
        float f13 = d11 - this.F;
        this.G = d11;
        this.H = this.J;
        if (jVar != null) {
            p3.f D1 = jVar.D1();
            u.a aVar = this.D.f27218a;
            u.a aVar2 = u.a.PERCENT;
            if (aVar == aVar2) {
                f13 -= D1.e();
                this.G -= D1.e();
            }
            if (this.C.f27218a == aVar2) {
                f12 -= D1.d();
                this.H -= D1.d();
            }
            p3.f H1 = jVar.H1();
            f12 -= H1.d();
            f13 -= H1.e();
        }
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        if (f13 < 0.0f) {
            f13 = 0.0f;
        }
        Iterator it = U1().iterator();
        while (it.hasNext()) {
            ((j) it.next()).A(f12, f13);
        }
    }

    private List U1() {
        if (this.L == null) {
            this.L = new ArrayList();
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                this.L.addAll(((c0) it.next()).C);
            }
        }
        return this.L;
    }

    @Override // k3.q
    public void A(float f10, float f11) {
        this.W = new d0((int) f10, (int) f11);
        O1(f10, f11);
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        String l10 = bVar.l("@width");
        String l11 = bVar.l("@height");
        String l12 = bVar.l("@FixedHeightSum");
        String l13 = bVar.l("@FixedWidthSum");
        this.C = e3.u.a(l10);
        e3.u a10 = e3.u.a(l11);
        this.D = a10;
        if (this.C == null) {
            this.C = e3.u.f27217d;
        }
        if (a10 == null) {
            this.D = e3.u.f27217d;
        }
        this.F = 0;
        if (l12.length() > 0) {
            this.F = u3.g0.f34458c.f((int) Float.parseFloat(l12));
        }
        this.E = 0;
        if (l13.length() > 0) {
            this.E = u3.g0.f34458c.f((int) Float.parseFloat(l13));
        }
        this.M = bVar.l("@background");
        this.P = bVar.l("@flexDirection");
        this.Q = bVar.l("@flexWrap");
        this.R = bVar.l("@justifyContent");
        this.S = bVar.l("@alignItems");
        this.T = bVar.l("@alignContent");
        this.U = bVar.a("@adjustContainerSize");
        if (bVar.l("@tableType").equalsIgnoreCase("Absolute") && x3.v.h(getName(), "GxAutoMeasure")) {
            this.f30105r = true;
        }
        this.O = bVar.l("@overflowBehavior");
    }

    public boolean M1() {
        if (w1()) {
            return false;
        }
        if (this.O.equals("Add Scroll")) {
            return true;
        }
        return this.O.equals("Platform Default") && x3.v.h(getName(), "GxAddScroll");
    }

    void N1(int i10) {
        this.F += i10;
    }

    public g0 Q1(p3.j jVar) {
        if (jVar == null) {
            return this;
        }
        try {
            g0 g0Var = (g0) clone();
            g0Var.N = jVar.getName();
            return g0Var;
        } catch (CloneNotSupportedException unused) {
            return this;
        }
    }

    public int R1() {
        return x3.h.d(this.I);
    }

    public int S1() {
        return x3.h.d(this.J);
    }

    public String T1() {
        return this.M;
    }

    public w V1(String str) {
        if (this.V == null) {
            this.V = new y(this);
        }
        return this.V.c(str);
    }

    public boolean W1() {
        return R("@enableHeaderRowPattern");
    }

    int X1() {
        return this.F;
    }

    public String Y1() {
        return k("@headerRowApplicationBarsClass");
    }

    public e3.u Z1() {
        return this.D;
    }

    public p3.j a2(String str) {
        if (str == null) {
            return super.getThemeClass();
        }
        p3.j jVar = (this.X == null || u3.g0.f34456a.e()) ? null : (p3.j) this.X.get(str);
        if (jVar == null || jVar.Z1() != u3.g0.f34475t.e()) {
            jVar = super.getThemeClass();
            p3.j i10 = u3.g0.f34475t.i(str);
            if (i10 != null) {
                jVar = i10.O0(jVar);
            }
            if (!u3.g0.f34456a.e()) {
                if (this.X == null) {
                    this.X = new HashMap();
                }
                this.X.put(str, jVar);
            }
        }
        return jVar;
    }

    public e3.u b2() {
        return this.C;
    }

    public boolean c2() {
        return this.D.f27218a == u.a.PIXELS;
    }

    public boolean d2() {
        return k("@tableType").equalsIgnoreCase("Absolute");
    }

    public boolean e2() {
        return k("@tableType").equalsIgnoreCase("Flex");
    }

    @Override // k3.w
    public int f1(p3.j jVar) {
        return x3.h.d(this.G);
    }

    public boolean f2() {
        return p1() != null && p1().r() == this;
    }

    @Override // k3.w
    public int g1(p3.j jVar) {
        return x3.h.d(this.H);
    }

    public void g2(int i10) {
        d0 d0Var = this.W;
        if (d0Var == null) {
            u3.g0.f34465j.d("Cannot recalculate size of table because calculateBounds() hasn't been called yet.");
        } else {
            d0 d10 = d0Var.d(i10);
            O1(d10.c(), d10.a());
        }
    }

    @Override // k3.q
    public g0 getContent() {
        return this;
    }

    @Override // k3.w
    public p3.j getThemeClass() {
        return a2(this.N);
    }

    public void h2(int i10) {
        if (this.W != null) {
            O1(r0.c(), i10);
        } else {
            u3.g0.f34465j.d("Invalid call to recalculateHeight -- calculateBounds() hasn't been called yet.");
        }
    }
}
