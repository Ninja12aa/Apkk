package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class h0 extends e0 {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f4729f = true;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f4730g = true;

    h0() {
    }

    @Override // androidx.transition.n0
    public void h(View view, Matrix matrix) {
        if (f4729f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f4729f = false;
            }
        }
    }

    @Override // androidx.transition.n0
    public void i(View view, Matrix matrix) {
        if (f4730g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f4730g = false;
            }
        }
    }
}
