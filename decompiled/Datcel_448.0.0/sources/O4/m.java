package O4;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class m implements C4.j {

    /* renamed from: a, reason: collision with root package name */
    public final M4.a f5038a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5039b;

    public m(M4.a aVar, int i9) {
        this.f5038a = aVar;
        this.f5039b = i9;
        if (i9 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.j(new byte[0], i9);
    }

    @Override // C4.j
    public final void a(byte[] bArr, byte[] bArr2) {
        if (!MessageDigest.isEqual(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // C4.j
    public final byte[] b(byte[] bArr) {
        return this.f5038a.j(bArr, this.f5039b);
    }
}
