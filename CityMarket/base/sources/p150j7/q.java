package p150j7;

import V6.a;
import W6.K;
import X6.p;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: XChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f30638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30639b;

    public q(byte[] bArr) {
        this(bArr, new byte[0]);
    }

    private q(byte[] bArr, byte[] bArr2) {
        this.f30638a = new p(bArr);
        this.f30639b = bArr2;
    }

    public static q c(K k10) {
        return new q(k10.f9014b.c(V6.p.f8546a), k10.f9015c.c());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrA = G.a(24);
        byteBufferAllocate.put(bArrA);
        this.f30638a.b(byteBufferAllocate, bArrA, bArr, bArr2);
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr3 = this.f30639b;
        return bArr3.length == 0 ? bArrArray : f.a(bArr3, bArrArray);
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f30639b;
        if (bArr3.length == 0) {
            return d(bArr, bArr2);
        }
        if (J.a(bArr3, bArr)) {
            return d(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public final byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.f30638a.a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }
}
