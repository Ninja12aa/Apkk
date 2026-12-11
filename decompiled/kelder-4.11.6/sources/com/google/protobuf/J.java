package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class J extends AbstractC1222d implements Q, RandomAccess, InterfaceC1260w0 {

    /* renamed from: V, reason: collision with root package name */
    public static final J f8282V = new J(new int[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public int[] f8283T;

    /* renamed from: U, reason: collision with root package name */
    public int f8284U;

    public J(int[] iArr, int i5, boolean z2) {
        super(z2);
        this.f8283T = iArr;
        this.f8284U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f8284U)) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8284U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
        int[] iArr = this.f8283T;
        if (i6 < iArr.length) {
            System.arraycopy(iArr, i5, iArr, i5 + 1, i6 - i5);
        } else {
            int[] iArr2 = new int[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i5);
            System.arraycopy(this.f8283T, i5, iArr2, i5 + 1, this.f8284U - i5);
            this.f8283T = iArr2;
        }
        this.f8283T[i5] = intValue;
        this.f8284U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = V.f8300a;
        collection.getClass();
        if (!(collection instanceof J)) {
            return super.addAll(collection);
        }
        J j = (J) collection;
        int i5 = j.f8284U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8284U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f8283T;
        if (i7 > iArr.length) {
            this.f8283T = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(j.f8283T, 0, this.f8283T, this.f8284U, j.f8284U);
        this.f8284U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i5) {
        a();
        int i6 = this.f8284U;
        int[] iArr = this.f8283T;
        if (i6 == iArr.length) {
            int[] iArr2 = new int[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.f8283T = iArr2;
        }
        int[] iArr3 = this.f8283T;
        int i7 = this.f8284U;
        this.f8284U = i7 + 1;
        iArr3[i7] = i5;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f8284U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8284U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8284U) {
            return new J(Arrays.copyOf(this.f8283T, i5), this.f8284U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return super.equals(obj);
        }
        J j = (J) obj;
        if (this.f8284U != j.f8284U) {
            return false;
        }
        int[] iArr = j.f8283T;
        for (int i5 = 0; i5 < this.f8284U; i5++) {
            if (this.f8283T[i5] != iArr[i5]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i5) {
        c(i5);
        return this.f8283T[i5];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return Integer.valueOf(f(i5));
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f8284U; i6++) {
            i5 = (i5 * 31) + this.f8283T[i6];
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f8284U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f8283T[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        c(i5);
        int[] iArr = this.f8283T;
        int i6 = iArr[i5];
        if (i5 < this.f8284U - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (r2 - i5) - 1);
        }
        this.f8284U--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f8283T;
        System.arraycopy(iArr, i6, iArr, i5, this.f8284U - i6);
        this.f8284U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        a();
        c(i5);
        int[] iArr = this.f8283T;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8284U;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Integer) obj).intValue());
        return true;
    }
}
