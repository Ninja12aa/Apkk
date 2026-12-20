package kotlinx.coroutines.internal;

import ia.a2;
import r9.g;

/* loaded from: classes3.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final w f30327a = new w("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final z9.p f30328b = a.f30331b;

    /* renamed from: c, reason: collision with root package name */
    private static final z9.p f30329c = b.f30332b;

    /* renamed from: d, reason: collision with root package name */
    private static final z9.p f30330d = c.f30333b;

    static final class a extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        public static final a f30331b = new a();

        a() {
            super(2);
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object n(Object obj, g.b bVar) {
            if (!(bVar instanceof a2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? bVar : Integer.valueOf(intValue + 1);
        }
    }

    static final class b extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        public static final b f30332b = new b();

        b() {
            super(2);
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a2 n(a2 a2Var, g.b bVar) {
            if (a2Var != null) {
                return a2Var;
            }
            if (bVar instanceof a2) {
                return (a2) bVar;
            }
            return null;
        }
    }

    static final class c extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        public static final c f30333b = new c();

        c() {
            super(2);
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d0 n(d0 d0Var, g.b bVar) {
            if (bVar instanceof a2) {
                a2 a2Var = (a2) bVar;
                d0Var.a(a2Var, a2Var.X(d0Var.f30342a));
            }
            return d0Var;
        }
    }

    public static final void a(r9.g gVar, Object obj) {
        if (obj == f30327a) {
            return;
        }
        if (obj instanceof d0) {
            ((d0) obj).b(gVar);
            return;
        }
        Object a10 = gVar.a(null, f30329c);
        if (a10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((a2) a10).e(gVar, obj);
    }

    public static final Object b(r9.g gVar) {
        Object a10 = gVar.a(0, f30328b);
        aa.k.c(a10);
        return a10;
    }

    public static final Object c(r9.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        return obj == 0 ? f30327a : obj instanceof Integer ? gVar.a(new d0(gVar, ((Number) obj).intValue()), f30330d) : ((a2) obj).X(gVar);
    }
}
