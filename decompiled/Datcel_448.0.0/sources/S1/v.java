package S1;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public final class v extends u {
    @Override // S1.u
    public final void B(View view, int i9, int i10, int i11, int i12) {
        view.setLeftTopRightBottom(i9, i10, i11, i12);
    }

    @Override // S1.u
    public final void C(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // S1.u
    public final void D(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // s8.k
    public final float n(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // s8.k
    public final void s(View view, float f9) {
        view.setTransitionAlpha(f9);
    }

    @Override // S1.u, s8.k
    public final void t(View view, int i9) {
        view.setTransitionVisibility(i9);
    }
}
