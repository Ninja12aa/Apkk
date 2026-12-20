package r9;

import aa.k;
import r9.g;
import z9.p;

/* loaded from: classes3.dex */
public abstract class a implements g.b {

    /* renamed from: a, reason: collision with root package name */
    private final g.c f33476a;

    public a(g.c cVar) {
        k.f(cVar, "key");
        this.f33476a = cVar;
    }

    @Override // r9.g.b, r9.g
    public Object a(Object obj, p pVar) {
        return g.b.a.a(this, obj, pVar);
    }

    @Override // r9.g.b, r9.g
    public g b(g.c cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // r9.g.b, r9.g
    public g.b c(g.c cVar) {
        return g.b.a.b(this, cVar);
    }

    @Override // r9.g.b
    public g.c getKey() {
        return this.f33476a;
    }

    @Override // r9.g
    public g h(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
