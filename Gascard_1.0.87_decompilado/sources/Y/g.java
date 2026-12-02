package Y;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Collection, Set, H5.b {

    /* renamed from: H, reason: collision with root package name */
    public int[] f5242H = Z.a.f5300a;

    /* renamed from: L, reason: collision with root package name */
    public Object[] f5243L = Z.a.f5301b;

    /* renamed from: M, reason: collision with root package name */
    public int f5244M;

    public g(int i6) {
        if (i6 > 0) {
            i.a(this, i6);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i6;
        int b6;
        int i7 = this.f5244M;
        if (obj == null) {
            b6 = i.b(this, null, 0);
            i6 = 0;
        } else {
            int hashCode = obj.hashCode();
            i6 = hashCode;
            b6 = i.b(this, obj, hashCode);
        }
        if (b6 >= 0) {
            return false;
        }
        int i8 = ~b6;
        int[] iArr = this.f5242H;
        if (i7 >= iArr.length) {
            int i9 = 8;
            if (i7 >= 8) {
                i9 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i9 = 4;
            }
            Object[] objArr = this.f5243L;
            int[] iArr2 = new int[i9];
            this.f5242H = iArr2;
            this.f5243L = new Object[i9];
            if (i7 == this.f5244M) {
                if (iArr2.length != 0) {
                    AbstractC1728g.c(0, 0, iArr.length, iArr, iArr2);
                    AbstractC1728g.e(objArr, this.f5243L, 0, objArr.length, 6);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i8 < i7) {
            int[] iArr3 = this.f5242H;
            int i10 = i8 + 1;
            AbstractC1728g.c(i10, i8, i7, iArr3, iArr3);
            Object[] objArr2 = this.f5243L;
            AbstractC1728g.d(objArr2, objArr2, i10, i8, i7);
        }
        int i11 = this.f5244M;
        if (i7 == i11) {
            int[] iArr4 = this.f5242H;
            if (i8 < iArr4.length) {
                iArr4[i8] = i6;
                this.f5243L[i8] = obj;
                this.f5244M = i11 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        G5.i.f("elements", collection);
        int size = collection.size() + this.f5244M;
        int i6 = this.f5244M;
        int[] iArr = this.f5242H;
        boolean z3 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f5243L;
            int[] iArr2 = new int[size];
            this.f5242H = iArr2;
            this.f5243L = new Object[size];
            if (i6 > 0) {
                AbstractC1728g.c(0, 0, i6, iArr, iArr2);
                AbstractC1728g.e(objArr, this.f5243L, 0, this.f5244M, 6);
            }
        }
        if (this.f5244M == i6) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z3 |= add(it.next());
            }
            return z3;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f5244M != 0) {
            this.f5242H = Z.a.f5300a;
            this.f5243L = Z.a.f5301b;
            this.f5244M = 0;
        }
        if (this.f5244M == 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int b6;
        if (obj == null) {
            b6 = i.b(this, null, 0);
        } else {
            b6 = i.b(this, obj, obj.hashCode());
        }
        if (b6 < 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        G5.i.f("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object d(int i6) {
        int i7 = this.f5244M;
        Object[] objArr = this.f5243L;
        Object obj = objArr[i6];
        if (i7 <= 1) {
            clear();
            return obj;
        }
        int i8 = i7 - 1;
        int[] iArr = this.f5242H;
        int i9 = 8;
        if (iArr.length > 8 && i7 < iArr.length / 3) {
            if (i7 > 8) {
                i9 = i7 + (i7 >> 1);
            }
            int[] iArr2 = new int[i9];
            this.f5242H = iArr2;
            this.f5243L = new Object[i9];
            if (i6 > 0) {
                AbstractC1728g.c(0, 0, i6, iArr, iArr2);
                AbstractC1728g.e(objArr, this.f5243L, 0, i6, 6);
            }
            if (i6 < i8) {
                int i10 = i6 + 1;
                AbstractC1728g.c(i6, i10, i7, iArr, this.f5242H);
                AbstractC1728g.d(objArr, this.f5243L, i6, i10, i7);
            }
        } else {
            if (i6 < i8) {
                int i11 = i6 + 1;
                AbstractC1728g.c(i6, i11, i7, iArr, iArr);
                Object[] objArr2 = this.f5243L;
                AbstractC1728g.d(objArr2, objArr2, i6, i11, i7);
            }
            this.f5243L[i8] = null;
        }
        if (i7 == this.f5244M) {
            this.f5244M = i8;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f5244M != ((Set) obj).size()) {
            return false;
        }
        try {
            int i6 = this.f5244M;
            for (int i7 = 0; i7 < i6; i7++) {
                if (!((Set) obj).contains(this.f5243L[i7])) {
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
        int[] iArr = this.f5242H;
        int i6 = this.f5244M;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f5244M <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int b6;
        if (obj == null) {
            b6 = i.b(this, null, 0);
        } else {
            b6 = i.b(this, obj, obj.hashCode());
        }
        if (b6 < 0) {
            return false;
        }
        d(b6);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        G5.i.f("elements", collection);
        Iterator it = collection.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= remove(it.next());
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        G5.i.f("elements", collection);
        boolean z3 = false;
        for (int i6 = this.f5244M - 1; -1 < i6; i6--) {
            if (!collection.contains(this.f5243L[i6])) {
                d(i6);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f5244M;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.f5243L;
        int i6 = this.f5244M;
        G5.i.f("<this>", objArr);
        int length = objArr.length;
        if (i6 <= length) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr, 0, i6);
            G5.i.e("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + length + ").");
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5244M * 14);
        sb.append('{');
        int i6 = this.f5244M;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object obj = this.f5243L[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        G5.i.e("StringBuilder(capacity).…builderAction).toString()", sb2);
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        G5.i.f("array", objArr);
        int i6 = this.f5244M;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        } else if (objArr.length > i6) {
            objArr[i6] = null;
        }
        AbstractC1728g.d(this.f5243L, objArr, 0, 0, this.f5244M);
        return objArr;
    }
}
