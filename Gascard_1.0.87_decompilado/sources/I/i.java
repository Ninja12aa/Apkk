package I;

import B.AbstractC0025m0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final RectF f1448a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    public static Matrix a(RectF rectF, RectF rectF2, int i6, boolean z3) {
        Matrix matrix = new Matrix();
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        RectF rectF3 = f1448a;
        matrix.setRectToRect(rectF, rectF3, scaleToFit);
        matrix.postRotate(i6);
        if (z3) {
            matrix.postScale(-1.0f, 1.0f);
        }
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(rectF3, rectF2, scaleToFit);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public static int b(Matrix matrix) {
        matrix.getValues(new float[9]);
        return i((int) Math.round(Math.atan2(r0[3], r0[0]) * 57.29577951308232d));
    }

    public static boolean c(int i6) {
        if (i6 != 90 && i6 != 270) {
            if (i6 != 0 && i6 != 180) {
                throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Invalid rotation degrees: "));
            }
            return false;
        }
        return true;
    }

    public static boolean d(Size size, Size size2) {
        float width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
        float width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        float width3 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
        if (width >= (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f) && width3 >= width2) {
            return true;
        }
        return false;
    }

    public static boolean e(Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        float f2 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = (f6 * f8) + (f2 * f7);
        float f10 = (f2 * f8) - (f6 * f7);
        double sqrt = Math.sqrt((f6 * f6) + (f2 * f2)) * Math.sqrt((f8 * f8) + (f7 * f7));
        if (((float) Math.toDegrees(Math.atan2(f10 / sqrt, f9 / sqrt))) <= 0.0f) {
            return false;
        }
        return true;
    }

    public static Size f(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    public static Size g(Size size, int i6) {
        boolean z3;
        if (i6 % 90 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("Invalid rotation degrees: " + i6, z3);
        if (c(i(i6))) {
            return new Size(size.getHeight(), size.getWidth());
        }
        return size;
    }

    public static RectF h(Size size) {
        float f2 = 0;
        return new RectF(f2, f2, size.getWidth(), size.getHeight());
    }

    public static int i(int i6) {
        return ((i6 % 360) + 360) % 360;
    }
}
