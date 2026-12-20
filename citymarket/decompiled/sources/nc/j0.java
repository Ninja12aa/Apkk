package nc;

import java.util.Enumeration;

/* loaded from: classes3.dex */
public class j0 extends y {
    public j0(boolean z10, int i10, d dVar) {
        super(z10, i10, dVar);
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        Enumeration H;
        qVar.v(z10, 160, this.f32046a);
        qVar.f(128);
        if (this.f32047b) {
            qVar.u(this.f32048c.m(), true);
        } else {
            d dVar = this.f32048c;
            if (dVar instanceof o) {
                H = dVar instanceof d0 ? ((d0) dVar).K() : new d0(((o) dVar).E()).K();
            } else if (dVar instanceof t) {
                H = ((t) dVar).E();
            } else {
                if (!(dVar instanceof v)) {
                    throw new g("not implemented: " + this.f32048c.getClass().getName());
                }
                H = ((v) dVar).H();
            }
            qVar.h(H);
        }
        qVar.f(0);
        qVar.f(0);
    }

    @Override // nc.s
    int w() {
        int b10;
        int w10 = this.f32048c.m().w();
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
        return this.f32047b || this.f32048c.m().z();
    }
}
