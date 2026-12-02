package r3;

import O2.AbstractC0302o7;
import O2.AbstractC0401y7;
import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p3.InterfaceC1545a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements InterfaceC1545a {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1053c f12566d = EnumC1053c.ALGORITHM_NOT_FIPS;

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f12567a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12568b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f12569c;

    public m(byte[] bArr) {
        r.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f12567a = secretKeySpec;
        if (f12566d.a()) {
            Cipher cipher = (Cipher) j.f12563b.f12565a.B("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] a6 = AbstractC0302o7.a(cipher.doFinal(new byte[16]));
            this.f12568b = a6;
            this.f12569c = AbstractC0302o7.a(a6);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // p3.InterfaceC1545a
    public final byte[] a(byte[] bArr, int i6) {
        byte[] d6;
        if (i6 <= 16) {
            if (f12566d.a()) {
                Cipher cipher = (Cipher) j.f12563b.f12565a.B("AES/ECB/NoPadding");
                cipher.init(1, this.f12567a);
                int max = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
                if (max * 16 == bArr.length) {
                    d6 = AbstractC0401y7.c(bArr, (max - 1) * 16, this.f12568b, 0, 16);
                } else {
                    byte[] copyOfRange = Arrays.copyOfRange(bArr, (max - 1) * 16, bArr.length);
                    if (copyOfRange.length < 16) {
                        byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
                        copyOf[copyOfRange.length] = Byte.MIN_VALUE;
                        d6 = AbstractC0401y7.d(copyOf, this.f12569c);
                    } else {
                        throw new IllegalArgumentException("x must be smaller than a block.");
                    }
                }
                byte[] bArr2 = new byte[16];
                for (int i7 = 0; i7 < max - 1; i7++) {
                    bArr2 = cipher.doFinal(AbstractC0401y7.c(bArr2, 0, bArr, i7 * 16, 16));
                }
                return Arrays.copyOf(cipher.doFinal(AbstractC0401y7.d(d6, bArr2)), i6);
            }
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
