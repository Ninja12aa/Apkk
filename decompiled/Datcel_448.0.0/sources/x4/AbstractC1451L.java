package x4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: x4.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1451L extends AbstractC1445F implements List, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public static final C1448I f17499b = new C1448I(i0.f17552e, 0);
    private static final long serialVersionUID = -889275714;

    public static i0 B(int i9, Object[] objArr) {
        return i9 == 0 ? i0.f17552e : new i0(objArr, i9);
    }

    public static C1447H C() {
        return new C1447H(4);
    }

    public static AbstractC1451L D(Collection collection) {
        if (!(collection instanceof AbstractC1445F)) {
            Object[] array = collection.toArray();
            AbstractC1484t.b(array.length, array);
            return B(array.length, array);
        }
        AbstractC1451L i9 = ((AbstractC1445F) collection).i();
        if (!i9.z()) {
            return i9;
        }
        Object[] array2 = i9.toArray(AbstractC1445F.f17489a);
        return B(array2.length, array2);
    }

    public static i0 E(Object[] objArr) {
        if (objArr.length == 0) {
            return i0.f17552e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC1484t.b(objArr2.length, objArr2);
        return B(objArr2.length, objArr2);
    }

    public static i0 G(Long l, Long l8, Long l9, Long l10, Long l11) {
        Object[] objArr = {l, l8, l9, l10, l11};
        AbstractC1484t.b(5, objArr);
        return B(5, objArr);
    }

    public static i0 H(Object obj) {
        Object[] objArr = {obj};
        AbstractC1484t.b(1, objArr);
        return B(1, objArr);
    }

    public static i0 I(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC1484t.b(2, objArr);
        return B(2, objArr);
    }

    public static i0 J(Comparator comparator, List list) {
        comparator.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        AbstractC1484t.b(array.length, array);
        Arrays.sort(array, comparator);
        return B(array.length, array);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // x4.AbstractC1445F
    /* renamed from: A */
    public final x0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C1448I listIterator(int i9) {
        u2.i.k(i9, size());
        return isEmpty() ? f17499b : new C1448I(this, i9);
    }

    @Override // java.util.List
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public AbstractC1451L subList(int i9, int i10) {
        u2.i.l(i9, i10, size());
        int i11 = i10 - i9;
        return i11 == size() ? this : i11 == 0 ? i0.f17552e : new C1450K(this, i9, i11);
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && t2.c.i(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i9 = 0; i9 < size; i9++) {
                        if (t2.c.i(get(i9), list.get(i9))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i9 = 1;
        for (int i10 = 0; i10 < size; i10++) {
            i9 = ~(~(get(i10).hashCode() + (i9 * 31)));
        }
        return i9;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (obj.equals(get(i9))) {
                return i9;
            }
        }
        return -1;
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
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
    public final Object remove(int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // x4.AbstractC1445F
    public int v(int i9, Object[] objArr) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i9 + i10] = get(i10);
        }
        return i9 + size;
    }

    @Override // x4.AbstractC1445F
    public Object writeReplace() {
        return new C1449J(toArray(AbstractC1445F.f17489a));
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // x4.AbstractC1445F
    public final AbstractC1451L i() {
        return this;
    }
}
