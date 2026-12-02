package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y extends W {

    /* renamed from: e, reason: collision with root package name */
    public final a0 f3771e;

    /* renamed from: f, reason: collision with root package name */
    public final Z f3772f;

    /* renamed from: g, reason: collision with root package name */
    public final C0591k f3773g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f3774h;

    public Y(a0 a0Var, Z z3, C0591k c0591k, Object obj) {
        this.f3771e = a0Var;
        this.f3772f = z3;
        this.f3773g = c0591k;
        this.f3774h = obj;
    }

    @Override // P5.W
    public final boolean k() {
        return false;
    }

    @Override // P5.W
    public final void l(Throwable th) {
        C0591k c0591k = this.f3773g;
        C0591k J6 = a0.J(c0591k);
        a0 a0Var = this.f3771e;
        Z z3 = this.f3772f;
        Object obj = this.f3774h;
        if (J6 == null || !a0Var.T(z3, J6, obj)) {
            z3.f3778a.e(new U5.i(2), 2);
            C0591k J7 = a0.J(c0591k);
            if (J7 != null && a0Var.T(z3, J7, obj)) {
                return;
            }
            a0Var.j(a0Var.v(z3, obj));
        }
    }
}
