package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Z2 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28114c;

    public Z2(boolean z10, int i10, byte[] bArr) {
        this.f28112a = z10;
        this.f28113b = i10;
        this.f28114c = C2761k0.d(bArr);
    }

    @Override // p107gc.o5
    public void f(W4 w10) throws IOException {
        w10.c(this.f28112a ? 96 : 64, this.f28113b);
        byte[] bArr = this.f28114c;
        w10.g(bArr.length);
        w10.f28076a.write(bArr);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof Z2)) {
            return false;
        }
        Z2 z10 = (Z2) o5Var;
        return this.f28112a == z10.f28112a && this.f28113b == z10.f28113b && C2761k0.c(this.f28114c, z10.f28114c);
    }

    @Override // p107gc.o5
    public final int h() {
        int iC = C2849z.c(this.f28113b);
        byte[] bArr = this.f28114c;
        return C2849z.a(bArr.length) + iC + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        boolean z10 = this.f28112a;
        return ((z10 ? 1 : 0) ^ this.f28113b) ^ C2761k0.f(this.f28114c);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return this.f28112a;
    }
}
