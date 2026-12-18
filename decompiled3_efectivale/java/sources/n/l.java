package n;

import java.util.ArrayList;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class l extends e {
    public ArrayList L0 = new ArrayList();

    public void b(e eVar) {
        this.L0.add(eVar);
        if (eVar.K() != null) {
            ((l) eVar.K()).t1(eVar);
        }
        eVar.c1(this);
    }

    public ArrayList r1() {
        return this.L0;
    }

    public abstract void s1();

    @Override // n.e
    public void t0() {
        this.L0.clear();
        super.t0();
    }

    public void t1(e eVar) {
        this.L0.remove(eVar);
        eVar.t0();
    }

    public void u1() {
        this.L0.clear();
    }

    @Override // n.e
    public void w0(androidx.constraintlayout.core.b bVar) {
        super.w0(bVar);
        int size = this.L0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((e) this.L0.get(i6)).w0(bVar);
        }
    }
}
