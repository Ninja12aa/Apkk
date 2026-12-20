package p107gc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.security.PrivateKey;

/* JADX INFO: renamed from: gc.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2816t2 implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f28425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2 f28426b;

    public C2816t2(C2814t0 c2814t0) throws IOException {
        C2804r2 c2804r2E = C2804r2.e(c2814t0.f28423b.f27998b);
        C4 c10 = c2804r2E.f28411d.f27997a;
        this.f28425a = c10;
        A3 a3E = A3.e((o5) c2814t0.f());
        try {
            L2.b bVar = new L2.b(new C2846y2(c2804r2E.f28409b, c2804r2E.f28410c, C2807s.b(c10)));
            int i10 = a3E.f27630a;
            byte[] bArr = a3E.f27635f;
            bVar.f27853b = i10;
            bVar.f27854c = C2852z2.o(C2761k0.d(a3E.f27631b));
            bVar.f27855d = C2852z2.o(C2761k0.d(a3E.f27632c));
            bVar.f27856e = C2852z2.o(C2761k0.d(a3E.f27633d));
            bVar.f27857f = C2852z2.o(C2761k0.d(a3E.f27634e));
            if (C2761k0.d(bArr) != null) {
                bVar.f27858g = (C2704a3) new ObjectInputStream(new ByteArrayInputStream(C2761k0.d(bArr))).readObject();
            }
            this.f28426b = new L2(bVar);
        } catch (ClassNotFoundException e10) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
        }
    }

    public final E2 a() {
        L2 l9 = this.f28426b;
        byte[] bArrA = l9.a();
        C2846y2 c2846y2 = l9.f27845a;
        int iA = c2846y2.f28518a.a();
        int i10 = c2846y2.f28519b;
        int i11 = (i10 + 7) / 8;
        int iA2 = (int) C2852z2.a(i11, bArrA);
        if (!C2852z2.m(i10, iA2)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrS = C2852z2.s(i11, iA, bArrA);
        int i12 = i11 + iA;
        byte[] bArrS2 = C2852z2.s(i12, iA, bArrA);
        int i13 = i12 + iA;
        byte[] bArrS3 = C2852z2.s(i13, iA, bArrA);
        int i14 = i13 + iA;
        byte[] bArrS4 = C2852z2.s(i14, iA, bArrA);
        int i15 = i14 + iA;
        return new E2(iA2, bArrS, bArrS2, bArrS3, bArrS4, C2852z2.s(i15, bArrA.length - i15, bArrA));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2816t2)) {
            return false;
        }
        C2816t2 c2816t2 = (C2816t2) obj;
        return this.f28425a.equals(c2816t2.f28425a) && C2761k0.c(this.f28426b.a(), c2816t2.f28426b.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C4 c10 = m5.f28351g;
            C2846y2 c2846y2 = this.f28426b.f27845a;
            return new C2814t0(new U(c10, new C2804r2(c2846y2.f28519b, c2846y2.f28520c, new U(this.f28425a))), a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (C2761k0.f(this.f28426b.a()) * 37) + this.f28425a.f27645a.hashCode();
    }
}
