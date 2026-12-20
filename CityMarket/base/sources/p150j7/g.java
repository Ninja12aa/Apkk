package p150j7;

import V6.a;
import V6.p;
import W6.u;
import X6.m;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p055d7.G;
import p055d7.J;

/* JADX INFO: compiled from: ChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f30611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30612b;

    public g(byte[] bArr) {
        this(bArr, new byte[0]);
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f30611a = new m(bArr);
        this.f30612b = bArr2;
    }

    public static g c(u uVar) {
        return new g(uVar.f9133b.c(p.f8546a), uVar.f9134c.c());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
        byte[] bArrA = G.a(12);
        byteBufferAllocate.put(bArrA);
        this.f30611a.b(byteBufferAllocate, bArrA, bArr, bArr2);
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr3 = this.f30612b;
        return bArr3.length == 0 ? bArrArray : f.a(bArr3, bArrArray);
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f30612b;
        if (bArr3.length == 0) {
            return d(bArr, bArr2);
        }
        if (J.a(bArr3, bArr)) {
            return d(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public final byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return this.f30611a.a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }
}
