package androidx.transition;

import android.view.View;

/* loaded from: classes.dex */
abstract class e0 extends n0 {

    /* renamed from: e, reason: collision with root package name */
    private static boolean f4725e = true;

    e0() {
    }

    @Override // androidx.transition.n0
    public void a(View view) {
    }

    @Override // androidx.transition.n0
    public float c(View view) {
        float transitionAlpha;
        if (f4725e) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f4725e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.n0
    public void d(View view) {
    }

    @Override // androidx.transition.n0
    public void f(View view, float f10) {
        if (f4725e) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f4725e = false;
            }
        }
        view.setAlpha(f10);
    }
}
