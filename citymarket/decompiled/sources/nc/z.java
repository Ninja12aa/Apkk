package nc;

/* loaded from: classes3.dex */
public class z extends s {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f32050a;

    z(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f32050a = bArr;
        if (!C(0) || !C(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    private boolean C(int i10) {
        byte b10;
        byte[] bArr = this.f32050a;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f32050a);
    }

    public String toString() {
        return xd.g.b(this.f32050a);
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof z) {
            return xd.a.a(this.f32050a, ((z) sVar).f32050a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 23, this.f32050a);
    }

    @Override // nc.s
    int w() {
        int length = this.f32050a.length;
        return b2.a(length) + 1 + length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
