package t9;

import r9.g;

/* loaded from: classes3.dex */
public abstract class d extends a {

    /* renamed from: b, reason: collision with root package name */
    private final r9.g f34261b;

    /* renamed from: c, reason: collision with root package name */
    private transient r9.d f34262c;

    public d(r9.d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }

    @Override // r9.d
    public r9.g getContext() {
        r9.g gVar = this.f34261b;
        aa.k.c(gVar);
        return gVar;
    }

    @Override // t9.a
    protected void k() {
        r9.d dVar = this.f34262c;
        if (dVar != null && dVar != this) {
            g.b c10 = getContext().c(r9.e.V2);
            aa.k.c(c10);
            ((r9.e) c10).P(dVar);
        }
        this.f34262c = c.f34260a;
    }

    public final r9.d l() {
        r9.d dVar = this.f34262c;
        if (dVar == null) {
            r9.e eVar = (r9.e) getContext().c(r9.e.V2);
            if (eVar == null || (dVar = eVar.j(this)) == null) {
                dVar = this;
            }
            this.f34262c = dVar;
        }
        return dVar;
    }

    public d(r9.d dVar, r9.g gVar) {
        super(dVar);
        this.f34261b = gVar;
    }
}
