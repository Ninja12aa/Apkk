package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1671h2 extends AbstractC1568b1 implements RandomAccess, X1, InterfaceC1958y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f18039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1671h2 f18040e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f18041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18042c;

    static {
        long[] jArr = new long[0];
        f18039d = jArr;
        f18040e = new C1671h2(jArr, 0, false);
    }

    public C1671h2() {
        this(f18039d, 0, true);
    }

    private C1671h2(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f18041b = jArr;
        this.f18042c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f18042c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f18042c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f18041b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18041b, 0, jArr2, 0, i10);
            System.arraycopy(this.f18041b, i10, jArr2, i12, this.f18042c - i10);
            this.f18041b = jArr2;
        }
        this.f18041b[i10] = jLongValue;
        this.f18042c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof C1671h2)) {
            return super.addAll(collection);
        }
        C1671h2 c1671h2 = (C1671h2) collection;
        int i10 = c1671h2.f18042c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18042c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i10 + i11;
        long[] jArr = this.f18041b;
        int length = jArr.length;
        if (i12 > length) {
            if (i11 == 0) {
                this.f18041b = new long[i12];
            } else {
                this.f18041b = Arrays.copyOf(jArr, Math.max(i12, android.support.v4.media.session.c.a(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(c1671h2.f18041b, 0, this.f18041b, this.f18042c, c1671h2.f18042c);
        this.f18042c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long c(int i10) {
        g(i10);
        return this.f18041b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C1671h2 U0(int i10) {
        if (i10 >= this.f18042c) {
            return new C1671h2(i10 == 0 ? f18039d : Arrays.copyOf(this.f18041b, i10), this.f18042c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(long j10) {
        b();
        int i10 = this.f18042c;
        int length = this.f18041b.length;
        if (i10 == length) {
            long[] jArr = new long[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18041b, 0, jArr, 0, this.f18042c);
            this.f18041b = jArr;
        }
        long[] jArr2 = this.f18041b;
        int i11 = this.f18042c;
        this.f18042c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1671h2)) {
            return super.equals(obj);
        }
        C1671h2 c1671h2 = (C1671h2) obj;
        if (this.f18042c != c1671h2.f18042c) {
            return false;
        }
        long[] jArr = c1671h2.f18041b;
        for (int i10 = 0; i10 < this.f18042c; i10++) {
            if (this.f18041b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        int length = this.f18041b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f18041b = new long[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
        }
        this.f18041b = Arrays.copyOf(this.f18041b, length);
    }

    public final void g(int i10) {
        if (i10 < 0 || i10 >= this.f18042c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f18042c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        g(i10);
        return Long.valueOf(this.f18041b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f18042c; i11++) {
            long j10 = this.f18041b[i11];
            byte[] bArr = W1.f17788a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f18042c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f18041b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        g(i10);
        long[] jArr = this.f18041b;
        long j10 = jArr[i10];
        int i11 = this.f18042c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f18042c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f18041b;
        System.arraycopy(jArr, i11, jArr, i10, this.f18042c - i11);
        this.f18042c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        g(i10);
        long[] jArr = this.f18041b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18042c;
    }
}
