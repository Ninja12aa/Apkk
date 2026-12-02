package com.google.android.gms.internal.location;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j0 extends g0 implements List, RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    private static final m0 f7652e = new h0(k0.f7655h, 0);

    static j0 h(Object[] objArr, int i6) {
        if (i6 == 0) {
            return k0.f7655h;
        }
        return new k0(objArr, i6);
    }

    public static j0 i(Collection collection) {
        if (collection instanceof g0) {
            j0 d6 = ((g0) collection).d();
            if (d6.e()) {
                Object[] array = d6.toArray();
                return h(array, array.length);
            }
            return d6;
        }
        Object[] array2 = collection.toArray();
        int length = array2.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (array2[i6] == null) {
                throw new NullPointerException("at index " + i6);
            }
        }
        return h(array2, length);
    }

    public static j0 j() {
        return k0.f7655h;
    }

    @Override // com.google.android.gms.internal.location.g0
    int a(Object[] objArr, int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            objArr[i7] = get(i7);
        }
        return size;
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i6 = 0; i6 < size; i6++) {
                if (!c0.a(get(i6), list.get(i6))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !c0.a(it.next(), it2.next())) {
                return false;
            }
        }
        if (!it2.hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public j0 subList(int i6, int i7) {
        d0.c(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == size()) {
            return this;
        }
        if (i8 == 0) {
            return k0.f7655h;
        }
        return new i0(this, i6, i8);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i7 = 0; i7 < size; i7++) {
            i6 = (i6 * 31) + get(i7).hashCode();
        }
        return i6;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (obj.equals(get(i6))) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final m0 listIterator(int i6) {
        d0.b(i6, size(), "index");
        if (isEmpty()) {
            return f7652e;
        }
        return new h0(this, i6);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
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
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.location.g0
    public final j0 d() {
        return this;
    }
}
