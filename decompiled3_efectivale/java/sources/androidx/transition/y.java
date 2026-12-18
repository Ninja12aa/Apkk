package androidx.transition;

import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class y extends x {

    /* renamed from: g, reason: collision with root package name */
    private static boolean f4666g = true;

    @Override // androidx.transition.a0
    public void f(View view, int i6) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i6);
        } else if (f4666g) {
            try {
                view.setTransitionVisibility(i6);
            } catch (NoSuchMethodError unused) {
                f4666g = false;
            }
        }
    }
}
