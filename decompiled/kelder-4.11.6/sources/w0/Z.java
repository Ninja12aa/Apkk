package w0;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class Z extends Y {

    /* renamed from: v, reason: collision with root package name */
    public static final g0 f12324v;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f12324v = g0.c(windowInsets, null);
    }

    public Z(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var, windowInsets);
    }

    @Override // w0.V
    public o0.b F(int i5) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f12311c.getInsetsIgnoringVisibility(e0.a(i5));
        return o0.b.c(insetsIgnoringVisibility);
    }

    @Override // w0.V, w0.d0
    public o0.b h(int i5) {
        Insets insets;
        insets = this.f12311c.getInsets(e0.a(i5));
        return o0.b.c(insets);
    }

    @Override // w0.V, w0.d0
    public boolean s(int i5) {
        boolean isVisible;
        isVisible = this.f12311c.isVisible(e0.a(i5));
        return isVisible;
    }

    @Override // w0.V, w0.d0
    public final void d(View view) {
    }
}
