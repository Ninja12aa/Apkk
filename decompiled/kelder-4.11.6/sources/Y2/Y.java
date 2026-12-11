package Y2;

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;
import n3.InterfaceC1649F;

/* loaded from: classes.dex */
public abstract class Y {
    public static boolean a(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = n3.u.f11379S;
            }
        } else {
            if (!(collection instanceof InterfaceC1649F)) {
                return false;
            }
            obj = ((n3.p) ((InterfaceC1649F) collection)).f11371V;
        }
        return comparator.equals(obj);
    }
}
