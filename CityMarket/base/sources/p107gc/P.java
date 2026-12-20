package p107gc;

import android.support.v4.media.session.c;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f27889a = new X();

    public static byte[] a(int i10, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            X x10 = f27889a;
            x10.getClass();
            for (int i11 = 0; i11 < i10; i11++) {
                byte b10 = bArr[i11];
                byte[] bArr2 = x10.f28078a;
                byteArrayOutputStream.write(bArr2[(b10 & 255) >>> 4]);
                byteArrayOutputStream.write(bArr2[b10 & 15]);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new C2794p3(c.i(e10, new StringBuilder("exception encoding Hex string: ")), e10);
        }
    }
}
