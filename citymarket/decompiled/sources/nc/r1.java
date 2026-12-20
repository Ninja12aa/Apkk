package nc;

/* loaded from: classes3.dex */
public class r1 extends v {

    /* renamed from: c, reason: collision with root package name */
    private int f32020c;

    public r1() {
        this.f32020c = -1;
    }

    private int L() {
        if (this.f32020c < 0) {
            int length = this.f32031a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f32031a[i11].m().B().w();
            }
            this.f32020c = i10;
        }
        return this.f32020c;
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
        q e10 = qVar.e();
        int length = this.f32031a.length;
        int i10 = 0;
        if (this.f32020c >= 0 || length > 16) {
            qVar.r(L());
            while (i10 < length) {
                e10.u(this.f32031a[i10].m(), true);
                i10++;
            }
            return;
        }
        s[] sVarArr = new s[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            s B = this.f32031a[i12].m().B();
            sVarArr[i12] = B;
            i11 += B.w();
        }
        this.f32020c = i11;
        qVar.r(i11);
        while (i10 < length) {
            e10.u(sVarArr[i10], true);
            i10++;
        }
    }

    @Override // nc.s
    int w() {
        int L = L();
        return b2.a(L) + 1 + L;
    }

    public r1(d dVar) {
        super(dVar);
        this.f32020c = -1;
    }

    public r1(e eVar) {
        super(eVar, false);
        this.f32020c = -1;
    }

    r1(boolean z10, d[] dVarArr) {
        super(z10, dVarArr);
        this.f32020c = -1;
    }
}
