package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class Y3 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28104a;

    public Y3(byte[] bArr) {
        this.f28104a = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(24, this.f28104a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof Y3)) {
            return false;
        }
        return C2761k0.c(this.f28104a, ((Y3) o5Var).f28104a);
    }

    @Override // p107gc.o5
    public final int h() {
        int length = this.f28104a.length;
        return C2849z.a(length) + 1 + length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f28104a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }
}
