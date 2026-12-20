package e3;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class y {
    static a a(Iterable iterable, String str) {
        if (iterable == null || !x3.v.d(str)) {
            return null;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getName().equalsIgnoreCase(str)) {
                return aVar;
            }
        }
        return null;
    }
}
