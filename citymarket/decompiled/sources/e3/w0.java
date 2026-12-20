package e3;

/* loaded from: classes.dex */
public class w0 extends s {

    /* renamed from: o, reason: collision with root package name */
    private final v0 f27231o;

    public w0(v0 v0Var) {
        this.f27231o = v0Var;
    }

    public v0 R0() {
        return this.f27231o;
    }

    @Override // e3.c0
    public x0 g() {
        return this.f27231o.c();
    }

    @Override // e3.d0
    public String getName() {
        return String.format("%s.%s.%s", g().getName(), this.f27231o.getName(), "List");
    }
}
