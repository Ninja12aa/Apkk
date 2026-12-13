package F4;

import E4.b;
import O4.n;
import O4.o;
import U4.e;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class a implements C4.a {

    /* renamed from: b, reason: collision with root package name */
    public static final b f2247b = new b(2);

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f2248c;

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f2249a;

    static {
        boolean z8;
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            z8 = true;
        } catch (ClassNotFoundException unused) {
            z8 = false;
        }
        f2248c = z8;
    }

    public a(byte[] bArr) {
        o.a(bArr.length);
        this.f2249a = new SecretKeySpec(bArr, "AES");
    }

    public static AlgorithmParameterSpec c(byte[] bArr, int i9) {
        if (f2248c) {
            return new GCMParameterSpec(128, bArr, 0, i9);
        }
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            return new IvParameterSpec(bArr, 0, i9);
        }
        throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] a2 = n.a(12);
        System.arraycopy(a2, 0, bArr3, 0, 12);
        AlgorithmParameterSpec c3 = c(a2, a2.length);
        b bVar = f2247b;
        ((Cipher) bVar.get()).init(1, this.f2249a, c3);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        int doFinal = ((Cipher) bVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (doFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(e.g("encryption failed; GCM tag must be 16 bytes, but got only ", doFinal - bArr.length, " bytes"));
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec c3 = c(bArr, 12);
        b bVar = f2247b;
        ((Cipher) bVar.get()).init(2, this.f2249a, c3);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        return ((Cipher) bVar.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
