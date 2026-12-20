package nc;

/* loaded from: classes3.dex */
public class z0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f32051a;

    z0(byte[] bArr) {
        this.f32051a = bArr;
    }

    public String C() {
        return xd.g.b(this.f32051a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32051a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof z0) {
            return xd.a.a(this.f32051a, ((z0) sVar).f32051a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 19, this.f32051a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32051a.length) + 1 + this.f32051a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
