package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class j5 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28304a;

    public j5(byte[] bArr) {
        this.f28304a = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(19, this.f28304a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof j5) {
            return C2761k0.c(this.f28304a, ((j5) o5Var).f28304a);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28304a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f28304a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return L.c(this.f28304a);
    }
}
