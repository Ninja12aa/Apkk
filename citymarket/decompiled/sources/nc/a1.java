package nc;

/* loaded from: classes3.dex */
public class a1 extends t {

    /* renamed from: b, reason: collision with root package name */
    private int f31951b;

    public a1(e eVar) {
        super(eVar);
        this.f31951b = -1;
    }

    private int I() {
        if (this.f31951b < 0) {
            int length = this.f32022a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f32022a[i11].m().A().w();
            }
            this.f31951b = i10;
        }
        return this.f31951b;
    }

    @Override // nc.t, nc.s
    s A() {
        return this;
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
        y0 d10 = qVar.d();
        int length = this.f32022a.length;
        int i10 = 0;
        if (this.f31951b >= 0 || length > 16) {
            qVar.r(I());
            while (i10 < length) {
                this.f32022a[i10].m().A().v(d10, true);
                i10++;
            }
            return;
        }
        s[] sVarArr = new s[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            s A = this.f32022a[i12].m().A();
            sVarArr[i12] = A;
            i11 += A.w();
        }
        this.f31951b = i11;
        qVar.r(i11);
        while (i10 < length) {
            sVarArr[i10].v(d10, true);
            i10++;
        }
    }

    @Override // nc.s
    int w() {
        int I = I();
        return b2.a(I) + 1 + I;
    }

    a1(d[] dVarArr, boolean z10) {
        super(dVarArr, z10);
        this.f31951b = -1;
    }
}
