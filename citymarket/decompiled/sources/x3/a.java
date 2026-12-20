package x3;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0317a f36040c = new C0317a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Comparator f36041a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f36042b;

    /* renamed from: x3.a$a, reason: collision with other inner class name */
    public static final class C0317a {
        private C0317a() {
        }

        public /* synthetic */ C0317a(aa.g gVar) {
            this();
        }

        public final a a() {
            return new a(String.CASE_INSENSITIVE_ORDER, j.f36055d.a());
        }

        public final a b() {
            Comparator comparator = String.CASE_INSENSITIVE_ORDER;
            aa.k.e(comparator, "CASE_INSENSITIVE_ORDER");
            return new a(comparator, comparator);
        }
    }

    public a(Comparator comparator, Comparator comparator2) {
        aa.k.f(comparator2, "comparator2");
        this.f36041a = comparator2;
        this.f36042b = new TreeMap(comparator);
    }

    public static final a c() {
        return f36040c.a();
    }

    public static final a d() {
        return f36040c.b();
    }

    public final Set a() {
        return this.f36042b.entrySet();
    }

    public final Object b(Object obj, Object obj2) {
        Map map = (Map) this.f36042b.get(obj);
        if (map != null) {
            return map.get(obj2);
        }
        return null;
    }

    public final Object e(Object obj, Object obj2, Object obj3) {
        Map map = (Map) this.f36042b.get(obj);
        if (map == null) {
            map = new TreeMap(this.f36041a);
            this.f36042b.put(obj, map);
        }
        return map.put(obj2, obj3);
    }

    public final void f(a aVar) {
        aa.k.f(aVar, "map");
        for (Map.Entry entry : aVar.a()) {
            Object key = entry.getKey();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                e(key, entry2.getKey(), entry2.getValue());
            }
        }
    }

    public String toString() {
        return this.f36042b.toString();
    }
}
