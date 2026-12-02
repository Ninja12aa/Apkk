package e3;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static TypedValue a(Context context, int i6) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i6, boolean z6) {
        TypedValue a7 = a(context, i6);
        if (a7 != null && a7.type == 18) {
            if (a7.data != 0) {
                return true;
            }
            return false;
        }
        return z6;
    }

    public static int c(Context context, int i6, int i7) {
        TypedValue a7 = a(context, i6);
        if (a7 != null && a7.type == 16) {
            return a7.data;
        }
        return i7;
    }

    public static int d(Context context, int i6, String str) {
        return e(context, i6, str).data;
    }

    public static TypedValue e(Context context, int i6, String str) {
        TypedValue a7 = a(context, i6);
        if (a7 != null) {
            return a7;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i6)));
    }

    public static TypedValue f(View view, int i6) {
        return e(view.getContext(), i6, view.getClass().getCanonicalName());
    }
}
