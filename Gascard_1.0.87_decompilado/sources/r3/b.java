package r3;

import e3.InterfaceC0922a;
import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC0922a {

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1053c f12540e = EnumC1053c.ALGORITHM_NOT_FIPS;

    /* renamed from: f, reason: collision with root package name */
    public static final G2.j f12541f = new G2.j(8);

    /* renamed from: g, reason: collision with root package name */
    public static final G2.j f12542g = new G2.j(9);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12543a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12544b;

    /* renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f12545c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12546d;

    public b(byte[] bArr, int i6) {
        if (f12540e.a()) {
            if (i6 != 12 && i6 != 16) {
                throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
            }
            this.f12546d = i6;
            r.a(bArr.length);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            this.f12545c = secretKeySpec;
            Cipher cipher = (Cipher) f12541f.get();
            cipher.init(1, secretKeySpec);
            byte[] c6 = c(cipher.doFinal(new byte[16]));
            this.f12543a = c6;
            this.f12544b = c(c6);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i6 = 0;
        while (i6 < 15) {
            int i7 = i6 + 1;
            bArr2[i6] = (byte) (((bArr[i6] << 1) ^ ((bArr[i7] & 255) >>> 7)) & 255);
            i6 = i7;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i6 = 0; i6 < length; i6++) {
            bArr3[i6] = (byte) (bArr[i6] ^ bArr2[i6]);
        }
        return bArr3;
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int length = bArr.length;
        int i6 = this.f12546d;
        if (length <= 2147483631 - i6) {
            byte[] bArr4 = new byte[bArr.length + i6 + 16];
            byte[] a6 = q.a(i6);
            System.arraycopy(a6, 0, bArr4, 0, i6);
            Cipher cipher = (Cipher) f12541f.get();
            SecretKeySpec secretKeySpec = this.f12545c;
            cipher.init(1, secretKeySpec);
            byte[] d6 = d(cipher, 0, a6, 0, a6.length);
            if (bArr2 == null) {
                bArr3 = new byte[0];
            } else {
                bArr3 = bArr2;
            }
            byte[] d7 = d(cipher, 1, bArr3, 0, bArr3.length);
            Cipher cipher2 = (Cipher) f12542g.get();
            cipher2.init(1, secretKeySpec, new IvParameterSpec(d6));
            cipher2.doFinal(bArr, 0, bArr.length, bArr4, this.f12546d);
            byte[] d8 = d(cipher, 2, bArr4, this.f12546d, bArr.length);
            int length2 = bArr.length + i6;
            for (int i7 = 0; i7 < 16; i7++) {
                bArr4[length2 + i7] = (byte) ((d7[i7] ^ d6[i7]) ^ d8[i7]);
            }
            return bArr4;
        }
        throw new GeneralSecurityException("plaintext too long");
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int length = bArr.length;
        int i6 = this.f12546d;
        int i7 = (length - i6) - 16;
        if (i7 >= 0) {
            Cipher cipher = (Cipher) f12541f.get();
            SecretKeySpec secretKeySpec = this.f12545c;
            cipher.init(1, secretKeySpec);
            byte[] d6 = d(cipher, 0, bArr, 0, this.f12546d);
            if (bArr2 == null) {
                bArr3 = new byte[0];
            } else {
                bArr3 = bArr2;
            }
            byte[] d7 = d(cipher, 1, bArr3, 0, bArr3.length);
            byte[] d8 = d(cipher, 2, bArr, this.f12546d, i7);
            int length2 = bArr.length - 16;
            byte b6 = 0;
            for (int i8 = 0; i8 < 16; i8++) {
                b6 = (byte) (b6 | (((bArr[length2 + i8] ^ d7[i8]) ^ d6[i8]) ^ d8[i8]));
            }
            if (b6 == 0) {
                Cipher cipher2 = (Cipher) f12542g.get();
                cipher2.init(1, secretKeySpec, new IvParameterSpec(d6));
                return cipher2.doFinal(bArr, i6, i7);
            }
            throw new AEADBadTagException("tag mismatch");
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public final byte[] d(Cipher cipher, int i6, byte[] bArr, int i7, int i8) {
        byte[] copyOf;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i6;
        byte[] bArr3 = this.f12543a;
        if (i8 == 0) {
            return cipher.doFinal(e(bArr2, bArr3));
        }
        byte[] doFinal = cipher.doFinal(bArr2);
        int i9 = 0;
        while (i8 - i9 > 16) {
            for (int i10 = 0; i10 < 16; i10++) {
                doFinal[i10] = (byte) (doFinal[i10] ^ bArr[(i7 + i9) + i10]);
            }
            doFinal = cipher.doFinal(doFinal);
            i9 += 16;
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i9 + i7, i7 + i8);
        if (copyOfRange.length == 16) {
            copyOf = e(copyOfRange, bArr3);
        } else {
            copyOf = Arrays.copyOf(this.f12544b, 16);
            for (int i11 = 0; i11 < copyOfRange.length; i11++) {
                copyOf[i11] = (byte) (copyOf[i11] ^ copyOfRange[i11]);
            }
            copyOf[copyOfRange.length] = (byte) (copyOf[copyOfRange.length] ^ 128);
        }
        return cipher.doFinal(e(doFinal, copyOf));
    }
}
