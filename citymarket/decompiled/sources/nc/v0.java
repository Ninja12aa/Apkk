package nc;

/* loaded from: classes3.dex */
public class v0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f32035a;

    v0(byte[] bArr) {
        this.f32035a = bArr;
    }

    public String C() {
        return xd.g.b(this.f32035a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32035a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof v0) {
            return xd.a.a(this.f32035a, ((v0) sVar).f32035a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 18, this.f32035a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32035a.length) + 1 + this.f32035a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
