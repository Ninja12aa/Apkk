package nc;

/* loaded from: classes3.dex */
public class s0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f32021a;

    public s0(byte[] bArr) {
        this.f32021a = xd.a.d(bArr);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32021a);
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof s0) {
            return xd.a.a(this.f32021a, ((s0) sVar).f32021a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 25, this.f32021a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32021a.length) + 1 + this.f32021a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
