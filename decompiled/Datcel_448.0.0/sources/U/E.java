package U;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class E {
    public static q0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        q0 g2 = q0.g(null, rootWindowInsets);
        m0 m0Var = g2.f6712a;
        m0Var.q(g2);
        m0Var.d(view.getRootView());
        return g2;
    }

    public static void b(View view, int i9, int i10) {
        view.setScrollIndicators(i9, i10);
    }
}
