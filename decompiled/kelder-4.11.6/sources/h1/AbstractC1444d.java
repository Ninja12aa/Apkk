package h1;

import i1.j;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import u.AbstractC1781v;

/* renamed from: h1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1444d {
    public static boolean a(String str) {
        i1.b bVar = j.f9989a;
        Set<i1.d> unmodifiableSet = Collections.unmodifiableSet(i1.c.f9982c);
        HashSet hashSet = new HashSet();
        for (i1.d dVar : unmodifiableSet) {
            if (((i1.c) dVar).f9983a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException(AbstractC1781v.d("Unknown feature ", str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            i1.c cVar = (i1.c) ((i1.d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }
}
