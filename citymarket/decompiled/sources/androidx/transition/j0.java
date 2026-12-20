package androidx.transition;

import android.view.View;

/* loaded from: classes.dex */
class j0 extends h0 {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f4733h = true;

    j0() {
    }

    @Override // androidx.transition.n0
    public void e(View view, int i10, int i11, int i12, int i13) {
        if (f4733h) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f4733h = false;
            }
        }
    }
}
