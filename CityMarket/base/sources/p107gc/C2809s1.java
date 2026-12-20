package p107gc;

import B.l;
import java.io.IOException;
import java.security.PublicKey;
import p183l7.h;

/* JADX INFO: renamed from: gc.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2809s1 implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I1 f28413a;

    public C2809s1(I1 i10) {
        this.f28413a = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2809s1)) {
            return false;
        }
        I1 i10 = this.f28413a;
        int i11 = i10.f27744a;
        I1 i12 = ((C2809s1) obj).f28413a;
        return i11 == i12.f27744a && i10.f27745b == i12.f27745b && i10.f27746c.equals(i12.f27746c);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        I1 i10 = this.f28413a;
        try {
            return new T(new U(m5.f28346b), new C1(i10.f27744a, i10.f27745b, i10.f27746c)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        I1 i10 = this.f28413a;
        return i10.f27746c.hashCode() + (((i10.f27745b * 37) + i10.f27744a) * 37);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("McEliecePublicKey:\n length of the code         : ");
        I1 i10 = this.f28413a;
        StringBuilder sbL = l.l(h.g(l.l(h.g(sb2, i10.f27744a, "\n"), " error correction capability: "), i10.f27745b, "\n"), " generator matrix           : ");
        sbL.append(i10.f27746c);
        return sbL.toString();
    }
}
