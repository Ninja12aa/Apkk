package v8;

import aa.k;
import aa.l;
import o9.v;

/* loaded from: classes3.dex */
public abstract class h {

    static final class a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final a f34818b = new a();

        a() {
            super(1);
        }

        public final boolean a(m8.d dVar) {
            k.g(dVar, "it");
            return dVar.f();
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            return Boolean.valueOf(a((m8.d) obj));
        }
    }

    static final class b extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final b f34819b = new b();

        b() {
            super(1);
        }

        public final boolean a(m8.d dVar) {
            k.g(dVar, "it");
            return !dVar.f();
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            return Boolean.valueOf(a((m8.d) obj));
        }
    }

    static final class c extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final c f34820b = new c();

        c() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.d j(Iterable iterable) {
            Object x10;
            k.g(iterable, "receiver$0");
            x10 = v.x(iterable, w8.a.f35456a);
            return (m8.d) x10;
        }
    }

    public static final z9.l a() {
        return j.b(d(), a.f34818b);
    }

    public static final z9.l b() {
        return j.d(c(), a());
    }

    public static final z9.l c() {
        return j.b(d(), b.f34819b);
    }

    private static final z9.l d() {
        return c.f34820b;
    }
}
