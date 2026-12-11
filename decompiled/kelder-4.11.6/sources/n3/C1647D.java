package n3;

import Y2.Y;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: n3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1647D extends p {

    /* renamed from: Z, reason: collision with root package name */
    public static final C1647D f11340Z;

    /* renamed from: Y, reason: collision with root package name */
    public final transient h f11341Y;

    static {
        C1653d c1653d = h.f11355T;
        f11340Z = new C1647D(w.f11380W, u.f11379S);
    }

    public C1647D(h hVar, Comparator comparator) {
        super(comparator);
        this.f11341Y = hVar;
    }

    @Override // n3.m, n3.AbstractC1651b
    public final h a() {
        return this.f11341Y;
    }

    @Override // n3.AbstractC1651b
    public final int b(Object[] objArr) {
        return this.f11341Y.b(objArr);
    }

    @Override // n3.AbstractC1651b
    public final Object[] c() {
        return this.f11341Y.c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int v3 = v(obj, true);
        h hVar = this.f11341Y;
        if (v3 == hVar.size()) {
            return null;
        }
        return hVar.get(v3);
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f11341Y, obj, this.f11371V) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.f11371V;
        if (!Y.a(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        T2.g it = iterator();
        Iterator it2 = collection.iterator();
        C1653d c1653d = (C1653d) it;
        if (!c1653d.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = c1653d.next();
        while (true) {
            try {
                int compare = comparator.compare(next2, next);
                if (compare < 0) {
                    if (!c1653d.hasNext()) {
                        return false;
                    }
                    next2 = c1653d.next();
                } else if (compare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (compare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f11341Y.s().listIterator(0);
    }

    @Override // n3.m, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f11341Y.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f11371V;
        if (!Y.a(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            T2.g it2 = iterator();
            do {
                C1653d c1653d = (C1653d) it2;
                if (!c1653d.hasNext()) {
                    return true;
                }
                next = c1653d.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // n3.AbstractC1651b
    public final int f() {
        return this.f11341Y.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f11341Y.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int u3 = u(obj, true) - 1;
        if (u3 == -1) {
            return null;
        }
        return this.f11341Y.get(u3);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int v3 = v(obj, false);
        h hVar = this.f11341Y;
        if (v3 == hVar.size()) {
            return null;
        }
        return hVar.get(v3);
    }

    @Override // n3.AbstractC1651b
    public final int i() {
        return this.f11341Y.i();
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return this.f11341Y.j();
    }

    @Override // n3.AbstractC1651b
    /* renamed from: l */
    public final T2.g iterator() {
        return this.f11341Y.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f11341Y.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int u3 = u(obj, false) - 1;
        if (u3 == -1) {
            return null;
        }
        return this.f11341Y.get(u3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11341Y.size();
    }

    public final C1647D t(int i5, int i6) {
        h hVar = this.f11341Y;
        if (i5 == 0 && i6 == hVar.size()) {
            return this;
        }
        Comparator comparator = this.f11371V;
        return i5 < i6 ? new C1647D(hVar.subList(i5, i6), comparator) : p.r(comparator);
    }

    public final int u(Object obj, boolean z2) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f11341Y, obj, this.f11371V);
        return binarySearch >= 0 ? z2 ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    public final int v(Object obj, boolean z2) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f11341Y, obj, this.f11371V);
        return binarySearch >= 0 ? z2 ? binarySearch : binarySearch + 1 : ~binarySearch;
    }

    @Override // n3.p, n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
