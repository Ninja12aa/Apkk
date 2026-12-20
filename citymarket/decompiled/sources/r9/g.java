package r9;

import aa.k;
import aa.l;
import r9.e;
import z9.p;

/* loaded from: classes3.dex */
public interface g {

    public static final class a {

        /* renamed from: r9.g$a$a, reason: collision with other inner class name */
        static final class C0284a extends l implements p {

            /* renamed from: b, reason: collision with root package name */
            public static final C0284a f33483b = new C0284a();

            C0284a() {
                super(2);
            }

            @Override // z9.p
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g n(g gVar, b bVar) {
                r9.c cVar;
                k.f(gVar, "acc");
                k.f(bVar, "element");
                g b10 = gVar.b(bVar.getKey());
                h hVar = h.f33484a;
                if (b10 == hVar) {
                    return bVar;
                }
                e.b bVar2 = e.V2;
                e eVar = (e) b10.c(bVar2);
                if (eVar == null) {
                    cVar = new r9.c(b10, bVar);
                } else {
                    g b11 = b10.b(bVar2);
                    if (b11 == hVar) {
                        return new r9.c(bVar, eVar);
                    }
                    cVar = new r9.c(new r9.c(b11, bVar), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g gVar2) {
            k.f(gVar2, "context");
            return gVar2 == h.f33484a ? gVar : (g) gVar2.a(gVar, C0284a.f33483b);
        }
    }

    public interface b extends g {

        public static final class a {
            public static Object a(b bVar, Object obj, p pVar) {
                k.f(pVar, "operation");
                return pVar.n(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                k.f(cVar, "key");
                if (!k.a(bVar.getKey(), cVar)) {
                    return null;
                }
                k.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static g c(b bVar, c cVar) {
                k.f(cVar, "key");
                return k.a(bVar.getKey(), cVar) ? h.f33484a : bVar;
            }

            public static g d(b bVar, g gVar) {
                k.f(gVar, "context");
                return a.a(bVar, gVar);
            }
        }

        @Override // r9.g
        Object a(Object obj, p pVar);

        @Override // r9.g
        g b(c cVar);

        @Override // r9.g
        b c(c cVar);

        c getKey();
    }

    public interface c {
    }

    Object a(Object obj, p pVar);

    g b(c cVar);

    b c(c cVar);

    g h(g gVar);
}
