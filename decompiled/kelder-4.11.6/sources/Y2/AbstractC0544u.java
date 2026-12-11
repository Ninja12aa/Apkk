package Y2;

import java.util.Iterator;
import java.util.Set;

/* renamed from: Y2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0544u extends AbstractC0500p implements Set {

    /* renamed from: T, reason: collision with root package name */
    public transient AbstractC0535t f4902T;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i5 += next != null ? next.hashCode() : 0;
        }
        return i5;
    }
}
