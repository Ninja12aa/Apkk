package me.relex.circleindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SnackbarBehavior extends CoordinatorLayout.b {
    public SnackbarBehavior() {
    }

    private float E(CoordinatorLayout coordinatorLayout, BaseCircleIndicator baseCircleIndicator) {
        List s6 = coordinatorLayout.s(baseCircleIndicator);
        int size = s6.size();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) s6.get(i6);
            if ((view instanceof Snackbar$SnackbarLayout) && coordinatorLayout.g(baseCircleIndicator, view)) {
                f6 = Math.min(f6, view.getTranslationY() - view.getHeight());
            }
        }
        return f6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean e(CoordinatorLayout coordinatorLayout, BaseCircleIndicator baseCircleIndicator, View view) {
        return view instanceof Snackbar$SnackbarLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean h(CoordinatorLayout coordinatorLayout, BaseCircleIndicator baseCircleIndicator, View view) {
        baseCircleIndicator.setTranslationY(E(coordinatorLayout, baseCircleIndicator));
        return true;
    }

    public SnackbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
