package k3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class c0 extends w {
    public final List C;
    private final g0 D;

    public c0(v vVar, w wVar) {
        super(vVar, wVar);
        this.C = new ArrayList();
        this.D = (g0) wVar;
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        bVar.l("@rowHeight");
        this.D.K.add(this);
    }

    public int M1() {
        int i10 = 0;
        for (j jVar : this.C) {
            i10 = jVar.M1() + jVar.Q1();
            if (i10 != 0) {
                break;
            }
        }
        return i10;
    }

    public int N1() {
        return this.D.K.indexOf(this);
    }

    @Override // k3.w
    /* renamed from: O1, reason: merged with bridge method [inline-methods] */
    public g0 s1() {
        return (g0) super.s1();
    }
}
