package O2;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.n5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0290n5 {
    public static int a(Set set) {
        int i6;
        int i7 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i7 += i6;
        }
        return i7;
    }

    public static boolean b(Q q6, Collection collection) {
        collection.getClass();
        boolean z3 = false;
        if ((collection instanceof Set) && collection.size() > q6.size()) {
            Iterator<E> it = q6.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z3 = true;
                }
            }
            return z3;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            z3 |= q6.remove(it2.next());
        }
        return z3;
    }
}
