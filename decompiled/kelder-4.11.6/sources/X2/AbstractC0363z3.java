package X2;

import Y2.C0365a;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X2.z3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0363z3 {
    public static boolean a(C0365a c0365a, Collection collection) {
        collection.getClass();
        boolean z2 = false;
        if (!(collection instanceof Set) || collection.size() <= c0365a.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z2 |= c0365a.remove(it.next());
            }
            return z2;
        }
        Iterator<E> it2 = c0365a.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
