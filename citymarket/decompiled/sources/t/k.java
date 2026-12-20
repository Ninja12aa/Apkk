package t;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class k extends e {

    /* renamed from: w0, reason: collision with root package name */
    public ArrayList f34206w0 = new ArrayList();

    public abstract void G0();

    public void H0(e eVar) {
        this.f34206w0.remove(eVar);
        eVar.s0(null);
    }

    public void I0() {
        this.f34206w0.clear();
    }

    @Override // t.e
    public void W() {
        this.f34206w0.clear();
        super.W();
    }

    @Override // t.e
    public void X(s.c cVar) {
        super.X(cVar);
        int size = this.f34206w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f34206w0.get(i10)).X(cVar);
        }
    }

    public void c(e eVar) {
        this.f34206w0.add(eVar);
        if (eVar.E() != null) {
            ((k) eVar.E()).H0(eVar);
        }
        eVar.s0(this);
    }
}
