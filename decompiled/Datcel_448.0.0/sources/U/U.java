package U;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.linn.datcel.R;
import java.util.List;
import n0.C1002a;

/* loaded from: classes.dex */
public final class U extends X {

    /* renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f6642e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    public static final C1002a f6643f = new C1002a();

    /* renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f6644g = new DecelerateInterpolator(1.5f);

    /* renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f6645h = new AccelerateInterpolator(1.5f);

    public static void e(View view) {
        J5.v j9 = j(view);
        if (j9 != null) {
            ((View) j9.f3957d).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                e(viewGroup.getChildAt(i9));
            }
        }
    }

    public static void f(View view, q0 q0Var, boolean z8) {
        J5.v j9 = j(view);
        if (j9 != null) {
            j9.f3956c = q0Var;
            if (!z8) {
                View view2 = (View) j9.f3957d;
                int[] iArr = (int[]) j9.f3958e;
                view2.getLocationOnScreen(iArr);
                z8 = true;
                j9.f3954a = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                f(viewGroup.getChildAt(i9), q0Var, z8);
            }
        }
    }

    public static void g(View view, q0 q0Var, List list) {
        J5.v j9 = j(view);
        if (j9 != null) {
            j9.e(q0Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                g(viewGroup.getChildAt(i9), q0Var, list);
            }
        }
    }

    public static void h(View view, R2.C c3) {
        J5.v j9 = j(view);
        if (j9 != null) {
            View view2 = (View) j9.f3957d;
            int[] iArr = (int[]) j9.f3958e;
            view2.getLocationOnScreen(iArr);
            int i9 = j9.f3954a - iArr[1];
            j9.f3955b = i9;
            view2.setTranslationY(i9);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                h(viewGroup.getChildAt(i10), c3);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static J5.v j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof T) {
            return ((T) tag).f6640a;
        }
        return null;
    }
}
