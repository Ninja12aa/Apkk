package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2378b<E> extends AbstractC2380d<E> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient T<E> f20833c = f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient long f20834d;

    /* JADX INFO: renamed from: com.google.common.collect.b$a */
    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    public class a extends AbstractC2378b<E>.c<E> {
        public a() {
            super();
        }

        @Override // com.google.common.collect.AbstractC2378b.c
        public final E a(int i10) {
            T<E> t10 = AbstractC2378b.this.f20833c;
            com.google.common.base.o.g(i10, t10.f20776c);
            return (E) t10.f20774a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    public class C0235b extends AbstractC2378b<E>.c<J.a<E>> {
        public C0235b() {
            super();
        }

        @Override // com.google.common.collect.AbstractC2378b.c
        public final Object a(int i10) {
            T<E> t10 = AbstractC2378b.this.f20833c;
            com.google.common.base.o.g(i10, t10.f20776c);
            return new T.a(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.b$c */
    /* JADX INFO: compiled from: AbstractMapBasedMultiset.java */
    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20839c;

        public c() {
            T<E> t10 = AbstractC2378b.this.f20833c;
            this.f20837a = t10.f20776c == 0 ? -1 : 0;
            this.f20838b = -1;
            this.f20839c = t10.f20777d;
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (AbstractC2378b.this.f20833c.f20777d == this.f20839c) {
                return this.f20837a >= 0;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f20837a);
            int i10 = this.f20837a;
            this.f20838b = i10;
            int i11 = i10 + 1;
            if (i11 >= AbstractC2378b.this.f20833c.f20776c) {
                i11 = -1;
            }
            this.f20837a = i11;
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            AbstractC2378b abstractC2378b = AbstractC2378b.this;
            if (abstractC2378b.f20833c.f20777d != this.f20839c) {
                throw new ConcurrentModificationException();
            }
            com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20838b != -1);
            abstractC2378b.f20834d -= (long) abstractC2378b.f20833c.e(this.f20838b);
            T<E> t10 = abstractC2378b.f20833c;
            int i10 = this.f20837a;
            t10.getClass();
            this.f20837a = i10 - 1;
            this.f20838b = -1;
            this.f20839c = abstractC2378b.f20833c.f20777d;
        }
    }

    public AbstractC2378b(int i10) {
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final boolean M(int i10, Object obj) {
        C2385i.b(i10, "oldCount");
        C2385i.b(0, "newCount");
        T<E> t10 = this.f20833c;
        int iA = t10.a(obj);
        if (iA == -1) {
            return i10 == 0;
        }
        com.google.common.base.o.g(iA, t10.f20776c);
        if (t10.f20775b[iA] != i10) {
            return false;
        }
        t10.e(iA);
        this.f20834d -= (long) i10;
        return true;
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int Z0(Object obj) {
        C2385i.b(0, "count");
        T<E> t10 = this.f20833c;
        t10.getClass();
        int iD = t10.d(r.a(obj != null ? obj.hashCode() : 0), obj);
        this.f20834d += (long) (0 - iD);
        return iD;
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int add(int i10, Object obj) {
        if (i10 == 0) {
            return f0(obj);
        }
        com.google.common.base.o.b(i10, "occurrences cannot be negative: %s", i10 > 0);
        T<E> t10 = this.f20833c;
        int iA = t10.a(obj);
        if (iA == -1) {
            t10.c(i10, obj);
            this.f20834d += (long) i10;
            return 0;
        }
        com.google.common.base.o.g(iA, t10.f20776c);
        int i11 = t10.f20775b[iA];
        long j10 = i10;
        long j11 = ((long) i11) + j10;
        if (!(j11 <= 2147483647L)) {
            throw new IllegalArgumentException(com.google.common.base.z.a("too many occurrences: %s", Long.valueOf(j11)));
        }
        com.google.common.base.o.g(iA, t10.f20776c);
        t10.f20775b[iA] = (int) j11;
        this.f20834d += j10;
        return i11;
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final int c() {
        return this.f20833c.f20776c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        T<E> t10 = this.f20833c;
        t10.f20777d++;
        Arrays.fill(t10.f20774a, 0, t10.f20776c, (Object) null);
        Arrays.fill(t10.f20775b, 0, t10.f20776c, 0);
        Arrays.fill(t10.f20778e, -1);
        Arrays.fill(t10.f20779f, -1L);
        t10.f20776c = 0;
        this.f20834d = 0L;
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final Iterator<E> d() {
        return new a();
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final Iterator<J.a<E>> e() {
        return new C0235b();
    }

    public abstract T f();

    @Override // com.google.common.collect.J
    public final int f0(Object obj) {
        T<E> t10 = this.f20833c;
        int iA = t10.a(obj);
        if (iA == -1) {
            return 0;
        }
        return t10.f20775b[iA];
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final int g0(int i10, Object obj) {
        if (i10 == 0) {
            return f0(obj);
        }
        com.google.common.base.o.b(i10, "occurrences cannot be negative: %s", i10 > 0);
        T<E> t10 = this.f20833c;
        int iA = t10.a(obj);
        if (iA == -1) {
            return 0;
        }
        com.google.common.base.o.g(iA, t10.f20776c);
        int i11 = t10.f20775b[iA];
        if (i11 > i10) {
            com.google.common.base.o.g(iA, t10.f20776c);
            t10.f20775b[iA] = i11 - i10;
        } else {
            t10.e(iA);
            i10 = i11;
        }
        this.f20834d -= (long) i10;
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new P(this, entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return Ints.a(this.f20834d);
    }
}
