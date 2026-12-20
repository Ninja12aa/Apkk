package k3;

/* loaded from: classes.dex */
public abstract class f extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private final d f30061g;

    /* renamed from: h, reason: collision with root package name */
    private final String f30062h;

    public f(d dVar, t3.b bVar) {
        this.f30061g = dVar;
        this.f30062h = bVar.l("@controlName");
        g0(bVar);
    }

    public String N0() {
        return this.f30062h;
    }

    protected d O0() {
        return this.f30061g;
    }

    public int P0() {
        String Q0 = Q0();
        if ("Low".equalsIgnoreCase(Q0)) {
            return 1;
        }
        if ("Normal".equalsIgnoreCase(Q0)) {
            return 2;
        }
        if ("High".equalsIgnoreCase(Q0)) {
            return 3;
        }
        u3.g0.f34465j.d(String.format("Unknown priority value (%s) in action bar item '%s'.", Q0, N0()));
        return 2;
    }

    protected String Q0() {
        return k("@priority");
    }

    public abstract int R0();

    public boolean S0() {
        return y0("@enabled", true);
    }

    public boolean T0() {
        return y0("@visible", true);
    }

    public abstract String getCaption();

    public abstract p3.j getThemeClass();
}
