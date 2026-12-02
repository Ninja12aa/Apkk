package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class w extends v {

    /* renamed from: d, reason: collision with root package name */
    private static boolean f4663d = true;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f4664e = true;

    @Override // androidx.transition.a0
    public void g(View view, Matrix matrix) {
        if (f4663d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f4663d = false;
            }
        }
    }

    @Override // androidx.transition.a0
    public void h(View view, Matrix matrix) {
        if (f4664e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f4664e = false;
            }
        }
    }
}
