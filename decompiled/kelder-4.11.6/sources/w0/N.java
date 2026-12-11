package w0;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class N extends U {

    /* renamed from: e, reason: collision with root package name */
    public final WindowInsets.Builder f12301e;

    public N() {
        this.f12301e = M.b();
    }

    @Override // w0.U
    public g0 b() {
        WindowInsets build;
        a();
        build = this.f12301e.build();
        g0 c6 = g0.c(build, null);
        o0.b[] bVarArr = this.f12303b;
        d0 d0Var = c6.f12346a;
        d0Var.u(bVarArr);
        d0Var.t(null);
        d0Var.y(this.f12304c);
        d0Var.z(this.f12305d);
        return c6;
    }

    @Override // w0.U
    public void e(o0.b bVar) {
        this.f12301e.setMandatorySystemGestureInsets(bVar.d());
    }

    @Override // w0.U
    public void f(o0.b bVar) {
        this.f12301e.setStableInsets(bVar.d());
    }

    @Override // w0.U
    public void g(o0.b bVar) {
        this.f12301e.setSystemGestureInsets(bVar.d());
    }

    @Override // w0.U
    public void h(o0.b bVar) {
        this.f12301e.setSystemWindowInsets(bVar.d());
    }

    @Override // w0.U
    public void i(o0.b bVar) {
        this.f12301e.setTappableElementInsets(bVar.d());
    }

    public N(g0 g0Var) {
        super(g0Var);
        WindowInsets.Builder b2;
        WindowInsets b4 = g0Var.b();
        if (b4 != null) {
            b2 = M.c(b4);
        } else {
            b2 = M.b();
        }
        this.f12301e = b2;
    }
}
