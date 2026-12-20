package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class m0 extends l0 {
    m0() {
    }

    @Override // androidx.transition.e0, androidx.transition.n0
    public float c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // androidx.transition.j0, androidx.transition.n0
    public void e(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.transition.e0, androidx.transition.n0
    public void f(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // androidx.transition.l0, androidx.transition.n0
    public void g(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // androidx.transition.h0, androidx.transition.n0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.h0, androidx.transition.n0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
