package p107gc;

import B.l;
import java.io.IOException;
import java.security.PublicKey;
import p183l7.h;

/* JADX INFO: renamed from: gc.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2768l1 implements InterfaceC2815t1, PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0 f28323a;

    public C2768l1(X0 x10) {
        this.f28323a = x10;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2768l1)) {
            return false;
        }
        X0 x10 = this.f28323a;
        int i10 = x10.f28080b;
        X0 x11 = ((C2768l1) obj).f28323a;
        return i10 == x11.f28080b && x10.f28081c == x11.f28081c && x10.f28082d.equals(x11.f28082d);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        X0 x10 = this.f28323a;
        try {
            return new T(new U(m5.f28347c), new S0(x10.f28080b, x10.f28081c, x10.f28082d, C2852z2.c(x10.f28516a))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        X0 x10 = this.f28323a;
        return x10.f28082d.hashCode() + (((x10.f28081c * 37) + x10.f28080b) * 37);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("McEliecePublicKey:\n length of the code         : ");
        X0 x10 = this.f28323a;
        StringBuilder sbL = l.l(h.g(l.l(h.g(sb2, x10.f28080b, "\n"), " error correction capability: "), x10.f28081c, "\n"), " generator matrix           : ");
        sbL.append(x10.f28082d.toString());
        return sbL.toString();
    }
}
