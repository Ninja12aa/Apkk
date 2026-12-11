package F;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final RectF f1472a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    public static Matrix a(RectF rectF, RectF rectF2, int i5, boolean z2) {
        Matrix matrix = new Matrix();
        RectF rectF3 = f1472a;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix.setRectToRect(rectF, rectF3, scaleToFit);
        matrix.postRotate(i5);
        if (z2) {
            matrix.postScale(-1.0f, 1.0f);
        }
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(rectF3, rectF2, scaleToFit);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public static boolean b(Rect rect, Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    public static boolean c(int i5) {
        if (i5 == 90 || i5 == 270) {
            return true;
        }
        if (i5 == 0 || i5 == 180) {
            return false;
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Invalid rotation degrees: "));
    }

    public static boolean d(Size size, Size size2) {
        return (((float) size.getWidth()) + 1.0f) / (((float) size.getHeight()) - 1.0f) >= (((float) size2.getWidth()) - 1.0f) / (((float) size2.getHeight()) + 1.0f) && (((float) size2.getWidth()) + 1.0f) / (((float) size2.getHeight()) - 1.0f) >= (((float) size.getWidth()) - 1.0f) / (((float) size.getHeight()) + 1.0f);
    }

    public static Size e(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    public static String f(Rect rect) {
        Locale locale = Locale.US;
        return rect + "(" + rect.width() + "x" + rect.height() + ")";
    }

    public static Size g(Size size, int i5) {
        v0.e.b(i5 % 90 == 0, "Invalid rotation degrees: " + i5);
        return c(h(i5)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static int h(int i5) {
        return ((i5 % 360) + 360) % 360;
    }
}
