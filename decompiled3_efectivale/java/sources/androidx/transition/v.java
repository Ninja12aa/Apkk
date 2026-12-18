package androidx.transition;

import android.view.View;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class v extends a0 {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f4662c = true;

    @Override // androidx.transition.a0
    public float b(View view) {
        if (f4662c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f4662c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.a0
    public void e(View view, float f6) {
        if (f4662c) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                f4662c = false;
            }
        }
        view.setAlpha(f6);
    }

    @Override // androidx.transition.a0
    public void a(View view) {
    }

    @Override // androidx.transition.a0
    public void c(View view) {
    }
}
