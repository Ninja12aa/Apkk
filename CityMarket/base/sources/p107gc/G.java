package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class G extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27718a;

    public G(byte[] bArr) {
        this.f27718a = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.b(23);
        byte[] bArr = this.f27718a;
        int length = bArr.length;
        w10.g(length);
        for (int i10 = 0; i10 != length; i10++) {
            w10.b(bArr[i10]);
        }
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof G)) {
            return false;
        }
        return C2761k0.c(this.f27718a, ((G) o5Var).f27718a);
    }

    @Override // p107gc.o5
    public final int h() {
        int length = this.f27718a.length;
        return C2849z.a(length) + 1 + length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f27718a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return L.c(this.f27718a);
    }
}
