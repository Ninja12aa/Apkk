package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0873k0 extends N implements RandomAccess, InterfaceC0912o0, J0 {

    /* renamed from: V, reason: collision with root package name */
    public static final int[] f7405V;

    /* renamed from: W, reason: collision with root package name */
    public static final C0873k0 f7406W;

    /* renamed from: T, reason: collision with root package name */
    public int[] f7407T;

    /* renamed from: U, reason: collision with root package name */
    public int f7408U;

    static {
        int[] iArr = new int[0];
        f7405V = iArr;
        f7406W = new C0873k0(iArr, 0, false);
    }

    public C0873k0(int[] iArr, int i5, boolean z2) {
        super(z2);
        this.f7407T = iArr;
        this.f7408U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f7408U)) {
            throw new IndexOutOfBoundsException(P.a(this.f7408U, i5, (byte) 13, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        int[] iArr = this.f7407T;
        int length = iArr.length;
        if (i6 < length) {
            System.arraycopy(iArr, i5, iArr, i7, i6 - i5);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f7407T, 0, iArr2, 0, i5);
            System.arraycopy(this.f7407T, i5, iArr2, i7, this.f7408U - i5);
            this.f7407T = iArr2;
        }
        this.f7407T[i5] = intValue;
        this.f7408U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof C0873k0)) {
            return super.addAll(collection);
        }
        C0873k0 c0873k0 = (C0873k0) collection;
        int i5 = c0873k0.f7408U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f7408U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f7407T;
        if (i7 > iArr.length) {
            this.f7407T = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(c0873k0.f7407T, 0, this.f7407T, this.f7408U, c0873k0.f7408U);
        this.f7408U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956t0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0873k0 k(int i5) {
        if (i5 >= this.f7408U) {
            return new C0873k0(i5 == 0 ? f7405V : Arrays.copyOf(this.f7407T, i5), this.f7408U, true);
        }
        throw new IllegalArgumentException();
    }

    public final int c(int i5) {
        i(i5);
        return this.f7407T[i5];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0873k0)) {
            return super.equals(obj);
        }
        C0873k0 c0873k0 = (C0873k0) obj;
        if (this.f7408U != c0873k0.f7408U) {
            return false;
        }
        int[] iArr = c0873k0.f7407T;
        for (int i5 = 0; i5 < this.f7408U; i5++) {
            if (this.f7407T[i5] != iArr[i5]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i5) {
        a();
        int i6 = this.f7408U;
        int length = this.f7407T.length;
        if (i6 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f7407T, 0, iArr, 0, this.f7408U);
            this.f7407T = iArr;
        }
        int[] iArr2 = this.f7407T;
        int i7 = this.f7408U;
        this.f7408U = i7 + 1;
        iArr2[i7] = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        i(i5);
        return Integer.valueOf(this.f7407T[i5]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f7408U; i6++) {
            i5 = (i5 * 31) + this.f7407T[i6];
        }
        return i5;
    }

    public final void i(int i5) {
        if (i5 < 0 || i5 >= this.f7408U) {
            throw new IndexOutOfBoundsException(P.a(this.f7408U, i5, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f7408U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f7407T[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        a();
        i(i5);
        int[] iArr = this.f7407T;
        int i6 = iArr[i5];
        if (i5 < this.f7408U - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (r2 - i5) - 1);
        }
        this.f7408U--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f7407T;
        System.arraycopy(iArr, i6, iArr, i5, this.f7408U - i6);
        this.f7408U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        a();
        i(i5);
        int[] iArr = this.f7407T;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7408U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
