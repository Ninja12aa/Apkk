package y7;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class e extends AbstractList implements List, J7.b {

    /* renamed from: d, reason: collision with root package name */
    public static final Object[] f17854d = new Object[0];

    /* renamed from: a, reason: collision with root package name */
    public int f17855a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f17856b = f17854d;

    /* renamed from: c, reason: collision with root package name */
    public int f17857c;

    public final void A() {
        ((AbstractList) this).modCount++;
    }

    public final Object B(int i9) {
        int i10 = this.f17857c;
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i10, ", size: "));
        }
        if (i9 == h.J(this)) {
            return removeLast();
        }
        if (i9 == 0) {
            return removeFirst();
        }
        A();
        int z8 = z(this.f17855a + i9);
        Object[] objArr = this.f17856b;
        Object obj = objArr[z8];
        if (i9 < (this.f17857c >> 1)) {
            int i11 = this.f17855a;
            if (z8 >= i11) {
                f.B(objArr, i11 + 1, objArr, i11, z8);
            } else {
                f.B(objArr, 1, objArr, 0, z8);
                Object[] objArr2 = this.f17856b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i12 = this.f17855a;
                f.B(objArr2, i12 + 1, objArr2, i12, objArr2.length - 1);
            }
            Object[] objArr3 = this.f17856b;
            int i13 = this.f17855a;
            objArr3[i13] = null;
            this.f17855a = w(i13);
        } else {
            int z9 = z(h.J(this) + this.f17855a);
            if (z8 <= z9) {
                Object[] objArr4 = this.f17856b;
                f.B(objArr4, z8, objArr4, z8 + 1, z9 + 1);
            } else {
                Object[] objArr5 = this.f17856b;
                f.B(objArr5, z8, objArr5, z8 + 1, objArr5.length);
                Object[] objArr6 = this.f17856b;
                objArr6[objArr6.length - 1] = objArr6[0];
                f.B(objArr6, 0, objArr6, 1, z9 + 1);
            }
            this.f17856b[z9] = null;
        }
        this.f17857c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        int i11 = this.f17857c;
        if (i9 < 0 || i9 > i11) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i11, ", size: "));
        }
        if (i9 == i11) {
            addLast(obj);
            return;
        }
        if (i9 == 0) {
            addFirst(obj);
            return;
        }
        A();
        v(this.f17857c + 1);
        int z8 = z(this.f17855a + i9);
        int i12 = this.f17857c;
        if (i9 < ((i12 + 1) >> 1)) {
            if (z8 == 0) {
                Object[] objArr = this.f17856b;
                kotlin.jvm.internal.k.f(objArr, "<this>");
                z8 = objArr.length;
            }
            int i13 = z8 - 1;
            int i14 = this.f17855a;
            if (i14 == 0) {
                Object[] objArr2 = this.f17856b;
                kotlin.jvm.internal.k.f(objArr2, "<this>");
                i10 = objArr2.length - 1;
            } else {
                i10 = i14 - 1;
            }
            int i15 = this.f17855a;
            if (i13 >= i15) {
                Object[] objArr3 = this.f17856b;
                objArr3[i10] = objArr3[i15];
                f.B(objArr3, i15, objArr3, i15 + 1, i13 + 1);
            } else {
                Object[] objArr4 = this.f17856b;
                f.B(objArr4, i15 - 1, objArr4, i15, objArr4.length);
                Object[] objArr5 = this.f17856b;
                objArr5[objArr5.length - 1] = objArr5[0];
                f.B(objArr5, 0, objArr5, 1, i13 + 1);
            }
            this.f17856b[i13] = obj;
            this.f17855a = i10;
        } else {
            int z9 = z(this.f17855a + i12);
            if (z8 < z9) {
                Object[] objArr6 = this.f17856b;
                f.B(objArr6, z8 + 1, objArr6, z8, z9);
            } else {
                Object[] objArr7 = this.f17856b;
                f.B(objArr7, 1, objArr7, 0, z9);
                Object[] objArr8 = this.f17856b;
                objArr8[0] = objArr8[objArr8.length - 1];
                f.B(objArr8, z8 + 1, objArr8, z8, objArr8.length - 1);
            }
            this.f17856b[z8] = obj;
        }
        this.f17857c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        int i10 = this.f17857c;
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i10, ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i9 == this.f17857c) {
            return addAll(elements);
        }
        A();
        v(elements.size() + this.f17857c);
        int z8 = z(this.f17855a + this.f17857c);
        int z9 = z(this.f17855a + i9);
        int size = elements.size();
        if (i9 >= ((this.f17857c + 1) >> 1)) {
            int i11 = z9 + size;
            if (z9 < z8) {
                int i12 = size + z8;
                Object[] objArr = this.f17856b;
                if (i12 <= objArr.length) {
                    f.B(objArr, i11, objArr, z9, z8);
                } else if (i11 >= objArr.length) {
                    f.B(objArr, i11 - objArr.length, objArr, z9, z8);
                } else {
                    int length = z8 - (i12 - objArr.length);
                    f.B(objArr, 0, objArr, length, z8);
                    Object[] objArr2 = this.f17856b;
                    f.B(objArr2, i11, objArr2, z9, length);
                }
            } else {
                Object[] objArr3 = this.f17856b;
                f.B(objArr3, size, objArr3, 0, z8);
                Object[] objArr4 = this.f17856b;
                if (i11 >= objArr4.length) {
                    f.B(objArr4, i11 - objArr4.length, objArr4, z9, objArr4.length);
                } else {
                    f.B(objArr4, 0, objArr4, objArr4.length - size, objArr4.length);
                    Object[] objArr5 = this.f17856b;
                    f.B(objArr5, i11, objArr5, z9, objArr5.length - size);
                }
            }
            k(z9, elements);
            return true;
        }
        int i13 = this.f17855a;
        int i14 = i13 - size;
        if (z9 < i13) {
            Object[] objArr6 = this.f17856b;
            f.B(objArr6, i14, objArr6, i13, objArr6.length);
            if (size >= z9) {
                Object[] objArr7 = this.f17856b;
                f.B(objArr7, objArr7.length - size, objArr7, 0, z9);
            } else {
                Object[] objArr8 = this.f17856b;
                f.B(objArr8, objArr8.length - size, objArr8, 0, size);
                Object[] objArr9 = this.f17856b;
                f.B(objArr9, 0, objArr9, size, z9);
            }
        } else if (i14 >= 0) {
            Object[] objArr10 = this.f17856b;
            f.B(objArr10, i14, objArr10, i13, z9);
        } else {
            Object[] objArr11 = this.f17856b;
            i14 += objArr11.length;
            int i15 = z9 - i13;
            int length2 = objArr11.length - i14;
            if (length2 >= i15) {
                f.B(objArr11, i14, objArr11, i13, z9);
            } else {
                f.B(objArr11, i14, objArr11, i13, i13 + length2);
                Object[] objArr12 = this.f17856b;
                f.B(objArr12, 0, objArr12, this.f17855a + length2, z9);
            }
        }
        this.f17855a = i14;
        k(x(z9 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        A();
        v(this.f17857c + 1);
        int i9 = this.f17855a;
        if (i9 == 0) {
            Object[] objArr = this.f17856b;
            kotlin.jvm.internal.k.f(objArr, "<this>");
            i9 = objArr.length;
        }
        int i10 = i9 - 1;
        this.f17855a = i10;
        this.f17856b[i10] = obj;
        this.f17857c++;
    }

    public final void addLast(Object obj) {
        A();
        v(this.f17857c + 1);
        this.f17856b[z(this.f17855a + this.f17857c)] = obj;
        this.f17857c++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            A();
            y(this.f17855a, z(this.f17855a + this.f17857c));
        }
        this.f17855a = 0;
        this.f17857c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        int i10 = this.f17857c;
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i10, ", size: "));
        }
        return this.f17856b[z(this.f17855a + i9)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i9;
        int z8 = z(this.f17855a + this.f17857c);
        int i10 = this.f17855a;
        if (i10 < z8) {
            while (i10 < z8) {
                if (kotlin.jvm.internal.k.a(obj, this.f17856b[i10])) {
                    i9 = this.f17855a;
                } else {
                    i10++;
                }
            }
            return -1;
        }
        if (i10 < z8) {
            return -1;
        }
        int length = this.f17856b.length;
        while (true) {
            if (i10 >= length) {
                for (int i11 = 0; i11 < z8; i11++) {
                    if (kotlin.jvm.internal.k.a(obj, this.f17856b[i11])) {
                        i10 = i11 + this.f17856b.length;
                        i9 = this.f17855a;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.k.a(obj, this.f17856b[i10])) {
                i9 = this.f17855a;
                break;
            }
            i10++;
        }
        return i10 - i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f17857c == 0;
    }

    public final void k(int i9, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f17856b.length;
        while (i9 < length && it.hasNext()) {
            this.f17856b[i9] = it.next();
            i9++;
        }
        int i10 = this.f17855a;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f17856b[i11] = it.next();
        }
        this.f17857c = collection.size() + this.f17857c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i9;
        int z8 = z(this.f17855a + this.f17857c);
        int i10 = this.f17855a;
        if (i10 < z8) {
            length = z8 - 1;
            if (i10 <= length) {
                while (!kotlin.jvm.internal.k.a(obj, this.f17856b[length])) {
                    if (length != i10) {
                        length--;
                    }
                }
                i9 = this.f17855a;
                return length - i9;
            }
            return -1;
        }
        if (i10 > z8) {
            int i11 = z8 - 1;
            while (true) {
                if (-1 >= i11) {
                    Object[] objArr = this.f17856b;
                    kotlin.jvm.internal.k.f(objArr, "<this>");
                    length = objArr.length - 1;
                    int i12 = this.f17855a;
                    if (i12 <= length) {
                        while (!kotlin.jvm.internal.k.a(obj, this.f17856b[length])) {
                            if (length != i12) {
                                length--;
                            }
                        }
                        i9 = this.f17855a;
                    }
                } else {
                    if (kotlin.jvm.internal.k.a(obj, this.f17856b[i11])) {
                        length = i11 + this.f17856b.length;
                        i9 = this.f17855a;
                        break;
                    }
                    i11--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i9) {
        return B(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int z8;
        kotlin.jvm.internal.k.f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.f17856b.length != 0) {
            int z10 = z(this.f17855a + this.f17857c);
            int i9 = this.f17855a;
            if (i9 < z10) {
                z8 = i9;
                while (i9 < z10) {
                    Object obj = this.f17856b[i9];
                    if (elements.contains(obj)) {
                        z9 = true;
                    } else {
                        this.f17856b[z8] = obj;
                        z8++;
                    }
                    i9++;
                }
                f.D(this.f17856b, z8, z10);
            } else {
                int length = this.f17856b.length;
                boolean z11 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.f17856b;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f17856b[i10] = obj2;
                        i10++;
                    }
                    i9++;
                }
                z8 = z(i10);
                for (int i11 = 0; i11 < z10; i11++) {
                    Object[] objArr2 = this.f17856b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f17856b[z8] = obj3;
                        z8 = w(z8);
                    }
                }
                z9 = z11;
            }
            if (z9) {
                A();
                this.f17857c = x(z8 - this.f17855a);
            }
        }
        return z9;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        A();
        Object[] objArr = this.f17856b;
        int i9 = this.f17855a;
        Object obj = objArr[i9];
        objArr[i9] = null;
        this.f17855a = w(i9);
        this.f17857c--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        A();
        int z8 = z(h.J(this) + this.f17855a);
        Object[] objArr = this.f17856b;
        Object obj = objArr[z8];
        objArr[z8] = null;
        this.f17857c--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        AbstractC1192f.a(i9, i10, this.f17857c);
        int i11 = i10 - i9;
        if (i11 == 0) {
            return;
        }
        if (i11 == this.f17857c) {
            clear();
            return;
        }
        if (i11 == 1) {
            B(i9);
            return;
        }
        A();
        if (i9 < this.f17857c - i10) {
            int z8 = z(this.f17855a + (i9 - 1));
            int z9 = z(this.f17855a + (i10 - 1));
            while (i9 > 0) {
                int i12 = z8 + 1;
                int min = Math.min(i9, Math.min(i12, z9 + 1));
                Object[] objArr = this.f17856b;
                int i13 = z9 - min;
                int i14 = z8 - min;
                f.B(objArr, i13 + 1, objArr, i14 + 1, i12);
                z8 = x(i14);
                z9 = x(i13);
                i9 -= min;
            }
            int z10 = z(this.f17855a + i11);
            y(this.f17855a, z10);
            this.f17855a = z10;
        } else {
            int z11 = z(this.f17855a + i10);
            int z12 = z(this.f17855a + i9);
            int i15 = this.f17857c;
            while (true) {
                i15 -= i10;
                if (i15 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f17856b;
                i10 = Math.min(i15, Math.min(objArr2.length - z11, objArr2.length - z12));
                Object[] objArr3 = this.f17856b;
                int i16 = z11 + i10;
                f.B(objArr3, z12, objArr3, z11, i16);
                z11 = z(i16);
                z12 = z(z12 + i10);
            }
            int z13 = z(this.f17855a + this.f17857c);
            y(x(z13 - i11), z13);
        }
        this.f17857c -= i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int z8;
        kotlin.jvm.internal.k.f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.f17856b.length != 0) {
            int z10 = z(this.f17855a + this.f17857c);
            int i9 = this.f17855a;
            if (i9 < z10) {
                z8 = i9;
                while (i9 < z10) {
                    Object obj = this.f17856b[i9];
                    if (elements.contains(obj)) {
                        this.f17856b[z8] = obj;
                        z8++;
                    } else {
                        z9 = true;
                    }
                    i9++;
                }
                f.D(this.f17856b, z8, z10);
            } else {
                int length = this.f17856b.length;
                boolean z11 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.f17856b;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (elements.contains(obj2)) {
                        this.f17856b[i10] = obj2;
                        i10++;
                    } else {
                        z11 = true;
                    }
                    i9++;
                }
                z8 = z(i10);
                for (int i11 = 0; i11 < z10; i11++) {
                    Object[] objArr2 = this.f17856b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        this.f17856b[z8] = obj3;
                        z8 = w(z8);
                    } else {
                        z11 = true;
                    }
                }
                z9 = z11;
            }
            if (z9) {
                A();
                this.f17857c = x(z8 - this.f17855a);
            }
        }
        return z9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        int i10 = this.f17857c;
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i10, ", size: "));
        }
        int z8 = z(this.f17855a + i9);
        Object[] objArr = this.f17856b;
        Object obj2 = objArr[z8];
        objArr[z8] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17857c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f17857c]);
    }

    public final void v(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f17856b;
        if (i9 <= objArr.length) {
            return;
        }
        if (objArr == f17854d) {
            if (i9 < 10) {
                i9 = 10;
            }
            this.f17856b = new Object[i9];
            return;
        }
        int length = objArr.length;
        int i10 = length + (length >> 1);
        if (i10 - i9 < 0) {
            i10 = i9;
        }
        if (i10 - 2147483639 > 0) {
            i10 = i9 > 2147483639 ? com.google.android.gms.common.api.f.API_PRIORITY_OTHER : 2147483639;
        }
        Object[] objArr2 = new Object[i10];
        f.B(objArr, 0, objArr2, this.f17855a, objArr.length);
        Object[] objArr3 = this.f17856b;
        int length2 = objArr3.length;
        int i11 = this.f17855a;
        f.B(objArr3, length2 - i11, objArr2, 0, i11);
        this.f17855a = 0;
        this.f17856b = objArr2;
    }

    public final int w(int i9) {
        kotlin.jvm.internal.k.f(this.f17856b, "<this>");
        if (i9 == r0.length - 1) {
            return 0;
        }
        return i9 + 1;
    }

    public final int x(int i9) {
        return i9 < 0 ? i9 + this.f17856b.length : i9;
    }

    public final void y(int i9, int i10) {
        if (i9 < i10) {
            f.D(this.f17856b, i9, i10);
            return;
        }
        Object[] objArr = this.f17856b;
        f.D(objArr, i9, objArr.length);
        f.D(this.f17856b, 0, i10);
    }

    public final int z(int i9) {
        Object[] objArr = this.f17856b;
        return i9 >= objArr.length ? i9 - objArr.length : i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        B(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.k.f(array, "array");
        int length = array.length;
        int i9 = this.f17857c;
        if (length < i9) {
            Object newInstance = Array.newInstance(array.getClass().getComponentType(), i9);
            kotlin.jvm.internal.k.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) newInstance;
        }
        int z8 = z(this.f17855a + this.f17857c);
        int i10 = this.f17855a;
        if (i10 < z8) {
            f.C(this.f17856b, i10, array, z8, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f17856b;
            f.B(objArr, 0, array, this.f17855a, objArr.length);
            Object[] objArr2 = this.f17856b;
            f.B(objArr2, objArr2.length - this.f17855a, array, 0, z8);
        }
        int i11 = this.f17857c;
        if (i11 < array.length) {
            array[i11] = null;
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
        kotlin.jvm.internal.k.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        A();
        v(elements.size() + this.f17857c);
        k(z(this.f17855a + this.f17857c), elements);
        return true;
    }
}
