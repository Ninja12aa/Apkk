package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC1441c<Long> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f14648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14649c;

    static {
        new H(new long[0], 0, false);
    }

    public H() {
        this(new long[10], 0, true);
    }

    private H(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f14648b = jArr;
        this.f14649c = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f14649c)) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14649c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        long[] jArr = this.f14648b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f14648b, i10, jArr2, i10 + 1, this.f14649c - i10);
            this.f14648b = jArr2;
        }
        this.f14648b[i10] = jLongValue;
        this.f14649c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        b();
        Charset charset = C1463z.f14837a;
        collection.getClass();
        if (!(collection instanceof H)) {
            return super.addAll(collection);
        }
        H h10 = (H) collection;
        int i10 = h10.f14649c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14649c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f14648b;
        if (i12 > jArr.length) {
            this.f14648b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(h10.f14648b, 0, this.f14648b, this.f14649c, h10.f14649c);
        this.f14649c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(long j10) {
        b();
        int i10 = this.f14649c;
        long[] jArr = this.f14648b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f14648b = jArr2;
        }
        long[] jArr3 = this.f14648b;
        int i11 = this.f14649c;
        this.f14649c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f14649c) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14649c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
    }

    public final long e(int i10) {
        d(i10);
        return this.f14648b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return super.equals(obj);
        }
        H h10 = (H) obj;
        if (this.f14649c != h10.f14649c) {
            return false;
        }
        long[] jArr = h10.f14648b;
        for (int i10 = 0; i10 < this.f14649c; i10++) {
            if (this.f14648b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(e(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f14649c; i10++) {
            iB = (iB * 31) + C1463z.b(this.f14648b[i10]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f14649c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f14648b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.d
    public final C1463z.d m(int i10) {
        if (i10 >= this.f14649c) {
            return new H(Arrays.copyOf(this.f14648b, i10), this.f14649c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        long[] jArr = this.f14648b;
        long j10 = jArr[i10];
        int i11 = this.f14649c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f14649c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f14648b;
        System.arraycopy(jArr, i11, jArr, i10, this.f14649c - i11);
        this.f14649c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        d(i10);
        long[] jArr = this.f14648b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14649c;
    }
}
