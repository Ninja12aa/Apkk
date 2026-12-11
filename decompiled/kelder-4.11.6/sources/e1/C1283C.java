package e1;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: e1.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1283C extends C1282B {
    @Override // X2.AbstractC0257h4
    public final float a(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // X2.AbstractC0257h4
    public final void b(View view, float f6) {
        view.setTransitionAlpha(f6);
    }

    @Override // e1.C1282B, X2.AbstractC0257h4
    public final void c(View view, int i5) {
        view.setTransitionVisibility(i5);
    }

    @Override // e1.C1282B
    public final void d(View view, int i5, int i6, int i7, int i8) {
        view.setLeftTopRightBottom(i5, i6, i7, i8);
    }

    @Override // e1.C1282B
    public final void e(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // e1.C1282B
    public final void f(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
