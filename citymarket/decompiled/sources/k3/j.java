package k3;

/* loaded from: classes.dex */
public class j extends w {
    private int C;
    private int D;
    private int E;
    private float F;
    private float G;
    private int H;
    private int I;
    private float J;
    private float K;
    private float L;
    private float M;
    private float N;
    private float O;
    private Integer P;
    private int Q;
    private float R;
    private float S;
    private String T;
    private e3.u U;
    private e3.u V;
    private int W;
    private int X;
    private int Y;
    private int Z;

    public j(v vVar, w wVar) {
        super(vVar, wVar);
    }

    private static int V1(t3.b bVar, String str) {
        try {
            return u3.g0.f34458c.f(Integer.parseInt(bVar.l(str)));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private void X1(t3.b bVar) {
        int i10;
        int i11;
        t3.b c10 = bVar.c("CellBounds");
        if (c10 != null) {
            this.C = u3.g0.f34458c.f((int) Float.parseFloat(c10.l("@x")));
            this.D = u3.g0.f34458c.f((int) Float.parseFloat(c10.l("@y")));
            this.E = u3.g0.f34473r.t(c10.l("@z"), 0);
            this.H = u3.g0.f34458c.f((int) Float.parseFloat(c10.l("@width")));
            this.I = u3.g0.f34458c.f((int) Float.parseFloat(c10.l("@height")));
            this.F = Float.parseFloat(c10.l("@xRelative")) / 100.0f;
            this.G = Float.parseFloat(c10.l("@yRelative")) / 100.0f;
            this.K = Float.parseFloat(c10.l("@heightRelative")) / 100.0f;
            this.J = Float.parseFloat(c10.l("@widthRelative")) / 100.0f;
        } else {
            this.C = 0;
            this.D = 0;
            this.E = 0;
            this.F = 0.0f;
            this.G = 0.0f;
            this.H = 0;
            this.I = 0;
            this.K = 1.0f;
            this.J = 1.0f;
            this.Q = bVar.k("@flexOrder");
            this.R = Float.parseFloat(bVar.l("@flexGrow"));
            this.S = Float.parseFloat(bVar.l("@flexShrink"));
            this.T = bVar.l("@alignSelf");
            this.U = e3.u.a(bVar.l("@flexWidth"));
            this.V = e3.u.a(bVar.l("@flexHeight"));
            this.W = V1(bVar, "@minWidth");
            this.X = V1(bVar, "@minHeight");
            this.Y = V1(bVar, "@maxWidth");
            this.Z = V1(bVar, "@maxHeight");
            if (this.U == null && (i11 = this.W) == this.Y && i11 != -1) {
                this.U = e3.u.c(i11);
            }
            if (this.V == null && (i10 = this.X) == this.Z && i10 != -1) {
                this.V = e3.u.c(i10);
            }
        }
        s1().C.add(this);
    }

    void A(float f10, float f11) {
        this.L = (this.F * f10) + this.C;
        this.M = (this.G * f11) + this.D;
        float f12 = (this.J * f10) + this.H;
        this.N = f12;
        float f13 = (this.K * f11) + this.I;
        this.O = f13;
        if (f12 < 0.0f) {
            this.N = 0.0f;
        }
        if (f13 < 0.0f) {
            this.O = 0.0f;
        }
        for (Cloneable cloneable : V0()) {
            if (cloneable instanceof q) {
                ((q) cloneable).A(this.N, this.O);
            }
            if (cloneable instanceof n) {
                ((n) cloneable).A(this.N, this.O);
            }
            if (cloneable instanceof e0) {
                ((e0) cloneable).A(this.N, this.O);
            }
        }
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        X1(bVar);
    }

    public int M1() {
        return x3.h.d(this.M + this.O) - Q1();
    }

    public d0 N1() {
        return new d0(O1(), M1());
    }

    public int O1() {
        return x3.h.d(this.L + this.N) - P1();
    }

    public int P1() {
        return x3.h.d(this.L);
    }

    public int Q1() {
        return x3.h.d(this.M);
    }

    public w R1() {
        if (V0().size() != 0) {
            return (w) V0().get(0);
        }
        return null;
    }

    @Override // k3.w
    /* renamed from: S1, reason: merged with bridge method [inline-methods] */
    public c0 s1() {
        return (c0) super.s1();
    }

    public int T1() {
        if (this.P == null) {
            this.P = Integer.valueOf(s1().N1());
        }
        return this.P.intValue();
    }

    public int U1() {
        return y("@rowSpan");
    }

    public int W1() {
        return this.E;
    }
}
