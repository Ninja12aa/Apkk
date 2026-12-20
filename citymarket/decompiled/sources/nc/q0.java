package nc;

/* loaded from: classes3.dex */
public class q0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f32018a;

    q0(byte[] bArr) {
        this.f32018a = bArr;
    }

    public String C() {
        return xd.g.b(this.f32018a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32018a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof q0) {
            return xd.a.a(this.f32018a, ((q0) sVar).f32018a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 27, this.f32018a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32018a.length) + 1 + this.f32018a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
