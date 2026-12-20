package yb;

/* loaded from: classes3.dex */
public class d extends qb.d {

    /* renamed from: g, reason: collision with root package name */
    private qb.d f36651g;

    /* renamed from: h, reason: collision with root package name */
    private qb.d f36652h;

    public d(int i10, qb.d dVar, qb.d dVar2) {
        super(i10);
        if (i() != 101 && i() != 102) {
            throw new RuntimeException("ImplementationMessages.VAL_BST");
        }
        this.f36651g = dVar;
        this.f36652h = dVar2;
    }

    @Override // qb.d
    protected void a(qb.e eVar) {
        if (i() == 101) {
            eVar.e(this.f36651g.c());
        } else {
            if (i() != 102) {
                throw new RuntimeException("ImplementationMessages.VAL_BST");
            }
            eVar.e(this.f36651g.c());
            if (!this.f36651g.e()) {
                return;
            }
        }
        eVar.f(this.f36652h.c());
    }

    @Override // qb.d
    protected void b(qb.e eVar) {
        qb.d dVar;
        if (i() == 101) {
            eVar.e(this.f36651g.f());
            dVar = this.f36652h;
        } else {
            if (i() != 102) {
                throw new RuntimeException("ImplementationMessages.VAL_BST");
            }
            eVar.e(this.f36652h.f());
            if (!this.f36652h.e()) {
                return;
            } else {
                dVar = this.f36651g;
            }
        }
        eVar.f(dVar.f());
    }

    @Override // qb.d
    public boolean e() {
        if (i() == 101) {
            return this.f36651g.e() || this.f36652h.e();
        }
        if (i() == 102) {
            return this.f36651g.e() && this.f36652h.e();
        }
        throw new RuntimeException("ImplementationMessages.VAL_BST");
    }

    final qb.d j() {
        return this.f36651g;
    }

    final qb.d k() {
        return this.f36652h;
    }
}
