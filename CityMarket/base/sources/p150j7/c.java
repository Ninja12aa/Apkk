package p150j7;

import V6.a;
import V6.p;
import W6.n;
import W6.q;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: AesGcmJce.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f30585c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f30586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30587b;

    public c(byte[] bArr) {
        this(bArr, p166k7.a.b(new byte[0]));
    }

    private c(byte[] bArr, p166k7.a aVar) throws GeneralSecurityException {
        if (!f30585c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        X6.c.a aVar2 = X6.c.f9541a;
        p.a(bArr.length);
        this.f30586a = new SecretKeySpec(bArr, "AES");
        this.f30587b = aVar.c();
    }

    public static c c(n nVar) throws GeneralSecurityException {
        q qVar = nVar.f9088a;
        if (qVar.f9102b != 12) {
            throw new GeneralSecurityException(Dc.a.k(qVar.f9102b, "Expected IV Size 12, got "));
        }
        if (qVar.f9103c != 16) {
            throw new GeneralSecurityException(Dc.a.k(qVar.f9103c, "Expected tag Size 16, got "));
        }
        return new c(nVar.f9089b.c(p.f8546a), nVar.f9090c);
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrA = G.a(12);
        AlgorithmParameterSpec algorithmParameterSpecA = X6.c.a(0, bArrA.length, bArrA);
        Cipher cipher = X6.c.f9541a.get();
        cipher.init(1, this.f30586a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr3 = this.f30587b;
        if (outputSize > 2147483635 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr3.length, 12);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f30587b;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = X6.c.a(bArr3.length, 12, bArr);
        Cipher cipher = X6.c.f9541a.get();
        cipher.init(2, this.f30586a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }
}
