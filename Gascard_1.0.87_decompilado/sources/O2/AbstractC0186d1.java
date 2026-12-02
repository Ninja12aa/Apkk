package O2;

import B.InterfaceC0019j0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0186d1 {
    public static Bitmap a(InterfaceC0019j0 interfaceC0019j0) {
        int format = interfaceC0019j0.getFormat();
        if (format != 1) {
            if (format != 35) {
                if (format != 256 && format != 4101) {
                    throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0019j0.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
                }
                int format2 = interfaceC0019j0.getFormat();
                if (format2 != 256 && format2 != 4101) {
                    throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0019j0.getFormat());
                }
                ByteBuffer z3 = interfaceC0019j0.g()[0].z();
                int capacity = z3.capacity();
                byte[] bArr = new byte[capacity];
                z3.rewind();
                z3.get(bArr);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, capacity, null);
                if (decodeByteArray != null) {
                    return decodeByteArray;
                }
                throw new UnsupportedOperationException("Decode jpeg byte array failed");
            }
            return ImageProcessingUtil.b(interfaceC0019j0);
        }
        Bitmap createBitmap = Bitmap.createBitmap(interfaceC0019j0.getWidth(), interfaceC0019j0.getHeight(), Bitmap.Config.ARGB_8888);
        interfaceC0019j0.g()[0].z().rewind();
        ImageProcessingUtil.d(createBitmap, interfaceC0019j0.g()[0].z(), interfaceC0019j0.g()[0].q());
        return createBitmap;
    }
}
