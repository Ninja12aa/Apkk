package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class L0 extends N implements RandomAccess {

    /* renamed from: V, reason: collision with root package name */
    public static final Object[] f7016V;

    /* renamed from: W, reason: collision with root package name */
    public static final L0 f7017W;

    /* renamed from: T, reason: collision with root package name */
    public Object[] f7018T;

    /* renamed from: U, reason: collision with root package name */
    public int f7019U;

    static {
        Object[] objArr = new Object[0];
        f7016V = objArr;
        f7017W = new L0(objArr, 0, false);
    }

    public L0(Object[] objArr, int i5, boolean z2) {
        super(z2);
        this.f7018T = objArr;
        this.f7019U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f7019U)) {
            throw new IndexOutOfBoundsException(P.a(this.f7019U, i5, (byte) 13, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        Object[] objArr = this.f7018T;
        int length = objArr.length;
        if (i6 < length) {
            System.arraycopy(objArr, i5, objArr, i7, i6 - i5);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f7018T, 0, objArr2, 0, i5);
            System.arraycopy(this.f7018T, i5, objArr2, i7, this.f7019U - i5);
            this.f7018T = objArr2;
        }
        this.f7018T[i5] = obj;
        this.f7019U++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i5) {
        if (i5 < 0 || i5 >= this.f7019U) {
            throw new IndexOutOfBoundsException(P.a(this.f7019U, i5, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i5 = this.f7019U;
        if (i5 != list.size()) {
            return false;
        }
        if (!(obj instanceof L0)) {
            for (int i6 = 0; i6 < i5; i6++) {
                if (!this.f7018T[i6].equals(list.get(i6))) {
                    return false;
                }
            }
            return true;
        }
        L0 l02 = (L0) obj;
        for (int i7 = 0; i7 < i5; i7++) {
            if (!this.f7018T[i7].equals(l02.f7018T[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        b(i5);
        return this.f7018T[i5];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = this.f7019U;
        int i6 = 1;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 = (i6 * 31) + this.f7018T[i7].hashCode();
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956t0
    public final /* bridge */ /* synthetic */ InterfaceC0956t0 k(int i5) {
        if (i5 >= this.f7019U) {
            return new L0(i5 == 0 ? f7016V : Arrays.copyOf(this.f7018T, i5), this.f7019U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        b(i5);
        Object[] objArr = this.f7018T;
        Object obj = objArr[i5];
        if (i5 < this.f7019U - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f7019U--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        a();
        b(i5);
        Object[] objArr = this.f7018T;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7019U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i5 = this.f7019U;
        int length = this.f7018T.length;
        if (i5 == length) {
            this.f7018T = Arrays.copyOf(this.f7018T, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f7018T;
        int i6 = this.f7019U;
        this.f7019U = i6 + 1;
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
