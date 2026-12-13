package U;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class a0 extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f6663c;

    public a0() {
        this.f6663c = L0.p.f();
    }

    @Override // U.e0
    public q0 b() {
        WindowInsets build;
        a();
        build = this.f6663c.build();
        q0 g2 = q0.g(null, build);
        g2.f6712a.p(this.f6674b);
        return g2;
    }

    @Override // U.e0
    public void d(L.c cVar) {
        this.f6663c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // U.e0
    public void e(L.c cVar) {
        this.f6663c.setStableInsets(cVar.d());
    }

    @Override // U.e0
    public void f(L.c cVar) {
        this.f6663c.setSystemGestureInsets(cVar.d());
    }

    @Override // U.e0
    public void g(L.c cVar) {
        this.f6663c.setSystemWindowInsets(cVar.d());
    }

    @Override // U.e0
    public void h(L.c cVar) {
        this.f6663c.setTappableElementInsets(cVar.d());
    }

    public a0(q0 q0Var) {
        super(q0Var);
        WindowInsets.Builder f9;
        WindowInsets f10 = q0Var.f();
        if (f10 != null) {
            f9 = L0.p.g(f10);
        } else {
            f9 = L0.p.f();
        }
        this.f6663c = f9;
    }
}
