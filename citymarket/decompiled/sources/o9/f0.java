package o9;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class f0 extends e0 {
    public static Map d() {
        z zVar = z.f32185a;
        aa.k.d(zVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return zVar;
    }

    public static Map e(n9.m... mVarArr) {
        Map d10;
        int a10;
        aa.k.f(mVarArr, "pairs");
        if (mVarArr.length > 0) {
            a10 = e0.a(mVarArr.length);
            return m(mVarArr, new LinkedHashMap(a10));
        }
        d10 = d();
        return d10;
    }

    public static Map f(n9.m... mVarArr) {
        int a10;
        aa.k.f(mVarArr, "pairs");
        a10 = e0.a(mVarArr.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        i(linkedHashMap, mVarArr);
        return linkedHashMap;
    }

    public static final Map g(Map map) {
        Map d10;
        aa.k.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : e0.c(map);
        }
        d10 = d();
        return d10;
    }

    public static final void h(Map map, Iterable iterable) {
        aa.k.f(map, "<this>");
        aa.k.f(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            n9.m mVar = (n9.m) it.next();
            map.put(mVar.a(), mVar.b());
        }
    }

    public static final void i(Map map, n9.m[] mVarArr) {
        aa.k.f(map, "<this>");
        aa.k.f(mVarArr, "pairs");
        for (n9.m mVar : mVarArr) {
            map.put(mVar.a(), mVar.b());
        }
    }

    public static Map j(Iterable iterable) {
        Map d10;
        Map b10;
        int a10;
        aa.k.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return g(k(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            d10 = d();
            return d10;
        }
        if (size != 1) {
            a10 = e0.a(collection.size());
            return k(iterable, new LinkedHashMap(a10));
        }
        b10 = e0.b((n9.m) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
        return b10;
    }

    public static final Map k(Iterable iterable, Map map) {
        aa.k.f(iterable, "<this>");
        aa.k.f(map, FirebaseAnalytics.Param.DESTINATION);
        h(map, iterable);
        return map;
    }

    public static Map l(Map map) {
        Map d10;
        Map n10;
        aa.k.f(map, "<this>");
        int size = map.size();
        if (size == 0) {
            d10 = d();
            return d10;
        }
        if (size == 1) {
            return e0.c(map);
        }
        n10 = n(map);
        return n10;
    }

    public static final Map m(n9.m[] mVarArr, Map map) {
        aa.k.f(mVarArr, "<this>");
        aa.k.f(map, FirebaseAnalytics.Param.DESTINATION);
        i(map, mVarArr);
        return map;
    }

    public static Map n(Map map) {
        aa.k.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
