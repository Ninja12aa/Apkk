package f2;

import B.C0007b0;
import N0.e;
import N0.f;
import X2.AbstractC0299o4;
import X2.P2;
import X2.Q3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import d2.InterfaceC1273a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.l;

/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1319a implements InterfaceC1273a {
    public static void c(Bitmap bitmap, int i5, int i6, int i7, String str, int i8) {
        boolean z2;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        AbstractC0299o4.a("src width = " + width);
        AbstractC0299o4.a("src height = " + height);
        float a3 = Q3.a(bitmap, i5, i6);
        AbstractC0299o4.a("scale = " + a3);
        float f6 = width / a3;
        float f7 = height / a3;
        AbstractC0299o4.a("dst width = " + f6);
        AbstractC0299o4.a("dst height = " + f7);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) f6, (int) f7, true);
        l.e(createScaledBitmap, "createScaledBitmap(...)");
        Bitmap d4 = Q3.d(createScaledBitmap, i7);
        int width2 = d4.getWidth();
        int height2 = d4.getHeight();
        if (width2 <= 0 || height2 <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(width2, height2, "Invalid image size: ", "x"));
        }
        if (i8 < 0 || i8 > 100) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i8, "Invalid quality: "));
        }
        f fVar = new f(width2, height2, i8, str);
        if (fVar.f2560c0) {
            throw new IllegalStateException("Already started");
        }
        fVar.f2560c0 = true;
        fVar.f2556Y.f2527S.start();
        if (!fVar.f2560c0) {
            throw new IllegalStateException("Already started");
        }
        int i9 = fVar.f2550S;
        if (i9 != 2) {
            throw new IllegalStateException(android.support.v4.media.session.a.l(i9, "Not valid in input mode "));
        }
        synchronized (fVar) {
            try {
                e eVar = fVar.f2556Y;
                if (eVar != null) {
                    eVar.a(d4);
                }
            } finally {
            }
        }
        if (!fVar.f2560c0) {
            throw new IllegalStateException("Already started");
        }
        synchronized (fVar) {
            try {
                e eVar2 = fVar.f2556Y;
                if (eVar2 != null) {
                    eVar2.i();
                }
            } finally {
            }
        }
        C0007b0 c0007b0 = fVar.f2554W;
        synchronized (c0007b0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = 5000;
            while (true) {
                z2 = c0007b0.f186b;
                if (z2 || j <= 0) {
                    break;
                }
                try {
                    c0007b0.wait(j);
                } catch (InterruptedException unused) {
                }
                j -= System.currentTimeMillis() - currentTimeMillis;
            }
            if (!z2) {
                c0007b0.f186b = true;
                c0007b0.f187c = new TimeoutException("timed out waiting for result");
            }
            Exception exc = (Exception) c0007b0.f187c;
            if (exc != null) {
                throw exc;
            }
        }
        fVar.c();
        fVar.a();
        fVar.close();
    }

    @Override // d2.InterfaceC1273a
    public final void a(Context context, String str, OutputStream outputStream, int i5, int i6, int i7, int i8, boolean z2, int i9, int i10) {
        l.f(context, "context");
        String uuid = UUID.randomUUID().toString();
        l.e(uuid, "toString(...)");
        File file = new File(context.getCacheDir(), uuid);
        String absolutePath = file.getAbsolutePath();
        l.e(absolutePath, "getAbsolutePath(...)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        l.c(decodeFile);
        c(decodeFile, i5, i6, i8, absolutePath, i7);
        outputStream.write(P2.a(file));
    }

    @Override // d2.InterfaceC1273a
    public final void b(Context context, byte[] bArr, ByteArrayOutputStream byteArrayOutputStream, int i5, int i6, int i7, int i8, boolean z2, int i9) {
        l.f(context, "context");
        String uuid = UUID.randomUUID().toString();
        l.e(uuid, "toString(...)");
        File file = new File(context.getCacheDir(), uuid);
        String absolutePath = file.getAbsolutePath();
        l.e(absolutePath, "getAbsolutePath(...)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = i9;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        l.c(decodeByteArray);
        c(decodeByteArray, i5, i6, i8, absolutePath, i7);
        byteArrayOutputStream.write(P2.a(file));
    }
}
