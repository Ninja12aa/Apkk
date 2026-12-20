package nc;

/* loaded from: classes3.dex */
public class g1 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31983a;

    g1(byte[] bArr) {
        this.f31983a = bArr;
    }

    public String C() {
        return xd.g.c(this.f31983a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31983a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof g1) {
            return xd.a.a(this.f31983a, ((g1) sVar).f31983a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 12, this.f31983a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31983a.length) + 1 + this.f31983a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
