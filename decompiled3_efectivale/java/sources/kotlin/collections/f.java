package kotlin.collections;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: g, reason: collision with root package name */
    public static final a f13324g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private static final Object[] f13325h = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    private int f13326b;

    /* renamed from: e, reason: collision with root package name */
    private Object[] f13327e = f13325h;

    /* renamed from: f, reason: collision with root package name */
    private int f13328f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    private final void c(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f13327e.length;
        while (i6 < length && it.hasNext()) {
            this.f13327e[i6] = it.next();
            i6++;
        }
        int i7 = this.f13326b;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f13327e[i8] = it.next();
        }
        this.f13328f = size() + collection.size();
    }

    private final void d(int i6) {
        Object[] objArr = new Object[i6];
        Object[] objArr2 = this.f13327e;
        j.e(objArr2, objArr, 0, this.f13326b, objArr2.length);
        Object[] objArr3 = this.f13327e;
        int length = objArr3.length;
        int i7 = this.f13326b;
        j.e(objArr3, objArr, length - i7, 0, i7);
        this.f13326b = 0;
        this.f13327e = objArr;
    }

    private final int e(int i6) {
        if (i6 == 0) {
            return k.s(this.f13327e);
        }
        return i6 - 1;
    }

    private final void f(int i6) {
        if (i6 >= 0) {
            Object[] objArr = this.f13327e;
            if (i6 <= objArr.length) {
                return;
            }
            if (objArr == f13325h) {
                this.f13327e = new Object[v5.d.b(i6, 10)];
                return;
            } else {
                d(c.f13315b.e(objArr.length, i6));
                return;
            }
        }
        throw new IllegalStateException("Deque is too big.");
    }

    private final int g(int i6) {
        if (i6 == k.s(this.f13327e)) {
            return 0;
        }
        return i6 + 1;
    }

    private final int h(int i6) {
        if (i6 < 0) {
            return i6 + this.f13327e.length;
        }
        return i6;
    }

    private final void i(int i6, int i7) {
        if (i6 < i7) {
            j.l(this.f13327e, null, i6, i7);
            return;
        }
        Object[] objArr = this.f13327e;
        j.l(objArr, null, i6, objArr.length);
        j.l(this.f13327e, null, 0, i7);
    }

    private final int j(int i6) {
        Object[] objArr = this.f13327e;
        if (i6 >= objArr.length) {
            return i6 - objArr.length;
        }
        return i6;
    }

    private final void k() {
        ((AbstractList) this).modCount++;
    }

    private final void l(int i6, int i7) {
        int j6 = j(this.f13326b + (i6 - 1));
        int j7 = j(this.f13326b + (i7 - 1));
        while (i6 > 0) {
            int i8 = j6 + 1;
            int min = Math.min(i6, Math.min(i8, j7 + 1));
            Object[] objArr = this.f13327e;
            int i9 = j7 - min;
            int i10 = j6 - min;
            j.e(objArr, objArr, i9 + 1, i10 + 1, i8);
            j6 = h(i10);
            j7 = h(i9);
            i6 -= min;
        }
    }

    private final void m(int i6, int i7) {
        int j6 = j(this.f13326b + i7);
        int j7 = j(this.f13326b + i6);
        int size = size();
        while (true) {
            size -= i7;
            if (size > 0) {
                Object[] objArr = this.f13327e;
                i7 = Math.min(size, Math.min(objArr.length - j6, objArr.length - j7));
                Object[] objArr2 = this.f13327e;
                int i8 = j6 + i7;
                j.e(objArr2, objArr2, j7, j6, i8);
                j6 = j(i8);
                j7 = j(j7 + i7);
            } else {
                return;
            }
        }
    }

    @Override // kotlin.collections.d
    public int a() {
        return this.f13328f;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        s5.h.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        k();
        f(size() + collection.size());
        c(j(this.f13326b + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        k();
        f(size() + 1);
        int e6 = e(this.f13326b);
        this.f13326b = e6;
        this.f13327e[e6] = obj;
        this.f13328f = size() + 1;
    }

    public final void addLast(Object obj) {
        k();
        f(size() + 1);
        this.f13327e[j(this.f13326b + size())] = obj;
        this.f13328f = size() + 1;
    }

    @Override // kotlin.collections.d
    public Object b(int i6) {
        c.f13315b.b(i6, size());
        if (i6 == o.l(this)) {
            return removeLast();
        }
        if (i6 == 0) {
            return removeFirst();
        }
        k();
        int j6 = j(this.f13326b + i6);
        Object obj = this.f13327e[j6];
        if (i6 < (size() >> 1)) {
            int i7 = this.f13326b;
            if (j6 >= i7) {
                Object[] objArr = this.f13327e;
                j.e(objArr, objArr, i7 + 1, i7, j6);
            } else {
                Object[] objArr2 = this.f13327e;
                j.e(objArr2, objArr2, 1, 0, j6);
                Object[] objArr3 = this.f13327e;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i8 = this.f13326b;
                j.e(objArr3, objArr3, i8 + 1, i8, objArr3.length - 1);
            }
            Object[] objArr4 = this.f13327e;
            int i9 = this.f13326b;
            objArr4[i9] = null;
            this.f13326b = g(i9);
        } else {
            int j7 = j(this.f13326b + o.l(this));
            if (j6 <= j7) {
                Object[] objArr5 = this.f13327e;
                j.e(objArr5, objArr5, j6, j6 + 1, j7 + 1);
            } else {
                Object[] objArr6 = this.f13327e;
                j.e(objArr6, objArr6, j6, j6 + 1, objArr6.length);
                Object[] objArr7 = this.f13327e;
                objArr7[objArr7.length - 1] = objArr7[0];
                j.e(objArr7, objArr7, 0, 1, j7 + 1);
            }
            this.f13327e[j7] = null;
        }
        this.f13328f = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            k();
            i(this.f13326b, j(this.f13326b + size()));
        }
        this.f13326b = 0;
        this.f13328f = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        c.f13315b.b(i6, size());
        return this.f13327e[j(this.f13326b + i6)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i6;
        int j6 = j(this.f13326b + size());
        int i7 = this.f13326b;
        if (i7 < j6) {
            while (i7 < j6) {
                if (s5.h.a(obj, this.f13327e[i7])) {
                    i6 = this.f13326b;
                } else {
                    i7++;
                }
            }
            return -1;
        }
        if (i7 >= j6) {
            int length = this.f13327e.length;
            while (true) {
                if (i7 < length) {
                    if (s5.h.a(obj, this.f13327e[i7])) {
                        i6 = this.f13326b;
                        break;
                    }
                    i7++;
                } else {
                    for (int i8 = 0; i8 < j6; i8++) {
                        if (s5.h.a(obj, this.f13327e[i8])) {
                            i7 = i8 + this.f13327e.length;
                            i6 = this.f13326b;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i7 - i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int s6;
        int i6;
        int j6 = j(this.f13326b + size());
        int i7 = this.f13326b;
        if (i7 < j6) {
            s6 = j6 - 1;
            if (i7 <= s6) {
                while (!s5.h.a(obj, this.f13327e[s6])) {
                    if (s6 != i7) {
                        s6--;
                    }
                }
                i6 = this.f13326b;
                return s6 - i6;
            }
            return -1;
        }
        if (i7 > j6) {
            int i8 = j6 - 1;
            while (true) {
                if (-1 < i8) {
                    if (s5.h.a(obj, this.f13327e[i8])) {
                        s6 = i8 + this.f13327e.length;
                        i6 = this.f13326b;
                        break;
                    }
                    i8--;
                } else {
                    s6 = k.s(this.f13327e);
                    int i9 = this.f13326b;
                    if (i9 <= s6) {
                        while (!s5.h.a(obj, this.f13327e[s6])) {
                            if (s6 != i9) {
                                s6--;
                            }
                        }
                        i6 = this.f13326b;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int j6;
        s5.h.f(collection, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f13327e.length != 0) {
            int j7 = j(this.f13326b + size());
            int i6 = this.f13326b;
            if (i6 < j7) {
                j6 = i6;
                while (i6 < j7) {
                    Object obj = this.f13327e[i6];
                    if (!collection.contains(obj)) {
                        this.f13327e[j6] = obj;
                        j6++;
                    } else {
                        z6 = true;
                    }
                    i6++;
                }
                j.l(this.f13327e, null, j6, j7);
            } else {
                int length = this.f13327e.length;
                boolean z7 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr = this.f13327e;
                    Object obj2 = objArr[i6];
                    objArr[i6] = null;
                    if (!collection.contains(obj2)) {
                        this.f13327e[i7] = obj2;
                        i7++;
                    } else {
                        z7 = true;
                    }
                    i6++;
                }
                j6 = j(i7);
                for (int i8 = 0; i8 < j7; i8++) {
                    Object[] objArr2 = this.f13327e;
                    Object obj3 = objArr2[i8];
                    objArr2[i8] = null;
                    if (!collection.contains(obj3)) {
                        this.f13327e[j6] = obj3;
                        j6 = g(j6);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                k();
                this.f13328f = h(j6 - this.f13326b);
            }
        }
        return z6;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            k();
            Object[] objArr = this.f13327e;
            int i6 = this.f13326b;
            Object obj = objArr[i6];
            objArr[i6] = null;
            this.f13326b = g(i6);
            this.f13328f = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            k();
            int j6 = j(this.f13326b + o.l(this));
            Object[] objArr = this.f13327e;
            Object obj = objArr[j6];
            objArr[j6] = null;
            this.f13328f = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        c.f13315b.d(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == 0) {
            return;
        }
        if (i8 == size()) {
            clear();
            return;
        }
        if (i8 == 1) {
            b(i6);
            return;
        }
        k();
        if (i6 < size() - i7) {
            l(i6, i7);
            int j6 = j(this.f13326b + i8);
            i(this.f13326b, j6);
            this.f13326b = j6;
        } else {
            m(i6, i7);
            int j7 = j(this.f13326b + size());
            i(h(j7 - i8), j7);
        }
        this.f13328f = size() - i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int j6;
        s5.h.f(collection, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f13327e.length != 0) {
            int j7 = j(this.f13326b + size());
            int i6 = this.f13326b;
            if (i6 < j7) {
                j6 = i6;
                while (i6 < j7) {
                    Object obj = this.f13327e[i6];
                    if (collection.contains(obj)) {
                        this.f13327e[j6] = obj;
                        j6++;
                    } else {
                        z6 = true;
                    }
                    i6++;
                }
                j.l(this.f13327e, null, j6, j7);
            } else {
                int length = this.f13327e.length;
                boolean z7 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr = this.f13327e;
                    Object obj2 = objArr[i6];
                    objArr[i6] = null;
                    if (collection.contains(obj2)) {
                        this.f13327e[i7] = obj2;
                        i7++;
                    } else {
                        z7 = true;
                    }
                    i6++;
                }
                j6 = j(i7);
                for (int i8 = 0; i8 < j7; i8++) {
                    Object[] objArr2 = this.f13327e;
                    Object obj3 = objArr2[i8];
                    objArr2[i8] = null;
                    if (collection.contains(obj3)) {
                        this.f13327e[j6] = obj3;
                        j6 = g(j6);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                k();
                this.f13328f = h(j6 - this.f13326b);
            }
        }
        return z6;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        c.f13315b.b(i6, size());
        int j6 = j(this.f13326b + i6);
        Object[] objArr = this.f13327e;
        Object obj2 = objArr[j6];
        objArr[j6] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        s5.h.f(objArr, "array");
        if (objArr.length < size()) {
            objArr = h.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int j6 = j(this.f13326b + size());
        int i6 = this.f13326b;
        if (i6 < j6) {
            j.g(this.f13327e, objArr2, 0, i6, j6, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f13327e;
            j.e(objArr3, objArr2, 0, this.f13326b, objArr3.length);
            Object[] objArr4 = this.f13327e;
            j.e(objArr4, objArr2, objArr4.length - this.f13326b, 0, j6);
        }
        return n.e(size(), objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        c.f13315b.c(i6, size());
        if (i6 == size()) {
            addLast(obj);
            return;
        }
        if (i6 == 0) {
            addFirst(obj);
            return;
        }
        k();
        f(size() + 1);
        int j6 = j(this.f13326b + i6);
        if (i6 < ((size() + 1) >> 1)) {
            int e6 = e(j6);
            int e7 = e(this.f13326b);
            int i7 = this.f13326b;
            if (e6 >= i7) {
                Object[] objArr = this.f13327e;
                objArr[e7] = objArr[i7];
                j.e(objArr, objArr, i7, i7 + 1, e6 + 1);
            } else {
                Object[] objArr2 = this.f13327e;
                j.e(objArr2, objArr2, i7 - 1, i7, objArr2.length);
                Object[] objArr3 = this.f13327e;
                objArr3[objArr3.length - 1] = objArr3[0];
                j.e(objArr3, objArr3, 0, 1, e6 + 1);
            }
            this.f13327e[e6] = obj;
            this.f13326b = e7;
        } else {
            int j7 = j(this.f13326b + size());
            if (j6 < j7) {
                Object[] objArr4 = this.f13327e;
                j.e(objArr4, objArr4, j6 + 1, j6, j7);
            } else {
                Object[] objArr5 = this.f13327e;
                j.e(objArr5, objArr5, 1, 0, j7);
                Object[] objArr6 = this.f13327e;
                objArr6[0] = objArr6[objArr6.length - 1];
                j.e(objArr6, objArr6, j6 + 1, j6, objArr6.length - 1);
            }
            this.f13327e[j6] = obj;
        }
        this.f13328f = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection collection) {
        s5.h.f(collection, "elements");
        c.f13315b.c(i6, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i6 == size()) {
            return addAll(collection);
        }
        k();
        f(size() + collection.size());
        int j6 = j(this.f13326b + size());
        int j7 = j(this.f13326b + i6);
        int size = collection.size();
        if (i6 < ((size() + 1) >> 1)) {
            int i7 = this.f13326b;
            int i8 = i7 - size;
            if (j7 < i7) {
                Object[] objArr = this.f13327e;
                j.e(objArr, objArr, i8, i7, objArr.length);
                if (size >= j7) {
                    Object[] objArr2 = this.f13327e;
                    j.e(objArr2, objArr2, objArr2.length - size, 0, j7);
                } else {
                    Object[] objArr3 = this.f13327e;
                    j.e(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f13327e;
                    j.e(objArr4, objArr4, 0, size, j7);
                }
            } else if (i8 >= 0) {
                Object[] objArr5 = this.f13327e;
                j.e(objArr5, objArr5, i8, i7, j7);
            } else {
                Object[] objArr6 = this.f13327e;
                i8 += objArr6.length;
                int i9 = j7 - i7;
                int length = objArr6.length - i8;
                if (length >= i9) {
                    j.e(objArr6, objArr6, i8, i7, j7);
                } else {
                    j.e(objArr6, objArr6, i8, i7, i7 + length);
                    Object[] objArr7 = this.f13327e;
                    j.e(objArr7, objArr7, 0, this.f13326b + length, j7);
                }
            }
            this.f13326b = i8;
            c(h(j7 - size), collection);
        } else {
            int i10 = j7 + size;
            if (j7 < j6) {
                int i11 = size + j6;
                Object[] objArr8 = this.f13327e;
                if (i11 <= objArr8.length) {
                    j.e(objArr8, objArr8, i10, j7, j6);
                } else if (i10 >= objArr8.length) {
                    j.e(objArr8, objArr8, i10 - objArr8.length, j7, j6);
                } else {
                    int length2 = j6 - (i11 - objArr8.length);
                    j.e(objArr8, objArr8, 0, length2, j6);
                    Object[] objArr9 = this.f13327e;
                    j.e(objArr9, objArr9, i10, j7, length2);
                }
            } else {
                Object[] objArr10 = this.f13327e;
                j.e(objArr10, objArr10, size, 0, j6);
                Object[] objArr11 = this.f13327e;
                if (i10 >= objArr11.length) {
                    j.e(objArr11, objArr11, i10 - objArr11.length, j7, objArr11.length);
                } else {
                    j.e(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f13327e;
                    j.e(objArr12, objArr12, i10, j7, objArr12.length - size);
                }
            }
            c(j7, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
