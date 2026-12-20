package nc;

/* loaded from: classes3.dex */
public class p1 extends t {

    /* renamed from: b, reason: collision with root package name */
    private int f32016b;

    public p1() {
        this.f32016b = -1;
    }

    private int I() {
        if (this.f32016b < 0) {
            int length = this.f32022a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f32022a[i11].m().B().w();
            }
            this.f32016b = i10;
        }
        return this.f32016b;
    }

    @Override // nc.t, nc.s
    s B() {
        return this;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        if (z10) {
            qVar.f(48);
        }
        q e10 = qVar.e();
        int length = this.f32022a.length;
        int i10 = 0;
        if (this.f32016b >= 0 || length > 16) {
            qVar.r(I());
            while (i10 < length) {
                e10.u(this.f32022a[i10].m(), true);
                i10++;
            }
            return;
        }
        s[] sVarArr = new s[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            s B = this.f32022a[i12].m().B();
            sVarArr[i12] = B;
            i11 += B.w();
        }
        this.f32016b = i11;
        qVar.r(i11);
        while (i10 < length) {
            e10.u(sVarArr[i10], true);
            i10++;
        }
    }

    @Override // nc.s
    int w() {
        int I = I();
        return b2.a(I) + 1 + I;
    }

    public p1(e eVar) {
        super(eVar);
        this.f32016b = -1;
    }

    p1(d[] dVarArr, boolean z10) {
        super(dVarArr, z10);
        this.f32016b = -1;
    }
}
