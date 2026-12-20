package k3;

import com.google.common.net.HttpHeaders;
import y3.i1;

/* loaded from: classes.dex */
public class i extends w {
    private int C;
    private short D;

    public i(v vVar, w wVar) {
        super(vVar, wVar);
        this.D = (short) 0;
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        this.C = u3.g0.f34473r.v(bVar.l("@display"), 0, "Tab", "Inline", HttpHeaders.LINK);
    }

    public void M1(short s10) {
        this.D = s10;
    }

    @Override // k3.w
    public boolean w1() {
        if (this.C == 1) {
            return super.w1();
        }
        V0().size();
        e3.c0 o10 = p1().o();
        return o10 != null && (o10 instanceof e3.t) && i1.b((e3.t) o10, this.D).size() == 1;
    }
}
