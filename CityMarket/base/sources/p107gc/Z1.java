package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2792p1 f28111b = new C2792p1();

    public Z1(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The JCA hash algorithm must not be null");
        }
        this.f28110a = str;
    }

    public static byte[] c(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return C2807s.h(C2807s.e(bArr.length), bArr);
    }

    public final SecretKeySpec a(SecretKeySpec secretKeySpec, int i10, byte[] bArr) throws C2827v1 {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Provider provider = this.f28111b.f28372a;
        String str = this.f28110a;
        try {
            MessageDigest messageDigest = provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            int i11 = 1;
            while (true) {
                long digestLength = ((long) messageDigest.getDigestLength()) * 8;
                int i12 = (int) digestLength;
                if (i12 != digestLength) {
                    throw new R0();
                }
                if (i11 > ((i10 + i12) - 1) / i12) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    int i13 = i10 / 8;
                    if (byteArray.length == i13) {
                        return new SecretKeySpec(byteArray, "AES");
                    }
                    byte[] bArr2 = new byte[i13];
                    System.arraycopy(byteArray, 0, bArr2, 0, i13);
                    return new SecretKeySpec(bArr2, "AES");
                }
                messageDigest.update(C2807s.e(i11));
                messageDigest.update(secretKeySpec.getEncoded());
                if (bArr != null) {
                    messageDigest.update(bArr);
                }
                try {
                    byteArrayOutputStream.write(messageDigest.digest());
                    i11++;
                } catch (IOException e10) {
                    throw new C2827v1("Couldn't write derived key: " + e10.getMessage(), e10);
                }
            }
        } catch (NoSuchAlgorithmException e11) {
            throw new C2827v1("Couldn't get message digest for KDF: " + e11.getMessage(), e11);
        }
    }

    public SecretKeySpec b(SecretKeySpec secretKeySpec, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return a(secretKeySpec, i10, C2807s.h(bArr, bArr2, bArr3, bArr4, bArr5));
    }
}
