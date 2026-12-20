package p107gc;

import java.io.IOException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes3.dex */
public class M2 implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3 f27873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4 f27874b;

    public M2(T t10) {
        C2727e2 c2727e2E = C2727e2.e(t10.f27979a.f27998b);
        C4 c10 = c2727e2E.f28217c.f27997a;
        this.f27874b = c10;
        Q3 q3E = Q3.e(t10.f());
        X3.b bVar = new X3.b(new C2817t3(c2727e2E.f28216b, C2807s.b(c10)));
        bVar.f28096c = C2852z2.o(C2761k0.d(q3E.f27949a));
        bVar.f28095b = C2852z2.o(C2761k0.d(q3E.f27950b));
        this.f27873a = new X3(bVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M2)) {
            return false;
        }
        M2 m10 = (M2) obj;
        return this.f27874b.equals(m10.f27874b) && C2761k0.c(this.f27873a.a(), m10.f27873a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        X3 x10 = this.f27873a;
        try {
            return new T(new U(m5.f28350f, new C2727e2(x10.f28091a.f28428b, new U(this.f27874b))), new Q3(C2852z2.o(x10.f28093c), C2852z2.o(x10.f28092b))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (C2761k0.f(this.f27873a.a()) * 37) + this.f27874b.f27645a.hashCode();
    }
}
