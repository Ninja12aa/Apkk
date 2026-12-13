package O4;

import B2.v;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public final class b implements C4.a {

    /* renamed from: e, reason: collision with root package name */
    public static final E4.b f5015e = new E4.b(5);

    /* renamed from: f, reason: collision with root package name */
    public static final E4.b f5016f = new E4.b(6);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f5017a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f5018b;

    /* renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f5019c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5020d;

    public b(byte[] bArr, int i9) {
        if (!v.a(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i9 != 12 && i9 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f5020d = i9;
        o.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f5019c = secretKeySpec;
        Cipher cipher = (Cipher) f5015e.get();
        cipher.init(1, secretKeySpec);
        byte[] c3 = c(cipher.doFinal(new byte[16]));
        this.f5017a = c3;
        this.f5018b = c(c3);
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i9 = 0;
        while (i9 < 15) {
            int i10 = i9 + 1;
            bArr2[i9] = (byte) (((bArr[i9] << 1) ^ ((bArr[i10] & ForkServer.ERROR) >>> 7)) & 255);
            i9 = i10;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i9 = this.f5020d;
        if (length > 2147483631 - i9) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i9 + 16];
        byte[] a2 = n.a(i9);
        System.arraycopy(a2, 0, bArr3, 0, i9);
        Cipher cipher = (Cipher) f5015e.get();
        SecretKeySpec secretKeySpec = this.f5019c;
        cipher.init(1, secretKeySpec);
        byte[] d4 = d(cipher, 0, a2, 0, a2.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] d7 = d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = (Cipher) f5016f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(d4));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f5020d);
        byte[] d9 = d(cipher, 2, bArr3, this.f5020d, bArr.length);
        int length2 = bArr.length + i9;
        for (int i10 = 0; i10 < 16; i10++) {
            bArr3[length2 + i10] = (byte) ((d7[i10] ^ d4[i10]) ^ d9[i10]);
        }
        return bArr3;
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i9 = this.f5020d;
        int i10 = (length - i9) - 16;
        if (i10 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = (Cipher) f5015e.get();
        SecretKeySpec secretKeySpec = this.f5019c;
        cipher.init(1, secretKeySpec);
        byte[] d4 = d(cipher, 0, bArr, 0, this.f5020d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] d7 = d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] d9 = d(cipher, 2, bArr, this.f5020d, i10);
        int length2 = bArr.length - 16;
        byte b9 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            b9 = (byte) (b9 | (((bArr[length2 + i11] ^ d7[i11]) ^ d4[i11]) ^ d9[i11]));
        }
        if (b9 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) f5016f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(d4));
        return cipher2.doFinal(bArr, i9, i10);
    }

    public final byte[] d(Cipher cipher, int i9, byte[] bArr, int i10, int i11) {
        byte[] copyOf;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i9;
        byte[] bArr3 = this.f5017a;
        if (i11 == 0) {
            return cipher.doFinal(e(bArr2, bArr3));
        }
        byte[] doFinal = cipher.doFinal(bArr2);
        int i12 = 0;
        while (i11 - i12 > 16) {
            for (int i13 = 0; i13 < 16; i13++) {
                doFinal[i13] = (byte) (doFinal[i13] ^ bArr[(i10 + i12) + i13]);
            }
            doFinal = cipher.doFinal(doFinal);
            i12 += 16;
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i12 + i10, i10 + i11);
        if (copyOfRange.length == 16) {
            copyOf = e(copyOfRange, bArr3);
        } else {
            copyOf = Arrays.copyOf(this.f5018b, 16);
            for (int i14 = 0; i14 < copyOfRange.length; i14++) {
                copyOf[i14] = (byte) (copyOf[i14] ^ copyOfRange[i14]);
            }
            copyOf[copyOfRange.length] = (byte) (copyOf[copyOfRange.length] ^ 128);
        }
        return cipher.doFinal(e(doFinal, copyOf));
    }
}
