package E4;

import B2.v;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2061c;

    public f(byte[] bArr, int i9) {
        this.f2061c = i9;
        if (!v.a(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f2062a = m(bArr, 1);
        this.f2063b = m(bArr, 0);
    }

    @Override // E4.g
    public final e m(byte[] bArr, int i9) {
        switch (this.f2061c) {
            case 0:
                return new d(bArr, i9, 0);
            default:
                return new d(bArr, i9, 1);
        }
    }
}
