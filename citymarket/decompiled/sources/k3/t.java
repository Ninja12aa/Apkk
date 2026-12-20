package k3;

/* loaded from: classes.dex */
public class t extends w implements p {
    private e3.a C;
    private Integer D;
    private Integer E;

    public t(v vVar, w wVar) {
        super(vVar, wVar);
    }

    @Override // k3.w
    public boolean A1() {
        return u.j(this);
    }

    @Override // k3.p
    public e3.a G() {
        if (this.C == null && p1() != null && p1().o() != null) {
            String c02 = c0();
            e3.a f10 = p1().o().f(c02);
            this.C = f10;
            if (f10 == null) {
                u3.g0.f34465j.d(String.format("Action '%s', used in layout, is not present in definition of '%s'.", c02, p1().o().getName()));
            }
        }
        return this.C;
    }

    @Override // k3.p
    public String H() {
        return u.d(this);
    }

    @Override // k3.p
    public String I() {
        return u.c(this);
    }

    public int M1() {
        if (this.E == null) {
            this.E = Integer.valueOf(u3.g0.f34458c.f(y("@height")));
        }
        return this.E.intValue();
    }

    public int N1() {
        return u.f(this);
    }

    public int O1() {
        if (this.D == null) {
            this.D = Integer.valueOf(u3.g0.f34458c.f(y("@width")));
        }
        return this.D.intValue();
    }

    @Override // k3.p
    public String c0() {
        return k("@actionElement");
    }

    @Override // k3.w
    public String getCaption() {
        return u.b(this);
    }

    @Override // k3.w
    public p3.j getThemeClass() {
        return u.h(this);
    }

    @Override // k3.p
    public String k0() {
        return u.e(this);
    }

    @Override // k3.w
    public boolean y1() {
        return u.i(this);
    }
}
