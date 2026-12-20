package nc;

/* loaded from: classes3.dex */
public class e1 extends s {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f31977a;

    public e1(byte[] bArr) {
        this.f31977a = xd.a.d(bArr);
    }

    public String C() {
        return xd.g.b(this.f31977a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31977a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof e1) {
            return xd.a.a(this.f31977a, ((e1) sVar).f31977a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 20, this.f31977a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31977a.length) + 1 + this.f31977a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
