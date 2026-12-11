package X2;

import D.C0091l;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X2.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0356y2 {
    public static HashMap a(Rect rect, boolean z2, Rational rational, int i5, HashMap hashMap) {
        RectF rectF;
        boolean z6 = false;
        v0.e.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF2 = new RectF(rect);
        HashMap hashMap2 = new HashMap();
        RectF rectF3 = new RectF(rect);
        for (Map.Entry entry : hashMap.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF4 = new RectF(0.0f, 0.0f, ((C0091l) entry.getValue()).f1131a.getWidth(), ((C0091l) entry.getValue()).f1131a.getHeight());
            matrix.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            hashMap2.put((B.G0) entry.getKey(), matrix);
            RectF rectF5 = new RectF();
            matrix.mapRect(rectF5, rectF4);
            rectF3.intersect(rectF5);
        }
        Rational b2 = D2.b(i5, rational);
        Matrix matrix2 = new Matrix();
        RectF rectF6 = new RectF(0.0f, 0.0f, b2.getNumerator(), b2.getDenominator());
        matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.CENTER);
        RectF rectF7 = new RectF();
        matrix2.mapRect(rectF7, rectF6);
        boolean z7 = i5 == 0 && !z2;
        boolean z8 = i5 == 90 && z2;
        if (!z7 && !z8) {
            boolean z9 = i5 == 0 && z2;
            boolean z10 = i5 == 270 && !z2;
            if (z9 || z10) {
                float centerX = rectF3.centerX();
                float f6 = centerX + centerX;
                rectF = new RectF(f6 - rectF7.right, rectF7.top, f6 - rectF7.left, rectF7.bottom);
            } else {
                boolean z11 = i5 == 90 && !z2;
                boolean z12 = i5 == 180 && z2;
                if (z11 || z12) {
                    float centerY = rectF3.centerY();
                    float f7 = centerY + centerY;
                    rectF = new RectF(rectF7.left, f7 - rectF7.bottom, rectF7.right, f7 - rectF7.top);
                } else {
                    boolean z13 = i5 == 180 && !z2;
                    if (i5 == 270 && z2) {
                        z6 = true;
                    }
                    if (!z13 && !z6) {
                        throw new IllegalArgumentException("Invalid argument: mirrored " + z2 + " rotation " + i5);
                    }
                    float centerY2 = rectF3.centerY();
                    float f8 = centerY2 + centerY2;
                    RectF rectF8 = new RectF(rectF7.left, f8 - rectF7.bottom, rectF7.right, f8 - rectF7.top);
                    float centerX2 = rectF3.centerX();
                    float f9 = centerX2 + centerX2;
                    rectF7 = new RectF(f9 - rectF8.right, rectF8.top, f9 - rectF8.left, rectF8.bottom);
                }
            }
            rectF7 = rectF;
        }
        HashMap hashMap3 = new HashMap();
        RectF rectF9 = new RectF();
        Matrix matrix3 = new Matrix();
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix3);
            matrix3.mapRect(rectF9, rectF7);
            Rect rect2 = new Rect();
            rectF9.round(rect2);
            hashMap3.put((B.G0) entry2.getKey(), rect2);
        }
        return hashMap3;
    }
}
