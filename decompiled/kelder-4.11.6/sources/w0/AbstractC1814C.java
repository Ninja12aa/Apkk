package w0;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: w0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1814C {
    public static g0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        g0 c6 = g0.c(rootWindowInsets, null);
        d0 d0Var = c6.f12346a;
        d0Var.v(c6);
        View rootView = view.getRootView();
        d0Var.d(rootView);
        d0Var.n(rootView);
        d0Var.o();
        return c6;
    }
}
