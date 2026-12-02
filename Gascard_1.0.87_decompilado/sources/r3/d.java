package r3;

import B.AbstractC0025m0;
import O2.AbstractC0302o7;
import O2.AbstractC0401y7;
import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements e3.d {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1053c f12549c = EnumC1053c.ALGORITHM_NOT_FIPS;

    /* renamed from: d, reason: collision with root package name */
    public static final List f12550d = Arrays.asList(64);

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f12551e = new byte[16];

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f12552f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public final m f12553a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12554b;

    public d(byte[] bArr) {
        if (f12549c.a()) {
            if (f12550d.contains(Integer.valueOf(bArr.length))) {
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
                this.f12554b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
                this.f12553a = new m(copyOfRange);
                return;
            }
            throw new InvalidKeyException(AbstractC0025m0.n(new StringBuilder("invalid key size: "), bArr.length, " bytes; key must have 64 bytes"));
        }
        throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
    }

    @Override // e3.d
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= 2147483631) {
            Cipher cipher = (Cipher) j.f12563b.f12565a.B("AES/CTR/NoPadding");
            byte[] c6 = c(bArr2, bArr);
            byte[] bArr3 = (byte[]) c6.clone();
            bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
            bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
            cipher.init(1, new SecretKeySpec(this.f12554b, "AES"), new IvParameterSpec(bArr3));
            return AbstractC0401y7.a(c6, cipher.doFinal(bArr));
        }
        throw new GeneralSecurityException("plaintext too long");
    }

    @Override // e3.d
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= 16) {
            Cipher cipher = (Cipher) j.f12563b.f12565a.B("AES/CTR/NoPadding");
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            byte[] bArr3 = (byte[]) copyOfRange.clone();
            bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
            bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
            cipher.init(2, new SecretKeySpec(this.f12554b, "AES"), new IvParameterSpec(bArr3));
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
            byte[] doFinal = cipher.doFinal(copyOfRange2);
            if (copyOfRange2.length == 0 && doFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
                doFinal = new byte[0];
            }
            if (MessageDigest.isEqual(copyOfRange, c(bArr2, doFinal))) {
                return doFinal;
            }
            throw new AEADBadTagException("Integrity check failed.");
        }
        throw new GeneralSecurityException("Ciphertext too short.");
    }

    public final byte[] c(byte[]... bArr) {
        byte[] d6;
        int length = bArr.length;
        m mVar = this.f12553a;
        if (length == 0) {
            return mVar.a(f12552f, 16);
        }
        byte[] a6 = mVar.a(f12551e, 16);
        for (int i6 = 0; i6 < bArr.length - 1; i6++) {
            byte[] bArr2 = bArr[i6];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            a6 = AbstractC0401y7.d(AbstractC0302o7.a(a6), mVar.a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length >= a6.length) {
                int length2 = bArr3.length - a6.length;
                d6 = Arrays.copyOf(bArr3, bArr3.length);
                for (int i7 = 0; i7 < a6.length; i7++) {
                    int i8 = length2 + i7;
                    d6[i8] = (byte) (d6[i8] ^ a6[i7]);
                }
            } else {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
        } else if (bArr3.length < 16) {
            byte[] copyOf = Arrays.copyOf(bArr3, 16);
            copyOf[bArr3.length] = Byte.MIN_VALUE;
            d6 = AbstractC0401y7.d(copyOf, AbstractC0302o7.a(a6));
        } else {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
        return mVar.a(d6, 16);
    }
}
