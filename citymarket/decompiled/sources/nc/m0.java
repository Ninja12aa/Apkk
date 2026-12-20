package nc;

/* loaded from: classes3.dex */
public class m0 extends s {

    /* renamed from: a, reason: collision with root package name */
    private final char[] f32006a;

    m0(char[] cArr) {
        if (cArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f32006a = cArr;
    }

    public String C() {
        return new String(this.f32006a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.l(this.f32006a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    protected boolean u(s sVar) {
        if (sVar instanceof m0) {
            return xd.a.b(this.f32006a, ((m0) sVar).f32006a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        int length = this.f32006a.length;
        if (z10) {
            qVar.f(30);
        }
        qVar.r(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & (-4);
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.f32006a;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> '\b');
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> '\b');
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> '\b');
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> '\b');
            bArr[7] = (byte) c13;
            qVar.g(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.f32006a[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> '\b');
                i12 += 2;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            qVar.g(bArr, 0, i12);
        }
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f32006a.length * 2) + 1 + (this.f32006a.length * 2);
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
