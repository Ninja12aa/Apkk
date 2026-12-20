package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2789o4 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28366a;

    public C2789o4(byte[] bArr) {
        this.f28366a = C2761k0.d(bArr);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(25, this.f28366a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof C2789o4) {
            return C2761k0.c(this.f28366a, ((C2789o4) o5Var).f28366a);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28366a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f28366a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }
}
