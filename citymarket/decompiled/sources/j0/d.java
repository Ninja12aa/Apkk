package j0;

import aa.g;
import aa.k;
import j0.a;

/* loaded from: classes.dex */
public final class d extends a {
    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // j0.a
    public Object a(a.b bVar) {
        k.f(bVar, "key");
        return b().get(bVar);
    }

    public final void c(a.b bVar, Object obj) {
        k.f(bVar, "key");
        b().put(bVar, obj);
    }

    public d(a aVar) {
        k.f(aVar, "initialExtras");
        b().putAll(aVar.b());
    }

    public /* synthetic */ d(a aVar, int i10, g gVar) {
        this((i10 & 1) != 0 ? a.C0236a.f29488b : aVar);
    }
}
