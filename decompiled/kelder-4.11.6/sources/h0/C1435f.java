package h0;

import i0.AbstractC1450a;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.l;

/* renamed from: h0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435f implements Collection, Set, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public int[] f9882S = AbstractC1450a.f9978a;

    /* renamed from: T, reason: collision with root package name */
    public Object[] f9883T = AbstractC1450a.f9979b;

    /* renamed from: U, reason: collision with root package name */
    public int f9884U;

    public C1435f(int i5) {
        if (i5 > 0) {
            AbstractC1437h.a(this, i5);
        }
    }

    public final Object a(int i5) {
        int i6 = this.f9884U;
        Object[] objArr = this.f9883T;
        Object obj = objArr[i5];
        if (i6 <= 1) {
            clear();
            return obj;
        }
        int i7 = i6 - 1;
        int[] iArr = this.f9882S;
        if (iArr.length <= 8 || i6 >= iArr.length / 3) {
            if (i5 < i7) {
                int i8 = i5 + 1;
                G4.j.e(i5, i8, i6, iArr, iArr);
                Object[] objArr2 = this.f9883T;
                G4.j.f(i5, i8, i6, objArr2, objArr2);
            }
            this.f9883T[i7] = null;
        } else {
            AbstractC1437h.a(this, i6 > 8 ? i6 + (i6 >> 1) : 8);
            if (i5 > 0) {
                G4.j.e(0, 0, i5, iArr, this.f9882S);
                G4.j.g(0, i5, 6, objArr, this.f9883T);
            }
            if (i5 < i7) {
                int i9 = i5 + 1;
                G4.j.e(i5, i9, i6, iArr, this.f9882S);
                G4.j.f(i5, i9, i6, objArr, this.f9883T);
            }
        }
        if (i6 != this.f9884U) {
            throw new ConcurrentModificationException();
        }
        this.f9884U = i7;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i5;
        int b2;
        int i6 = this.f9884U;
        if (obj == null) {
            b2 = AbstractC1437h.b(this, null, 0);
            i5 = 0;
        } else {
            int hashCode = obj.hashCode();
            i5 = hashCode;
            b2 = AbstractC1437h.b(this, obj, hashCode);
        }
        if (b2 >= 0) {
            return false;
        }
        int i7 = ~b2;
        int[] iArr = this.f9882S;
        if (i6 >= iArr.length) {
            int i8 = 8;
            if (i6 >= 8) {
                i8 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i8 = 4;
            }
            Object[] objArr = this.f9883T;
            AbstractC1437h.a(this, i8);
            if (i6 != this.f9884U) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f9882S;
            if (iArr2.length != 0) {
                G4.j.e(0, 0, iArr.length, iArr, iArr2);
                G4.j.g(0, objArr.length, 6, objArr, this.f9883T);
            }
        }
        if (i7 < i6) {
            int[] iArr3 = this.f9882S;
            int i9 = i7 + 1;
            G4.j.e(i9, i7, i6, iArr3, iArr3);
            Object[] objArr2 = this.f9883T;
            G4.j.f(i9, i7, i6, objArr2, objArr2);
        }
        int i10 = this.f9884U;
        if (i6 == i10) {
            int[] iArr4 = this.f9882S;
            if (i7 < iArr4.length) {
                iArr4[i7] = i5;
                this.f9883T[i7] = obj;
                this.f9884U = i10 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        l.f(elements, "elements");
        int size = elements.size() + this.f9884U;
        int i5 = this.f9884U;
        int[] iArr = this.f9882S;
        boolean z2 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f9883T;
            AbstractC1437h.a(this, size);
            int i6 = this.f9884U;
            if (i6 > 0) {
                G4.j.e(0, 0, i6, iArr, this.f9882S);
                G4.j.g(0, this.f9884U, 6, objArr, this.f9883T);
            }
        }
        if (this.f9884U != i5) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            z2 |= add(it.next());
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f9884U != 0) {
            this.f9882S = AbstractC1450a.f9978a;
            this.f9883T = AbstractC1450a.f9979b;
            this.f9884U = 0;
        }
        if (this.f9884U != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC1437h.b(this, null, 0) : AbstractC1437h.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        l.f(elements, "elements");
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
        if (!(obj instanceof Set) || this.f9884U != ((Set) obj).size()) {
            return false;
        }
        try {
            int i5 = this.f9884U;
            for (int i6 = 0; i6 < i5; i6++) {
                if (!((Set) obj).contains(this.f9883T[i6])) {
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
        int[] iArr = this.f9882S;
        int i5 = this.f9884U;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += iArr[i7];
        }
        return i6;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f9884U <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1430a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int b2 = obj == null ? AbstractC1437h.b(this, null, 0) : AbstractC1437h.b(this, obj, obj.hashCode());
        if (b2 < 0) {
            return false;
        }
        a(b2);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        l.f(elements, "elements");
        Iterator it = elements.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= remove(it.next());
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        l.f(elements, "elements");
        boolean z2 = false;
        for (int i5 = this.f9884U - 1; -1 < i5; i5--) {
            if (!G4.k.k(elements, this.f9883T[i5])) {
                a(i5);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f9884U;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return G4.j.h(this.f9883T, 0, this.f9884U);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9884U * 14);
        sb.append('{');
        int i5 = this.f9884U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = this.f9883T[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        l.f(array, "array");
        int i5 = this.f9884U;
        if (array.length < i5) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i5);
        } else if (array.length > i5) {
            array[i5] = null;
        }
        G4.j.f(0, 0, this.f9884U, this.f9883T, array);
        return array;
    }
}
