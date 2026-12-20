package p107gc;

import java.io.IOException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes3.dex */
public class A2 implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f27628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S2 f27629b;

    public A2(T t10) {
        C2804r2 c2804r2E = C2804r2.e(t10.f27979a.f27998b);
        C4 c10 = c2804r2E.f28411d.f27997a;
        this.f27628a = c10;
        Q3 q3E = Q3.e(t10.f());
        S2.b bVar = new S2.b(new C2846y2(c2804r2E.f28409b, c2804r2E.f28410c, C2807s.b(c10)));
        bVar.f27968c = C2852z2.o(C2761k0.d(q3E.f27949a));
        bVar.f27967b = C2852z2.o(C2761k0.d(q3E.f27950b));
        this.f27629b = new S2(bVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A2)) {
            return false;
        }
        A2 a10 = (A2) obj;
        return this.f27628a.equals(a10.f27628a) && C2761k0.c(this.f27629b.a(), a10.f27629b.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        S2 s10 = this.f27629b;
        try {
            C4 c10 = m5.f28351g;
            C2846y2 c2846y2 = s10.f27963a;
            return new T(new U(c10, new C2804r2(c2846y2.f28519b, c2846y2.f28520c, new U(this.f27628a))), new Q3(C2852z2.o(s10.f27965c), C2852z2.o(s10.f27964b))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (C2761k0.f(this.f27629b.a()) * 37) + this.f27628a.f27645a.hashCode();
    }
}
