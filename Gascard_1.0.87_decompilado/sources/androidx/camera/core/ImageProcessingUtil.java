package androidx.camera.core;

import B.C0009e0;
import B.C0013g0;
import B.EnumC0015h0;
import B.InterfaceC0019j0;
import B.W;
import E1.x;
import H.InterfaceC0080i0;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {

    /* renamed from: a, reason: collision with root package name */
    public static int f5776a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(InterfaceC0019j0 interfaceC0019j0) {
        EnumC0015h0 enumC0015h0;
        if (!f(interfaceC0019j0)) {
            x.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = interfaceC0019j0.getWidth();
        int height = interfaceC0019j0.getHeight();
        int q6 = interfaceC0019j0.g()[0].q();
        int q7 = interfaceC0019j0.g()[1].q();
        int q8 = interfaceC0019j0.g()[2].q();
        int t6 = interfaceC0019j0.g()[0].t();
        int t7 = interfaceC0019j0.g()[1].t();
        if (nativeShiftPixel(interfaceC0019j0.g()[0].z(), q6, interfaceC0019j0.g()[1].z(), q7, interfaceC0019j0.g()[2].z(), q8, t6, t7, width, height, t6, t7, t7) != 0) {
            enumC0015h0 = EnumC0015h0.ERROR_CONVERSION;
        } else {
            enumC0015h0 = EnumC0015h0.SUCCESS;
        }
        if (enumC0015h0 == EnumC0015h0.ERROR_CONVERSION) {
            x.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static Bitmap b(InterfaceC0019j0 interfaceC0019j0) {
        if (interfaceC0019j0.getFormat() == 35) {
            int width = interfaceC0019j0.getWidth();
            int height = interfaceC0019j0.getHeight();
            int q6 = interfaceC0019j0.g()[0].q();
            int q7 = interfaceC0019j0.g()[1].q();
            int q8 = interfaceC0019j0.g()[2].q();
            int t6 = interfaceC0019j0.g()[0].t();
            int t7 = interfaceC0019j0.g()[1].t();
            Bitmap createBitmap = Bitmap.createBitmap(interfaceC0019j0.getWidth(), interfaceC0019j0.getHeight(), Bitmap.Config.ARGB_8888);
            if (nativeConvertAndroid420ToBitmap(interfaceC0019j0.g()[0].z(), q6, interfaceC0019j0.g()[1].z(), q7, interfaceC0019j0.g()[2].z(), q8, t6, t7, createBitmap, createBitmap.getRowBytes(), width, height) == 0) {
                return createBitmap;
            }
            throw new UnsupportedOperationException("YUV to RGB conversion failed");
        }
        throw new IllegalArgumentException("Input image format must be YUV_420_888");
    }

    public static W c(InterfaceC0019j0 interfaceC0019j0, InterfaceC0080i0 interfaceC0080i0, ByteBuffer byteBuffer, int i6, boolean z3) {
        int i7;
        int i8;
        int i9;
        EnumC0015h0 enumC0015h0;
        if (!f(interfaceC0019j0)) {
            x.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!e(i6)) {
            x.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = interfaceC0080i0.getSurface();
        int width = interfaceC0019j0.getWidth();
        int height = interfaceC0019j0.getHeight();
        int q6 = interfaceC0019j0.g()[0].q();
        int q7 = interfaceC0019j0.g()[1].q();
        int q8 = interfaceC0019j0.g()[2].q();
        int t6 = interfaceC0019j0.g()[0].t();
        int t7 = interfaceC0019j0.g()[1].t();
        if (z3) {
            i7 = t6;
        } else {
            i7 = 0;
        }
        if (z3) {
            i8 = t7;
        } else {
            i8 = 0;
        }
        if (z3) {
            i9 = t7;
        } else {
            i9 = 0;
        }
        if (nativeConvertAndroid420ToABGR(interfaceC0019j0.g()[0].z(), q6, interfaceC0019j0.g()[1].z(), q7, interfaceC0019j0.g()[2].z(), q8, t6, t7, surface, byteBuffer, width, height, i7, i8, i9, i6) != 0) {
            enumC0015h0 = EnumC0015h0.ERROR_CONVERSION;
        } else {
            enumC0015h0 = EnumC0015h0.SUCCESS;
        }
        if (enumC0015h0 == EnumC0015h0.ERROR_CONVERSION) {
            x.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            x.a("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - currentTimeMillis) + "], image count: " + f5776a);
            f5776a = f5776a + 1;
        }
        InterfaceC0019j0 acquireLatestImage = interfaceC0080i0.acquireLatestImage();
        if (acquireLatestImage == null) {
            x.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        W w6 = new W(acquireLatestImage);
        w6.a(new C0009e0(acquireLatestImage, interfaceC0019j0, 0));
        return w6;
    }

    public static void d(Bitmap bitmap, ByteBuffer byteBuffer, int i6) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i6, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean e(int i6) {
        if (i6 != 0 && i6 != 90 && i6 != 180 && i6 != 270) {
            return false;
        }
        return true;
    }

    public static boolean f(InterfaceC0019j0 interfaceC0019j0) {
        if (interfaceC0019j0.getFormat() == 35 && interfaceC0019j0.g().length == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W g(InterfaceC0019j0 interfaceC0019j0, InterfaceC0080i0 interfaceC0080i0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i6) {
        W w6;
        EnumC0015h0 enumC0015h0;
        if (!f(interfaceC0019j0)) {
            x.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!e(i6)) {
            x.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        EnumC0015h0 enumC0015h02 = EnumC0015h0.ERROR_CONVERSION;
        if (i6 > 0) {
            int width = interfaceC0019j0.getWidth();
            int height = interfaceC0019j0.getHeight();
            int q6 = interfaceC0019j0.g()[0].q();
            int q7 = interfaceC0019j0.g()[1].q();
            int q8 = interfaceC0019j0.g()[2].q();
            int t6 = interfaceC0019j0.g()[1].t();
            Image dequeueInputImage = imageWriter.dequeueInputImage();
            if (dequeueInputImage != null) {
                w6 = null;
                if (nativeRotateYUV(interfaceC0019j0.g()[0].z(), q6, interfaceC0019j0.g()[1].z(), q7, interfaceC0019j0.g()[2].z(), q8, t6, dequeueInputImage.getPlanes()[0].getBuffer(), dequeueInputImage.getPlanes()[0].getRowStride(), dequeueInputImage.getPlanes()[0].getPixelStride(), dequeueInputImage.getPlanes()[1].getBuffer(), dequeueInputImage.getPlanes()[1].getRowStride(), dequeueInputImage.getPlanes()[1].getPixelStride(), dequeueInputImage.getPlanes()[2].getBuffer(), dequeueInputImage.getPlanes()[2].getRowStride(), dequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i6) == 0) {
                    imageWriter.queueInputImage(dequeueInputImage);
                    enumC0015h0 = EnumC0015h0.SUCCESS;
                    if (enumC0015h0 == enumC0015h02) {
                        x.c("ImageProcessingUtil", "rotate YUV failure");
                        return w6;
                    }
                    InterfaceC0019j0 acquireLatestImage = interfaceC0080i0.acquireLatestImage();
                    if (acquireLatestImage == null) {
                        x.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                        return w6;
                    }
                    W w7 = new W(acquireLatestImage);
                    w7.a(new C0009e0(acquireLatestImage, interfaceC0019j0, 1));
                    return w7;
                }
                enumC0015h0 = enumC0015h02;
                if (enumC0015h0 == enumC0015h02) {
                }
            }
        }
        w6 = null;
        enumC0015h0 = enumC0015h02;
        if (enumC0015h0 == enumC0015h02) {
        }
    }

    public static W h(InterfaceC0019j0 interfaceC0019j0, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i6) {
        int height;
        int width;
        if (!f(interfaceC0019j0)) {
            x.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!e(i6)) {
            x.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i6 == 0 && interfaceC0019j0.g().length == 3 && interfaceC0019j0.g()[1].t() == 2 && nativeGetYUVImageVUOff(interfaceC0019j0.g()[2].z(), interfaceC0019j0.g()[1].z()) == -1) {
            return null;
        }
        int i7 = i6 % 180;
        if (i7 == 0) {
            height = interfaceC0019j0.getWidth();
        } else {
            height = interfaceC0019j0.getHeight();
        }
        int i8 = height;
        if (i7 == 0) {
            width = interfaceC0019j0.getHeight();
        } else {
            width = interfaceC0019j0.getWidth();
        }
        int i9 = width;
        ByteBuffer nativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        if (nativeRotateYUV(interfaceC0019j0.g()[0].z(), interfaceC0019j0.g()[0].q(), interfaceC0019j0.g()[1].z(), interfaceC0019j0.g()[1].q(), interfaceC0019j0.g()[2].z(), interfaceC0019j0.g()[2].q(), interfaceC0019j0.g()[2].t(), byteBuffer4, i8, 1, nativeNewDirectByteBuffer, i8, 2, byteBuffer5, i8, 2, byteBuffer, byteBuffer2, byteBuffer3, interfaceC0019j0.getWidth(), interfaceC0019j0.getHeight(), i6) != 0) {
            x.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        return new W(new C0013g0(interfaceC0019j0, byteBuffer4, nativeNewDirectByteBuffer, byteBuffer5, i8, i9));
    }

    public static void i(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            x.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i6, ByteBuffer byteBuffer2, int i7, ByteBuffer byteBuffer3, int i8, int i9, int i10, Surface surface, ByteBuffer byteBuffer4, int i11, int i12, int i13, int i14, int i15, int i16);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i6, ByteBuffer byteBuffer2, int i7, ByteBuffer byteBuffer3, int i8, int i9, int i10, Bitmap bitmap, int i11, int i12, int i13);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i6, int i7, int i8, int i9, boolean z3);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i6, int i7);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i6, ByteBuffer byteBuffer2, int i7, ByteBuffer byteBuffer3, int i8, int i9, ByteBuffer byteBuffer4, int i10, int i11, ByteBuffer byteBuffer5, int i12, int i13, ByteBuffer byteBuffer6, int i14, int i15, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i16, int i17, int i18);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i6, ByteBuffer byteBuffer2, int i7, ByteBuffer byteBuffer3, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
