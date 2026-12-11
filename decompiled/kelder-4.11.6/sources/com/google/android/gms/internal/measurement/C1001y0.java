package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1001y0 extends N implements RandomAccess, InterfaceC0947s0, J0 {

    /* renamed from: V, reason: collision with root package name */
    public static final long[] f7670V;

    /* renamed from: W, reason: collision with root package name */
    public static final C1001y0 f7671W;

    /* renamed from: T, reason: collision with root package name */
    public long[] f7672T;

    /* renamed from: U, reason: collision with root package name */
    public int f7673U;

    static {
        long[] jArr = new long[0];
        f7670V = jArr;
        f7671W = new C1001y0(jArr, 0, false);
    }

    public C1001y0(long[] jArr, int i5, boolean z2) {
        super(z2);
        this.f7672T = jArr;
        this.f7673U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        long longValue = ((Long) obj).longValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f7673U)) {
            throw new IndexOutOfBoundsException(P.a(this.f7673U, i5, (byte) 13, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        long[] jArr = this.f7672T;
        int length = jArr.length;
        if (i6 < length) {
            System.arraycopy(jArr, i5, jArr, i7, i6 - i5);
        } else {
            long[] jArr2 = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f7672T, 0, jArr2, 0, i5);
            System.arraycopy(this.f7672T, i5, jArr2, i7, this.f7673U - i5);
            this.f7672T = jArr2;
        }
        this.f7672T[i5] = longValue;
        this.f7673U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof C1001y0)) {
            return super.addAll(collection);
        }
        C1001y0 c1001y0 = (C1001y0) collection;
        int i5 = c1001y0.f7673U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f7673U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        long[] jArr = this.f7672T;
        if (i7 > jArr.length) {
            this.f7672T = Arrays.copyOf(jArr, i7);
        }
        System.arraycopy(c1001y0.f7672T, 0, this.f7672T, this.f7673U, c1001y0.f7673U);
        this.f7673U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i5) {
        i(i5);
        return this.f7672T[i5];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956t0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C1001y0 k(int i5) {
        if (i5 >= this.f7673U) {
            return new C1001y0(i5 == 0 ? f7670V : Arrays.copyOf(this.f7672T, i5), this.f7673U, true);
        }
        throw new IllegalArgumentException();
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
        if (!(obj instanceof C1001y0)) {
            return super.equals(obj);
        }
        C1001y0 c1001y0 = (C1001y0) obj;
        if (this.f7673U != c1001y0.f7673U) {
            return false;
        }
        long[] jArr = c1001y0.f7672T;
        for (int i5 = 0; i5 < this.f7673U; i5++) {
            if (this.f7672T[i5] != jArr[i5]) {
                return false;
            }
        }
        return true;
    }

    public final void f(long j) {
        a();
        int i5 = this.f7673U;
        int length = this.f7672T.length;
        if (i5 == length) {
            long[] jArr = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f7672T, 0, jArr, 0, this.f7673U);
            this.f7672T = jArr;
        }
        long[] jArr2 = this.f7672T;
        int i6 = this.f7673U;
        this.f7673U = i6 + 1;
        jArr2[i6] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        i(i5);
        return Long.valueOf(this.f7672T[i5]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f7673U; i6++) {
            long j = this.f7672T[i6];
            byte[] bArr = AbstractC0938r0.f7526a;
            i5 = (i5 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i5;
    }

    public final void i(int i5) {
        if (i5 < 0 || i5 >= this.f7673U) {
            throw new IndexOutOfBoundsException(P.a(this.f7673U, i5, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i5 = this.f7673U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f7672T[i6] == longValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        a();
        i(i5);
        long[] jArr = this.f7672T;
        long j = jArr[i5];
        if (i5 < this.f7673U - 1) {
            System.arraycopy(jArr, i5 + 1, jArr, i5, (r3 - i5) - 1);
        }
        this.f7673U--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f7672T;
        System.arraycopy(jArr, i6, jArr, i5, this.f7673U - i6);
        this.f7673U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        i(i5);
        long[] jArr = this.f7672T;
        long j = jArr[i5];
        jArr[i5] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7673U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}
