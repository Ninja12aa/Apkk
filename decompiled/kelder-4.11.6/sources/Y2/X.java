package Y2;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class X {
    public static int a(n3.m mVar) {
        Iterator it = mVar.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i5 = ~(~(i5 + (next != null ? next.hashCode() : 0)));
        }
        return i5;
    }

    public static HashSet b(int i5) {
        int ceil;
        if (i5 < 3) {
            Q.b(i5, "expectedSize");
            ceil = i5 + 1;
        } else {
            ceil = i5 < 1073741824 ? (int) Math.ceil(i5 / 0.75d) : Integer.MAX_VALUE;
        }
        return new HashSet(ceil);
    }
}
