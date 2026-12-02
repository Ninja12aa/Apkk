package O2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class W5 {
    public static Bitmap a(Bitmap bitmap, int i6) {
        if (bitmap != null) {
            switch (i6) {
                case 1:
                case 3:
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case 8:
                    break;
                case 2:
                case 4:
                case 5:
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i6 != 2) {
                        if (i6 != 7) {
                            if (i6 != 4) {
                                if (i6 != 5) {
                                    return bitmap;
                                }
                                matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                            } else {
                                matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                            }
                        } else {
                            matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                        }
                    } else {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (createBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return createBitmap;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i6);
                    return bitmap;
            }
        }
        return bitmap;
    }
}
