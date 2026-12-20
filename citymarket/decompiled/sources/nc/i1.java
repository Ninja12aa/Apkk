package nc;

/* loaded from: classes3.dex */
public class i1 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31993a;

    public i1(byte[] bArr) {
        this.f31993a = xd.a.d(bArr);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31993a);
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof i1) {
            return xd.a.a(this.f31993a, ((i1) sVar).f31993a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 21, this.f31993a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31993a.length) + 1 + this.f31993a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
