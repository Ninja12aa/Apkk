package O4;

import B2.v;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: d, reason: collision with root package name */
    public static final E4.b f5011d = new E4.b(4);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f5012a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5013b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5014c;

    public a(byte[] bArr, int i9) {
        if (!v.b(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        o.a(bArr.length);
        this.f5012a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f5011d.get()).getBlockSize();
        this.f5014c = blockSize;
        if (i9 < 12 || i9 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f5013b = i9;
    }

    public final void a(byte[] bArr, int i9, int i10, byte[] bArr2, int i11, byte[] bArr3, boolean z8) {
        Cipher cipher = (Cipher) f5011d.get();
        byte[] bArr4 = new byte[this.f5014c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f5013b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f5012a;
        if (z8) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i9, i10, bArr2, i11) != i10) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
