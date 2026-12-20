package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC2410c<Long> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f21207d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f21208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21209c;

    static {
        long[] jArr = new long[0];
        f21207d = jArr;
        new H(jArr, 0, false);
    }

    public H() {
        this(f21207d, 0, true);
    }

    private H(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f21208b = jArr;
        this.f21209c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21209c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21209c, "Index:", ", Size:"));
        }
        long[] jArr = this.f21208b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[android.support.v4.media.session.c.a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21208b, 0, jArr2, 0, i10);
            System.arraycopy(this.f21208b, i10, jArr2, i10 + 1, this.f21209c - i10);
            this.f21208b = jArr2;
        }
        this.f21208b[i10] = jLongValue;
        this.f21209c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        b();
        Charset charset = C2432z.f21406a;
        collection.getClass();
        if (!(collection instanceof H)) {
            return super.addAll(collection);
        }
        H h10 = (H) collection;
        int i10 = h10.f21209c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21209c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f21208b;
        if (i12 > jArr.length) {
            this.f21208b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(h10.f21208b, 0, this.f21208b, this.f21209c, h10.f21209c);
        this.f21209c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(long j10) {
        b();
        int i10 = this.f21209c;
        long[] jArr = this.f21208b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[android.support.v4.media.session.c.a(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21208b, 0, jArr2, 0, this.f21209c);
            this.f21208b = jArr2;
        }
        long[] jArr3 = this.f21208b;
        int i11 = this.f21209c;
        this.f21209c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f21209c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21209c, "Index:", ", Size:"));
        }
    }

    public final long e(int i10) {
        d(i10);
        return this.f21208b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return super.equals(obj);
        }
        H h10 = (H) obj;
        if (this.f21209c != h10.f21209c) {
            return false;
        }
        long[] jArr = h10.f21208b;
        for (int i10 = 0; i10 < this.f21209c; i10++) {
            if (this.f21208b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(e(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f21209c; i10++) {
            iB = (iB * 31) + C2432z.b(this.f21208b[i10]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f21209c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21208b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21209c) {
            return new H(i10 == 0 ? f21207d : Arrays.copyOf(this.f21208b, i10), this.f21209c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        long[] jArr = this.f21208b;
        long j10 = jArr[i10];
        int i11 = this.f21209c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f21209c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f21208b;
        System.arraycopy(jArr, i11, jArr, i10, this.f21209c - i11);
        this.f21209c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        d(i10);
        long[] jArr = this.f21208b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21209c;
    }
}
