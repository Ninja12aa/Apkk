package p107gc;

import java.io.IOException;
import java.security.PrivateKey;

/* JADX INFO: renamed from: gc.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2786o1 implements InterfaceC2815t1, PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2833w1 f28360a;

    public C2786o1(C2833w1 c2833w1) {
        this.f28360a = c2833w1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2786o1)) {
            return false;
        }
        C2786o1 c2786o1 = (C2786o1) obj;
        C2833w1 c2833w1 = this.f28360a;
        int i10 = c2833w1.f28444a;
        C2833w1 c2833w2 = c2786o1.f28360a;
        if (i10 != c2833w2.f28444a || c2833w1.f28445b != c2833w2.f28445b || !c2833w1.f28446c.equals(c2833w2.f28446c)) {
            return false;
        }
        C2719d0 c2719d0 = c2833w1.f28447d;
        C2833w1 c2833w3 = c2786o1.f28360a;
        return c2719d0.equals(c2833w3.f28447d) && c2833w1.f28448e.equals(c2833w3.f28448e) && c2833w1.f28449f.equals(c2833w3.f28449f) && c2833w1.f28450g.equals(c2833w3.f28450g);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C2833w1 c2833w1 = this.f28360a;
        try {
            return new C2814t0(new U(m5.f28346b), new C2798q1(c2833w1.f28444a, c2833w1.f28445b, c2833w1.f28446c, c2833w1.f28447d, c2833w1.f28449f, c2833w1.f28450g, c2833w1.f28448e)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C2833w1 c2833w1 = this.f28360a;
        return c2833w1.f28448e.hashCode() + ((c2833w1.f28450g.f28097a.hashCode() + ((c2833w1.f28449f.f28097a.hashCode() + ((c2833w1.f28447d.hashCode() + (((((c2833w1.f28445b * 37) + c2833w1.f28444a) * 37) + c2833w1.f28446c.f27865b) * 37)) * 37)) * 37)) * 37);
    }
}
