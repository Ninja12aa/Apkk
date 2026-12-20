package X6;

import W6.K;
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

/* JADX INFO: compiled from: XChaCha20Poly1305Jce.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements V6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f9591d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Provider f9594c;

    private w(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f9591d.isCompatible()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f9592a = bArr;
        this.f9593b = bArr2;
        this.f9594c = provider;
    }

    public static w c(K k10) {
        return new w(k10.f9014b.c(V6.p.f8546a), k10.f9015c.c(), g.d().getProvider());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrA = G.a(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(i.a(this.f9592a, bArrA), "ChaCha20");
        byte[] bArr3 = new byte[12];
        System.arraycopy(bArrA, 16, bArr3, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = g.f9558d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f9594c);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr4 = this.f9593b;
        if (outputSize > 2147483623 - bArr4.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + 24 + outputSize);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr4.length, 24);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr4.length + 24) == outputSize) {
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
        byte[] bArr3 = this.f9593b;
        if (length < bArr3.length + 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, bArr3.length, bArr4, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(i.a(this.f9592a, bArr4), "ChaCha20");
        byte[] bArr5 = new byte[12];
        System.arraycopy(bArr4, 16, bArr5, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = g.f9558d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f9594c);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 24, (bArr.length - bArr3.length) - 24);
    }
}
