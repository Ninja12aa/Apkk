package z5;

import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private final h4.b f36835a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f36836b;

    public k(h4.b bVar) {
        aa.k.f(bVar, "definition");
        this.f36835a = bVar;
        this.f36836b = new HashMap();
    }

    private final int b(i4.v vVar) {
        int g10 = this.f36835a.g() * 1000;
        return (g10 != 0 || this.f36835a.h() == null) ? g10 : vVar.a().y(this.f36835a.h()) * 1000;
    }

    private final int c(i4.v vVar) {
        int i10 = this.f36835a.i();
        return (i10 != 0 || this.f36835a.j() == null) ? i10 : vVar.a().y(this.f36835a.j());
    }

    public final void a(i4.v vVar, i4.m mVar, Object obj) {
        aa.k.f(vVar, "mapData");
        aa.k.f(mVar, "endPosition");
        n nVar = (n) this.f36836b.get(obj);
        if (nVar == null) {
            nVar = e(obj);
            this.f36836b.put(obj, nVar);
        }
        nVar.t(mVar, b(vVar), c(vVar));
    }

    public final String d(i4.v vVar) {
        aa.k.f(vVar, "mapData");
        return vVar.a().k(this.f36835a.k());
    }

    public abstract n e(Object obj);
}
