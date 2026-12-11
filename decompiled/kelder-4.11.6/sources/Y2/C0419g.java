package Y2;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: Y2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0419g extends AbstractCollection implements List {

    /* renamed from: S, reason: collision with root package name */
    public final Object f4707S;

    /* renamed from: T, reason: collision with root package name */
    public Collection f4708T;

    /* renamed from: U, reason: collision with root package name */
    public final C0419g f4709U;

    /* renamed from: V, reason: collision with root package name */
    public final Collection f4710V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C0446j f4711W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0446j f4712X;

    public C0419g(C0446j c0446j, Object obj, List list, C0419g c0419g) {
        this.f4712X = c0446j;
        this.f4711W = c0446j;
        this.f4707S = obj;
        this.f4708T = list;
        this.f4709U = c0419g;
        this.f4710V = c0419g == null ? null : c0419g.f4708T;
    }

    public final void a() {
        C0419g c0419g = this.f4709U;
        if (c0419g != null) {
            c0419g.a();
            return;
        }
        this.f4711W.f4753U.put(this.f4707S, this.f4708T);
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        b();
        boolean isEmpty = this.f4708T.isEmpty();
        ((List) this.f4708T).add(i5, obj);
        this.f4712X.getClass();
        if (isEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f4708T).addAll(i5, collection);
        if (!addAll) {
            return addAll;
        }
        this.f4708T.size();
        this.f4712X.getClass();
        if (size != 0) {
            return addAll;
        }
        a();
        return true;
    }

    public final void b() {
        Collection collection;
        C0419g c0419g = this.f4709U;
        if (c0419g != null) {
            c0419g.b();
            if (c0419g.f4708T != this.f4710V) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f4708T.isEmpty() || (collection = (Collection) this.f4711W.f4753U.get(this.f4707S)) == null) {
                return;
            }
            this.f4708T = collection;
        }
    }

    public final void c() {
        C0419g c0419g = this.f4709U;
        if (c0419g != null) {
            c0419g.c();
        } else if (this.f4708T.isEmpty()) {
            this.f4711W.f4753U.remove(this.f4707S);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (size() == 0) {
            return;
        }
        this.f4708T.clear();
        this.f4711W.getClass();
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.f4708T.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.f4708T.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f4708T.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        b();
        return ((List) this.f4708T).get(i5);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.f4708T.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f4708T).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new C0374b(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f4708T).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new C0410f(this);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        b();
        Object remove = ((List) this.f4708T).remove(i5);
        this.f4712X.getClass();
        c();
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        size();
        boolean removeAll = this.f4708T.removeAll(collection);
        if (removeAll) {
            this.f4708T.size();
            this.f4711W.getClass();
            c();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        size();
        boolean retainAll = this.f4708T.retainAll(collection);
        if (retainAll) {
            this.f4708T.size();
            this.f4711W.getClass();
            c();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        b();
        return ((List) this.f4708T).set(i5, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.f4708T.size();
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        b();
        List subList = ((List) this.f4708T).subList(i5, i6);
        C0419g c0419g = this.f4709U;
        if (c0419g == null) {
            c0419g = this;
        }
        C0446j c0446j = this.f4712X;
        c0446j.getClass();
        boolean z2 = subList instanceof RandomAccess;
        Object obj = this.f4707S;
        return z2 ? new C0401e(c0446j, obj, subList, c0419g) : new C0419g(c0446j, obj, subList, c0419g);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f4708T.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        b();
        return new C0410f(this, i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean remove = this.f4708T.remove(obj);
        if (remove) {
            this.f4711W.getClass();
            c();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean isEmpty = this.f4708T.isEmpty();
        boolean add = this.f4708T.add(obj);
        if (!add) {
            return add;
        }
        this.f4711W.getClass();
        if (!isEmpty) {
            return add;
        }
        a();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f4708T.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        this.f4708T.size();
        this.f4711W.getClass();
        if (size != 0) {
            return addAll;
        }
        a();
        return true;
    }
}
