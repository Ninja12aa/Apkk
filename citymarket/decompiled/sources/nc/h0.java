package nc;

/* loaded from: classes3.dex */
public class h0 extends v {
    public h0() {
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.q(z10, 49, this.f32031a);
    }

    @Override // nc.s
    int w() {
        int length = this.f32031a.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f32031a[i11].m().w();
        }
        return i10 + 4;
    }

    public h0(d dVar) {
        super(dVar);
    }

    public h0(e eVar) {
        super(eVar, false);
    }

    h0(boolean z10, d[] dVarArr) {
        super(z10, dVarArr);
    }
}
