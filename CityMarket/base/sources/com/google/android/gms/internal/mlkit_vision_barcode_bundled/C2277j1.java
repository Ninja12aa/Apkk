package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2277j1 extends AbstractC2330u0 implements RandomAccess, InterfaceC2302o1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2277j1 f19252d = new C2277j1(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f19253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19254c;

    public C2277j1() {
        this(new int[10], 0, true);
    }

    private C2277j1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f19253b = iArr;
        this.f19254c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f19254c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19254c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f19253b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f19253b, i10, iArr2, i12, this.f19254c - i10);
            this.f19253b = iArr2;
        }
        this.f19253b[i10] = iIntValue;
        this.f19254c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2312q1.f19299a;
        collection.getClass();
        if (!(collection instanceof C2277j1)) {
            return super.addAll(collection);
        }
        C2277j1 c2277j1 = (C2277j1) collection;
        int i10 = c2277j1.f19254c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f19254c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f19253b;
        if (i12 > iArr.length) {
            this.f19253b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2277j1.f19253b, 0, this.f19253b, this.f19254c, c2277j1.f19254c);
        this.f19254c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i10) {
        e(i10);
        return this.f19253b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        b();
        int i11 = this.f19254c;
        int[] iArr = this.f19253b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f19253b = iArr2;
        }
        int[] iArr3 = this.f19253b;
        int i12 = this.f19254c;
        this.f19254c = i12 + 1;
        iArr3[i12] = i10;
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f19254c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19254c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2277j1)) {
            return super.equals(obj);
        }
        C2277j1 c2277j1 = (C2277j1) obj;
        if (this.f19254c != c2277j1.f19254c) {
            return false;
        }
        int[] iArr = c2277j1.f19253b;
        for (int i10 = 0; i10 < this.f19254c; i10++) {
            if (this.f19253b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Integer.valueOf(this.f19253b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f19254c; i11++) {
            i10 = (i10 * 31) + this.f19253b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f19254c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f19253b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        e(i10);
        int[] iArr = this.f19253b;
        int i11 = iArr[i10];
        int i12 = this.f19254c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f19254c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f19253b;
        System.arraycopy(iArr, i11, iArr, i10, this.f19254c - i11);
        this.f19254c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        e(i10);
        int[] iArr = this.f19253b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19254c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    public final /* bridge */ /* synthetic */ InterfaceC2307p1 u(int i10) {
        if (i10 >= this.f19254c) {
            return new C2277j1(Arrays.copyOf(this.f19253b, i10), this.f19254c, true);
        }
        throw new IllegalArgumentException();
    }
}
