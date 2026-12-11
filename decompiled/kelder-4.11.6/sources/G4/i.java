package G4;

import X2.A;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class i extends f {

    /* renamed from: V, reason: collision with root package name */
    public static final Object[] f1724V = new Object[0];

    /* renamed from: S, reason: collision with root package name */
    public int f1725S;

    /* renamed from: T, reason: collision with root package name */
    public Object[] f1726T = f1724V;

    /* renamed from: U, reason: collision with root package name */
    public int f1727U;

    @Override // G4.f
    public final int a() {
        return this.f1727U;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int i7 = this.f1727U;
        if (i5 < 0 || i5 > i7) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i7, "index: ", ", size: "));
        }
        if (i5 == i7) {
            addLast(obj);
            return;
        }
        if (i5 == 0) {
            addFirst(obj);
            return;
        }
        p();
        f(this.f1727U + 1);
        int o6 = o(this.f1725S + i5);
        int i8 = this.f1727U;
        if (i5 < ((i8 + 1) >> 1)) {
            if (o6 == 0) {
                Object[] objArr = this.f1726T;
                kotlin.jvm.internal.l.f(objArr, "<this>");
                o6 = objArr.length;
            }
            int i9 = o6 - 1;
            int i10 = this.f1725S;
            if (i10 == 0) {
                Object[] objArr2 = this.f1726T;
                kotlin.jvm.internal.l.f(objArr2, "<this>");
                i6 = objArr2.length - 1;
            } else {
                i6 = i10 - 1;
            }
            int i11 = this.f1725S;
            if (i9 >= i11) {
                Object[] objArr3 = this.f1726T;
                objArr3[i6] = objArr3[i11];
                j.f(i11, i11 + 1, i9 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f1726T;
                j.f(i11 - 1, i11, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f1726T;
                objArr5[objArr5.length - 1] = objArr5[0];
                j.f(0, 1, i9 + 1, objArr5, objArr5);
            }
            this.f1726T[i9] = obj;
            this.f1725S = i6;
        } else {
            int o7 = o(i8 + this.f1725S);
            if (o6 < o7) {
                Object[] objArr6 = this.f1726T;
                j.f(o6 + 1, o6, o7, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f1726T;
                j.f(1, 0, o7, objArr7, objArr7);
                Object[] objArr8 = this.f1726T;
                objArr8[0] = objArr8[objArr8.length - 1];
                j.f(o6 + 1, o6, objArr8.length - 1, objArr8, objArr8);
            }
            this.f1726T[o6] = obj;
        }
        this.f1727U++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        int i6 = this.f1727U;
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i5 == this.f1727U) {
            return addAll(elements);
        }
        p();
        f(elements.size() + this.f1727U);
        int o6 = o(this.f1727U + this.f1725S);
        int o7 = o(this.f1725S + i5);
        int size = elements.size();
        if (i5 >= ((this.f1727U + 1) >> 1)) {
            int i7 = o7 + size;
            if (o7 < o6) {
                int i8 = size + o6;
                Object[] objArr = this.f1726T;
                if (i8 <= objArr.length) {
                    j.f(i7, o7, o6, objArr, objArr);
                } else if (i7 >= objArr.length) {
                    j.f(i7 - objArr.length, o7, o6, objArr, objArr);
                } else {
                    int length = o6 - (i8 - objArr.length);
                    j.f(0, length, o6, objArr, objArr);
                    Object[] objArr2 = this.f1726T;
                    j.f(i7, o7, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f1726T;
                j.f(size, 0, o6, objArr3, objArr3);
                Object[] objArr4 = this.f1726T;
                if (i7 >= objArr4.length) {
                    j.f(i7 - objArr4.length, o7, objArr4.length, objArr4, objArr4);
                } else {
                    j.f(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f1726T;
                    j.f(i7, o7, objArr5.length - size, objArr5, objArr5);
                }
            }
            c(o7, elements);
            return true;
        }
        int i9 = this.f1725S;
        int i10 = i9 - size;
        if (o7 < i9) {
            Object[] objArr6 = this.f1726T;
            j.f(i10, i9, objArr6.length, objArr6, objArr6);
            if (size >= o7) {
                Object[] objArr7 = this.f1726T;
                j.f(objArr7.length - size, 0, o7, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f1726T;
                j.f(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f1726T;
                j.f(0, size, o7, objArr9, objArr9);
            }
        } else if (i10 >= 0) {
            Object[] objArr10 = this.f1726T;
            j.f(i10, i9, o7, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f1726T;
            i10 += objArr11.length;
            int i11 = o7 - i9;
            int length2 = objArr11.length - i10;
            if (length2 >= i11) {
                j.f(i10, i9, o7, objArr11, objArr11);
            } else {
                j.f(i10, i9, i9 + length2, objArr11, objArr11);
                Object[] objArr12 = this.f1726T;
                j.f(0, this.f1725S + length2, o7, objArr12, objArr12);
            }
        }
        this.f1725S = i10;
        c(j(o7 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        p();
        f(this.f1727U + 1);
        int i5 = this.f1725S;
        if (i5 == 0) {
            Object[] objArr = this.f1726T;
            kotlin.jvm.internal.l.f(objArr, "<this>");
            i5 = objArr.length;
        }
        int i6 = i5 - 1;
        this.f1725S = i6;
        this.f1726T[i6] = obj;
        this.f1727U++;
    }

    public final void addLast(Object obj) {
        p();
        f(a() + 1);
        this.f1726T[o(a() + this.f1725S)] = obj;
        this.f1727U = a() + 1;
    }

    @Override // G4.f
    public final Object b(int i5) {
        int i6 = this.f1727U;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        if (i5 == l.d(this)) {
            return removeLast();
        }
        if (i5 == 0) {
            return removeFirst();
        }
        p();
        int o6 = o(this.f1725S + i5);
        Object[] objArr = this.f1726T;
        Object obj = objArr[o6];
        if (i5 < (this.f1727U >> 1)) {
            int i7 = this.f1725S;
            if (o6 >= i7) {
                j.f(i7 + 1, i7, o6, objArr, objArr);
            } else {
                j.f(1, 0, o6, objArr, objArr);
                Object[] objArr2 = this.f1726T;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i8 = this.f1725S;
                j.f(i8 + 1, i8, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f1726T;
            int i9 = this.f1725S;
            objArr3[i9] = null;
            this.f1725S = i(i9);
        } else {
            int o7 = o(l.d(this) + this.f1725S);
            if (o6 <= o7) {
                Object[] objArr4 = this.f1726T;
                j.f(o6, o6 + 1, o7 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f1726T;
                j.f(o6, o6 + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f1726T;
                objArr6[objArr6.length - 1] = objArr6[0];
                j.f(0, 1, o7 + 1, objArr6, objArr6);
            }
            this.f1726T[o7] = null;
        }
        this.f1727U--;
        return obj;
    }

    public final void c(int i5, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f1726T.length;
        while (i5 < length && it.hasNext()) {
            this.f1726T[i5] = it.next();
            i5++;
        }
        int i6 = this.f1725S;
        for (int i7 = 0; i7 < i6 && it.hasNext(); i7++) {
            this.f1726T[i7] = it.next();
        }
        this.f1727U = collection.size() + this.f1727U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            p();
            l(this.f1725S, o(a() + this.f1725S));
        }
        this.f1725S = 0;
        this.f1727U = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void f(int i5) {
        if (i5 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f1726T;
        if (i5 <= objArr.length) {
            return;
        }
        if (objArr == f1724V) {
            if (i5 < 10) {
                i5 = 10;
            }
            this.f1726T = new Object[i5];
            return;
        }
        int length = objArr.length;
        int i6 = length + (length >> 1);
        if (i6 - i5 < 0) {
            i6 = i5;
        }
        if (i6 - 2147483639 > 0) {
            i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i6];
        j.f(0, this.f1725S, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f1726T;
        int length2 = objArr3.length;
        int i7 = this.f1725S;
        j.f(length2 - i7, 0, i7, objArr3, objArr2);
        this.f1725S = 0;
        this.f1726T = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        int a3 = a();
        if (i5 < 0 || i5 >= a3) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, a3, "index: ", ", size: "));
        }
        return this.f1726T[o(this.f1725S + i5)];
    }

    public final int i(int i5) {
        kotlin.jvm.internal.l.f(this.f1726T, "<this>");
        if (i5 == r0.length - 1) {
            return 0;
        }
        return i5 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i5;
        int o6 = o(a() + this.f1725S);
        int i6 = this.f1725S;
        if (i6 < o6) {
            while (i6 < o6) {
                if (kotlin.jvm.internal.l.a(obj, this.f1726T[i6])) {
                    i5 = this.f1725S;
                } else {
                    i6++;
                }
            }
            return -1;
        }
        if (isEmpty() || (i6 = this.f1725S) < o6) {
            return -1;
        }
        int length = this.f1726T.length;
        while (true) {
            if (i6 >= length) {
                for (int i7 = 0; i7 < o6; i7++) {
                    if (kotlin.jvm.internal.l.a(obj, this.f1726T[i7])) {
                        i6 = i7 + this.f1726T.length;
                        i5 = this.f1725S;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.l.a(obj, this.f1726T[i6])) {
                i5 = this.f1725S;
                break;
            }
            i6++;
        }
        return i6 - i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final int j(int i5) {
        return i5 < 0 ? i5 + this.f1726T.length : i5;
    }

    public final void l(int i5, int i6) {
        if (i5 < i6) {
            Object[] objArr = this.f1726T;
            kotlin.jvm.internal.l.f(objArr, "<this>");
            Arrays.fill(objArr, i5, i6, (Object) null);
        } else {
            Object[] objArr2 = this.f1726T;
            Arrays.fill(objArr2, i5, objArr2.length, (Object) null);
            Object[] objArr3 = this.f1726T;
            kotlin.jvm.internal.l.f(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i6, (Object) null);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i5;
        int o6 = o(this.f1727U + this.f1725S);
        int i6 = this.f1725S;
        if (i6 < o6) {
            length = o6 - 1;
            if (i6 <= length) {
                while (!kotlin.jvm.internal.l.a(obj, this.f1726T[length])) {
                    if (length != i6) {
                        length--;
                    }
                }
                i5 = this.f1725S;
                return length - i5;
            }
            return -1;
        }
        if (!isEmpty() && this.f1725S >= o6) {
            int i7 = o6 - 1;
            while (true) {
                if (-1 >= i7) {
                    Object[] objArr = this.f1726T;
                    kotlin.jvm.internal.l.f(objArr, "<this>");
                    length = objArr.length - 1;
                    int i8 = this.f1725S;
                    if (i8 <= length) {
                        while (!kotlin.jvm.internal.l.a(obj, this.f1726T[length])) {
                            if (length != i8) {
                                length--;
                            }
                        }
                        i5 = this.f1725S;
                    }
                } else {
                    if (kotlin.jvm.internal.l.a(obj, this.f1726T[i7])) {
                        length = i7 + this.f1726T.length;
                        i5 = this.f1725S;
                        break;
                    }
                    i7--;
                }
            }
            return length - i5;
        }
        return -1;
    }

    public final int o(int i5) {
        Object[] objArr = this.f1726T;
        return i5 >= objArr.length ? i5 - objArr.length : i5;
    }

    public final void p() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int o6;
        kotlin.jvm.internal.l.f(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f1726T.length != 0) {
            int o7 = o(this.f1727U + this.f1725S);
            int i5 = this.f1725S;
            if (i5 < o7) {
                o6 = i5;
                while (i5 < o7) {
                    Object obj = this.f1726T[i5];
                    if (elements.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f1726T[o6] = obj;
                        o6++;
                    }
                    i5++;
                }
                Object[] objArr = this.f1726T;
                kotlin.jvm.internal.l.f(objArr, "<this>");
                Arrays.fill(objArr, o6, o7, (Object) null);
            } else {
                int length = this.f1726T.length;
                boolean z6 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr2 = this.f1726T;
                    Object obj2 = objArr2[i5];
                    objArr2[i5] = null;
                    if (elements.contains(obj2)) {
                        z6 = true;
                    } else {
                        this.f1726T[i6] = obj2;
                        i6++;
                    }
                    i5++;
                }
                o6 = o(i6);
                for (int i7 = 0; i7 < o7; i7++) {
                    Object[] objArr3 = this.f1726T;
                    Object obj3 = objArr3[i7];
                    objArr3[i7] = null;
                    if (elements.contains(obj3)) {
                        z6 = true;
                    } else {
                        this.f1726T[o6] = obj3;
                        o6 = i(o6);
                    }
                }
                z2 = z6;
            }
            if (z2) {
                p();
                this.f1727U = j(o6 - this.f1725S);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        Object[] objArr = this.f1726T;
        int i5 = this.f1725S;
        Object obj = objArr[i5];
        objArr[i5] = null;
        this.f1725S = i(i5);
        this.f1727U = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        int o6 = o(l.d(this) + this.f1725S);
        Object[] objArr = this.f1726T;
        Object obj = objArr[o6];
        objArr[o6] = null;
        this.f1727U = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        A.a(i5, i6, this.f1727U);
        int i7 = i6 - i5;
        if (i7 == 0) {
            return;
        }
        if (i7 == this.f1727U) {
            clear();
            return;
        }
        if (i7 == 1) {
            b(i5);
            return;
        }
        p();
        if (i5 < this.f1727U - i6) {
            int o6 = o(this.f1725S + (i5 - 1));
            int o7 = o(this.f1725S + (i6 - 1));
            while (i5 > 0) {
                int i8 = o6 + 1;
                int min = Math.min(i5, Math.min(i8, o7 + 1));
                Object[] objArr = this.f1726T;
                int i9 = o7 - min;
                int i10 = o6 - min;
                j.f(i9 + 1, i10 + 1, i8, objArr, objArr);
                o6 = j(i10);
                o7 = j(i9);
                i5 -= min;
            }
            int o8 = o(this.f1725S + i7);
            l(this.f1725S, o8);
            this.f1725S = o8;
        } else {
            int o9 = o(this.f1725S + i6);
            int o10 = o(this.f1725S + i5);
            int i11 = this.f1727U;
            while (true) {
                i11 -= i6;
                if (i11 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f1726T;
                i6 = Math.min(i11, Math.min(objArr2.length - o9, objArr2.length - o10));
                Object[] objArr3 = this.f1726T;
                int i12 = o9 + i6;
                j.f(o10, o9, i12, objArr3, objArr3);
                o9 = o(i12);
                o10 = o(o10 + i6);
            }
            int o11 = o(this.f1727U + this.f1725S);
            l(j(o11 - i7), o11);
        }
        this.f1727U -= i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int o6;
        kotlin.jvm.internal.l.f(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f1726T.length != 0) {
            int o7 = o(this.f1727U + this.f1725S);
            int i5 = this.f1725S;
            if (i5 < o7) {
                o6 = i5;
                while (i5 < o7) {
                    Object obj = this.f1726T[i5];
                    if (elements.contains(obj)) {
                        this.f1726T[o6] = obj;
                        o6++;
                    } else {
                        z2 = true;
                    }
                    i5++;
                }
                Object[] objArr = this.f1726T;
                kotlin.jvm.internal.l.f(objArr, "<this>");
                Arrays.fill(objArr, o6, o7, (Object) null);
            } else {
                int length = this.f1726T.length;
                boolean z6 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr2 = this.f1726T;
                    Object obj2 = objArr2[i5];
                    objArr2[i5] = null;
                    if (elements.contains(obj2)) {
                        this.f1726T[i6] = obj2;
                        i6++;
                    } else {
                        z6 = true;
                    }
                    i5++;
                }
                o6 = o(i6);
                for (int i7 = 0; i7 < o7; i7++) {
                    Object[] objArr3 = this.f1726T;
                    Object obj3 = objArr3[i7];
                    objArr3[i7] = null;
                    if (elements.contains(obj3)) {
                        this.f1726T[o6] = obj3;
                        o6 = i(o6);
                    } else {
                        z6 = true;
                    }
                }
                z2 = z6;
            }
            if (z2) {
                p();
                this.f1727U = j(o6 - this.f1725S);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        int a3 = a();
        if (i5 < 0 || i5 >= a3) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, a3, "index: ", ", size: "));
        }
        int o6 = o(this.f1725S + i5);
        Object[] objArr = this.f1726T;
        Object obj2 = objArr[o6];
        objArr[o6] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.l.f(array, "array");
        int length = array.length;
        int i5 = this.f1727U;
        if (length < i5) {
            Object newInstance = Array.newInstance(array.getClass().getComponentType(), i5);
            kotlin.jvm.internal.l.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) newInstance;
        }
        int o6 = o(this.f1727U + this.f1725S);
        int i6 = this.f1725S;
        if (i6 < o6) {
            j.g(i6, o6, 2, this.f1726T, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f1726T;
            j.f(0, this.f1725S, objArr.length, objArr, array);
            Object[] objArr2 = this.f1726T;
            j.f(objArr2.length - this.f1725S, 0, o6, objArr2, array);
        }
        int i7 = this.f1727U;
        if (i7 < array.length) {
            array[i7] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        p();
        f(elements.size() + a());
        c(o(a() + this.f1725S), elements);
        return true;
    }
}
