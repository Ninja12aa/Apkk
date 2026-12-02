package r3;

import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1053c f12535d = EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: e, reason: collision with root package name */
    public static final G2.j f12536e = new G2.j(7);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f12537a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12538b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12539c;

    public a(byte[] bArr, int i6) {
        if (f12535d.a()) {
            r.a(bArr.length);
            this.f12537a = new SecretKeySpec(bArr, "AES");
            int blockSize = ((Cipher) f12536e.get()).getBlockSize();
            this.f12539c = blockSize;
            if (i6 >= 12 && i6 <= blockSize) {
                this.f12538b = i6;
                return;
            }
            throw new GeneralSecurityException("invalid IV size");
        }
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }

    public final void a(byte[] bArr, int i6, int i7, byte[] bArr2, int i8, byte[] bArr3, boolean z3) {
        Cipher cipher = (Cipher) f12536e.get();
        byte[] bArr4 = new byte[this.f12539c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f12538b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f12537a;
        if (z3) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i6, i7, bArr2, i8) == i7) {
        } else {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
