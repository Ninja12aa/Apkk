package U;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class j0 extends i0 {

    /* renamed from: r, reason: collision with root package name */
    public static final q0 f6698r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f6698r = q0.g(null, windowInsets);
    }

    public j0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
    }

    @Override // U.f0, U.m0
    public L.c f(int i9) {
        Insets insets;
        insets = this.f6679c.getInsets(o0.a(i9));
        return L.c.c(insets);
    }

    @Override // U.f0, U.m0
    public boolean o(int i9) {
        boolean isVisible;
        isVisible = this.f6679c.isVisible(o0.a(i9));
        return isVisible;
    }

    @Override // U.f0, U.m0
    public final void d(View view) {
    }
}
