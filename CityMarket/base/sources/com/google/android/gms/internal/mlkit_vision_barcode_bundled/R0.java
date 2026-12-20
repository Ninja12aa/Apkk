package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.datastore.preferences.protobuf.C1443e;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R0 extends AbstractC2330u0 implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f19178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19179c;

    static {
        new R0(new double[0], 0, false);
    }

    public R0() {
        this(new double[10], 0, true);
    }

    private R0(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f19178b = dArr;
        this.f19179c = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f19179c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19179c, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f19178b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f19178b, i10, dArr2, i12, this.f19179c - i10);
            this.f19178b = dArr2;
        }
        this.f19178b[i10] = dDoubleValue;
        this.f19179c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2312q1.f19299a;
        collection.getClass();
        if (!(collection instanceof R0)) {
            return super.addAll(collection);
        }
        R0 r10 = (R0) collection;
        int i10 = r10.f19179c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f19179c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f19178b;
        if (i12 > dArr.length) {
            this.f19178b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(r10.f19178b, 0, this.f19178b, this.f19179c, r10.f19179c);
        this.f19179c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(double d10) {
        b();
        int i10 = this.f19179c;
        double[] dArr = this.f19178b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f19178b = dArr2;
        }
        double[] dArr3 = this.f19178b;
        int i11 = this.f19179c;
        this.f19179c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f19179c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f19179c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R0)) {
            return super.equals(obj);
        }
        R0 r10 = (R0) obj;
        if (this.f19179c != r10.f19179c) {
            return false;
        }
        double[] dArr = r10.f19178b;
        for (int i10 = 0; i10 < this.f19179c; i10++) {
            if (Double.doubleToLongBits(this.f19178b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        d(i10);
        return Double.valueOf(this.f19178b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f19179c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f19178b[i11]);
            Charset charset = C2312q1.f19299a;
            i10 = (i10 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f19179c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f19178b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        d(i10);
        double[] dArr = this.f19178b;
        double d10 = dArr[i10];
        int i11 = this.f19179c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f19179c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f19178b;
        System.arraycopy(dArr, i11, dArr, i10, this.f19179c - i11);
        this.f19179c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        d(i10);
        double[] dArr = this.f19178b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19179c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1
    public final /* bridge */ /* synthetic */ InterfaceC2307p1 u(int i10) {
        if (i10 >= this.f19179c) {
            return new R0(Arrays.copyOf(this.f19178b, i10), this.f19179c, true);
        }
        throw new IllegalArgumentException();
    }
}
