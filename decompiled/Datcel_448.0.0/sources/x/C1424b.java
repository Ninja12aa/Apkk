package x;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: x.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1424b implements Set {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1427e f17344a;

    public C1424b(C1427e c1427e) {
        this.f17344a = c1427e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f17344a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17344a.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f17344a.k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        C1427e c1427e = this.f17344a;
        try {
            if (c1427e.f17364c == set.size()) {
                return c1427e.k(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1427e c1427e = this.f17344a;
        int i9 = 0;
        for (int i10 = c1427e.f17364c - 1; i10 >= 0; i10--) {
            Object f9 = c1427e.f(i10);
            i9 += f9 == null ? 0 : f9.hashCode();
        }
        return i9;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f17344a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1423a(this.f17344a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C1427e c1427e = this.f17344a;
        int d4 = c1427e.d(obj);
        if (d4 < 0) {
            return false;
        }
        c1427e.g(d4);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f17344a.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1427e c1427e = this.f17344a;
        int i9 = c1427e.f17364c;
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (!collection.contains(c1427e.f(i10))) {
                c1427e.g(i10);
            }
        }
        return i9 != c1427e.f17364c;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f17344a.f17364c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1427e c1427e = this.f17344a;
        int i9 = c1427e.f17364c;
        Object[] objArr = new Object[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = c1427e.f(i10);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1427e c1427e = this.f17344a;
        int i9 = c1427e.f17364c;
        if (objArr.length < i9) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i9);
        }
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = c1427e.f(i10);
        }
        if (objArr.length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
