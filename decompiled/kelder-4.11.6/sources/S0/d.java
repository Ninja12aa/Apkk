package S0;

import G4.s;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3012a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3013b;

    public d(List list, int i5) {
        this.f3012a = list;
        this.f3013b = i5;
        if (list.isEmpty() && i5 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i5 >= 0 && i5 < size) {
                return;
            }
        }
        StringBuilder g2 = AbstractC1781v.g(i5, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '");
        g2.append(G4.l.c(list));
        g2.append("'.");
        throw new IllegalArgumentException(g2.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3013b == dVar.f3013b && kotlin.jvm.internal.l.a(this.f3012a, dVar.f3012a);
    }

    public final int hashCode() {
        return this.f3012a.hashCode() + (this.f3013b * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f3013b + ", mergedHistory=" + this.f3012a + ')';
    }

    public d() {
        this(s.f1729S, -1);
    }
}
