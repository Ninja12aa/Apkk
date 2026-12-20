package X6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: AesGcmSiv.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements V6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f9546d = p150j7.k.a("7a806c");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9547e = p150j7.k.a("46bb91c3c5");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f9548f = p150j7.k.a("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f9549g = p150j7.k.a("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f9550h = p150j7.k.a("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Cipher> f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecretKeySpec f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9553c;

    /* JADX INFO: compiled from: AesGcmSiv.java */
    public interface a<T> {
        Cipher get();
    }

    private e(byte[] bArr, byte[] bArr2, a<Cipher> aVar) throws InvalidAlgorithmParameterException {
        this.f9553c = bArr2;
        p150j7.p.a(bArr.length);
        this.f9552b = new SecretKeySpec(bArr, "AES");
        this.f9551a = aVar;
    }

    public static e c(W6.r rVar, a aVar) {
        if (d(aVar.get())) {
            return new e(rVar.f9114b.c(V6.p.f8546a), rVar.f9115c.c(), aVar);
        }
        throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
    }

    public static boolean d(Cipher cipher) {
        try {
            byte[] bArr = f9549g;
            cipher.init(2, new SecretKeySpec(f9548f, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f9547e);
            byte[] bArr2 = f9550h;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f9546d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = this.f9551a.get();
        int length = bArr.length;
        byte[] bArr3 = this.f9553c;
        if (length > 2147483619 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] bArrA = G.a(12);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr3.length, 12);
        cipher.init(1, this.f9552b, new GCMParameterSpec(128, bArrA, 0, bArrA.length));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int iDoFinal = cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + 12);
        if (iDoFinal == bArr.length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(p183l7.i.h("encryption failed; AES-GCM-SIV tag must be 16 bytes, but got only ", iDoFinal - bArr.length, " bytes"));
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f9553c;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = this.f9551a.get();
        cipher.init(2, this.f9552b, new GCMParameterSpec(128, bArr, bArr3.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }
}
