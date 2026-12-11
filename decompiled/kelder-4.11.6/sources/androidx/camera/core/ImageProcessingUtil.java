package androidx.camera.core;

import B.C0019h0;
import B.InterfaceC0021i0;
import B.W;
import B.u0;
import B5.a;
import D.InterfaceC0088j0;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Locale;
import v0.e;

/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {

    /* renamed from: a, reason: collision with root package name */
    public static int f5541a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(InterfaceC0021i0 interfaceC0021i0) {
        if (!g(interfaceC0021i0)) {
            a.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = interfaceC0021i0.getWidth();
        int height = interfaceC0021i0.getHeight();
        int B6 = interfaceC0021i0.e()[0].B();
        int B7 = interfaceC0021i0.e()[1].B();
        int B8 = interfaceC0021i0.e()[2].B();
        int A6 = interfaceC0021i0.e()[0].A();
        int A7 = interfaceC0021i0.e()[1].A();
        if (nativeShiftPixel(interfaceC0021i0.e()[0].y(), B6, interfaceC0021i0.e()[1].y(), B7, interfaceC0021i0.e()[2].y(), B8, A6, A7, width, height, A6, A7, A7) != 0) {
            a.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static InterfaceC0021i0 b(u0 u0Var, byte[] bArr) {
        e.a(u0Var.d() == 256);
        bArr.getClass();
        Surface surface = u0Var.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            a.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        InterfaceC0021i0 acquireLatestImage = u0Var.acquireLatestImage();
        if (acquireLatestImage == null) {
            a.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return acquireLatestImage;
    }

    public static Bitmap c(InterfaceC0021i0 interfaceC0021i0) {
        if (interfaceC0021i0.v() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = interfaceC0021i0.getWidth();
        int height = interfaceC0021i0.getHeight();
        int B6 = interfaceC0021i0.e()[0].B();
        int B7 = interfaceC0021i0.e()[1].B();
        int B8 = interfaceC0021i0.e()[2].B();
        int A6 = interfaceC0021i0.e()[0].A();
        int A7 = interfaceC0021i0.e()[1].A();
        Bitmap createBitmap = Bitmap.createBitmap(interfaceC0021i0.getWidth(), interfaceC0021i0.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC0021i0.e()[0].y(), B6, interfaceC0021i0.e()[1].y(), B7, interfaceC0021i0.e()[2].y(), B8, A6, A7, createBitmap, createBitmap.getRowBytes(), width, height) == 0) {
            return createBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static W d(InterfaceC0021i0 interfaceC0021i0, InterfaceC0088j0 interfaceC0088j0, ByteBuffer byteBuffer, int i5, boolean z2) {
        if (!g(interfaceC0021i0)) {
            a.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (i5 != 0 && i5 != 90 && i5 != 180 && i5 != 270) {
            a.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = interfaceC0088j0.getSurface();
        int width = interfaceC0021i0.getWidth();
        int height = interfaceC0021i0.getHeight();
        int B6 = interfaceC0021i0.e()[0].B();
        int B7 = interfaceC0021i0.e()[1].B();
        int B8 = interfaceC0021i0.e()[2].B();
        int A6 = interfaceC0021i0.e()[0].A();
        int A7 = interfaceC0021i0.e()[1].A();
        if (nativeConvertAndroid420ToABGR(interfaceC0021i0.e()[0].y(), B6, interfaceC0021i0.e()[1].y(), B7, interfaceC0021i0.e()[2].y(), B8, A6, A7, surface, byteBuffer, width, height, z2 ? A6 : 0, z2 ? A7 : 0, z2 ? A7 : 0, i5) != 0) {
            a.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            a.b("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - currentTimeMillis) + "], image count: " + f5541a);
            f5541a = f5541a + 1;
        }
        InterfaceC0021i0 acquireLatestImage = interfaceC0088j0.acquireLatestImage();
        if (acquireLatestImage == null) {
            a.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        W w3 = new W(acquireLatestImage);
        w3.a(new C0019h0(acquireLatestImage, interfaceC0021i0, 0));
        return w3;
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i5) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i5, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void f(Bitmap bitmap, ByteBuffer byteBuffer, int i5) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i5, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean g(InterfaceC0021i0 interfaceC0021i0) {
        return interfaceC0021i0.v() == 35 && interfaceC0021i0.e().length == 3;
    }

    public static W h(InterfaceC0021i0 interfaceC0021i0, InterfaceC0088j0 interfaceC0088j0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5) {
        String str;
        if (!g(interfaceC0021i0)) {
            a.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (i5 != 0 && i5 != 90 && i5 != 180 && i5 != 270) {
            a.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i5 > 0) {
            int width = interfaceC0021i0.getWidth();
            int height = interfaceC0021i0.getHeight();
            int B6 = interfaceC0021i0.e()[0].B();
            int B7 = interfaceC0021i0.e()[1].B();
            int B8 = interfaceC0021i0.e()[2].B();
            int A6 = interfaceC0021i0.e()[1].A();
            Image dequeueInputImage = imageWriter.dequeueInputImage();
            if (dequeueInputImage != null) {
                if (nativeRotateYUV(interfaceC0021i0.e()[0].y(), B6, interfaceC0021i0.e()[1].y(), B7, interfaceC0021i0.e()[2].y(), B8, A6, dequeueInputImage.getPlanes()[0].getBuffer(), dequeueInputImage.getPlanes()[0].getRowStride(), dequeueInputImage.getPlanes()[0].getPixelStride(), dequeueInputImage.getPlanes()[1].getBuffer(), dequeueInputImage.getPlanes()[1].getRowStride(), dequeueInputImage.getPlanes()[1].getPixelStride(), dequeueInputImage.getPlanes()[2].getBuffer(), dequeueInputImage.getPlanes()[2].getRowStride(), dequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i5) != 0) {
                    str = "ImageProcessingUtil";
                    a.c(str, "rotate YUV failure");
                    return null;
                }
                imageWriter.queueInputImage(dequeueInputImage);
                InterfaceC0021i0 acquireLatestImage = interfaceC0088j0.acquireLatestImage();
                if (acquireLatestImage == null) {
                    a.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                    return null;
                }
                W w3 = new W(acquireLatestImage);
                w3.a(new C0019h0(acquireLatestImage, interfaceC0021i0, 1));
                return w3;
            }
        }
        str = "ImageProcessingUtil";
        a.c(str, "rotate YUV failure");
        return null;
    }

    public static void i(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            a.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, Surface surface, ByteBuffer byteBuffer4, int i10, int i11, int i12, int i13, int i14, int i15);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, Bitmap bitmap, int i10, int i11, int i12);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i5, int i6, int i7, int i8, boolean z2);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, ByteBuffer byteBuffer4, int i9, int i10, ByteBuffer byteBuffer5, int i11, int i12, ByteBuffer byteBuffer6, int i13, int i14, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i15, int i16, int i17);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
