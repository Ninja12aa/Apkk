package x4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: x4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1477m extends AbstractCollection implements List {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17565a;

    /* renamed from: b, reason: collision with root package name */
    public Collection f17566b;

    /* renamed from: c, reason: collision with root package name */
    public final C1477m f17567c;

    /* renamed from: d, reason: collision with root package name */
    public final Collection f17568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1478n f17569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC1478n f17570f;

    public C1477m(AbstractC1478n abstractC1478n, Object obj, List list, C1477m c1477m) {
        this.f17570f = abstractC1478n;
        this.f17569e = abstractC1478n;
        this.f17565a = obj;
        this.f17566b = list;
        this.f17567c = c1477m;
        this.f17568d = c1477m == null ? null : c1477m.f17566b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        boolean isEmpty = this.f17566b.isEmpty();
        boolean add = this.f17566b.add(obj);
        if (add) {
            this.f17569e.f17575e++;
            if (isEmpty) {
                i();
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f17566b.addAll(collection);
        if (addAll) {
            this.f17569e.f17575e += this.f17566b.size() - size;
            if (size == 0) {
                i();
            }
        }
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f17566b.clear();
        this.f17569e.f17575e -= size;
        v();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        k();
        return this.f17566b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        k();
        return this.f17566b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        k();
        return this.f17566b.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i9) {
        k();
        return ((List) this.f17566b).get(i9);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        k();
        return this.f17566b.hashCode();
    }

    public final void i() {
        C1477m c1477m = this.f17567c;
        if (c1477m != null) {
            c1477m.i();
        } else {
            this.f17569e.f17574d.put(this.f17565a, this.f17566b);
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        k();
        return ((List) this.f17566b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        k();
        return new C1468d(this);
    }

    public final void k() {
        Collection collection;
        C1477m c1477m = this.f17567c;
        if (c1477m != null) {
            c1477m.k();
            if (c1477m.f17566b != this.f17568d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f17566b.isEmpty() || (collection = (Collection) this.f17569e.f17574d.get(this.f17565a)) == null) {
                return;
            }
            this.f17566b = collection;
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        k();
        return ((List) this.f17566b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        k();
        return new C1476l(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        boolean remove = this.f17566b.remove(obj);
        if (remove) {
            AbstractC1478n abstractC1478n = this.f17569e;
            abstractC1478n.f17575e--;
            v();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f17566b.removeAll(collection);
        if (removeAll) {
            this.f17569e.f17575e += this.f17566b.size() - size;
            v();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f17566b.retainAll(collection);
        if (retainAll) {
            this.f17569e.f17575e += this.f17566b.size() - size;
            v();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        k();
        return ((List) this.f17566b).set(i9, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        k();
        return this.f17566b.size();
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        k();
        List subList = ((List) this.f17566b).subList(i9, i10);
        C1477m c1477m = this.f17567c;
        if (c1477m == null) {
            c1477m = this;
        }
        AbstractC1478n abstractC1478n = this.f17570f;
        abstractC1478n.getClass();
        boolean z8 = subList instanceof RandomAccess;
        Object obj = this.f17565a;
        return z8 ? new C1473i(abstractC1478n, obj, subList, c1477m) : new C1477m(abstractC1478n, obj, subList, c1477m);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        k();
        return this.f17566b.toString();
    }

    public final void v() {
        C1477m c1477m = this.f17567c;
        if (c1477m != null) {
            c1477m.v();
        } else if (this.f17566b.isEmpty()) {
            this.f17569e.f17574d.remove(this.f17565a);
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        k();
        return new C1476l(this, i9);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        k();
        Object remove = ((List) this.f17566b).remove(i9);
        AbstractC1478n abstractC1478n = this.f17570f;
        abstractC1478n.f17575e--;
        v();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        k();
        boolean isEmpty = this.f17566b.isEmpty();
        ((List) this.f17566b).add(i9, obj);
        this.f17570f.f17575e++;
        if (isEmpty) {
            i();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f17566b).addAll(i9, collection);
        if (addAll) {
            this.f17570f.f17575e += this.f17566b.size() - size;
            if (size == 0) {
                i();
            }
        }
        return addAll;
    }
}
