package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f13478a;

    public enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    public static class a extends J {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC1414b0.a[] f13479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f13480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13481f;

        public a(InterfaceC1414b0 interfaceC1414b0, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12) {
            super(interfaceC1414b0);
            this.f13479d = new InterfaceC1414b0.a[]{new Z(this, i10, byteBuffer), new b(byteBuffer2, i10), new b(byteBuffer3, i10)};
            this.f13480e = i10;
            this.f13481f = i11;
        }

        @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
        public final int getHeight() {
            return this.f13481f;
        }

        @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
        public final int getWidth() {
            return this.f13480e;
        }

        @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
        public final InterfaceC1414b0.a[] t() {
            return this.f13479d;
        }
    }

    public static class b implements InterfaceC1414b0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f13482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13483b;

        public b(ByteBuffer byteBuffer, int i10) {
            this.f13482a = byteBuffer;
            this.f13483b = i10;
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final int a() {
            return this.f13483b;
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final int b() {
            return 2;
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final ByteBuffer getBuffer() {
            return this.f13482a;
        }
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    private ImageProcessingUtil() {
    }

    public static void a(InterfaceC1414b0 interfaceC1414b0) {
        if (!h(interfaceC1414b0)) {
            h0.b("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = interfaceC1414b0.getWidth();
        int height = interfaceC1414b0.getHeight();
        int iA = interfaceC1414b0.t()[0].a();
        int iA2 = interfaceC1414b0.t()[1].a();
        int iA3 = interfaceC1414b0.t()[2].a();
        int iB = interfaceC1414b0.t()[0].b();
        int iB2 = interfaceC1414b0.t()[1].b();
        if ((nativeShiftPixel(interfaceC1414b0.t()[0].getBuffer(), iA, interfaceC1414b0.t()[1].getBuffer(), iA2, interfaceC1414b0.t()[2].getBuffer(), iA3, iB, iB2, width, height, iB, iB2, iB2) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS) == Result.ERROR_CONVERSION) {
            h0.b("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static InterfaceC1414b0 b(r0 r0Var, byte[] bArr) {
        D0.f.b(r0Var.c() == 256);
        bArr.getClass();
        Surface surface = r0Var.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            h0.b("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = r0Var.acquireLatestImage();
        if (interfaceC1414b0AcquireLatestImage == null) {
            h0.b("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return interfaceC1414b0AcquireLatestImage;
    }

    public static Bitmap c(InterfaceC1414b0 interfaceC1414b0) {
        if (interfaceC1414b0.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = interfaceC1414b0.getWidth();
        int height = interfaceC1414b0.getHeight();
        int iA = interfaceC1414b0.t()[0].a();
        int iA2 = interfaceC1414b0.t()[1].a();
        int iA3 = interfaceC1414b0.t()[2].a();
        int iB = interfaceC1414b0.t()[0].b();
        int iB2 = interfaceC1414b0.t()[1].b();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC1414b0.t()[0].getBuffer(), iA, interfaceC1414b0.t()[1].getBuffer(), iA2, interfaceC1414b0.t()[2].getBuffer(), iA3, iB, iB2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static u0 d(final InterfaceC1414b0 interfaceC1414b0, O.S s10, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!h(interfaceC1414b0)) {
            h0.b("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!g(i10)) {
            h0.b("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = s10.getSurface();
        int width = interfaceC1414b0.getWidth();
        int height = interfaceC1414b0.getHeight();
        int iA = interfaceC1414b0.t()[0].a();
        int iA2 = interfaceC1414b0.t()[1].a();
        int iA3 = interfaceC1414b0.t()[2].a();
        int iB = interfaceC1414b0.t()[0].b();
        int iB2 = interfaceC1414b0.t()[1].b();
        if ((nativeConvertAndroid420ToABGR(interfaceC1414b0.t()[0].getBuffer(), iA, interfaceC1414b0.t()[1].getBuffer(), iA2, interfaceC1414b0.t()[2].getBuffer(), iA3, iB, iB2, surface, byteBuffer, width, height, z10 ? iB : 0, z10 ? iB2 : 0, z10 ? iB2 : 0, i10) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS) == Result.ERROR_CONVERSION) {
            h0.b("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            h0.a("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + f13478a);
            f13478a = f13478a + 1;
        }
        final InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = s10.acquireLatestImage();
        if (interfaceC1414b0AcquireLatestImage == null) {
            h0.b("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        u0 u0Var = new u0(interfaceC1414b0AcquireLatestImage);
        u0Var.a(new J.a() { // from class: androidx.camera.core.X
            @Override // androidx.camera.core.J.a
            public final void a(J j10) throws Exception {
                int i11 = ImageProcessingUtil.f13478a;
                interfaceC1414b0.close();
            }
        });
        return u0Var;
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void f(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean g(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    public static boolean h(InterfaceC1414b0 interfaceC1414b0) {
        return interfaceC1414b0.getFormat() == 35 && interfaceC1414b0.t().length == 3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00f4  */
    public static u0 i(final InterfaceC1414b0 interfaceC1414b0, O.S s10, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        Result result;
        if (!h(interfaceC1414b0)) {
            h0.b("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!g(i10)) {
            h0.b("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        Result result2 = Result.ERROR_CONVERSION;
        if (i10 > 0) {
            int width = interfaceC1414b0.getWidth();
            int height = interfaceC1414b0.getHeight();
            int iA = interfaceC1414b0.t()[0].a();
            int iA2 = interfaceC1414b0.t()[1].a();
            int iA3 = interfaceC1414b0.t()[2].a();
            int iB = interfaceC1414b0.t()[1].b();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage != null && nativeRotateYUV(interfaceC1414b0.t()[0].getBuffer(), iA, interfaceC1414b0.t()[1].getBuffer(), iA2, interfaceC1414b0.t()[2].getBuffer(), iA3, iB, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) == 0) {
                imageWriter.queueInputImage(imageDequeueInputImage);
                result = Result.SUCCESS;
            } else {
                result = result2;
            }
        } else {
            result = result2;
        }
        if (result == result2) {
            h0.b("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = s10.acquireLatestImage();
        if (interfaceC1414b0AcquireLatestImage == null) {
            h0.b("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        u0 u0Var = new u0(interfaceC1414b0AcquireLatestImage);
        u0Var.a(new J.a() { // from class: androidx.camera.core.Y
            @Override // androidx.camera.core.J.a
            public final void a(J j10) throws Exception {
                int i11 = ImageProcessingUtil.f13478a;
                interfaceC1414b0.close();
            }
        });
        return u0Var;
    }

    public static u0 j(InterfaceC1414b0 interfaceC1414b0, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i10) {
        if (!h(interfaceC1414b0)) {
            h0.b("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!g(i10)) {
            h0.b("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 == 0 && interfaceC1414b0.t().length == 3 && interfaceC1414b0.t()[1].b() == 2 && nativeGetYUVImageVUOff(interfaceC1414b0.t()[2].getBuffer(), interfaceC1414b0.t()[1].getBuffer()) == -1) {
            return null;
        }
        int i11 = i10 % 180;
        int width = i11 == 0 ? interfaceC1414b0.getWidth() : interfaceC1414b0.getHeight();
        int height = i11 == 0 ? interfaceC1414b0.getHeight() : interfaceC1414b0.getWidth();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        if (nativeRotateYUV(interfaceC1414b0.t()[0].getBuffer(), interfaceC1414b0.t()[0].a(), interfaceC1414b0.t()[1].getBuffer(), interfaceC1414b0.t()[1].a(), interfaceC1414b0.t()[2].getBuffer(), interfaceC1414b0.t()[2].a(), interfaceC1414b0.t()[2].b(), byteBuffer4, width, 1, byteBufferNativeNewDirectByteBuffer, width, 2, byteBuffer5, width, 2, byteBuffer, byteBuffer2, byteBuffer3, interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight(), i10) == 0) {
            return new u0(new a(interfaceC1414b0, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, width, height, i10));
        }
        h0.b("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static void k(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            h0.b("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
