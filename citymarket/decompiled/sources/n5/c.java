package n5;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public abstract class c {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        r3 = r5 / r3;
        r4 = b(r4, r6, r3, r8 & 112);
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if ((r3 * r6) > (r5 * r4)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if ((r3 * r6) < (r5 * r4)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r6 = r6 / r4;
        r4 = 0.0f;
        r0 = b(r3, r5, r6, r8 & 7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(float f10, float f11, float f12, float f13, f3.f fVar, int i10, Matrix matrix) {
        int i11;
        float f14;
        float f15 = 0.0f;
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Invalid srcWidth or srcHeight");
        }
        matrix.reset();
        if (fVar != f3.f.FIT) {
            if (fVar == f3.f.FILL) {
                matrix.setScale(f12 / f10, f13 / f11);
                return;
            }
            if (fVar != f3.f.FILL_KEEPING_ASPECT) {
                if (fVar != f3.f.NO_SCALE) {
                    throw new IllegalStateException("Invalid value for scaleType at this point: " + String.valueOf(fVar));
                }
                float b10 = b(f10, f12, 1.0f, i10 & 7);
                float b11 = b(f11, f13, 1.0f, i10 & 112);
                i11 = (int) (b10 + 0.5f);
                matrix.postTranslate(i11, (int) (b11 + 0.5f));
            }
        }
        matrix.setScale(f14, f14);
        i11 = (int) (f15 + 0.5f);
        matrix.postTranslate(i11, (int) (b11 + 0.5f));
    }

    private static float b(float f10, float f11, float f12, int i10) {
        if (i10 != 1) {
            if (i10 == 3) {
                return 0.0f;
            }
            if (i10 != 5) {
                if (i10 != 16) {
                    if (i10 == 48) {
                        return 0.0f;
                    }
                    if (i10 != 80) {
                        throw new IllegalArgumentException("Invalid alignment value: " + String.valueOf(i10));
                    }
                }
            }
            return f11 - (f10 * f12);
        }
        return (f11 - (f10 * f12)) * 0.5f;
    }

    public static Bitmap c(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth == -1) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight != -1 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static Bitmap d(Resources resources, Bitmap bitmap, int i10, int i11, f3.f fVar) {
        if (i10 == bitmap.getWidth() && i11 == bitmap.getHeight()) {
            return bitmap;
        }
        if (fVar == f3.f.FILL) {
            return Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        }
        if (fVar == f3.f.FIT || fVar == f3.f.FILL_KEEPING_ASPECT || fVar == f3.f.NO_SCALE) {
            Matrix matrix = new Matrix();
            a(bitmap.getWidth(), bitmap.getHeight(), i10, i11, fVar, 17, matrix);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        if (fVar != f3.f.TILE) {
            throw new IllegalArgumentException("Unknown ImageScaleType value: " + String.valueOf(fVar));
        }
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        bitmapDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        bitmapDrawable.draw(canvas);
        return createBitmap;
    }
}
