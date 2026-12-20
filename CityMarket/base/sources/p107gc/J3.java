package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class J3 extends o5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J3[] f27811b = new J3[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27812a;

    public J3(byte[] bArr) {
        if (!A0.a() && C2777m4.t(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        this.f27812a = C2761k0.d(bArr);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(10, this.f27812a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof J3) {
            return C2761k0.c(this.f27812a, ((J3) o5Var).f27812a);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f27812a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f27812a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }
}
