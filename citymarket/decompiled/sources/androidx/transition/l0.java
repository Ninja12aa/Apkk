package androidx.transition;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
class l0 extends j0 {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f4735i = true;

    l0() {
    }

    @Override // androidx.transition.n0
    public void g(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i10);
        } else if (f4735i) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f4735i = false;
            }
        }
    }
}
