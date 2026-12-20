package r9;

import aa.k;
import r9.g;
import z9.l;

/* loaded from: classes3.dex */
public abstract class b implements g.c {

    /* renamed from: a, reason: collision with root package name */
    private final l f33477a;

    /* renamed from: b, reason: collision with root package name */
    private final g.c f33478b;

    public b(g.c cVar, l lVar) {
        k.f(cVar, "baseKey");
        k.f(lVar, "safeCast");
        this.f33477a = lVar;
        this.f33478b = cVar instanceof b ? ((b) cVar).f33478b : cVar;
    }

    public final boolean a(g.c cVar) {
        k.f(cVar, "key");
        return cVar == this || this.f33478b == cVar;
    }

    public final g.b b(g.b bVar) {
        k.f(bVar, "element");
        return (g.b) this.f33477a.j(bVar);
    }
}
