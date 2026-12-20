package nc;

/* loaded from: classes3.dex */
public class t0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f32025a;

    t0(byte[] bArr) {
        this.f32025a = bArr;
    }

    public String C() {
        return xd.g.b(this.f32025a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32025a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof t0) {
            return xd.a.a(this.f32025a, ((t0) sVar).f32025a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 22, this.f32025a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32025a.length) + 1 + this.f32025a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
