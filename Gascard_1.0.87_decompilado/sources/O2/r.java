package O2;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class r extends AbstractCollection implements List {

    /* renamed from: H, reason: collision with root package name */
    public final Object f3046H;

    /* renamed from: L, reason: collision with root package name */
    public Collection f3047L;

    /* renamed from: M, reason: collision with root package name */
    public final r f3048M;

    /* renamed from: Q, reason: collision with root package name */
    public final Collection f3049Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0363v f3050X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ C0363v f3051Y;

    public r(C0363v c0363v, Object obj, List list, r rVar) {
        Collection collection;
        this.f3051Y = c0363v;
        this.f3050X = c0363v;
        this.f3046H = obj;
        this.f3047L = list;
        this.f3048M = rVar;
        if (rVar == null) {
            collection = null;
        } else {
            collection = rVar.f3047L;
        }
        this.f3049Q = collection;
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        e();
        boolean isEmpty = this.f3047L.isEmpty();
        ((List) this.f3047L).add(i6, obj);
        this.f3051Y.f3083X++;
        if (isEmpty) {
            d();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f3047L).addAll(i6, collection);
        if (!addAll) {
            return addAll;
        }
        this.f3051Y.f3083X += this.f3047L.size() - size;
        if (size != 0) {
            return addAll;
        }
        d();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f3047L.clear();
        this.f3050X.f3083X -= size;
        f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        e();
        return this.f3047L.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        e();
        return this.f3047L.containsAll(collection);
    }

    public final void d() {
        r rVar = this.f3048M;
        if (rVar != null) {
            rVar.d();
            return;
        }
        this.f3050X.f3082Q.put(this.f3046H, this.f3047L);
    }

    public final void e() {
        r rVar = this.f3048M;
        if (rVar != null) {
            rVar.e();
            if (rVar.f3047L != this.f3049Q) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f3047L.isEmpty()) {
            Collection collection = (Collection) this.f3050X.f3082Q.get(this.f3046H);
            if (collection != null) {
                this.f3047L = collection;
            }
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        e();
        return this.f3047L.equals(obj);
    }

    public final void f() {
        r rVar = this.f3048M;
        if (rVar != null) {
            rVar.f();
        } else if (this.f3047L.isEmpty()) {
            this.f3050X.f3082Q.remove(this.f3046H);
        }
    }

    @Override // java.util.List
    public final Object get(int i6) {
        e();
        return ((List) this.f3047L).get(i6);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        e();
        return this.f3047L.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        e();
        return ((List) this.f3047L).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        e();
        return new C0274m(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        e();
        return ((List) this.f3047L).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        e();
        return new C0314q(this);
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        e();
        Object remove = ((List) this.f3047L).remove(i6);
        C0363v c0363v = this.f3051Y;
        c0363v.f3083X--;
        f();
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f3047L.removeAll(collection);
        if (removeAll) {
            this.f3050X.f3083X += this.f3047L.size() - size;
            f();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f3047L.retainAll(collection);
        if (retainAll) {
            this.f3050X.f3083X += this.f3047L.size() - size;
            f();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        e();
        return ((List) this.f3047L).set(i6, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        e();
        return this.f3047L.size();
    }

    @Override // java.util.List
    public final List subList(int i6, int i7) {
        e();
        List subList = ((List) this.f3047L).subList(i6, i7);
        r rVar = this.f3048M;
        if (rVar == null) {
            rVar = this;
        }
        boolean z3 = subList instanceof RandomAccess;
        Object obj = this.f3046H;
        C0363v c0363v = this.f3051Y;
        if (z3) {
            return new r(c0363v, obj, subList, rVar);
        }
        return new r(c0363v, obj, subList, rVar);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        e();
        return this.f3047L.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i6) {
        e();
        return new C0314q(this, i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        e();
        boolean remove = this.f3047L.remove(obj);
        if (remove) {
            C0363v c0363v = this.f3050X;
            c0363v.f3083X--;
            f();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e();
        boolean isEmpty = this.f3047L.isEmpty();
        boolean add = this.f3047L.add(obj);
        if (add) {
            this.f3050X.f3083X++;
            if (isEmpty) {
                d();
                return true;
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
        boolean addAll = this.f3047L.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        this.f3050X.f3083X += this.f3047L.size() - size;
        if (size != 0) {
            return addAll;
        }
        d();
        return true;
    }
}
