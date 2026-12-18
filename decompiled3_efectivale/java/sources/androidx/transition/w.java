package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
