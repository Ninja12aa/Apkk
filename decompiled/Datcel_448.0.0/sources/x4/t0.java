package x4;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class t0 extends s0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f17598a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f17598a.iterator();
        it.getClass();
        w4.e eVar = this.f17599b;
        eVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (eVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new t0(((SortedSet) this.f17598a).headSet(obj), this.f17599b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f17598a;
        while (true) {
            Object last = sortedSet.last();
            if (this.f17599b.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new t0(((SortedSet) this.f17598a).subSet(obj, obj2), this.f17599b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new t0(((SortedSet) this.f17598a).tailSet(obj), this.f17599b);
    }
}
