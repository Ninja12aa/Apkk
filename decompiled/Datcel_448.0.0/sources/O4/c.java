package O4;

import B2.v;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class c implements C4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5021a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5022b;

    public c(byte[] bArr, int i9) {
        this.f5021a = i9;
        switch (i9) {
            case 1:
                this.f5022b = new E4.f(bArr, 0);
                return;
            case 2:
                this.f5022b = new E4.f(bArr, 1);
                return;
            default:
                if (!v.b(2)) {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                this.f5022b = new E4.c(bArr);
                return;
        }
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f5021a) {
            case 0:
                byte[] a2 = n.a(12);
                E4.c cVar = (E4.c) this.f5022b;
                cVar.getClass();
                if (a2.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                boolean z8 = cVar.f2057b;
                byte[] bArr3 = new byte[z8 ? bArr.length + 28 : bArr.length + 16];
                if (z8) {
                    System.arraycopy(a2, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec a4 = E4.c.a(a2);
                E4.b bVar = E4.c.f2055c;
                ((Cipher) bVar.get()).init(1, cVar.f2056a, a4);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) bVar.get()).updateAAD(bArr2);
                }
                int doFinal = ((Cipher) bVar.get()).doFinal(bArr, 0, bArr.length, bArr3, z8 ? 12 : 0);
                if (doFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(U4.e.g("encryption failed; GCM tag must be 16 bytes, but got only ", doFinal - bArr.length, " bytes"));
            case 1:
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] a6 = n.a(12);
                allocate.put(a6);
                ((E4.f) this.f5022b).i(allocate, a6, bArr, bArr2);
                return allocate.array();
            default:
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] a9 = n.a(24);
                allocate2.put(a9);
                ((E4.f) this.f5022b).i(allocate2, a9, bArr, bArr2);
                return allocate2.array();
        }
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        switch (this.f5021a) {
            case 0:
                byte[] copyOf = Arrays.copyOf(bArr, 12);
                E4.c cVar = (E4.c) this.f5022b;
                cVar.getClass();
                if (copyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                boolean z8 = cVar.f2057b;
                if (bArr.length < (z8 ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z8 && !ByteBuffer.wrap(copyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec a2 = E4.c.a(copyOf);
                E4.b bVar = E4.c.f2055c;
                ((Cipher) bVar.get()).init(2, cVar.f2056a, a2);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) bVar.get()).updateAAD(bArr2);
                }
                int i9 = z8 ? 12 : 0;
                int length = bArr.length;
                if (z8) {
                    length -= 12;
                }
                return ((Cipher) bVar.get()).doFinal(bArr, i9, length);
            case 1:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((E4.f) this.f5022b).h(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
            default:
                if (bArr.length < 40) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((E4.f) this.f5022b).h(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
    }
}
