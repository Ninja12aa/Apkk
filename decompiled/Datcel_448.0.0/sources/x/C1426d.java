package x;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: x.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1426d implements Collection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1427e f17349a;

    public C1426d(C1427e c1427e) {
        this.f17349a = c1427e;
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
        this.f17349a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17349a.a(obj) >= 0;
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
        return this.f17349a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1423a(this.f17349a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1427e c1427e = this.f17349a;
        int a2 = c1427e.a(obj);
        if (a2 < 0) {
            return false;
        }
        c1427e.g(a2);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1427e c1427e = this.f17349a;
        int i9 = c1427e.f17364c;
        int i10 = 0;
        boolean z8 = false;
        while (i10 < i9) {
            if (collection.contains(c1427e.j(i10))) {
                c1427e.g(i10);
                i10--;
                i9--;
                z8 = true;
            }
            i10++;
        }
        return z8;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1427e c1427e = this.f17349a;
        int i9 = c1427e.f17364c;
        int i10 = 0;
        boolean z8 = false;
        while (i10 < i9) {
            if (!collection.contains(c1427e.j(i10))) {
                c1427e.g(i10);
                i10--;
                i9--;
                z8 = true;
            }
            i10++;
        }
        return z8;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f17349a.f17364c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1427e c1427e = this.f17349a;
        int i9 = c1427e.f17364c;
        Object[] objArr = new Object[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = c1427e.j(i10);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1427e c1427e = this.f17349a;
        int i9 = c1427e.f17364c;
        if (objArr.length < i9) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i9);
        }
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = c1427e.j(i10);
        }
        if (objArr.length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
