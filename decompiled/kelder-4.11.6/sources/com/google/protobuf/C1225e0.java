package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1225e0 extends AbstractC1222d implements T, RandomAccess, InterfaceC1260w0 {

    /* renamed from: V, reason: collision with root package name */
    public static final C1225e0 f8339V = new C1225e0(new long[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public long[] f8340T;

    /* renamed from: U, reason: collision with root package name */
    public int f8341U;

    public C1225e0(long[] jArr, int i5, boolean z2) {
        super(z2);
        this.f8340T = jArr;
        this.f8341U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        long longValue = ((Long) obj).longValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f8341U)) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8341U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
        long[] jArr = this.f8340T;
        if (i6 < jArr.length) {
            System.arraycopy(jArr, i5, jArr, i5 + 1, i6 - i5);
        } else {
            long[] jArr2 = new long[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            System.arraycopy(this.f8340T, i5, jArr2, i5 + 1, this.f8341U - i5);
            this.f8340T = jArr2;
        }
        this.f8340T[i5] = longValue;
        this.f8341U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = V.f8300a;
        collection.getClass();
        if (!(collection instanceof C1225e0)) {
            return super.addAll(collection);
        }
        C1225e0 c1225e0 = (C1225e0) collection;
        int i5 = c1225e0.f8341U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8341U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        long[] jArr = this.f8340T;
        if (i7 > jArr.length) {
            this.f8340T = Arrays.copyOf(jArr, i7);
        }
        System.arraycopy(c1225e0.f8340T, 0, this.f8340T, this.f8341U, c1225e0.f8341U);
        this.f8341U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(long j) {
        a();
        int i5 = this.f8341U;
        long[] jArr = this.f8340T;
        if (i5 == jArr.length) {
            long[] jArr2 = new long[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            this.f8340T = jArr2;
        }
        long[] jArr3 = this.f8340T;
        int i6 = this.f8341U;
        this.f8341U = i6 + 1;
        jArr3[i6] = j;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f8341U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8341U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8341U) {
            return new C1225e0(Arrays.copyOf(this.f8340T, i5), this.f8341U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1225e0)) {
            return super.equals(obj);
        }
        C1225e0 c1225e0 = (C1225e0) obj;
        if (this.f8341U != c1225e0.f8341U) {
            return false;
        }
        long[] jArr = c1225e0.f8340T;
        for (int i5 = 0; i5 < this.f8341U; i5++) {
            if (this.f8340T[i5] != jArr[i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        c(i5);
        return Long.valueOf(this.f8340T[i5]);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f8341U; i6++) {
            i5 = (i5 * 31) + V.b(this.f8340T[i6]);
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i5 = this.f8341U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f8340T[i6] == longValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        c(i5);
        long[] jArr = this.f8340T;
        long j = jArr[i5];
        if (i5 < this.f8341U - 1) {
            System.arraycopy(jArr, i5 + 1, jArr, i5, (r3 - i5) - 1);
        }
        this.f8341U--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f8340T;
        System.arraycopy(jArr, i6, jArr, i5, this.f8341U - i6);
        this.f8341U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        c(i5);
        long[] jArr = this.f8340T;
        long j = jArr[i5];
        jArr[i5] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8341U;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Long) obj).longValue());
        return true;
    }
}
