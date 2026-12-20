package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2350y0 extends AbstractC2330u0 implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f19357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19358c;

    static {
        new C2350y0(new boolean[0], 0, false);
    }

    public C2350y0() {
        this(new boolean[10], 0, true);
    }

    private C2350y0(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f19357b = zArr;
        this.f19358c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f19358c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19358c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f19357b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f19357b, i10, zArr2, i12, this.f19358c - i10);
            this.f19357b = zArr2;
        }
        this.f19357b[i10] = zBooleanValue;
        this.f19358c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2312q1.f19299a;
        collection.getClass();
        if (!(collection instanceof C2350y0)) {
            return super.addAll(collection);
        }
        C2350y0 c2350y0 = (C2350y0) collection;
        int i10 = c2350y0.f19358c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f19358c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f19357b;
        if (i12 > zArr.length) {
            this.f19357b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2350y0.f19357b, 0, this.f19357b, this.f19358c, c2350y0.f19358c);
        this.f19358c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(boolean z10) {
        b();
        int i10 = this.f19358c;
        boolean[] zArr = this.f19357b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f19357b = zArr2;
        }
        boolean[] zArr3 = this.f19357b;
        int i11 = this.f19358c;
        this.f19358c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f19358c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19358c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2350y0)) {
            return super.equals(obj);
        }
        C2350y0 c2350y0 = (C2350y0) obj;
        if (this.f19358c != c2350y0.f19358c) {
            return false;
        }
        boolean[] zArr = c2350y0.f19357b;
        for (int i10 = 0; i10 < this.f19358c; i10++) {
            if (this.f19357b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        d(i10);
        return Boolean.valueOf(this.f19357b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f19358c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f19357b[i11];
            Charset charset = C2312q1.f19299a;
            i10 = i12 + (z10 ? 1231 : 1237);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f19358c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f19357b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        d(i10);
        boolean[] zArr = this.f19357b;
        boolean z10 = zArr[i10];
        int i11 = this.f19358c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f19358c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f19357b;
        System.arraycopy(zArr, i11, zArr, i10, this.f19358c - i11);
        this.f19358c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        d(i10);
        boolean[] zArr = this.f19357b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19358c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    public final /* bridge */ /* synthetic */ InterfaceC2307p1 u(int i10) {
        if (i10 >= this.f19358c) {
            return new C2350y0(Arrays.copyOf(this.f19357b, i10), this.f19358c, true);
        }
        throw new IllegalArgumentException();
    }
}
