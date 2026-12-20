package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2707b0 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28142a;

    public C2707b0(byte[] bArr) {
        this.f28142a = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(26, this.f28142a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof C2707b0)) {
            return false;
        }
        return C2761k0.c(this.f28142a, ((C2707b0) o5Var).f28142a);
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28142a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f28142a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return L.c(this.f28142a);
    }
}
