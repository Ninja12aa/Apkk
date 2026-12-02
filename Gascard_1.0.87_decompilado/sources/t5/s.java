package t5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import s5.C1678f;
import u5.C1817c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class s {
    public static C1817c a(C1817c c1817c) {
        c1817c.b();
        c1817c.f13637f0 = true;
        if (c1817c.f13633b0 > 0) {
            return c1817c;
        }
        C1817c c1817c2 = C1817c.f13624g0;
        G5.i.d("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>", c1817c2);
        return c1817c2;
    }

    public static HashMap b(C1678f... c1678fArr) {
        HashMap hashMap = new HashMap(c(c1678fArr.length));
        f(hashMap, c1678fArr);
        return hashMap;
    }

    public static int c(int i6) {
        if (i6 < 0) {
            return i6;
        }
        if (i6 < 3) {
            return i6 + 1;
        }
        if (i6 < 1073741824) {
            return (int) ((i6 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map d(C1678f c1678f) {
        G5.i.f("pair", c1678f);
        Map singletonMap = Collections.singletonMap(c1678f.f12839H, c1678f.f12840L);
        G5.i.e("singletonMap(...)", singletonMap);
        return singletonMap;
    }

    public static Map e(C1678f... c1678fArr) {
        if (c1678fArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(c(c1678fArr.length));
            f(linkedHashMap, c1678fArr);
            return linkedHashMap;
        }
        return q.f13079H;
    }

    public static final void f(HashMap hashMap, C1678f[] c1678fArr) {
        for (C1678f c1678f : c1678fArr) {
            hashMap.put(c1678f.f12839H, c1678f.f12840L);
        }
    }

    public static Map g(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(c(arrayList.size()));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1678f c1678f = (C1678f) it.next();
                    linkedHashMap.put(c1678f.f12839H, c1678f.f12840L);
                }
                return linkedHashMap;
            }
            return d((C1678f) arrayList.get(0));
        }
        return q.f13079H;
    }

    public static Map h(Map map) {
        G5.i.f("<this>", map);
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return i(map);
            }
            G5.i.f("<this>", map);
            Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
            Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            G5.i.e("with(...)", singletonMap);
            return singletonMap;
        }
        return q.f13079H;
    }

    public static LinkedHashMap i(Map map) {
        G5.i.f("<this>", map);
        return new LinkedHashMap(map);
    }
}
