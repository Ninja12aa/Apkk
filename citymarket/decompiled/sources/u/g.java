package u;

import u.f;

/* loaded from: classes.dex */
class g extends f {

    /* renamed from: m, reason: collision with root package name */
    public int f34324m;

    public g(m mVar) {
        super(mVar);
        this.f34307e = mVar instanceof j ? f.a.HORIZONTAL_DIMENSION : f.a.VERTICAL_DIMENSION;
    }

    @Override // u.f
    public void d(int i10) {
        if (this.f34312j) {
            return;
        }
        this.f34312j = true;
        this.f34309g = i10;
        for (d dVar : this.f34313k) {
            dVar.a(dVar);
        }
    }
}
