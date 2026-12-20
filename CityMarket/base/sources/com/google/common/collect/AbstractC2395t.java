package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.common.collect.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2395t<E> extends AbstractC2394s<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f20876b = new b(V.f20803e, 0);

    /* JADX INFO: renamed from: com.google.common.collect.t$a */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends AbstractC2394s.a<E> {
        public a() {
            this(4);
        }

        public a(int i10) {
            super(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final AbstractC2394s.b d(Object obj) {
            super.b(obj);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(Object obj) {
            super.b(obj);
        }

        public final V f() {
            this.f20875c = true;
            return AbstractC2395t.i(this.f20874b, this.f20873a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.t$b */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static class b<E> extends AbstractC2377a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC2395t<E> f20877c;

        public b(AbstractC2395t<E> abstractC2395t, int i10) {
            super(abstractC2395t.size(), i10);
            this.f20877c = abstractC2395t;
        }

        @Override // com.google.common.collect.AbstractC2377a
        public final E a(int i10) {
            return this.f20877c.get(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.t$c */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static class c<E> extends AbstractC2395t<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient AbstractC2395t<E> f20878c;

        public c(AbstractC2395t<E> abstractC2395t) {
            this.f20878c = abstractC2395t;
        }

        @Override // com.google.common.collect.AbstractC2395t, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.f20878c.contains(obj);
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final boolean g() {
            return this.f20878c.g();
        }

        @Override // java.util.List
        public final E get(int i10) {
            AbstractC2395t<E> abstractC2395t = this.f20878c;
            com.google.common.base.o.g(i10, abstractC2395t.size());
            return abstractC2395t.get((abstractC2395t.size() - 1) - i10);
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final int indexOf(Object obj) {
            AbstractC2395t<E> abstractC2395t = this.f20878c;
            int iLastIndexOf = abstractC2395t.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return (abstractC2395t.size() - 1) - iLastIndexOf;
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC2395t, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final int lastIndexOf(Object obj) {
            AbstractC2395t<E> abstractC2395t = this.f20878c;
            int iIndexOf = abstractC2395t.indexOf(obj);
            if (iIndexOf >= 0) {
                return (abstractC2395t.size() - 1) - iIndexOf;
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return listIterator(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f20878c.size();
        }

        @Override // com.google.common.collect.AbstractC2395t
        public final AbstractC2395t<E> t() {
            return this.f20878c;
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public final AbstractC2395t<E> subList(int i10, int i11) {
            AbstractC2395t<E> abstractC2395t = this.f20878c;
            com.google.common.base.o.k(i10, i11, abstractC2395t.size());
            return abstractC2395t.subList(abstractC2395t.size() - i11, abstractC2395t.size() - i10).t();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.t$d */
    /* JADX INFO: compiled from: ImmutableList.java */
    public class d extends AbstractC2395t<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient int f20879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f20880d;

        public d(int i10, int i11) {
            this.f20879c = i10;
            this.f20880d = i11;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final Object[] d() {
            return AbstractC2395t.this.d();
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final int e() {
            return AbstractC2395t.this.f() + this.f20879c + this.f20880d;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final int f() {
            return AbstractC2395t.this.f() + this.f20879c;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final boolean g() {
            return true;
        }

        @Override // java.util.List
        public final E get(int i10) {
            com.google.common.base.o.g(i10, this.f20880d);
            return AbstractC2395t.this.get(i10 + this.f20879c);
        }

        @Override // com.google.common.collect.AbstractC2395t, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return listIterator(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f20880d;
        }

        @Override // com.google.common.collect.AbstractC2395t, java.util.List
        /* JADX INFO: renamed from: v */
        public final AbstractC2395t<E> subList(int i10, int i11) {
            com.google.common.base.o.k(i10, i11, this.f20880d);
            int i12 = this.f20879c;
            return AbstractC2395t.this.subList(i10 + i12, i11 + i12);
        }
    }

    public static V i(int i10, Object[] objArr) {
        return i10 == 0 ? V.f20803e : new V(objArr, i10);
    }

    public static <E> AbstractC2395t<E> p(Iterable<? extends E> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return q((Collection) iterable);
        }
        Iterator<? extends E> it = iterable.iterator();
        if (!it.hasNext()) {
            return V.f20803e;
        }
        E next = it.next();
        if (!it.hasNext()) {
            Object[] objArr = {next};
            S.a(1, objArr);
            return i(1, objArr);
        }
        a aVar = new a();
        aVar.e(next);
        while (it.hasNext()) {
            aVar.d(it.next());
        }
        return aVar.f();
    }

    public static <E> AbstractC2395t<E> q(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC2394s)) {
            Object[] array = collection.toArray();
            S.a(array.length, array);
            return i(array.length, array);
        }
        AbstractC2395t<E> abstractC2395tB = ((AbstractC2394s) collection).b();
        if (!abstractC2395tB.g()) {
            return abstractC2395tB;
        }
        Object[] array2 = abstractC2395tB.toArray(AbstractC2394s.f20872a);
        return i(array2.length, array2);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC2394s
    @Deprecated
    public final AbstractC2395t<E> b() {
        return this;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public int c(Object[] objArr) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = get(i10);
        }
        return size;
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (com.google.common.base.l.a(get(i10), list.get(i10))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && com.google.common.base.l.a(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2394s
    /* JADX INFO: renamed from: h */
    public final l0<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final b listIterator(int i10) {
        com.google.common.base.o.j(i10, size());
        return isEmpty() ? f20876b : new b(this, i10);
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    public AbstractC2395t<E> t() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: v */
    public AbstractC2395t<E> subList(int i10, int i11) {
        com.google.common.base.o.k(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? V.f20803e : new d(i10, i12);
    }
}
