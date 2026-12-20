package qb;

/* loaded from: classes3.dex */
public class f extends d {

    /* renamed from: g, reason: collision with root package name */
    private final d f33095g;

    public f(int i10, d dVar) {
        super(i10);
        if (i() != 1 && i() != 2 && i() != 3) {
            throw new RuntimeException("ImplementationMessages.VAL_UST");
        }
        this.f33095g = dVar;
    }

    @Override // qb.d
    protected void a(e eVar) {
        eVar.e(this.f33095g.c());
    }

    @Override // qb.d
    protected void b(e eVar) {
        eVar.e(this.f33095g.f());
    }

    @Override // qb.d
    public boolean e() {
        if (i() == 3) {
            return this.f33095g.e();
        }
        return true;
    }

    final d j() {
        return this.f33095g;
    }
}
