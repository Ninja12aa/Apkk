package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class z extends y {
    @Override // androidx.transition.v, androidx.transition.a0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.x, androidx.transition.a0
    public void d(View view, int i6, int i7, int i8, int i9) {
        view.setLeftTopRightBottom(i6, i7, i8, i9);
    }

    @Override // androidx.transition.v, androidx.transition.a0
    public void e(View view, float f6) {
        view.setTransitionAlpha(f6);
    }

    @Override // androidx.transition.y, androidx.transition.a0
    public void f(View view, int i6) {
        view.setTransitionVisibility(i6);
    }

    @Override // androidx.transition.w, androidx.transition.a0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.w, androidx.transition.a0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
