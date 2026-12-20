package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1 extends AbstractC2330u0 implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f19132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19133c;

    static {
        new C1(new long[0], 0, false);
    }

    public C1() {
        this(new long[10], 0, true);
    }

    private C1(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f19132b = jArr;
        this.f19133c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f19133c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19133c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f19132b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f19132b, i10, jArr2, i12, this.f19133c - i10);
            this.f19132b = jArr2;
        }
        this.f19132b[i10] = jLongValue;
        this.f19133c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2312q1.f19299a;
        collection.getClass();
        if (!(collection instanceof C1)) {
            return super.addAll(collection);
        }
        C1 c10 = (C1) collection;
        int i10 = c10.f19133c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f19133c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f19132b;
        if (i12 > jArr.length) {
            this.f19132b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c10.f19132b, 0, this.f19132b, this.f19133c, c10.f19133c);
        this.f19133c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long c(int i10) {
        e(i10);
        return this.f19132b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(long j10) {
        b();
        int i10 = this.f19133c;
        long[] jArr = this.f19132b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f19132b = jArr2;
        }
        long[] jArr3 = this.f19132b;
        int i11 = this.f19133c;
        this.f19133c = i11 + 1;
        jArr3[i11] = j10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f19133c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19133c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1)) {
            return super.equals(obj);
        }
        C1 c10 = (C1) obj;
        if (this.f19133c != c10.f19133c) {
            return false;
        }
        long[] jArr = c10.f19132b;
        for (int i10 = 0; i10 < this.f19133c; i10++) {
            if (this.f19132b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Long.valueOf(this.f19132b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f19133c; i11++) {
            long j10 = this.f19132b[i11];
            Charset charset = C2312q1.f19299a;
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
        int i10 = this.f19133c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f19132b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        e(i10);
        long[] jArr = this.f19132b;
        long j10 = jArr[i10];
        int i11 = this.f19133c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f19133c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f19132b;
        System.arraycopy(jArr, i11, jArr, i10, this.f19133c - i11);
        this.f19133c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        e(i10);
        long[] jArr = this.f19132b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19133c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    public final /* bridge */ /* synthetic */ InterfaceC2307p1 u(int i10) {
        if (i10 >= this.f19133c) {
            return new C1(Arrays.copyOf(this.f19132b, i10), this.f19133c, true);
        }
        throw new IllegalArgumentException();
    }
}
