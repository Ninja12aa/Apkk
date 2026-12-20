package k3;

import e3.h0;

/* loaded from: classes.dex */
public class l extends k {
    private String G;
    private String H;

    public l(v vVar, w wVar) {
        super(vVar, wVar);
    }

    @Override // k3.k, k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        this.G = bVar.l("@content").replace("Section:", "").trim();
        this.H = bVar.l("@display");
    }

    @Override // k3.k
    public h0 M1() {
        e3.c0 o10 = p1().o();
        if (o10 instanceof e3.t) {
            return ((e3.t) o10).S0(this.G);
        }
        return null;
    }

    public String P1() {
        return this.H;
    }
}
