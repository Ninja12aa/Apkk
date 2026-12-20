package X6;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: ChaCha20Poly1305Jce.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements V6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f9558d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9559e = p150j7.k.a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f9560f = p150j7.k.a("070000004041424344454647");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f9561g = p150j7.k.a("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f9562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Provider f9564c;

    private g(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f9558d.isCompatible()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f9562a = new SecretKeySpec(bArr, "ChaCha20");
        this.f9563b = bArr2;
        this.f9564c = provider;
    }

    public static g c(W6.u uVar) {
        return new g(uVar.f9133b.c(V6.p.f8546a), uVar.f9134c.c(), d().getProvider());
    }

    public static Cipher d() {
        Cipher cipherA = p150j7.i.f30617b.f30620a.a("ChaCha20-Poly1305");
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f9560f);
            byte[] bArr = f9559e;
            cipherA.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f9561g;
            if (cipherA.doFinal(bArr2).length == 0) {
                cipherA.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                if (cipherA.doFinal(bArr2).length == 0) {
                    return cipherA;
                }
            }
        } catch (GeneralSecurityException unused) {
        }
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrA = G.a(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f9564c);
        cipher.init(1, this.f9562a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr3 = this.f9563b;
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
        byte[] bArr3 = this.f9563b;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, bArr3.length, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f9564c);
        cipher.init(2, this.f9562a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }
}
