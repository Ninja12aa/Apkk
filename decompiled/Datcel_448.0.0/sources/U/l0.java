package U;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class l0 extends k0 {

    /* renamed from: s, reason: collision with root package name */
    public static final q0 f6704s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f6704s = q0.g(null, windowInsets);
    }

    public l0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
    }

    @Override // U.j0, U.f0, U.m0
    public L.c f(int i9) {
        Insets insets;
        insets = this.f6679c.getInsets(p0.a(i9));
        return L.c.c(insets);
    }

    @Override // U.j0, U.f0, U.m0
    public boolean o(int i9) {
        boolean isVisible;
        isVisible = this.f6679c.isVisible(p0.a(i9));
        return isVisible;
    }
}
