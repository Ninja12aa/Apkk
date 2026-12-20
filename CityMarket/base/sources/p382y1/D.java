package p382y1;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: classes.dex */
public class D extends C {
    @Override // p382y1.C, p382y1.E
    public final void a(int i10, @NonNull View view) {
        view.setTransitionVisibility(i10);
    }

    @Override // p382y1.z
    public final float b(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    @Override // p382y1.z
    public final void c(@NonNull View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // p382y1.A
    public final void d(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p382y1.A
    public final void e(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // p382y1.B
    public final void f(@NonNull View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }
}
