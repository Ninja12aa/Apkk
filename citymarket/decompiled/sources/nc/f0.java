package nc;

/* loaded from: classes3.dex */
public class f0 extends t {
    public f0() {
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.q(z10, 48, this.f32022a);
    }

    @Override // nc.s
    int w() {
        int length = this.f32022a.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f32022a[i11].m().w();
        }
        return i10 + 4;
    }

    public f0(e eVar) {
        super(eVar);
    }
}
