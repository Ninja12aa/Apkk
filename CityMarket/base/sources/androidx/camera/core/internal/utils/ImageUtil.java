package androidx.camera.core.internal.utils;

import Q.i;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import android.util.Rational;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.a;
import androidx.camera.core.impl.utils.b;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ImageUtil {

    public static final class CodecFailedException extends Exception {

        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        public CodecFailedException(String str) {
            super(str);
            FailureType failureType = FailureType.ENCODE_FAILED;
        }

        public CodecFailedException(String str, FailureType failureType) {
            super(str);
        }
    }

    private ImageUtil() {
    }

    public static Bitmap a(InterfaceC1414b0 interfaceC1414b0) {
        int format = interfaceC1414b0.getFormat();
        if (format == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight(), Bitmap.Config.ARGB_8888);
            interfaceC1414b0.t()[0].getBuffer().rewind();
            ImageProcessingUtil.f(bitmapCreateBitmap, interfaceC1414b0.t()[0].getBuffer(), interfaceC1414b0.t()[0].a());
            return bitmapCreateBitmap;
        }
        if (format == 35) {
            return ImageProcessingUtil.c(interfaceC1414b0);
        }
        if (format != 256 && format != 4101) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1414b0.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        }
        if (!c(interfaceC1414b0.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1414b0.getFormat());
        }
        ByteBuffer buffer = interfaceC1414b0.t()[0].getBuffer();
        int iCapacity = buffer.capacity();
        byte[] bArr = new byte[iCapacity];
        buffer.rewind();
        buffer.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Rational b(int i10, Rational rational) {
        if (i10 == 90 || i10 == 270) {
            return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
        }
        return new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static boolean c(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    public static byte[] d(InterfaceC1414b0 interfaceC1414b0, Rect rect, int i10, int i11) throws CodecFailedException {
        if (interfaceC1414b0.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1414b0.getFormat());
        }
        InterfaceC1414b0.a aVar = interfaceC1414b0.t()[0];
        InterfaceC1414b0.a aVar2 = interfaceC1414b0.t()[1];
        InterfaceC1414b0.a aVar3 = interfaceC1414b0.t()[2];
        ByteBuffer buffer = aVar.getBuffer();
        ByteBuffer buffer2 = aVar2.getBuffer();
        ByteBuffer buffer3 = aVar3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[((interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i12 = 0; i12 < interfaceC1414b0.getHeight(); i12++) {
            buffer.get(bArr, width, interfaceC1414b0.getWidth());
            width += interfaceC1414b0.getWidth();
            buffer.position(Math.min(iRemaining, aVar.a() + (buffer.position() - interfaceC1414b0.getWidth())));
        }
        int height = interfaceC1414b0.getHeight() / 2;
        int width2 = interfaceC1414b0.getWidth() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iB = aVar3.b();
        int iB2 = aVar2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i13 = 0; i13 < height; i13++) {
            buffer3.get(bArr2, 0, Math.min(iA, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(iA2, buffer2.remaining()));
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < width2; i16++) {
                int i17 = width + 1;
                bArr[width] = bArr2[i14];
                width += 2;
                bArr[i17] = bArr3[i15];
                i14 += iB;
                i15 += iB2;
            }
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        i[] iVarArr = ExifData.f13789c;
        ExifData.b bVar = new ExifData.b(ByteOrder.BIG_ENDIAN);
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = bVar.f13800a;
        bVar.c("Orientation", strValueOf, arrayList);
        bVar.c("XResolution", "72/1", arrayList);
        bVar.c("YResolution", "72/1", arrayList);
        bVar.c("ResolutionUnit", String.valueOf(2), arrayList);
        bVar.c("YCbCrPositioning", String.valueOf(1), arrayList);
        bVar.c("Make", Build.MANUFACTURER, arrayList);
        bVar.c("Model", Build.MODEL, arrayList);
        if (interfaceC1414b0.p0() != null) {
            interfaceC1414b0.p0().e(bVar);
        }
        bVar.d(i11);
        bVar.c("ImageWidth", String.valueOf(interfaceC1414b0.getWidth()), arrayList);
        bVar.c("ImageLength", String.valueOf(interfaceC1414b0.getHeight()), arrayList);
        ArrayList list = Collections.list(new a(bVar));
        if (!((Map) list.get(1)).isEmpty()) {
            bVar.b("ExposureProgram", String.valueOf(0), list);
            bVar.b("ExifVersion", "0230", list);
            bVar.b("ComponentsConfiguration", ExifData.f13792f, list);
            bVar.b("MeteringMode", String.valueOf(0), list);
            bVar.b("LightSource", String.valueOf(0), list);
            bVar.b("FlashpixVersion", "0100", list);
            bVar.b("FocalPlaneResolutionUnit", String.valueOf(2), list);
            bVar.b("FileSource", String.valueOf(3), list);
            bVar.b("SceneType", String.valueOf(1), list);
            bVar.b("CustomRendered", String.valueOf(0), list);
            bVar.b("SceneCaptureType", String.valueOf(0), list);
            bVar.b("Contrast", String.valueOf(0), list);
            bVar.b("Saturation", String.valueOf(0), list);
            bVar.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            bVar.b("GPSVersionID", "2300", list);
            bVar.b("GPSSpeedRef", "K", list);
            bVar.b("GPSTrackRef", "T", list);
            bVar.b("GPSImgDirectionRef", "T", list);
            bVar.b("GPSDestBearingRef", "T", list);
            bVar.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight()) : rect, i10, new b(byteArrayOutputStream, new ExifData(bVar.f13801b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
    }
}
