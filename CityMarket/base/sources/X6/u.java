package X6;

import W6.H;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: XAesGcm.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements V6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p102g7.c f9586c;

    private u(byte[] bArr, p166k7.a aVar, int i10) {
        this.f9586c = p150j7.m.b(p102g7.a.d(p102g7.b.b(bArr.length), p166k7.b.a(bArr, V6.p.f8546a)));
        this.f9584a = aVar.c();
        this.f9585b = i10;
    }

    public static u c(H h10) throws GeneralSecurityException {
        int i10 = h10.f9002a.f9009b;
        if (i10 < 8 || i10 > 12) {
            throw new GeneralSecurityException("invalid salt size");
        }
        return new u(h10.f9003b.c(V6.p.f8546a), h10.f9004c, h10.f9002a.f9009b);
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        int i10 = this.f9585b;
        int i11 = i10 + 12;
        byte[] bArrA = G.a(i11);
        byte[] bArrCopyOf = Arrays.copyOf(bArrA, i10);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, i10, i11);
        j jVar = new j(d(bArrCopyOf));
        byte[] bArr3 = this.f9584a;
        int length = bArr3.length + i10 + bArrCopyOfRange.length;
        if (bArrCopyOfRange.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = c.a(0, bArrCopyOfRange.length, bArrCopyOfRange);
        Cipher cipher = c.f9541a.get();
        cipher.init(1, jVar.f9571a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        if (outputSize > Integer.MAX_VALUE - length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr4 = new byte[length + outputSize];
        if (cipher.doFinal(bArr, 0, bArr.length, bArr4, length) != outputSize) {
            throw new GeneralSecurityException("not enough data written");
        }
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        System.arraycopy(bArrA, 0, bArr4, bArr3.length, bArrA.length);
        return bArr4;
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f9584a;
        int length2 = bArr3.length;
        int i10 = this.f9585b;
        if (length < length2 + i10 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int length3 = bArr3.length + i10;
        j jVar = new j(d(Arrays.copyOfRange(bArr, bArr3.length, length3)));
        int i11 = length3 + 12;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length3, i11);
        if (bArrCopyOfRange.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr.length < length3 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = c.a(0, bArrCopyOfRange.length, bArrCopyOfRange);
        Cipher cipher = c.f9541a.get();
        cipher.init(2, jVar.f9571a, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, i11, bArr.length - i11);
    }

    public final byte[] d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        p102g7.c cVar = this.f9586c;
        System.arraycopy(cVar.a(16, bArr2), 0, bArr4, 0, 16);
        System.arraycopy(cVar.a(16, bArr3), 0, bArr4, 16, 16);
        return bArr4;
    }
}
