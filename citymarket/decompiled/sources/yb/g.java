package yb;

/* loaded from: classes3.dex */
public class g extends qb.d {

    /* renamed from: g, reason: collision with root package name */
    private qb.d f36658g;

    public g(int i10, qb.d dVar) {
        super(i10);
        if (i() != 5 && i() != 4 && i() != 6) {
            throw new RuntimeException("ImplementationMessages.VAL_UST");
        }
        this.f36658g = dVar;
    }

    @Override // qb.d
    protected void a(qb.e eVar) {
        eVar.e(this.f36658g.c());
    }

    @Override // qb.d
    protected void b(qb.e eVar) {
        eVar.e(this.f36658g.f());
    }

    @Override // qb.d
    public boolean e() {
        if (i() == 6) {
            return this.f36658g.e();
        }
        return true;
    }

    final qb.d j() {
        return this.f36658g;
    }
}
