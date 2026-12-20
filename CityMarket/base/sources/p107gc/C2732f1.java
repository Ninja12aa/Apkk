package p107gc;

import java.io.IOException;
import java.security.PrivateKey;

/* JADX INFO: renamed from: gc.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2732f1 implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f28230a;

    public C2732f1(L0 l9) {
        this.f28230a = l9;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2732f1)) {
            return false;
        }
        L0 l9 = this.f28230a;
        int i10 = l9.f27829b;
        L0 l10 = ((C2732f1) obj).f28230a;
        return i10 == l10.f27829b && l9.f27830c == l10.f27830c && l9.f27831d.equals(l10.f27831d) && l9.f27832e.equals(l10.f27832e) && l9.f27833f.equals(l10.f27833f) && l9.f27834g.equals(l10.f27834g);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            L0 l9 = this.f28230a;
            return new C2814t0(new U(m5.f28347c), new F0(l9.f27829b, l9.f27830c, l9.f27831d, l9.f27832e, l9.f27833f, C2852z2.c(l9.f28516a))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        L0 l9 = this.f28230a;
        return l9.f27834g.hashCode() + ((l9.f27833f.f28097a.hashCode() + ((l9.f27832e.hashCode() + (((((l9.f27830c * 37) + l9.f27829b) * 37) + l9.f27831d.f27865b) * 37)) * 37)) * 37);
    }
}
