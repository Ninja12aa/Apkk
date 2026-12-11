package c5;

/* loaded from: classes.dex */
public final class a0 extends Y {

    /* renamed from: W, reason: collision with root package name */
    public final c0 f6589W;

    /* renamed from: X, reason: collision with root package name */
    public final b0 f6590X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0758l f6591Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Object f6592Z;

    public a0(c0 c0Var, b0 b0Var, C0758l c0758l, Object obj) {
        this.f6589W = c0Var;
        this.f6590X = b0Var;
        this.f6591Y = c0758l;
        this.f6592Z = obj;
    }

    @Override // c5.Y
    public final boolean j() {
        return false;
    }

    @Override // c5.Y
    public final void k(Throwable th) {
        C0758l c0758l = this.f6591Y;
        c0 c0Var = this.f6589W;
        c0Var.getClass();
        C0758l J5 = c0.J(c0758l);
        b0 b0Var = this.f6590X;
        Object obj = this.f6592Z;
        if (J5 == null || !c0Var.S(b0Var, J5, obj)) {
            b0Var.f6597S.d(new h5.i(2), 2);
            C0758l J6 = c0.J(c0758l);
            if (J6 == null || !c0Var.S(b0Var, J6, obj)) {
                c0Var.j(c0Var.y(b0Var, obj));
            }
        }
    }
}
