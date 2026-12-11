package e2;

import X2.AbstractC0299o4;
import X2.Q3;
import a2.C0615a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import d2.InterfaceC1273a;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.l;

/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1303a implements InterfaceC1273a {

    /* renamed from: a, reason: collision with root package name */
    public final int f8618a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap.CompressFormat f8619b;

    public C1303a(int i5) {
        this.f8618a = i5;
        this.f8619b = i5 != 1 ? i5 != 3 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
    }

    @Override // d2.InterfaceC1273a
    public final void a(Context context, String str, OutputStream outputStream, int i5, int i6, int i7, int i8, boolean z2, int i9, int i10) {
        l.f(context, "context");
        if (i10 <= 0) {
            return;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inSampleSize = i9;
            Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
            l.c(decodeFile);
            byte[] b2 = Q3.b(decodeFile, i5, i6, i7, i8, this.f8618a);
            if (!z2 || this.f8619b != Bitmap.CompressFormat.JPEG) {
                outputStream.write(b2);
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(b2);
            outputStream.write(new C0615a(str).a(context, byteArrayOutputStream).toByteArray());
        } catch (OutOfMemoryError unused) {
            System.gc();
            a(context, str, outputStream, i5, i6, i7, i8, z2, i9 * 2, i10 - 1);
        }
    }

    @Override // d2.InterfaceC1273a
    public final void b(Context context, byte[] bArr, ByteArrayOutputStream byteArrayOutputStream, int i5, int i6, int i7, int i8, boolean z2, int i9) {
        l.f(context, "context");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = i9;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        float width = decodeByteArray.getWidth();
        float height = decodeByteArray.getHeight();
        AbstractC0299o4.a("src width = " + width);
        AbstractC0299o4.a("src height = " + height);
        float a3 = Q3.a(decodeByteArray, i5, i6);
        AbstractC0299o4.a("scale = " + a3);
        float f6 = width / a3;
        float f7 = height / a3;
        AbstractC0299o4.a("dst width = " + f6);
        AbstractC0299o4.a("dst height = " + f7);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, (int) f6, (int) f7, true);
        l.e(createScaledBitmap, "createScaledBitmap(...)");
        Bitmap d4 = Q3.d(createScaledBitmap, i8);
        Bitmap.CompressFormat compressFormat = this.f8619b;
        d4.compress(compressFormat, i7, byteArrayOutputStream2);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        l.e(byteArray, "toByteArray(...)");
        if (!z2 || compressFormat != Bitmap.CompressFormat.JPEG) {
            byteArrayOutputStream.write(byteArray);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
        byteArrayOutputStream3.write(byteArray);
        byteArrayOutputStream.write(new C0615a(bArr).a(context, byteArrayOutputStream3).toByteArray());
    }

    public final int c() {
        return this.f8618a;
    }
}
