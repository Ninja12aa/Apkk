package h0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: h0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433d implements Collection {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1434e f9878S;

    public C1433d(C1434e c1434e) {
        this.f9878S = c1434e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f9878S.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f9878S.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f9878S.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1430a(this.f9878S, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1434e c1434e = this.f9878S;
        int a3 = c1434e.a(obj);
        if (a3 < 0) {
            return false;
        }
        c1434e.g(a3);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1434e c1434e = this.f9878S;
        int i5 = c1434e.f9899U;
        int i6 = 0;
        boolean z2 = false;
        while (i6 < i5) {
            if (collection.contains(c1434e.i(i6))) {
                c1434e.g(i6);
                i6--;
                i5--;
                z2 = true;
            }
            i6++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1434e c1434e = this.f9878S;
        int i5 = c1434e.f9899U;
        int i6 = 0;
        boolean z2 = false;
        while (i6 < i5) {
            if (!collection.contains(c1434e.i(i6))) {
                c1434e.g(i6);
                i6--;
                i5--;
                z2 = true;
            }
            i6++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f9878S.f9899U;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1434e c1434e = this.f9878S;
        int i5 = c1434e.f9899U;
        Object[] objArr = new Object[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1434e.i(i6);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1434e c1434e = this.f9878S;
        int i5 = c1434e.f9899U;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1434e.i(i6);
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
