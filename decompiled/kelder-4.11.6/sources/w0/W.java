package w0;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class W extends V {

    /* renamed from: r, reason: collision with root package name */
    public o0.b f12320r;

    public W(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var, windowInsets);
        this.f12320r = null;
    }

    @Override // w0.d0
    public g0 b() {
        return g0.c(this.f12311c.consumeStableInsets(), null);
    }

    @Override // w0.d0
    public g0 c() {
        return g0.c(this.f12311c.consumeSystemWindowInsets(), null);
    }

    @Override // w0.d0
    public final o0.b j() {
        if (this.f12320r == null) {
            WindowInsets windowInsets = this.f12311c;
            this.f12320r = o0.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f12320r;
    }

    @Override // w0.d0
    public boolean q() {
        return this.f12311c.isConsumed();
    }

    @Override // w0.d0
    public void w(o0.b bVar) {
        this.f12320r = bVar;
    }
}
