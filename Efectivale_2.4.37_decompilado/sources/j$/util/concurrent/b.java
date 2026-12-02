package j$.util.concurrent;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class b implements Collection, Serializable {
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12396a;

    @Override // java.util.Collection
    public abstract boolean contains(Object obj);

    @Override // java.util.Collection, java.lang.Iterable
    public abstract Iterator iterator();

    @Override // java.util.Collection
    public abstract boolean remove(Object obj);

    public b(ConcurrentHashMap concurrentHashMap) {
        this.f12396a = concurrentHashMap;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f12396a.clear();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f12396a.size();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f12396a.isEmpty();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        long j6 = this.f12396a.j();
        if (j6 < 0) {
            j6 = 0;
        }
        if (j6 > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i6 = (int) j6;
        Object[] objArr = new Object[i6];
        Iterator it = iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i7 == i6) {
                if (i6 >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i8 = i6 < 1073741819 ? (i6 >>> 1) + 1 + i6 : 2147483639;
                objArr = Arrays.copyOf(objArr, i8);
                i6 = i8;
            }
            objArr[i7] = next;
            i7++;
        }
        return i7 == i6 ? objArr : Arrays.copyOf(objArr, i7);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        long j6 = this.f12396a.j();
        if (j6 < 0) {
            j6 = 0;
        }
        if (j6 > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i6 = (int) j6;
        Object[] objArr2 = objArr.length >= i6 ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        int length = objArr2.length;
        Iterator it = iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i7 == length) {
                if (length >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i8 = length < 1073741819 ? (length >>> 1) + 1 + length : 2147483639;
                objArr2 = Arrays.copyOf(objArr2, i8);
                length = i8;
            }
            objArr2[i7] = next;
            i7++;
        }
        if (objArr != objArr2 || i7 >= length) {
            return i7 == length ? objArr2 : Arrays.copyOf(objArr2, i7);
        }
        objArr2[i7] = null;
        return objArr2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        if (it.hasNext()) {
            while (true) {
                Object next = it.next();
                if (next == this) {
                    next = "(this Collection)";
                }
                sb.append(next);
                if (!it.hasNext()) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        if (collection == this) {
            return true;
        }
        for (Object obj : collection) {
            if (obj == null || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        collection.getClass();
        l[] lVarArr = this.f12396a.f12381a;
        boolean z6 = false;
        if (lVarArr == null) {
            return false;
        }
        if ((collection instanceof Set) && collection.size() > lVarArr.length) {
            Iterator it = iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z6 = true;
                }
            }
            return z6;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            z6 |= remove(it2.next());
        }
        return z6;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        Iterator it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }
}
