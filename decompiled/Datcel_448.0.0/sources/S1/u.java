package S1;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class u extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public static boolean f6272t = true;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f6273u = true;

    /* renamed from: v, reason: collision with root package name */
    public static boolean f6274v = true;

    /* renamed from: w, reason: collision with root package name */
    public static boolean f6275w = true;

    public void B(View view, int i9, int i10, int i11, int i12) {
        if (f6274v) {
            try {
                view.setLeftTopRightBottom(i9, i10, i11, i12);
            } catch (NoSuchMethodError unused) {
                f6274v = false;
            }
        }
    }

    public void C(View view, Matrix matrix) {
        if (f6272t) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f6272t = false;
            }
        }
    }

    public void D(View view, Matrix matrix) {
        if (f6273u) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f6273u = false;
            }
        }
    }

    @Override // s8.k
    public void t(View view, int i9) {
        if (Build.VERSION.SDK_INT == 28) {
            super.t(view, i9);
        } else if (f6275w) {
            try {
                view.setTransitionVisibility(i9);
            } catch (NoSuchMethodError unused) {
                f6275w = false;
            }
        }
    }
}
