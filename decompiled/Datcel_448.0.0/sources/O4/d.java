package O4;

import B2.v;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class d implements C4.c {

    /* renamed from: c, reason: collision with root package name */
    public static final List f5023c = Arrays.asList(64);

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f5024d = new byte[16];

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f5025e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public final s3.k f5026a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f5027b;

    public d(byte[] bArr) {
        if (!v.a(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (!f5023c.contains(Integer.valueOf(bArr.length))) {
            throw new InvalidKeyException(v.m(new StringBuilder("invalid key size: "), bArr.length, " bytes; key must have 64 bytes"));
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f5027b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f5026a = new s3.k(copyOfRange);
    }

    @Override // C4.c
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) i.f5034b.f5036a.o("AES/CTR/NoPadding");
        byte[] c3 = c(bArr2, bArr);
        byte[] bArr3 = (byte[]) c3.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(1, new SecretKeySpec(this.f5027b, "AES"), new IvParameterSpec(bArr3));
        return u2.i.n(c3, cipher.doFinal(bArr));
    }

    @Override // C4.c
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) i.f5034b.f5036a.o("AES/CTR/NoPadding");
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) copyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(2, new SecretKeySpec(this.f5027b, "AES"), new IvParameterSpec(bArr3));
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

    public final byte[] c(byte[]... bArr) {
        byte[] G8;
        int length = bArr.length;
        s3.k kVar = this.f5026a;
        if (length == 0) {
            return kVar.j(f5025e, 16);
        }
        byte[] j9 = kVar.j(f5024d, 16);
        for (int i9 = 0; i9 < bArr.length - 1; i9++) {
            byte[] bArr2 = bArr[i9];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            j9 = u2.i.G(AbstractC1195i.i(j9), kVar.j(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < j9.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - j9.length;
            G8 = Arrays.copyOf(bArr3, bArr3.length);
            for (int i10 = 0; i10 < j9.length; i10++) {
                int i11 = length2 + i10;
                G8[i11] = (byte) (G8[i11] ^ j9[i10]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(bArr3, 16);
            copyOf[bArr3.length] = Byte.MIN_VALUE;
            G8 = u2.i.G(copyOf, AbstractC1195i.i(j9));
        }
        return kVar.j(G8, 16);
    }
}
