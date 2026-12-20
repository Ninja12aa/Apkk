package nc;

/* loaded from: classes3.dex */
public class t1 extends y {
    public t1(boolean z10, int i10, d dVar) {
        super(z10, i10, dVar);
    }

    @Override // nc.y, nc.s
    s B() {
        return this;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        s B = this.f32048c.m().B();
        qVar.v(z10, (this.f32047b || B.z()) ? 160 : 128, this.f32046a);
        if (this.f32047b) {
            qVar.r(B.w());
        }
        qVar.e().u(B, this.f32047b);
    }

    @Override // nc.s
    int w() {
        int b10;
        int w10 = this.f32048c.m().B().w();
        if (this.f32047b) {
            b10 = b2.b(this.f32046a) + b2.a(w10);
        } else {
            w10--;
            b10 = b2.b(this.f32046a);
        }
        return b10 + w10;
    }

    @Override // nc.s
    boolean z() {
        return this.f32047b || this.f32048c.m().B().z();
    }
}
