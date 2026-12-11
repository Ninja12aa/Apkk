package X2;

import B.InterfaceC0021i0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import android.util.Rational;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class D2 {
    public static Bitmap a(InterfaceC0021i0 interfaceC0021i0) {
        int v3 = interfaceC0021i0.v();
        if (v3 == 1) {
            Bitmap createBitmap = Bitmap.createBitmap(interfaceC0021i0.getWidth(), interfaceC0021i0.getHeight(), Bitmap.Config.ARGB_8888);
            interfaceC0021i0.e()[0].y().rewind();
            ImageProcessingUtil.f(createBitmap, interfaceC0021i0.e()[0].y(), interfaceC0021i0.e()[0].B());
            return createBitmap;
        }
        if (v3 == 35) {
            return ImageProcessingUtil.c(interfaceC0021i0);
        }
        if (v3 != 256 && v3 != 4101) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0021i0.v() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        }
        if (!c(interfaceC0021i0.v())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0021i0.v());
        }
        ByteBuffer y6 = interfaceC0021i0.e()[0].y();
        int capacity = y6.capacity();
        byte[] bArr = new byte[capacity];
        y6.rewind();
        y6.get(bArr);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, capacity, null);
        if (decodeByteArray != null) {
            return decodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Rational b(int i5, Rational rational) {
        return (i5 == 90 || i5 == 270) ? rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator()) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static boolean c(int i5) {
        return i5 == 256 || i5 == 4101;
    }

    public static byte[] d(InterfaceC0021i0 interfaceC0021i0, Rect rect, int i5, int i6) {
        if (interfaceC0021i0.v() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0021i0.v());
        }
        YuvImage yuvImage = new YuvImage(e(interfaceC0021i0), 17, interfaceC0021i0.getWidth(), interfaceC0021i0.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        F.p[] pVarArr = F.n.f1453c;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        F.m mVar = new F.m();
        String valueOf = String.valueOf(1);
        ArrayList arrayList = mVar.f1451a;
        mVar.c("Orientation", arrayList, valueOf);
        mVar.c("XResolution", arrayList, "72/1");
        mVar.c("YResolution", arrayList, "72/1");
        mVar.c("ResolutionUnit", arrayList, String.valueOf(2));
        mVar.c("YCbCrPositioning", arrayList, String.valueOf(1));
        mVar.c("Make", arrayList, Build.MANUFACTURER);
        mVar.c("Model", arrayList, Build.MODEL);
        if (interfaceC0021i0.g() != null) {
            interfaceC0021i0.g().a(mVar);
        }
        mVar.d(i6);
        mVar.c("ImageWidth", arrayList, String.valueOf(interfaceC0021i0.getWidth()));
        mVar.c("ImageLength", arrayList, String.valueOf(interfaceC0021i0.getHeight()));
        ArrayList list = Collections.list(new F.l(mVar));
        if (!((Map) list.get(1)).isEmpty()) {
            mVar.b(list, "ExposureProgram", String.valueOf(0));
            mVar.b(list, "ExifVersion", "0230");
            mVar.b(list, "ComponentsConfiguration", "1,2,3,0");
            mVar.b(list, "MeteringMode", String.valueOf(0));
            mVar.b(list, "LightSource", String.valueOf(0));
            mVar.b(list, "FlashpixVersion", "0100");
            mVar.b(list, "FocalPlaneResolutionUnit", String.valueOf(2));
            mVar.b(list, "FileSource", String.valueOf(3));
            mVar.b(list, "SceneType", String.valueOf(1));
            mVar.b(list, "CustomRendered", String.valueOf(0));
            mVar.b(list, "SceneCaptureType", String.valueOf(0));
            mVar.b(list, "Contrast", String.valueOf(0));
            mVar.b(list, "Saturation", String.valueOf(0));
            mVar.b(list, "Sharpness", String.valueOf(0));
        }
        if (!((Map) list.get(2)).isEmpty()) {
            mVar.b(list, "GPSVersionID", "2300");
            mVar.b(list, "GPSSpeedRef", "K");
            mVar.b(list, "GPSTrackRef", "T");
            mVar.b(list, "GPSImgDirectionRef", "T");
            mVar.b(list, "GPSDestBearingRef", "T");
            mVar.b(list, "GPSDestDistanceRef", "K");
        }
        F.o oVar = new F.o(byteArrayOutputStream, new F.n(mVar.f1452b, list));
        if (rect == null) {
            rect = new Rect(0, 0, interfaceC0021i0.getWidth(), interfaceC0021i0.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i5, oVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new L.a("YuvImage failed to encode jpeg.");
    }

    public static byte[] e(InterfaceC0021i0 interfaceC0021i0) {
        J3.c cVar = interfaceC0021i0.e()[0];
        J3.c cVar2 = interfaceC0021i0.e()[1];
        J3.c cVar3 = interfaceC0021i0.e()[2];
        ByteBuffer y6 = cVar.y();
        ByteBuffer y7 = cVar2.y();
        ByteBuffer y8 = cVar3.y();
        y6.rewind();
        y7.rewind();
        y8.rewind();
        int remaining = y6.remaining();
        byte[] bArr = new byte[((interfaceC0021i0.getHeight() * interfaceC0021i0.getWidth()) / 2) + remaining];
        int i5 = 0;
        for (int i6 = 0; i6 < interfaceC0021i0.getHeight(); i6++) {
            y6.get(bArr, i5, interfaceC0021i0.getWidth());
            i5 += interfaceC0021i0.getWidth();
            y6.position(Math.min(remaining, cVar.B() + (y6.position() - interfaceC0021i0.getWidth())));
        }
        int height = interfaceC0021i0.getHeight() / 2;
        int width = interfaceC0021i0.getWidth() / 2;
        int B6 = cVar3.B();
        int B7 = cVar2.B();
        int A6 = cVar3.A();
        int A7 = cVar2.A();
        byte[] bArr2 = new byte[B6];
        byte[] bArr3 = new byte[B7];
        for (int i7 = 0; i7 < height; i7++) {
            y8.get(bArr2, 0, Math.min(B6, y8.remaining()));
            y7.get(bArr3, 0, Math.min(B7, y7.remaining()));
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < width; i10++) {
                int i11 = i5 + 1;
                bArr[i5] = bArr2[i8];
                i5 += 2;
                bArr[i11] = bArr3[i9];
                i8 += A6;
                i9 += A7;
            }
        }
        return bArr;
    }
}
