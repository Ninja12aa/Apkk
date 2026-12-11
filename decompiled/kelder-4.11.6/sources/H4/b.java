package H4;

import X2.A;
import X2.AbstractC0350x2;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class b extends G4.f implements RandomAccess, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public Object[] f2019S;

    /* renamed from: T, reason: collision with root package name */
    public final int f2020T;

    /* renamed from: U, reason: collision with root package name */
    public int f2021U;

    /* renamed from: V, reason: collision with root package name */
    public final b f2022V;

    /* renamed from: W, reason: collision with root package name */
    public final c f2023W;

    public b(Object[] backing, int i5, int i6, b bVar, c root) {
        int i7;
        kotlin.jvm.internal.l.f(backing, "backing");
        kotlin.jvm.internal.l.f(root, "root");
        this.f2019S = backing;
        this.f2020T = i5;
        this.f2021U = i6;
        this.f2022V = bVar;
        this.f2023W = root;
        i7 = ((AbstractList) root).modCount;
        ((AbstractList) this).modCount = i7;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.f2023W.f2027U) {
            return new j(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // G4.f
    public final int a() {
        j();
        return this.f2021U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        l();
        j();
        i(this.f2020T + this.f2021U, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        l();
        j();
        int size = elements.size();
        f(this.f2020T + this.f2021U, elements, size);
        return size > 0;
    }

    @Override // G4.f
    public final Object b(int i5) {
        l();
        j();
        int i6 = this.f2021U;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return o(this.f2020T + i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l();
        j();
        p(this.f2020T, this.f2021U);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        j();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return AbstractC0350x2.a(this.f2019S, this.f2020T, this.f2021U, (List) obj);
        }
        return false;
    }

    public final void f(int i5, Collection collection, int i6) {
        ((AbstractList) this).modCount++;
        c cVar = this.f2023W;
        b bVar = this.f2022V;
        if (bVar != null) {
            bVar.f(i5, collection, i6);
        } else {
            c cVar2 = c.f2024V;
            cVar.f(i5, collection, i6);
        }
        this.f2019S = cVar.f2025S;
        this.f2021U += i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        j();
        int i6 = this.f2021U;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return this.f2019S[this.f2020T + i5];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        j();
        Object[] objArr = this.f2019S;
        int i5 = this.f2021U;
        int i6 = 1;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[this.f2020T + i7];
            i6 = (i6 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i6;
    }

    public final void i(int i5, Object obj) {
        ((AbstractList) this).modCount++;
        c cVar = this.f2023W;
        b bVar = this.f2022V;
        if (bVar != null) {
            bVar.i(i5, obj);
        } else {
            c cVar2 = c.f2024V;
            cVar.i(i5, obj);
        }
        this.f2019S = cVar.f2025S;
        this.f2021U++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        j();
        for (int i5 = 0; i5 < this.f2021U; i5++) {
            if (kotlin.jvm.internal.l.a(this.f2019S[this.f2020T + i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        j();
        return this.f2021U == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        int i5;
        i5 = ((AbstractList) this.f2023W).modCount;
        if (i5 != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void l() {
        if (this.f2023W.f2027U) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        j();
        for (int i5 = this.f2021U - 1; i5 >= 0; i5--) {
            if (kotlin.jvm.internal.l.a(this.f2019S[this.f2020T + i5], obj)) {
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
        Object o6;
        ((AbstractList) this).modCount++;
        b bVar = this.f2022V;
        if (bVar != null) {
            o6 = bVar.o(i5);
        } else {
            c cVar = c.f2024V;
            o6 = this.f2023W.o(i5);
        }
        this.f2021U--;
        return o6;
    }

    public final void p(int i5, int i6) {
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f2022V;
        if (bVar != null) {
            bVar.p(i5, i6);
        } else {
            c cVar = c.f2024V;
            this.f2023W.p(i5, i6);
        }
        this.f2021U -= i6;
    }

    public final int q(int i5, int i6, Collection collection, boolean z2) {
        int q2;
        b bVar = this.f2022V;
        if (bVar != null) {
            q2 = bVar.q(i5, i6, collection, z2);
        } else {
            c cVar = c.f2024V;
            q2 = this.f2023W.q(i5, i6, collection, z2);
        }
        if (q2 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f2021U -= q2;
        return q2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        l();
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
        l();
        j();
        return q(this.f2020T, this.f2021U, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        l();
        j();
        return q(this.f2020T, this.f2021U, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        l();
        j();
        int i6 = this.f2021U;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        Object[] objArr = this.f2019S;
        int i7 = this.f2020T;
        Object obj2 = objArr[i7 + i5];
        objArr[i7 + i5] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i5, int i6) {
        A.a(i5, i6, this.f2021U);
        return new b(this.f2019S, this.f2020T + i5, i6 - i5, this, this.f2023W);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.l.f(array, "array");
        j();
        int length = array.length;
        int i5 = this.f2021U;
        int i6 = this.f2020T;
        if (length < i5) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f2019S, i6, i5 + i6, array.getClass());
            kotlin.jvm.internal.l.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        G4.j.f(0, i6, i5 + i6, this.f2019S, array);
        int i7 = this.f2021U;
        if (i7 < array.length) {
            array[i7] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        j();
        return AbstractC0350x2.b(this.f2019S, this.f2020T, this.f2021U, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        j();
        int i6 = this.f2021U;
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return new a(this, i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        l();
        j();
        int i6 = this.f2021U;
        if (i5 >= 0 && i5 <= i6) {
            i(this.f2020T + i5, obj);
            return;
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        l();
        j();
        int i6 = this.f2021U;
        if (i5 >= 0 && i5 <= i6) {
            int size = elements.size();
            f(this.f2020T + i5, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        j();
        Object[] objArr = this.f2019S;
        int i5 = this.f2021U;
        int i6 = this.f2020T;
        return G4.j.h(objArr, i6, i5 + i6);
    }
}
