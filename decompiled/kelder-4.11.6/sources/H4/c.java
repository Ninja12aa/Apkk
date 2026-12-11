package H4;

import X2.A;
import X2.AbstractC0350x2;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class c extends G4.f implements RandomAccess, Serializable {

    /* renamed from: V, reason: collision with root package name */
    public static final c f2024V;

    /* renamed from: S, reason: collision with root package name */
    public Object[] f2025S;

    /* renamed from: T, reason: collision with root package name */
    public int f2026T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f2027U;

    static {
        c cVar = new c(0);
        cVar.f2027U = true;
        f2024V = cVar;
    }

    public c(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f2025S = new Object[i5];
    }

    private final Object writeReplace() {
        if (this.f2027U) {
            return new j(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // G4.f
    public final int a() {
        return this.f2026T;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        int i5 = this.f2026T;
        ((AbstractList) this).modCount++;
        l(i5, 1);
        this.f2025S[i5] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        j();
        int size = elements.size();
        f(this.f2026T, elements, size);
        return size > 0;
    }

    @Override // G4.f
    public final Object b(int i5) {
        j();
        int i6 = this.f2026T;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return o(i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        p(0, this.f2026T);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (AbstractC0350x2.a(this.f2025S, 0, this.f2026T, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i5, Collection collection, int i6) {
        ((AbstractList) this).modCount++;
        l(i5, i6);
        Iterator it = collection.iterator();
        for (int i7 = 0; i7 < i6; i7++) {
            this.f2025S[i5 + i7] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        int i6 = this.f2026T;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return this.f2025S[i5];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f2025S;
        int i5 = this.f2026T;
        int i6 = 1;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            i6 = (i6 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i6;
    }

    public final void i(int i5, Object obj) {
        ((AbstractList) this).modCount++;
        l(i5, 1);
        this.f2025S[i5] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i5 = 0; i5 < this.f2026T; i5++) {
            if (kotlin.jvm.internal.l.a(this.f2025S[i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f2026T == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.f2027U) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i5, int i6) {
        int i7 = this.f2026T + i6;
        if (i7 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f2025S;
        if (i7 > objArr.length) {
            int length = objArr.length;
            int i8 = length + (length >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            if (i8 - 2147483639 > 0) {
                i8 = i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr, i8);
            kotlin.jvm.internal.l.e(copyOf, "copyOf(...)");
            this.f2025S = copyOf;
        }
        Object[] objArr2 = this.f2025S;
        G4.j.f(i5 + i6, i5, this.f2026T, objArr2, objArr2);
        this.f2026T += i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i5 = this.f2026T - 1; i5 >= 0; i5--) {
            if (kotlin.jvm.internal.l.a(this.f2025S[i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object o(int i5) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f2025S;
        Object obj = objArr[i5];
        G4.j.f(i5, i5 + 1, this.f2026T, objArr, objArr);
        Object[] objArr2 = this.f2025S;
        int i6 = this.f2026T - 1;
        kotlin.jvm.internal.l.f(objArr2, "<this>");
        objArr2[i6] = null;
        this.f2026T--;
        return obj;
    }

    public final void p(int i5, int i6) {
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f2025S;
        G4.j.f(i5, i5 + i6, this.f2026T, objArr, objArr);
        Object[] objArr2 = this.f2025S;
        int i7 = this.f2026T;
        AbstractC0350x2.c(objArr2, i7 - i6, i7);
        this.f2026T -= i6;
    }

    public final int q(int i5, int i6, Collection collection, boolean z2) {
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i5 + i7;
            if (collection.contains(this.f2025S[i9]) == z2) {
                Object[] objArr = this.f2025S;
                i7++;
                objArr[i8 + i5] = objArr[i9];
                i8++;
            } else {
                i7++;
            }
        }
        int i10 = i6 - i8;
        Object[] objArr2 = this.f2025S;
        G4.j.f(i5 + i8, i6 + i5, this.f2026T, objArr2, objArr2);
        Object[] objArr3 = this.f2025S;
        int i11 = this.f2026T;
        AbstractC0350x2.c(objArr3, i11 - i10, i11);
        if (i10 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f2026T -= i10;
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        j();
        return q(0, this.f2026T, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        j();
        return q(0, this.f2026T, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        j();
        int i6 = this.f2026T;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        Object[] objArr = this.f2025S;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i5, int i6) {
        A.a(i5, i6, this.f2026T);
        return new b(this.f2025S, i5, i6 - i5, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.l.f(array, "array");
        int length = array.length;
        int i5 = this.f2026T;
        if (length < i5) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f2025S, 0, i5, array.getClass());
            kotlin.jvm.internal.l.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        G4.j.f(0, 0, i5, this.f2025S, array);
        int i6 = this.f2026T;
        if (i6 < array.length) {
            array[i6] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC0350x2.b(this.f2025S, 0, this.f2026T, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        int i6 = this.f2026T;
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return new a(this, i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        j();
        int i6 = this.f2026T;
        if (i5 >= 0 && i5 <= i6) {
            int size = elements.size();
            f(i5, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        j();
        int i6 = this.f2026T;
        if (i5 >= 0 && i5 <= i6) {
            ((AbstractList) this).modCount++;
            l(i5, 1);
            this.f2025S[i5] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return G4.j.h(this.f2025S, 0, this.f2026T);
    }
}
