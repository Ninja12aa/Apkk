package x;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import u7.AbstractC1330t;
import y.AbstractC1503a;

/* renamed from: x.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1428f implements Collection, Set, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public int[] f17353a = AbstractC1503a.f17667a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f17354b = AbstractC1503a.f17668b;

    /* renamed from: c, reason: collision with root package name */
    public int f17355c;

    public C1428f(int i9) {
        if (i9 > 0) {
            AbstractC1430h.a(this, i9);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i9;
        int b9;
        int i10 = this.f17355c;
        if (obj == null) {
            b9 = AbstractC1430h.b(this, null, 0);
            i9 = 0;
        } else {
            int hashCode = obj.hashCode();
            i9 = hashCode;
            b9 = AbstractC1430h.b(this, obj, hashCode);
        }
        if (b9 >= 0) {
            return false;
        }
        int i11 = ~b9;
        int[] iArr = this.f17353a;
        if (i10 >= iArr.length) {
            int i12 = 8;
            if (i10 >= 8) {
                i12 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f17354b;
            AbstractC1430h.a(this, i12);
            if (i10 != this.f17355c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f17353a;
            if (iArr2.length != 0) {
                y7.f.A(0, 0, iArr.length, iArr, iArr2);
                y7.f.C(objArr, 0, this.f17354b, objArr.length, 6);
            }
        }
        if (i11 < i10) {
            int[] iArr3 = this.f17353a;
            int i13 = i11 + 1;
            y7.f.A(i13, i11, i10, iArr3, iArr3);
            Object[] objArr2 = this.f17354b;
            y7.f.B(objArr2, i13, objArr2, i11, i10);
        }
        int i14 = this.f17355c;
        if (i10 == i14) {
            int[] iArr4 = this.f17353a;
            if (i11 < iArr4.length) {
                iArr4[i11] = i9;
                this.f17354b[i11] = obj;
                this.f17355c = i14 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        int size = elements.size() + this.f17355c;
        int i9 = this.f17355c;
        int[] iArr = this.f17353a;
        boolean z8 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f17354b;
            AbstractC1430h.a(this, size);
            int i10 = this.f17355c;
            if (i10 > 0) {
                y7.f.A(0, 0, i10, iArr, this.f17353a);
                y7.f.C(objArr, 0, this.f17354b, this.f17355c, 6);
            }
        }
        if (this.f17355c != i9) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            z8 |= add(it.next());
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f17355c != 0) {
            this.f17353a = AbstractC1503a.f17667a;
            this.f17354b = AbstractC1503a.f17668b;
            this.f17355c = 0;
        }
        if (this.f17355c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC1430h.b(this, null, 0) : AbstractC1430h.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f17355c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i9 = this.f17355c;
            for (int i10 = 0; i10 < i9; i10++) {
                if (!((Set) obj).contains(this.f17354b[i10])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f17353a;
        int i9 = this.f17355c;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f17355c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1423a(this);
    }

    public final Object k(int i9) {
        int i10 = this.f17355c;
        Object[] objArr = this.f17354b;
        Object obj = objArr[i9];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i11 = i10 - 1;
        int[] iArr = this.f17353a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i9 < i11) {
                int i12 = i9 + 1;
                y7.f.A(i9, i12, i10, iArr, iArr);
                Object[] objArr2 = this.f17354b;
                y7.f.B(objArr2, i9, objArr2, i12, i10);
            }
            this.f17354b[i11] = null;
        } else {
            AbstractC1430h.a(this, i10 > 8 ? i10 + (i10 >> 1) : 8);
            if (i9 > 0) {
                y7.f.A(0, 0, i9, iArr, this.f17353a);
                y7.f.C(objArr, 0, this.f17354b, i9, 6);
            }
            if (i9 < i11) {
                int i13 = i9 + 1;
                y7.f.A(i9, i13, i10, iArr, this.f17353a);
                y7.f.B(objArr, i9, this.f17354b, i13, i10);
            }
        }
        if (i10 != this.f17355c) {
            throw new ConcurrentModificationException();
        }
        this.f17355c = i11;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int b9 = obj == null ? AbstractC1430h.b(this, null, 0) : AbstractC1430h.b(this, obj, obj.hashCode());
        if (b9 < 0) {
            return false;
        }
        k(b9);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        Iterator it = elements.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            z8 |= remove(it.next());
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        boolean z8 = false;
        for (int i9 = this.f17355c - 1; -1 < i9; i9--) {
            if (!elements.contains(this.f17354b[i9])) {
                k(i9);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f17355c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.f17354b;
        int i9 = this.f17355c;
        kotlin.jvm.internal.k.f(objArr, "<this>");
        int length = objArr.length;
        if (i9 > length) {
            throw new IndexOutOfBoundsException(AbstractC1330t.b("toIndex (", i9, ") is greater than size (", length, ")."));
        }
        Object[] copyOfRange = Arrays.copyOfRange(objArr, 0, i9);
        kotlin.jvm.internal.k.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f17355c * 14);
        sb.append('{');
        int i9 = this.f17355c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            Object obj = this.f17354b[i10];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.k.f(array, "array");
        int i9 = this.f17355c;
        if (array.length < i9) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i9);
        } else if (array.length > i9) {
            array[i9] = null;
        }
        y7.f.B(this.f17354b, 0, array, 0, this.f17355c);
        return array;
    }
}
