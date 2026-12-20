package k3;

/* loaded from: classes.dex */
public class f0 extends w {
    private String C;
    private String D;
    private String E;
    private String F;
    private int G;
    private String H;

    public f0(v vVar, w wVar) {
        super(vVar, wVar);
        if (!(wVar instanceof e0)) {
            throw new IllegalArgumentException("Tab item cannot be created outside of a tab control.");
        }
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        this.C = bVar.l("@itemControlName");
        this.D = bVar.l("@caption");
        this.E = l3.i.g(bVar.l("@image"));
        this.F = l3.i.g(bVar.l("@unselectedImage"));
        this.G = f3.a.b(bVar.l("@imagePosition"), 8388611);
        this.H = bVar.l("@selClass");
    }

    public int M1() {
        return this.G;
    }

    public String N1() {
        return this.F;
    }

    @Override // k3.w
    /* renamed from: O1, reason: merged with bridge method [inline-methods] */
    public e0 s1() {
        return (e0) super.s1();
    }

    public p3.j P1() {
        return u3.g0.f34475t.i(this.H);
    }

    public g0 Q1() {
        return (g0) V0().get(0);
    }

    public p3.j R1() {
        return super.getThemeClass();
    }

    @Override // k3.w
    public String getCaption() {
        return u3.g0.f34463h.d(this.D);
    }

    @Override // k3.w
    public String getName() {
        return this.C;
    }

    public String k0() {
        return this.E;
    }
}
