package p107gc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes3.dex */
public class G2 implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I3 f27726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4 f27727b;

    public G2(C2814t0 c2814t0) throws IOException {
        C2727e2 c2727e2E = C2727e2.e(c2814t0.f28423b.f27998b);
        C4 c10 = c2727e2E.f28217c.f27997a;
        this.f27727b = c10;
        A3 a3E = A3.e((o5) c2814t0.f());
        try {
            I3.b bVar = new I3.b(new C2817t3(c2727e2E.f28216b, C2807s.b(c10)));
            int i10 = a3E.f27630a;
            byte[] bArr = a3E.f27635f;
            bVar.f27755b = i10;
            bVar.f27756c = C2852z2.o(C2761k0.d(a3E.f27631b));
            bVar.f27757d = C2852z2.o(C2761k0.d(a3E.f27632c));
            bVar.f27758e = C2852z2.o(C2761k0.d(a3E.f27633d));
            bVar.f27759f = C2852z2.o(C2761k0.d(a3E.f27634e));
            if (C2761k0.d(bArr) != null) {
                bVar.f27760g = (T2) new ObjectInputStream(new ByteArrayInputStream(C2761k0.d(bArr))).readObject();
            }
            this.f27726a = new I3(bVar);
        } catch (ClassNotFoundException e10) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
        }
    }

    public final A3 a() {
        I3 i10 = this.f27726a;
        byte[] bArrA = i10.a();
        C2817t3 c2817t3 = i10.f27748a;
        int iA = c2817t3.a();
        int i11 = c2817t3.f28428b;
        int iA2 = (int) C2852z2.a(4, bArrA);
        if (!C2852z2.m(i11, iA2)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrS = C2852z2.s(4, iA, bArrA);
        int i12 = iA + 4;
        byte[] bArrS2 = C2852z2.s(i12, iA, bArrA);
        int i13 = i12 + iA;
        byte[] bArrS3 = C2852z2.s(i13, iA, bArrA);
        int i14 = i13 + iA;
        byte[] bArrS4 = C2852z2.s(i14, iA, bArrA);
        int i15 = i14 + iA;
        return new A3(iA2, bArrS, bArrS2, bArrS3, bArrS4, C2852z2.s(i15, bArrA.length - i15, bArrA));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G2)) {
            return false;
        }
        G2 g10 = (G2) obj;
        return this.f27727b.equals(g10.f27727b) && C2761k0.c(this.f27726a.a(), g10.f27726a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new C2814t0(new U(m5.f28350f, new C2727e2(this.f27726a.f27748a.f28428b, new U(this.f27727b))), a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (C2761k0.f(this.f27726a.a()) * 37) + this.f27727b.f27645a.hashCode();
    }
}
