package U;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class g0 extends f0 {

    /* renamed from: n, reason: collision with root package name */
    public L.c f6693n;

    public g0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
        this.f6693n = null;
    }

    @Override // U.m0
    public q0 b() {
        return q0.g(null, this.f6679c.consumeStableInsets());
    }

    @Override // U.m0
    public q0 c() {
        return q0.g(null, this.f6679c.consumeSystemWindowInsets());
    }

    @Override // U.m0
    public final L.c h() {
        if (this.f6693n == null) {
            WindowInsets windowInsets = this.f6679c;
            this.f6693n = L.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f6693n;
    }

    @Override // U.m0
    public boolean m() {
        return this.f6679c.isConsumed();
    }

    @Override // U.m0
    public void r(L.c cVar) {
        this.f6693n = cVar;
    }
}
