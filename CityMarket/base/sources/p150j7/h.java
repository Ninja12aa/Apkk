package p150j7;

import V6.a;
import V6.l;
import V6.p;
import W6.C1252e;
import W6.C1256i;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import p055d7.G;
import p055d7.J;
import p166k7.b;

/* JADX INFO: compiled from: EncryptThenAuthenticate.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f30613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f30614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f30616d;

    public h(l lVar, l lVar2, int i10) {
        this(lVar, lVar2, i10, new byte[0]);
    }

    private h(l lVar, l lVar2, int i10, byte[] bArr) {
        this.f30613a = lVar;
        this.f30614b = lVar2;
        this.f30615c = i10;
        this.f30616d = bArr;
    }

    public static h c(C1252e c1252e) {
        b bVar = c1252e.f9029b;
        p pVar = p.f8546a;
        byte[] bArrC = bVar.c(pVar);
        C1256i c1256i = c1252e.f9028a;
        a aVar = new a(bArrC, c1256i.f9045c);
        n nVar = new n("HMAC".concat(String.valueOf(c1256i.f9048f)), new SecretKeySpec(c1252e.f9030c.c(pVar), "HMAC"));
        int i10 = c1256i.f9046d;
        return new h(aVar, new o(nVar, i10), i10, c1252e.f9031d.c());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        a aVar = (a) this.f30613a;
        aVar.getClass();
        int length = bArr.length;
        int i10 = aVar.f30577b;
        int i11 = Integer.MAX_VALUE - i10;
        if (length > i11) {
            throw new GeneralSecurityException(Dc.a.k(i11, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i10];
        byte[] bArrA = G.a(i10);
        System.arraycopy(bArrA, 0, bArr3, 0, i10);
        aVar.a(bArr, 0, bArr.length, bArr3, aVar.f30577b, bArrA, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return f.a(this.f30616d, bArr3, this.f30614b.b(f.a(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f30616d;
        int length2 = bArr3.length;
        int i10 = this.f30615c;
        if (length < length2 + i10) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!J.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i10, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f30614b.a(bArrCopyOfRange2, f.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        a aVar = (a) this.f30613a;
        aVar.getClass();
        int length3 = bArrCopyOfRange.length;
        int i11 = aVar.f30577b;
        if (length3 < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr4 = new byte[i11];
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 0, i11);
        int length4 = bArrCopyOfRange.length;
        int i12 = aVar.f30577b;
        byte[] bArr5 = new byte[length4 - i12];
        aVar.a(bArrCopyOfRange, i12, bArrCopyOfRange.length - i12, bArr5, 0, bArr4, false);
        return bArr5;
    }
}
