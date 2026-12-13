package d5;

import J5.B;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class f implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0656c f11450a;

    public f(Comparator comparator, List list) {
        Map map = Collections.EMPTY_MAP;
        this.f11450a = list.size() < 25 ? C0655b.C(list, map, comparator) : B.k(list, map, comparator);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f11450a.equals(((f) obj).f11450a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11450a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.f11450a.iterator(), 0);
    }

    public f(AbstractC0656c abstractC0656c) {
        this.f11450a = abstractC0656c;
    }
}
