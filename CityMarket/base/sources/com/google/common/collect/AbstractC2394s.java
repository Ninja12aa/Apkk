package com.google.common.collect;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: com.google.common.collect.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableCollection.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2394s<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f20872a = new Object[0];

    /* JADX INFO: renamed from: com.google.common.collect.s$a */
    /* JADX INFO: compiled from: ImmutableCollection.java */
    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f20873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f20875c;

        public a(int i10) {
            C2385i.b(i10, "initialCapacity");
            this.f20873a = new Object[i10];
            this.f20874b = 0;
        }

        public a<E> b(E e10) {
            e10.getClass();
            c(this.f20874b + 1);
            Object[] objArr = this.f20873a;
            int i10 = this.f20874b;
            this.f20874b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }

        public final void c(int i10) {
            Object[] objArr = this.f20873a;
            if (objArr.length < i10) {
                this.f20873a = Arrays.copyOf(objArr, b.a(objArr.length, i10));
                this.f20875c = false;
            } else if (this.f20875c) {
                this.f20873a = (Object[]) objArr.clone();
                this.f20875c = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.s$b */
    /* JADX INFO: compiled from: ImmutableCollection.java */
    public static abstract class b<E> {
        public static int a(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public AbstractC2395t<E> b() {
        if (isEmpty()) {
            AbstractC2395t.b bVar = AbstractC2395t.f20876b;
            return V.f20803e;
        }
        Object[] array = toArray(f20872a);
        AbstractC2395t.b bVar2 = AbstractC2395t.f20876b;
        return AbstractC2395t.i(array.length, array);
    }

    public int c(Object[] objArr) {
        l0<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    public Object[] d() {
        return null;
    }

    public int e() {
        throw new UnsupportedOperationException();
    }

    public int f() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract l0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f20872a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] objArrD = d();
            if (objArrD != null) {
                return (T[]) Arrays.copyOfRange(objArrD, f(), e(), tArr.getClass());
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        c(tArr);
        return tArr;
    }
}
