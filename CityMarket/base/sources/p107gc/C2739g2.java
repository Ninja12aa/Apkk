package p107gc;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: renamed from: gc.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2739g2 implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f28240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5 f28241b;

    public C2739g2(C2814t0 c2814t0) {
        this.f28240a = a5.e(c2814t0.f28423b.f27998b).f28140b.f27997a;
        this.f28241b = new g5(P4.s(c2814t0.f()).t());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2739g2)) {
            return false;
        }
        C2739g2 c2739g2 = (C2739g2) obj;
        return this.f28240a.equals(c2739g2.f28240a) && C2761k0.c(C2761k0.d(this.f28241b.f28243a), C2761k0.d(c2739g2.f28241b.f28243a));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new C2814t0(new U(m5.f28348d, new a5(new U(this.f28240a))), new R4(C2761k0.d(this.f28241b.f28243a))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (C2761k0.f(C2761k0.d(this.f28241b.f28243a)) * 37) + this.f28240a.f27645a.hashCode();
    }
}
