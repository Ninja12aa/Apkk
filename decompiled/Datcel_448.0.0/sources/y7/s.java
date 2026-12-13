package y7;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import x7.C1496e;

/* loaded from: classes.dex */
public abstract class s extends s8.k {
    public static Object B(Object obj, Map map) {
        kotlin.jvm.internal.k.f(map, "<this>");
        if (map instanceof r) {
            return ((r) map).i();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap C(C1496e... c1496eArr) {
        HashMap hashMap = new HashMap(D(c1496eArr.length));
        G(hashMap, c1496eArr);
        return hashMap;
    }

    public static int D(int i9) {
        return i9 < 0 ? i9 : i9 < 3 ? i9 + 1 : i9 < 1073741824 ? (int) ((i9 / 0.75f) + 1.0f) : com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public static Map E(C1496e pair) {
        kotlin.jvm.internal.k.f(pair, "pair");
        Map singletonMap = Collections.singletonMap(pair.f17658a, pair.f17659b);
        kotlin.jvm.internal.k.e(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static Map F(C1496e... c1496eArr) {
        if (c1496eArr.length <= 0) {
            return p.f17860a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(D(c1496eArr.length));
        G(linkedHashMap, c1496eArr);
        return linkedHashMap;
    }

    public static final void G(HashMap hashMap, C1496e[] c1496eArr) {
        for (C1496e c1496e : c1496eArr) {
            hashMap.put(c1496e.f17658a, c1496e.f17659b);
        }
    }

    public static Map H(AbstractMap abstractMap) {
        kotlin.jvm.internal.k.f(abstractMap, "<this>");
        int size = abstractMap.size();
        if (size == 0) {
            return p.f17860a;
        }
        if (size != 1) {
            return J(abstractMap);
        }
        kotlin.jvm.internal.k.f(abstractMap, "<this>");
        Map.Entry entry = (Map.Entry) abstractMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.k.e(singletonMap, "with(...)");
        return singletonMap;
    }

    public static Map I(ArrayList arrayList) {
        p pVar = p.f17860a;
        int size = arrayList.size();
        if (size == 0) {
            return pVar;
        }
        if (size == 1) {
            return E((C1496e) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(D(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1496e c1496e = (C1496e) it.next();
            linkedHashMap.put(c1496e.f17658a, c1496e.f17659b);
        }
        return linkedHashMap;
    }

    public static LinkedHashMap J(Map map) {
        kotlin.jvm.internal.k.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
