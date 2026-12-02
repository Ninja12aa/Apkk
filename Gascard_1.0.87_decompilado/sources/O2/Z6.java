package O2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Z6 {
    public static final void a(Canvas canvas, Paint paint, Rect rect, RectF rectF, Bitmap bitmap, int i6, int i7, int i8, int i9, float f2, float f6) {
        G5.i.f("destCanvas", canvas);
        G5.i.f("destPaint", paint);
        G5.i.f("tmpSrc", rect);
        G5.i.f("tmpDst", rectF);
        G5.i.f("sourceBitmap", bitmap);
        float f7 = (i6 - i8) * f2;
        float f8 = (i7 - i9) * f6;
        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        rectF.set(f7, f8, (bitmap.getWidth() * f2) + f7, (bitmap.getHeight() * f6) + f8);
        canvas.drawBitmap(bitmap, rect, rectF, paint);
    }
}
