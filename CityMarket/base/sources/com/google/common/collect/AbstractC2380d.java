package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2380d<E> extends AbstractCollection<E> implements J<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set<E> f20842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient b f20843b;

    /* JADX INFO: renamed from: com.google.common.collect.d$a */
    /* JADX INFO: compiled from: AbstractMultiset.java */
    public class a extends M<E> {
        public a() {
        }

        @Override // com.google.common.collect.M
        public final J<E> b() {
            return AbstractC2380d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            return AbstractC2380d.this.d();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$b */
    /* JADX INFO: compiled from: AbstractMultiset.java */
    public class b extends N<E> {
        public b() {
        }

        @Override // com.google.common.collect.N
        public final J<E> b() {
            return AbstractC2380d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<J.a<E>> iterator() {
            return AbstractC2380d.this.e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return AbstractC2380d.this.c();
        }
    }

    public boolean M(int i10, Object obj) {
        C2385i.b(i10, "oldCount");
        C2385i.b(0, "newCount");
        if (f0(obj) != i10) {
            return false;
        }
        Z0(obj);
        return true;
    }

    public int Z0(Object obj) {
        C2385i.b(0, "count");
        int iF0 = f0(obj);
        int i10 = 0 - iF0;
        if (i10 > 0) {
            add(i10, obj);
        } else if (i10 < 0) {
            g0(-i10, obj);
        }
        return iF0;
    }

    public int add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e10) {
        add(1, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        if (!(collection instanceof J)) {
            if (collection.isEmpty()) {
                return false;
            }
            return Iterators.a(this, collection.iterator());
        }
        J j10 = (J) collection;
        if (j10 instanceof AbstractC2378b) {
            AbstractC2378b abstractC2378b = (AbstractC2378b) j10;
            if (abstractC2378b.isEmpty()) {
                return false;
            }
            T<E> t10 = abstractC2378b.f20833c;
            int i10 = t10.f20776c == 0 ? -1 : 0;
            while (i10 >= 0) {
                com.google.common.base.o.g(i10, t10.f20776c);
                Object obj = t10.f20774a[i10];
                com.google.common.base.o.g(i10, t10.f20776c);
                add(t10.f20775b[i10], obj);
                i10++;
                if (i10 >= t10.f20776c) {
                    i10 = -1;
                }
            }
        } else {
            if (j10.isEmpty()) {
                return false;
            }
            for (J.a<E> aVar : j10.entrySet()) {
                add(aVar.getCount(), aVar.a());
            }
        }
        return true;
    }

    public Set<E> b() {
        return new a();
    }

    public abstract int c();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return f0(obj) > 0;
    }

    public abstract Iterator<E> d();

    public abstract Iterator<J.a<E>> e();

    @Override // com.google.common.collect.J
    public final Set<J.a<E>> entrySet() {
        b bVar = this.f20843b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f20843b = bVar2;
        return bVar2;
    }

    @Override // java.util.Collection, com.google.common.collect.J
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J) {
            J j10 = (J) obj;
            if (size() == j10.size() && entrySet().size() == j10.entrySet().size()) {
                for (J.a<E> aVar : j10.entrySet()) {
                    if (f0(aVar.a()) != aVar.getCount()) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int g0(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, com.google.common.collect.J
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // com.google.common.collect.J
    public Set<E> l() {
        Set<E> set = this.f20842a;
        if (set != null) {
            return set;
        }
        Set<E> setB = b();
        this.f20842a = setB;
        return setB;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return g0(1, obj) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof J) {
            collection = ((J) collection).l();
        }
        return l().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof J) {
            collection = ((J) collection).l();
        }
        return l().retainAll(collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
