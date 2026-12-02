package t5;

import B.AbstractC0025m0;
import O2.Q7;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1727f extends AbstractC1725d {

    /* renamed from: Q, reason: collision with root package name */
    public static final Object[] f13073Q = new Object[0];

    /* renamed from: H, reason: collision with root package name */
    public int f13074H;

    /* renamed from: L, reason: collision with root package name */
    public Object[] f13075L = f13073Q;

    /* renamed from: M, reason: collision with root package name */
    public int f13076M;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        int i8 = this.f13076M;
        if (i6 < 0 || i6 > i8) {
            throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, i8, "index: ", ", size: "));
        }
        if (i6 == i8) {
            addLast(obj);
            return;
        }
        if (i6 == 0) {
            addFirst(obj);
            return;
        }
        l();
        g(this.f13076M + 1);
        int k6 = k(this.f13074H + i6);
        int i9 = this.f13076M;
        if (i6 < ((i9 + 1) >> 1)) {
            if (k6 == 0) {
                Object[] objArr = this.f13075L;
                G5.i.f("<this>", objArr);
                k6 = objArr.length;
            }
            int i10 = k6 - 1;
            int i11 = this.f13074H;
            if (i11 == 0) {
                Object[] objArr2 = this.f13075L;
                G5.i.f("<this>", objArr2);
                i7 = objArr2.length - 1;
            } else {
                i7 = i11 - 1;
            }
            int i12 = this.f13074H;
            if (i10 >= i12) {
                Object[] objArr3 = this.f13075L;
                objArr3[i7] = objArr3[i12];
                AbstractC1728g.d(objArr3, objArr3, i12, i12 + 1, i10 + 1);
            } else {
                Object[] objArr4 = this.f13075L;
                AbstractC1728g.d(objArr4, objArr4, i12 - 1, i12, objArr4.length);
                Object[] objArr5 = this.f13075L;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC1728g.d(objArr5, objArr5, 0, 1, i10 + 1);
            }
            this.f13075L[i10] = obj;
            this.f13074H = i7;
        } else {
            int k7 = k(i9 + this.f13074H);
            if (k6 < k7) {
                Object[] objArr6 = this.f13075L;
                AbstractC1728g.d(objArr6, objArr6, k6 + 1, k6, k7);
            } else {
                Object[] objArr7 = this.f13075L;
                AbstractC1728g.d(objArr7, objArr7, 1, 0, k7);
                Object[] objArr8 = this.f13075L;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC1728g.d(objArr8, objArr8, k6 + 1, k6, objArr8.length - 1);
            }
            this.f13075L[k6] = obj;
        }
        this.f13076M++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        G5.i.f("elements", collection);
        int i7 = this.f13076M;
        if (i6 >= 0 && i6 <= i7) {
            if (collection.isEmpty()) {
                return false;
            }
            if (i6 == this.f13076M) {
                return addAll(collection);
            }
            l();
            g(collection.size() + this.f13076M);
            int k6 = k(this.f13076M + this.f13074H);
            int k7 = k(this.f13074H + i6);
            int size = collection.size();
            if (i6 < ((this.f13076M + 1) >> 1)) {
                int i8 = this.f13074H;
                int i9 = i8 - size;
                if (k7 < i8) {
                    Object[] objArr = this.f13075L;
                    AbstractC1728g.d(objArr, objArr, i9, i8, objArr.length);
                    if (size >= k7) {
                        Object[] objArr2 = this.f13075L;
                        AbstractC1728g.d(objArr2, objArr2, objArr2.length - size, 0, k7);
                    } else {
                        Object[] objArr3 = this.f13075L;
                        AbstractC1728g.d(objArr3, objArr3, objArr3.length - size, 0, size);
                        Object[] objArr4 = this.f13075L;
                        AbstractC1728g.d(objArr4, objArr4, 0, size, k7);
                    }
                } else if (i9 >= 0) {
                    Object[] objArr5 = this.f13075L;
                    AbstractC1728g.d(objArr5, objArr5, i9, i8, k7);
                } else {
                    Object[] objArr6 = this.f13075L;
                    i9 += objArr6.length;
                    int i10 = k7 - i8;
                    int length = objArr6.length - i9;
                    if (length >= i10) {
                        AbstractC1728g.d(objArr6, objArr6, i9, i8, k7);
                    } else {
                        AbstractC1728g.d(objArr6, objArr6, i9, i8, i8 + length);
                        Object[] objArr7 = this.f13075L;
                        AbstractC1728g.d(objArr7, objArr7, 0, this.f13074H + length, k7);
                    }
                }
                this.f13074H = i9;
                f(i(k7 - size), collection);
                return true;
            }
            int i11 = k7 + size;
            if (k7 < k6) {
                int i12 = size + k6;
                Object[] objArr8 = this.f13075L;
                if (i12 <= objArr8.length) {
                    AbstractC1728g.d(objArr8, objArr8, i11, k7, k6);
                } else if (i11 >= objArr8.length) {
                    AbstractC1728g.d(objArr8, objArr8, i11 - objArr8.length, k7, k6);
                } else {
                    int length2 = k6 - (i12 - objArr8.length);
                    AbstractC1728g.d(objArr8, objArr8, 0, length2, k6);
                    Object[] objArr9 = this.f13075L;
                    AbstractC1728g.d(objArr9, objArr9, i11, k7, length2);
                }
            } else {
                Object[] objArr10 = this.f13075L;
                AbstractC1728g.d(objArr10, objArr10, size, 0, k6);
                Object[] objArr11 = this.f13075L;
                if (i11 >= objArr11.length) {
                    AbstractC1728g.d(objArr11, objArr11, i11 - objArr11.length, k7, objArr11.length);
                } else {
                    AbstractC1728g.d(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f13075L;
                    AbstractC1728g.d(objArr12, objArr12, i11, k7, objArr12.length - size);
                }
            }
            f(k7, collection);
            return true;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "index: ", ", size: "));
    }

    public final void addFirst(Object obj) {
        l();
        g(this.f13076M + 1);
        int i6 = this.f13074H;
        if (i6 == 0) {
            Object[] objArr = this.f13075L;
            G5.i.f("<this>", objArr);
            i6 = objArr.length;
        }
        int i7 = i6 - 1;
        this.f13074H = i7;
        this.f13075L[i7] = obj;
        this.f13076M++;
    }

    public final void addLast(Object obj) {
        l();
        g(d() + 1);
        this.f13075L[k(d() + this.f13074H)] = obj;
        this.f13076M = d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.f13074H, k(d() + this.f13074H));
        }
        this.f13074H = 0;
        this.f13076M = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // t5.AbstractC1725d
    public final int d() {
        return this.f13076M;
    }

    @Override // t5.AbstractC1725d
    public final Object e(int i6) {
        int i7 = this.f13076M;
        if (i6 >= 0 && i6 < i7) {
            if (i6 == AbstractC1730i.c(this)) {
                return removeLast();
            }
            if (i6 == 0) {
                return removeFirst();
            }
            l();
            int k6 = k(this.f13074H + i6);
            Object[] objArr = this.f13075L;
            Object obj = objArr[k6];
            if (i6 < (this.f13076M >> 1)) {
                int i8 = this.f13074H;
                if (k6 >= i8) {
                    AbstractC1728g.d(objArr, objArr, i8 + 1, i8, k6);
                } else {
                    AbstractC1728g.d(objArr, objArr, 1, 0, k6);
                    Object[] objArr2 = this.f13075L;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i9 = this.f13074H;
                    AbstractC1728g.d(objArr2, objArr2, i9 + 1, i9, objArr2.length - 1);
                }
                Object[] objArr3 = this.f13075L;
                int i10 = this.f13074H;
                objArr3[i10] = null;
                this.f13074H = h(i10);
            } else {
                int k7 = k(AbstractC1730i.c(this) + this.f13074H);
                if (k6 <= k7) {
                    Object[] objArr4 = this.f13075L;
                    AbstractC1728g.d(objArr4, objArr4, k6, k6 + 1, k7 + 1);
                } else {
                    Object[] objArr5 = this.f13075L;
                    AbstractC1728g.d(objArr5, objArr5, k6, k6 + 1, objArr5.length);
                    Object[] objArr6 = this.f13075L;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    AbstractC1728g.d(objArr6, objArr6, 0, 1, k7 + 1);
                }
                this.f13075L[k7] = null;
            }
            this.f13076M--;
            return obj;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "index: ", ", size: "));
    }

    public final void f(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f13075L.length;
        while (i6 < length && it.hasNext()) {
            this.f13075L[i6] = it.next();
            i6++;
        }
        int i7 = this.f13074H;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f13075L[i8] = it.next();
        }
        this.f13076M = collection.size() + this.f13076M;
    }

    public final void g(int i6) {
        if (i6 >= 0) {
            Object[] objArr = this.f13075L;
            if (i6 <= objArr.length) {
                return;
            }
            if (objArr == f13073Q) {
                if (i6 < 10) {
                    i6 = 10;
                }
                this.f13075L = new Object[i6];
                return;
            }
            int length = objArr.length;
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                if (i6 > 2147483639) {
                    i7 = Integer.MAX_VALUE;
                } else {
                    i7 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i7];
            AbstractC1728g.d(objArr, objArr2, 0, this.f13074H, objArr.length);
            Object[] objArr3 = this.f13075L;
            int length2 = objArr3.length;
            int i8 = this.f13074H;
            AbstractC1728g.d(objArr3, objArr2, length2 - i8, 0, i8);
            this.f13074H = 0;
            this.f13075L = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        int d6 = d();
        if (i6 >= 0 && i6 < d6) {
            return this.f13075L[k(this.f13074H + i6)];
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, d6, "index: ", ", size: "));
    }

    public final int h(int i6) {
        G5.i.f("<this>", this.f13075L);
        if (i6 == r0.length - 1) {
            return 0;
        }
        return i6 + 1;
    }

    public final int i(int i6) {
        if (i6 < 0) {
            return i6 + this.f13075L.length;
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i6;
        int k6 = k(d() + this.f13074H);
        int i7 = this.f13074H;
        if (i7 < k6) {
            while (i7 < k6) {
                if (G5.i.a(obj, this.f13075L[i7])) {
                    i6 = this.f13074H;
                } else {
                    i7++;
                }
            }
            return -1;
        }
        if (i7 >= k6) {
            int length = this.f13075L.length;
            while (true) {
                if (i7 < length) {
                    if (G5.i.a(obj, this.f13075L[i7])) {
                        i6 = this.f13074H;
                        break;
                    }
                    i7++;
                } else {
                    for (int i8 = 0; i8 < k6; i8++) {
                        if (G5.i.a(obj, this.f13075L[i8])) {
                            i7 = i8 + this.f13075L.length;
                            i6 = this.f13074H;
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
    public final boolean isEmpty() {
        if (d() == 0) {
            return true;
        }
        return false;
    }

    public final void j(int i6, int i7) {
        if (i6 < i7) {
            Object[] objArr = this.f13075L;
            G5.i.f("<this>", objArr);
            Arrays.fill(objArr, i6, i7, (Object) null);
        } else {
            Object[] objArr2 = this.f13075L;
            Arrays.fill(objArr2, i6, objArr2.length, (Object) null);
            Object[] objArr3 = this.f13075L;
            G5.i.f("<this>", objArr3);
            Arrays.fill(objArr3, 0, i7, (Object) null);
        }
    }

    public final int k(int i6) {
        Object[] objArr = this.f13075L;
        if (i6 >= objArr.length) {
            return i6 - objArr.length;
        }
        return i6;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i6;
        int k6 = k(this.f13076M + this.f13074H);
        int i7 = this.f13074H;
        if (i7 < k6) {
            length = k6 - 1;
            if (i7 <= length) {
                while (!G5.i.a(obj, this.f13075L[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i6 = this.f13074H;
                return length - i6;
            }
            return -1;
        }
        if (i7 > k6) {
            int i8 = k6 - 1;
            while (true) {
                if (-1 < i8) {
                    if (G5.i.a(obj, this.f13075L[i8])) {
                        length = i8 + this.f13075L.length;
                        i6 = this.f13074H;
                        break;
                    }
                    i8--;
                } else {
                    Object[] objArr = this.f13075L;
                    G5.i.f("<this>", objArr);
                    length = objArr.length - 1;
                    int i9 = this.f13074H;
                    if (i9 <= length) {
                        while (!G5.i.a(obj, this.f13075L[length])) {
                            if (length != i9) {
                                length--;
                            }
                        }
                        i6 = this.f13074H;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        e(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int k6;
        G5.i.f("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f13075L.length != 0) {
            int k7 = k(this.f13076M + this.f13074H);
            int i6 = this.f13074H;
            if (i6 < k7) {
                k6 = i6;
                while (i6 < k7) {
                    Object obj = this.f13075L[i6];
                    if (!collection.contains(obj)) {
                        this.f13075L[k6] = obj;
                        k6++;
                    } else {
                        z3 = true;
                    }
                    i6++;
                }
                Object[] objArr = this.f13075L;
                G5.i.f("<this>", objArr);
                Arrays.fill(objArr, k6, k7, (Object) null);
            } else {
                int length = this.f13075L.length;
                boolean z4 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr2 = this.f13075L;
                    Object obj2 = objArr2[i6];
                    objArr2[i6] = null;
                    if (!collection.contains(obj2)) {
                        this.f13075L[i7] = obj2;
                        i7++;
                    } else {
                        z4 = true;
                    }
                    i6++;
                }
                k6 = k(i7);
                for (int i8 = 0; i8 < k7; i8++) {
                    Object[] objArr3 = this.f13075L;
                    Object obj3 = objArr3[i8];
                    objArr3[i8] = null;
                    if (!collection.contains(obj3)) {
                        this.f13075L[k6] = obj3;
                        k6 = h(k6);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                l();
                this.f13076M = i(k6 - this.f13074H);
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            l();
            Object[] objArr = this.f13075L;
            int i6 = this.f13074H;
            Object obj = objArr[i6];
            objArr[i6] = null;
            this.f13074H = h(i6);
            this.f13076M = d() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            l();
            int k6 = k(AbstractC1730i.c(this) + this.f13074H);
            Object[] objArr = this.f13075L;
            Object obj = objArr[k6];
            objArr[k6] = null;
            this.f13076M = d() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        Q7.a(i6, i7, this.f13076M);
        int i8 = i7 - i6;
        if (i8 == 0) {
            return;
        }
        if (i8 == this.f13076M) {
            clear();
            return;
        }
        if (i8 == 1) {
            e(i6);
            return;
        }
        l();
        if (i6 < this.f13076M - i7) {
            int k6 = k((i6 - 1) + this.f13074H);
            int k7 = k((i7 - 1) + this.f13074H);
            while (i6 > 0) {
                int i9 = k6 + 1;
                int min = Math.min(i6, Math.min(i9, k7 + 1));
                Object[] objArr = this.f13075L;
                int i10 = k7 - min;
                int i11 = k6 - min;
                AbstractC1728g.d(objArr, objArr, i10 + 1, i11 + 1, i9);
                k6 = i(i11);
                k7 = i(i10);
                i6 -= min;
            }
            int k8 = k(this.f13074H + i8);
            j(this.f13074H, k8);
            this.f13074H = k8;
        } else {
            int k9 = k(this.f13074H + i7);
            int k10 = k(this.f13074H + i6);
            int i12 = this.f13076M;
            while (true) {
                i12 -= i7;
                if (i12 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f13075L;
                i7 = Math.min(i12, Math.min(objArr2.length - k9, objArr2.length - k10));
                Object[] objArr3 = this.f13075L;
                int i13 = k9 + i7;
                AbstractC1728g.d(objArr3, objArr3, k10, k9, i13);
                k9 = k(i13);
                k10 = k(k10 + i7);
            }
            int k11 = k(this.f13076M + this.f13074H);
            j(i(k11 - i8), k11);
        }
        this.f13076M -= i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int k6;
        G5.i.f("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f13075L.length != 0) {
            int k7 = k(this.f13076M + this.f13074H);
            int i6 = this.f13074H;
            if (i6 < k7) {
                k6 = i6;
                while (i6 < k7) {
                    Object obj = this.f13075L[i6];
                    if (collection.contains(obj)) {
                        this.f13075L[k6] = obj;
                        k6++;
                    } else {
                        z3 = true;
                    }
                    i6++;
                }
                Object[] objArr = this.f13075L;
                G5.i.f("<this>", objArr);
                Arrays.fill(objArr, k6, k7, (Object) null);
            } else {
                int length = this.f13075L.length;
                boolean z4 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr2 = this.f13075L;
                    Object obj2 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj2)) {
                        this.f13075L[i7] = obj2;
                        i7++;
                    } else {
                        z4 = true;
                    }
                    i6++;
                }
                k6 = k(i7);
                for (int i8 = 0; i8 < k7; i8++) {
                    Object[] objArr3 = this.f13075L;
                    Object obj3 = objArr3[i8];
                    objArr3[i8] = null;
                    if (collection.contains(obj3)) {
                        this.f13075L[k6] = obj3;
                        k6 = h(k6);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                l();
                this.f13076M = i(k6 - this.f13074H);
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        int d6 = d();
        if (i6 >= 0 && i6 < d6) {
            int k6 = k(this.f13074H + i6);
            Object[] objArr = this.f13075L;
            Object obj2 = objArr[k6];
            objArr[k6] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, d6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        G5.i.f("array", objArr);
        int length = objArr.length;
        int i6 = this.f13076M;
        if (length < i6) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i6);
            G5.i.d("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>", newInstance);
            objArr = (Object[]) newInstance;
        }
        int k6 = k(this.f13076M + this.f13074H);
        int i7 = this.f13074H;
        if (i7 < k6) {
            AbstractC1728g.e(this.f13075L, objArr, i7, k6, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f13075L;
            AbstractC1728g.d(objArr2, objArr, 0, this.f13074H, objArr2.length);
            Object[] objArr3 = this.f13075L;
            AbstractC1728g.d(objArr3, objArr, objArr3.length - this.f13074H, 0, k6);
        }
        int i8 = this.f13076M;
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        G5.i.f("elements", collection);
        if (collection.isEmpty()) {
            return false;
        }
        l();
        g(collection.size() + d());
        f(k(d() + this.f13074H), collection);
        return true;
    }
}
