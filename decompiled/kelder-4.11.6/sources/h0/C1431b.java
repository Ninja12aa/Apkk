package h0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1431b implements Set {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1434e f9873S;

    public C1431b(C1434e c1434e) {
        this.f9873S = c1434e;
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
        this.f9873S.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f9873S.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f9873S.j(collection);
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
        C1434e c1434e = this.f9873S;
        try {
            if (c1434e.f9899U == set.size()) {
                return c1434e.j(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1434e c1434e = this.f9873S;
        int i5 = 0;
        for (int i6 = c1434e.f9899U - 1; i6 >= 0; i6--) {
            Object f6 = c1434e.f(i6);
            i5 += f6 == null ? 0 : f6.hashCode();
        }
        return i5;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f9873S.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1430a(this.f9873S, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C1434e c1434e = this.f9873S;
        int d4 = c1434e.d(obj);
        if (d4 < 0) {
            return false;
        }
        c1434e.g(d4);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f9873S.k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f9873S.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f9873S.f9899U;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1434e c1434e = this.f9873S;
        int i5 = c1434e.f9899U;
        Object[] objArr = new Object[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1434e.f(i6);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1434e c1434e = this.f9873S;
        int i5 = c1434e.f9899U;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1434e.f(i6);
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
