package qb;

/* loaded from: classes3.dex */
public class b extends d {

    /* renamed from: g, reason: collision with root package name */
    private final d f33080g;

    /* renamed from: h, reason: collision with root package name */
    private final d f33081h;

    public b(int i10, d dVar, d dVar2) {
        super(i10);
        if (i() != 4 && i() != 5) {
            throw new RuntimeException("ImplementationMessages.VAL_BST");
        }
        this.f33080g = dVar;
        this.f33081h = dVar2;
    }

    @Override // qb.d
    protected void a(e eVar) {
        if (i() == 4) {
            eVar.e(this.f33080g.c());
        } else {
            if (i() != 5) {
                throw new RuntimeException("ImplementationMessages.VAL_BST");
            }
            eVar.e(this.f33080g.c());
            if (!this.f33080g.e()) {
                return;
            }
        }
        eVar.f(this.f33081h.c());
    }

    @Override // qb.d
    protected void b(e eVar) {
        d dVar;
        if (i() == 4) {
            eVar.e(this.f33080g.f());
            dVar = this.f33081h;
        } else {
            if (i() != 5) {
                throw new RuntimeException("ImplementationMessages.VAL_BST");
            }
            eVar.e(this.f33081h.f());
            if (!this.f33081h.e()) {
                return;
            } else {
                dVar = this.f33080g;
            }
        }
        eVar.f(dVar.f());
    }

    @Override // qb.d
    public boolean e() {
        if (i() == 4) {
            return this.f33080g.e() || this.f33081h.e();
        }
        if (i() == 5) {
            return this.f33080g.e() && this.f33081h.e();
        }
        throw new RuntimeException("ImplementationMessages.VAL_BST");
    }

    final d j() {
        return this.f33080g;
    }

    final d k() {
        return this.f33081h;
    }
}
