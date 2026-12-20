package o9;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
final class e implements Collection, ba.a {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f32173a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f32174b;

    public e(Object[] objArr, boolean z10) {
        aa.k.f(objArr, "values");
        this.f32173a = objArr;
        this.f32174b = z10;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return k.m(this.f32173a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        aa.k.f(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f32173a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return aa.b.a(this.f32173a);
    }

    public int l() {
        return this.f32173a.length;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return l();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return n.b(this.f32173a, this.f32174b);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        aa.k.f(objArr, "array");
        return aa.f.b(this, objArr);
    }
}
