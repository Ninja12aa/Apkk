package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class K5 extends AbstractC1040c5 implements RandomAccess, D5 {

    /* renamed from: V, reason: collision with root package name */
    public static final K5 f7720V = new K5(new long[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public long[] f7721T;

    /* renamed from: U, reason: collision with root package name */
    public int f7722U;

    public K5(long[] jArr, int i5, boolean z2) {
        super(z2);
        this.f7721T = jArr;
        this.f7722U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        long longValue = ((Long) obj).longValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f7722U)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7722U, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        long[] jArr = this.f7721T;
        if (i6 < jArr.length) {
            System.arraycopy(jArr, i5, jArr, i7, i6 - i5);
        } else {
            long[] jArr2 = new long[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            System.arraycopy(this.f7721T, i5, jArr2, i7, this.f7722U - i5);
            this.f7721T = jArr2;
        }
        this.f7721T[i5] = longValue;
        this.f7722U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = F5.f7706a;
        collection.getClass();
        if (!(collection instanceof K5)) {
            return super.addAll(collection);
        }
        K5 k52 = (K5) collection;
        int i5 = k52.f7722U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f7722U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        long[] jArr = this.f7721T;
        if (i7 > jArr.length) {
            this.f7721T = Arrays.copyOf(jArr, i7);
        }
        System.arraycopy(k52.f7721T, 0, this.f7721T, this.f7722U, k52.f7722U);
        this.f7722U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i5) {
        f(i5);
        return this.f7721T[i5];
    }

    public final void c(long j) {
        a();
        int i5 = this.f7722U;
        long[] jArr = this.f7721T;
        if (i5 == jArr.length) {
            long[] jArr2 = new long[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            this.f7721T = jArr2;
        }
        long[] jArr3 = this.f7721T;
        int i6 = this.f7722U;
        this.f7722U = i6 + 1;
        jArr3[i6] = j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K5)) {
            return super.equals(obj);
        }
        K5 k52 = (K5) obj;
        if (this.f7722U != k52.f7722U) {
            return false;
        }
        long[] jArr = k52.f7721T;
        for (int i5 = 0; i5 < this.f7722U; i5++) {
            if (this.f7721T[i5] != jArr[i5]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i5) {
        if (i5 < 0 || i5 >= this.f7722U) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7722U, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5
    public final /* bridge */ /* synthetic */ E5 g(int i5) {
        if (i5 >= this.f7722U) {
            return new K5(Arrays.copyOf(this.f7721T, i5), this.f7722U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        f(i5);
        return Long.valueOf(this.f7721T[i5]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f7722U; i6++) {
            long j = this.f7721T[i6];
            Charset charset = F5.f7706a;
            i5 = (i5 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i5 = this.f7722U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f7721T[i6] == longValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        a();
        f(i5);
        long[] jArr = this.f7721T;
        long j = jArr[i5];
        if (i5 < this.f7722U - 1) {
            System.arraycopy(jArr, i5 + 1, jArr, i5, (r3 - i5) - 1);
        }
        this.f7722U--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f7721T;
        System.arraycopy(jArr, i6, jArr, i5, this.f7722U - i6);
        this.f7722U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        f(i5);
        long[] jArr = this.f7721T;
        long j = jArr[i5];
        jArr[i5] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7722U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }
}
