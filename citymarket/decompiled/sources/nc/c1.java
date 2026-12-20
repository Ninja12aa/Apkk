package nc;

/* loaded from: classes3.dex */
public class c1 extends v {

    /* renamed from: c, reason: collision with root package name */
    private int f31966c;

    c1(boolean z10, d[] dVarArr) {
        super(L(z10), dVarArr);
        this.f31966c = -1;
    }

    private static boolean L(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    private int Q() {
        if (this.f31966c < 0) {
            int length = this.f32031a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f32031a[i11].m().A().w();
            }
            this.f31966c = i10;
        }
        return this.f31966c;
    }

    @Override // nc.v, nc.s
    s A() {
        return this.f32032b ? this : super.A();
    }

    @Override // nc.v, nc.s
    s B() {
        return this;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        if (z10) {
            qVar.f(49);
        }
        y0 d10 = qVar.d();
        int length = this.f32031a.length;
        int i10 = 0;
        if (this.f31966c >= 0 || length > 16) {
            qVar.r(Q());
            while (i10 < length) {
                this.f32031a[i10].m().A().v(d10, true);
                i10++;
            }
            return;
        }
        s[] sVarArr = new s[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            s A = this.f32031a[i12].m().A();
            sVarArr[i12] = A;
            i11 += A.w();
        }
        this.f31966c = i11;
        qVar.r(i11);
        while (i10 < length) {
            sVarArr[i10].v(d10, true);
            i10++;
        }
    }

    @Override // nc.s
    int w() {
        int Q = Q();
        return b2.a(Q) + 1 + Q;
    }
}
