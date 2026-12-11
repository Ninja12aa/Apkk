package X2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class I2 {
    public static ByteBuffer a(ByteBuffer byteBuffer) {
        int i5;
        byteBuffer.rewind();
        int limit = byteBuffer.limit();
        int i6 = limit / 6;
        ByteBuffer allocate = ByteBuffer.allocate(limit);
        int i7 = 0;
        while (true) {
            i5 = i6 * 4;
            if (i7 >= i5) {
                break;
            }
            allocate.put(i7, byteBuffer.get(i7));
            i7++;
        }
        for (int i8 = 0; i8 < i6 + i6; i8++) {
            allocate.put(i5 + i8, byteBuffer.get((i8 / 2) + ((i8 % 2) * i6) + i5));
        }
        return allocate;
    }

    public static Bitmap b(Bitmap bitmap, int i5, int i6, int i7) {
        if (i5 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i6, i7);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i5);
        return Bitmap.createBitmap(bitmap, 0, 0, i6, i7, matrix, true);
    }

    public static byte[] c(byte[] bArr, int i5, int i6) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i5, i6, null);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, i5, i6), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (IOException e6) {
            Log.w("ImageConvertUtils", "Error closing ByteArrayOutputStream");
            throw new G3.a("Image conversion error from NV21 format", e6);
        }
    }
}
