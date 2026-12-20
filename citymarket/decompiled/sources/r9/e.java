package r9;

import aa.k;
import r9.g;

/* loaded from: classes3.dex */
public interface e extends g.b {
    public static final b V2 = b.f33482a;

    public static final class a {
        public static g.b a(e eVar, g.c cVar) {
            k.f(cVar, "key");
            if (!(cVar instanceof r9.b)) {
                if (e.V2 != cVar) {
                    return null;
                }
                k.d(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            r9.b bVar = (r9.b) cVar;
            if (!bVar.a(eVar.getKey())) {
                return null;
            }
            g.b b10 = bVar.b(eVar);
            if (b10 instanceof g.b) {
                return b10;
            }
            return null;
        }

        public static g b(e eVar, g.c cVar) {
            k.f(cVar, "key");
            if (!(cVar instanceof r9.b)) {
                return e.V2 == cVar ? h.f33484a : eVar;
            }
            r9.b bVar = (r9.b) cVar;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f33484a;
        }
    }

    public static final class b implements g.c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f33482a = new b();

        private b() {
        }
    }

    void P(d dVar);

    d j(d dVar);
}
