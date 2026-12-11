package n3;

import X2.C4;
import X2.E4;
import Y2.W;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class h extends AbstractC1651b implements List, RandomAccess {

    /* renamed from: T, reason: collision with root package name */
    public static final C1653d f11355T = new C1653d(w.f11380W, 0);
    private static final long serialVersionUID = -889275714;

    public static w o(int i5, Object[] objArr) {
        return i5 == 0 ? w.f11380W : new w(i5, objArr);
    }

    public static h p(Iterable iterable) {
        if (iterable instanceof Collection) {
            return q((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return w.f11380W;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            Object[] objArr = {next};
            W.a(1, objArr);
            return o(1, objArr);
        }
        C1652c c1652c = new C1652c(4);
        c1652c.a(next);
        while (it.hasNext()) {
            c1652c.a(it.next());
        }
        return c1652c.e();
    }

    public static h q(Collection collection) {
        if (!(collection instanceof AbstractC1651b)) {
            Object[] array = collection.toArray();
            W.a(array.length, array);
            return o(array.length, array);
        }
        h a3 = ((AbstractC1651b) collection).a();
        if (!a3.j()) {
            return a3;
        }
        Object[] array2 = a3.toArray(AbstractC1651b.f11346S);
        return o(array2.length, array2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // n3.AbstractC1651b
    public int b(Object[] objArr) {
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i5] = get(i5);
        }
        return size;
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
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
                            if (it2.hasNext() && C4.a(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        if (C4.a(get(i5), list.get(i5))) {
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
        int i5 = 1;
        for (int i6 = 0; i6 < size; i6++) {
            i5 = ~(~(get(i6).hashCode() + (i5 * 31)));
        }
        return i5;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (obj.equals(get(i5))) {
                return i5;
            }
        }
        return -1;
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // n3.AbstractC1651b
    /* renamed from: l */
    public final T2.g iterator() {
        return listIterator(0);
    }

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
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final C1653d listIterator(int i5) {
        E4.g(i5, size());
        return isEmpty() ? f11355T : new C1653d(this, i5);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        throw new UnsupportedOperationException();
    }

    public h s() {
        return size() <= 1 ? this : new C1654e(this);
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public h subList(int i5, int i6) {
        E4.h(i5, i6, size());
        int i7 = i6 - i5;
        return i7 == size() ? this : i7 == 0 ? w.f11380W : new C1656g(this, i5, i7);
    }

    @Override // n3.AbstractC1651b
    public Object writeReplace() {
        return new C1655f(toArray(AbstractC1651b.f11346S));
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // n3.AbstractC1651b
    public final h a() {
        return this;
    }
}
