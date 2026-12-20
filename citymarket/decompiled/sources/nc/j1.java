package nc;

/* loaded from: classes3.dex */
public class j1 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31997a;

    j1(byte[] bArr) {
        this.f31997a = bArr;
    }

    public String C() {
        return xd.g.b(this.f31997a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31997a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof j1) {
            return xd.a.a(this.f31997a, ((j1) sVar).f31997a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 26, this.f31997a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31997a.length) + 1 + this.f31997a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
