package j$.util;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public class j extends i implements List, b0 {
    private static final long serialVersionUID = -7754090372962971524L;

    /* renamed from: c, reason: collision with root package name */
    public final List f12486c;

    public j(List list) {
        super(list);
        this.f12486c = list;
    }

    public j(List list, Object obj) {
        super(list, obj);
        this.f12486c = list;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f12484b) {
            equals = this.f12486c.equals(obj);
        }
        return equals;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int hashCode;
        synchronized (this.f12484b) {
            hashCode = this.f12486c.hashCode();
        }
        return hashCode;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Object obj;
        synchronized (this.f12484b) {
            obj = this.f12486c.get(i6);
        }
        return obj;
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        Object obj2;
        synchronized (this.f12484b) {
            obj2 = this.f12486c.set(i6, obj);
        }
        return obj2;
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        synchronized (this.f12484b) {
            this.f12486c.add(i6, obj);
        }
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        Object remove;
        synchronized (this.f12484b) {
            remove = this.f12486c.remove(i6);
        }
        return remove;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int indexOf;
        synchronized (this.f12484b) {
            indexOf = this.f12486c.indexOf(obj);
        }
        return indexOf;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int lastIndexOf;
        synchronized (this.f12484b) {
            lastIndexOf = this.f12486c.lastIndexOf(obj);
        }
        return lastIndexOf;
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        boolean addAll;
        synchronized (this.f12484b) {
            addAll = this.f12486c.addAll(i6, collection);
        }
        return addAll;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f12486c.listIterator();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i6) {
        return this.f12486c.listIterator(i6);
    }

    @Override // java.util.List
    public List subList(int i6, int i7) {
        j jVar;
        synchronized (this.f12484b) {
            jVar = new j(this.f12486c.subList(i6, i7), this.f12484b);
        }
        return jVar;
    }

    @Override // java.util.List, j$.util.b0
    public final void replaceAll(UnaryOperator unaryOperator) {
        synchronized (this.f12484b) {
            try {
                List list = this.f12486c;
                Function function = null;
                if (list instanceof b0) {
                    ((b0) list).replaceAll(null);
                } else {
                    Objects.requireNonNull(null);
                    ListIterator listIterator = list.listIterator();
                    if (listIterator.hasNext()) {
                        function.apply(listIterator.next());
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.List, j$.util.b0
    public final void sort(java.util.Comparator comparator) {
        synchronized (this.f12484b) {
            c.y(this.f12486c, comparator);
        }
    }

    private Object readResolve() {
        List list = this.f12486c;
        return list instanceof RandomAccess ? new j(list) : this;
    }
}
