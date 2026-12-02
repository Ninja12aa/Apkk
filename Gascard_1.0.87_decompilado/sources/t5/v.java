package t5;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class v {
    public static HashSet a(Object... objArr) {
        HashSet hashSet = new HashSet(s.c(objArr.length));
        AbstractC1728g.i(objArr, hashSet);
        return hashSet;
    }

    public static Set b(Set set, Set set2) {
        if (set2.isEmpty()) {
            return AbstractC1729h.A(set);
        }
        if (set2 instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : set) {
                if (!set2.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(set);
        linkedHashSet2.removeAll(set2);
        return linkedHashSet2;
    }

    public static Set c(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(s.c(objArr.length));
                AbstractC1728g.i(objArr, linkedHashSet);
                return linkedHashSet;
            }
            Set singleton = Collections.singleton(objArr[0]);
            G5.i.e("singleton(...)", singleton);
            return singleton;
        }
        return r.f13080H;
    }
}
