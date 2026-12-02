package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f0 extends e0 {
    public static Map d() {
        z zVar = z.f13335b;
        s5.h.d(zVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return zVar;
    }

    public static Map e(g5.k... kVarArr) {
        s5.h.f(kVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(e0.a(kVarArr.length));
        h(linkedHashMap, kVarArr);
        return linkedHashMap;
    }

    public static final Map f(Map map) {
        s5.h.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return map;
            }
            return e0.c(map);
        }
        return d();
    }

    public static final void g(Map map, Iterable iterable) {
        s5.h.f(map, "<this>");
        s5.h.f(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g5.k kVar = (g5.k) it.next();
            map.put(kVar.a(), kVar.b());
        }
    }

    public static final void h(Map map, g5.k[] kVarArr) {
        s5.h.f(map, "<this>");
        s5.h.f(kVarArr, "pairs");
        for (g5.k kVar : kVarArr) {
            map.put(kVar.a(), kVar.b());
        }
    }

    public static Map i(Iterable iterable) {
        Object next;
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return j(iterable, new LinkedHashMap(e0.a(collection.size())));
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return e0.b((g5.k) next);
            }
            return d();
        }
        return f(j(iterable, new LinkedHashMap()));
    }

    public static final Map j(Iterable iterable, Map map) {
        s5.h.f(iterable, "<this>");
        s5.h.f(map, "destination");
        g(map, iterable);
        return map;
    }

    public static Map k(Map map) {
        s5.h.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return l(map);
            }
            return e0.c(map);
        }
        return d();
    }

    public static final Map l(Map map) {
        s5.h.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
