package r3;

import B.AbstractC0025m0;
import e3.InterfaceC0922a;
import i3.EnumC1053c;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC0922a {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1053c f12547b = EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: a, reason: collision with root package name */
    public final g3.b f12548a;

    public c(byte[] bArr) {
        if (f12547b.a()) {
            this.f12548a = new g3.b(bArr);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        int length;
        int i6;
        byte[] a6 = q.a(12);
        g3.b bVar = this.f12548a;
        boolean z3 = bVar.f7608b;
        if (a6.length == 12) {
            if (bArr.length <= 2147483619) {
                if (z3) {
                    length = bArr.length + 28;
                } else {
                    length = bArr.length + 16;
                }
                byte[] bArr3 = new byte[length];
                if (z3) {
                    System.arraycopy(a6, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec a7 = g3.b.a(a6);
                G2.j jVar = g3.b.f7606d;
                ((Cipher) jVar.get()).init(1, bVar.f7607a, a7);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) jVar.get()).updateAAD(bArr2);
                }
                if (z3) {
                    i6 = 12;
                } else {
                    i6 = 0;
                }
                int doFinal = ((Cipher) jVar.get()).doFinal(bArr, 0, bArr.length, bArr3, i6);
                if (doFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(AbstractC0025m0.k("encryption failed; GCM tag must be 16 bytes, but got only ", doFinal - bArr.length, " bytes"));
            }
            throw new GeneralSecurityException("plaintext too long");
        }
        throw new GeneralSecurityException("iv is wrong size");
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int i6;
        byte[] copyOf = Arrays.copyOf(bArr, 12);
        g3.b bVar = this.f12548a;
        boolean z3 = bVar.f7608b;
        if (copyOf.length == 12) {
            if (z3) {
                i6 = 28;
            } else {
                i6 = 16;
            }
            if (bArr.length >= i6) {
                int i7 = 0;
                if (z3 && !ByteBuffer.wrap(copyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec a6 = g3.b.a(copyOf);
                G2.j jVar = g3.b.f7606d;
                ((Cipher) jVar.get()).init(2, bVar.f7607a, a6);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) jVar.get()).updateAAD(bArr2);
                }
                if (z3) {
                    i7 = 12;
                }
                int length = bArr.length;
                if (z3) {
                    length -= 12;
                }
                return ((Cipher) jVar.get()).doFinal(bArr, i7, length);
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new GeneralSecurityException("iv is wrong size");
    }
}
