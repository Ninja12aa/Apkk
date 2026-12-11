package e1;

import X2.AbstractC0257h4;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;

/* renamed from: e1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1282B extends AbstractC0257h4 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f8525d = true;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f8526e = true;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f8527f = true;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f8528g = true;

    @Override // X2.AbstractC0257h4
    public void c(View view, int i5) {
        if (Build.VERSION.SDK_INT == 28) {
            super.c(view, i5);
        } else if (f8528g) {
            try {
                view.setTransitionVisibility(i5);
            } catch (NoSuchMethodError unused) {
                f8528g = false;
            }
        }
    }

    public void d(View view, int i5, int i6, int i7, int i8) {
        if (f8527f) {
            try {
                view.setLeftTopRightBottom(i5, i6, i7, i8);
            } catch (NoSuchMethodError unused) {
                f8527f = false;
            }
        }
    }

    public void e(View view, Matrix matrix) {
        if (f8525d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f8525d = false;
            }
        }
    }

    public void f(View view, Matrix matrix) {
        if (f8526e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f8526e = false;
            }
        }
    }
}
