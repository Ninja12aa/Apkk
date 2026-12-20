package k3;

import e3.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class n extends w {
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private Integer K;
    private String L;
    private b M;
    private boolean N;
    private c O;
    private Boolean P;
    private ArrayList Q;
    private ArrayList R;
    private ArrayList S;
    private String T;
    private String U;
    private ArrayList V;
    private boolean W;
    private boolean X;

    private static class a implements s {

        /* renamed from: a, reason: collision with root package name */
        private n f30066a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f30067b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f30068c;

        private a() {
        }

        public static boolean d(n nVar) {
            a aVar = new a();
            aVar.f30066a = nVar;
            aVar.f30067b = true;
            nVar.L(aVar);
            return aVar.f30068c;
        }

        @Override // k3.s
        public void a(w wVar) {
        }

        @Override // k3.s
        public void b(w wVar) {
        }

        @Override // k3.s
        public void c(w wVar) {
            if (this.f30068c || wVar == this.f30066a || !wVar.w1()) {
                return;
            }
            if (!this.f30067b || "Data".equalsIgnoreCase(wVar.getType())) {
                this.f30068c = true;
            }
        }
    }

    public enum b {
        NoSelection,
        KeepWhileExecuting,
        KeepUntilNewSelection
    }

    public enum c {
        None,
        Always,
        OnAction
    }

    public n(v vVar, w wVar) {
        super(vVar, wVar);
    }

    private int M1() {
        if (!x3.v.d(this.J) || this.J.equalsIgnoreCase("<default>")) {
            return 10;
        }
        if (this.J.equalsIgnoreCase("<unlimited>")) {
            return 0;
        }
        Integer o10 = u3.g0.f34473r.o(this.J);
        if (o10 != null) {
            return o10.intValue();
        }
        return 10;
    }

    private ArrayList N1(p3.j jVar) {
        ArrayList arrayList = new ArrayList();
        for (w wVar : V0()) {
            if (wVar instanceof g0) {
                arrayList.add(((g0) wVar).Q1(jVar));
            }
        }
        return arrayList;
    }

    public static String b2(e3.a aVar) {
        if (aVar == null) {
            return null;
        }
        a.b Y0 = aVar.Y0();
        if (Y0 != null && Y0.b() && Y0.a() != null) {
            return Y0.a();
        }
        Iterator it = aVar.Z0().iterator();
        while (it.hasNext()) {
            String b22 = b2((e3.a) it.next());
            if (b22 != null) {
                return b22;
            }
        }
        return null;
    }

    private boolean n2(e3.a aVar) {
        if (aVar == null) {
            return false;
        }
        a.b Y0 = aVar.Y0();
        if (Y0 != null && Y0.b() && Y0.a() != null && Y0.a().equalsIgnoreCase(getName())) {
            return true;
        }
        Iterator it = aVar.Z0().iterator();
        while (it.hasNext()) {
            if (n2((e3.a) it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean p2() {
        if (W0() != null) {
            if (j2()) {
                return false;
            }
            if (j5.v.e(W0().N0()) != null) {
                return true;
            }
        }
        Iterator it = d2().iterator();
        while (it.hasNext()) {
            if (!((g0) it.next()).c2()) {
                return true;
            }
        }
        Iterator it2 = X1().iterator();
        while (it2.hasNext()) {
            if (!((g0) it2.next()).c2()) {
                return true;
            }
        }
        return a.d(this);
    }

    private b q2(String str) {
        if (o2()) {
            return b.KeepUntilNewSelection;
        }
        String lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "keep until new selection":
                return b.KeepUntilNewSelection;
            case "keep selection while executing":
                return b.KeepWhileExecuting;
            case "no selection":
                return b.NoSelection;
            default:
                return x3.v.d(this.E) ? b.KeepWhileExecuting : (S1(true) == null || S1(false) == null) ? b.NoSelection : b.KeepUntilNewSelection;
        }
    }

    private c r2(String str) {
        char c10;
        String lowerCase = str.toLowerCase();
        int hashCode = lowerCase.hashCode();
        if (hashCode == -1414557169) {
            if (lowerCase.equals("always")) {
                c10 = 0;
            }
            c10 = 65535;
        } else if (hashCode == 0) {
            if (lowerCase.equals("")) {
                c10 = 3;
            }
            c10 = 65535;
        } else if (hashCode != 583841684) {
            if (hashCode == 878989207 && lowerCase.equals("on action")) {
                c10 = 2;
            }
            c10 = 65535;
        } else {
            if (lowerCase.equals("platform default")) {
                c10 = 1;
            }
            c10 = 65535;
        }
        return (c10 == 0 || c10 == 1) ? c.Always : c10 != 2 ? c.None : c.OnAction;
    }

    public void A(float f10, float f11) {
        if (getThemeClass() == null) {
            Iterator it = Z1().iterator();
            while (it.hasNext()) {
                ((g0) it.next()).A(f10, f11);
            }
            return;
        }
        p3.f D1 = getThemeClass().D1();
        p3.f H1 = getThemeClass().H1();
        float d10 = f10 - (D1.d() + H1.d());
        float e10 = f11 - (D1.e() + H1.e());
        Iterator it2 = d2().iterator();
        while (it2.hasNext()) {
            ((g0) it2.next()).A(d10, e10);
        }
        Iterator it3 = X1().iterator();
        while (it3.hasNext()) {
            ((g0) it3.next()).A(d10, e10);
        }
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        this.D = bVar.l("@collection");
        this.E = bVar.l("@defaultAction");
        this.C = bVar.l("@DataProvider");
        this.F = l3.i.g(bVar.l("@emptyDataSetBackground"));
        this.G = bVar.l("@emptyDataSetBackgroundClass");
        this.H = bVar.l("@emptyDataSetText");
        this.I = bVar.l("@emptyDataSetTextClass");
        this.J = bVar.l("@rows");
        this.O = r2(bVar.l("@showSelector"));
        this.T = bVar.l("@defaultTable");
        this.U = bVar.l("@defaultSelectedItemLayout");
        this.N = bVar.a("@enableMultipleSelection");
        this.L = bVar.l("@selectionType");
        this.W = bVar.a("@inverseLoad");
        this.X = bVar.h("@pullToRefresh", false);
    }

    public Iterable O1() {
        if (c1() == null) {
            return new ArrayList();
        }
        if (!u3.g0.f34473r.i(this.D)) {
            return c1().r();
        }
        e3.h l10 = c1().l(this.D);
        if (l10 == null) {
            u3.g0.f34465j.d(String.format("Collection data item (%s) information was not found in specification of data source '%s'.", this.D, c1().getName()));
            return new ArrayList();
        }
        q3.c cVar = (q3.c) l10.a1(q3.c.class);
        if (cVar != null) {
            return cVar.getItems();
        }
        u3.g0.f34465j.d(String.format("Data item '%s' is not based on an SDT in specification of data source '%s'.", this.D, c1().getName()));
        return new ArrayList();
    }

    public String P1() {
        return this.D;
    }

    public e3.a Q1() {
        if (u3.g0.f34473r.i(this.E)) {
            return p1().o().f(this.E);
        }
        return null;
    }

    public g0 R1(boolean z10) {
        g0 Y1 = Y1(this.T, z10);
        if (Y1 == null) {
            return (g0) (getThemeClass() != null ? a2(z10) : Z1()).get(0);
        }
        return Y1;
    }

    public g0 S1(boolean z10) {
        if (this.U.equalsIgnoreCase(this.T)) {
            return null;
        }
        return Y1(this.U, z10);
    }

    public String T1() {
        return this.F;
    }

    public String U1() {
        return this.G;
    }

    public String V1() {
        return u3.g0.f34463h.d(this.H);
    }

    public String W1() {
        return this.I;
    }

    public List X1() {
        if (this.S == null) {
            this.S = N1(getThemeClass().f2());
        }
        return this.S;
    }

    public g0 Y1(String str, boolean z10) {
        if (!x3.v.d(str)) {
            return null;
        }
        if (getThemeClass() != null) {
            for (g0 g0Var : z10 ? d2() : X1()) {
                if (str.equalsIgnoreCase(g0Var.k("@layoutName"))) {
                    return g0Var;
                }
            }
            return null;
        }
        for (g0 g0Var2 : Z1()) {
            if (str.equalsIgnoreCase(g0Var2.k("@layoutName"))) {
                return g0Var2;
            }
        }
        return null;
    }

    public List Z1() {
        if (this.Q == null) {
            ArrayList arrayList = new ArrayList();
            for (w wVar : V0()) {
                if (wVar instanceof g0) {
                    arrayList.add((g0) wVar);
                }
            }
            this.Q = arrayList;
        }
        return this.Q;
    }

    public List a2(boolean z10) {
        return getThemeClass() != null ? z10 ? d2() : X1() : Z1();
    }

    @Override // k3.w
    public e3.b0 c1() {
        return u3.g0.f34473r.i(this.C) ? p1().o().j().l(this.C) : super.c1();
    }

    public List c2() {
        if (this.V == null) {
            this.V = new ArrayList();
            for (p pVar : p1().i()) {
                if (n2(pVar.G())) {
                    this.V.add(pVar);
                }
            }
        }
        return this.V;
    }

    public List d2() {
        if (this.R == null) {
            this.R = N1(getThemeClass().i2());
        }
        return this.R;
    }

    public int e2() {
        if (this.K == null) {
            this.K = Integer.valueOf(M1());
        }
        return this.K.intValue();
    }

    public String f2() {
        return new com.genexus.android.core.controls.b(this).d("@selectionFlag", "@selectionFlagFieldSpecifier");
    }

    public b g2() {
        if (this.M == null) {
            this.M = q2(this.L);
        }
        return this.M;
    }

    public c h2() {
        return this.O;
    }

    public boolean i2() {
        return W0() != null && "SDHorizontalGrid".equalsIgnoreCase(W0().N0());
    }

    public boolean j2() {
        j5.w e10;
        return (W0() == null || (e10 = j5.v.e(W0().N0())) == null || !e10.f29708e) ? false : true;
    }

    public boolean k2() {
        e3.b0 c12 = c1();
        if (c12 != null) {
            return c12.k().s();
        }
        return false;
    }

    public boolean l2() {
        return this.W;
    }

    public boolean m2() {
        return this.X;
    }

    public boolean o2() {
        return this.N && h2() != c.None;
    }

    @Override // k3.w
    public boolean w1() {
        if (this.P == null) {
            Boolean valueOf = Boolean.valueOf(super.w1());
            this.P = valueOf;
            if (valueOf.booleanValue() && p2()) {
                this.P = Boolean.FALSE;
            }
        }
        return this.P.booleanValue();
    }
}
