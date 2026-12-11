package w0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import mx.kelder.R;

/* renamed from: w0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1813B {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static g0 b(View view, g0 g0Var, Rect rect) {
        WindowInsets b2 = g0Var.b();
        if (b2 != null) {
            return g0.c(view.computeSystemWindowInsets(b2, rect), view);
        }
        rect.setEmpty();
        return g0Var;
    }

    public static void c(View view, InterfaceC1831p interfaceC1831p) {
        ViewOnApplyWindowInsetsListenerC1812A viewOnApplyWindowInsetsListenerC1812A = interfaceC1831p != null ? new ViewOnApplyWindowInsetsListenerC1812A(view, interfaceC1831p) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, viewOnApplyWindowInsetsListenerC1812A);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (viewOnApplyWindowInsetsListenerC1812A != null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC1812A);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
