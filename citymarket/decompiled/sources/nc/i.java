package nc;

/* loaded from: classes3.dex */
public class i extends s {

    /* renamed from: a, reason: collision with root package name */
    protected byte[] f31991a;

    i(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f31991a = bArr;
        if (!H(0) || !H(1) || !H(2) || !H(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }

    private boolean H(int i10) {
        byte b10;
        byte[] bArr = this.f31991a;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    @Override // nc.s
    s A() {
        return new r0(this.f31991a);
    }

    @Override // nc.s
    s B() {
        return new r0(this.f31991a);
    }

    protected boolean C() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f31991a;
            if (i10 == bArr.length) {
                return false;
            }
            if (bArr[i10] == 46 && i10 == 14) {
                return true;
            }
            i10++;
        }
    }

    protected boolean D() {
        return H(10) && H(11);
    }

    protected boolean E() {
        return H(12) && H(13);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31991a);
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof i) {
            return xd.a.a(this.f31991a, ((i) sVar).f31991a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 24, this.f31991a);
    }

    @Override // nc.s
    int w() {
        int length = this.f31991a.length;
        return b2.a(length) + 1 + length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
