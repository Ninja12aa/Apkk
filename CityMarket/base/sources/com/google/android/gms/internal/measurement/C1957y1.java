package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1957y1 extends AbstractC1568b1 implements RandomAccess, InterfaceC1958y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f18485d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f18486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18487c;

    static {
        double[] dArr = new double[0];
        f18485d = dArr;
        new C1957y1(dArr, 0, false);
    }

    public C1957y1() {
        this(f18485d, 0, true);
    }

    private C1957y1(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f18486b = dArr;
        this.f18487c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    public final Y1 U0(int i10) {
        if (i10 >= this.f18487c) {
            return new C1957y1(i10 == 0 ? f18485d : Arrays.copyOf(this.f18486b, i10), this.f18487c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f18487c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f18487c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f18486b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18486b, 0, dArr2, 0, i10);
            System.arraycopy(this.f18486b, i10, dArr2, i12, this.f18487c - i10);
            this.f18486b = dArr2;
        }
        this.f18486b[i10] = dDoubleValue;
        this.f18487c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof C1957y1)) {
            return super.addAll(collection);
        }
        C1957y1 c1957y1 = (C1957y1) collection;
        int i10 = c1957y1.f18487c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18487c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i10 + i11;
        double[] dArr = this.f18486b;
        int length = dArr.length;
        if (i12 > length) {
            if (i11 == 0) {
                this.f18486b = new double[i12];
            } else {
                this.f18486b = Arrays.copyOf(dArr, Math.max(i12, android.support.v4.media.session.c.a(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(c1957y1.f18486b, 0, this.f18486b, this.f18487c, c1957y1.f18487c);
        this.f18487c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(double d10) {
        b();
        int i10 = this.f18487c;
        int length = this.f18486b.length;
        if (i10 == length) {
            double[] dArr = new double[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18486b, 0, dArr, 0, this.f18487c);
            this.f18486b = dArr;
        }
        double[] dArr2 = this.f18486b;
        int i11 = this.f18487c;
        this.f18487c = i11 + 1;
        dArr2[i11] = d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        int length = this.f18486b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f18486b = new double[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
        }
        this.f18486b = Arrays.copyOf(this.f18486b, length);
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f18487c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f18487c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1957y1)) {
            return super.equals(obj);
        }
        C1957y1 c1957y1 = (C1957y1) obj;
        if (this.f18487c != c1957y1.f18487c) {
            return false;
        }
        double[] dArr = c1957y1.f18486b;
        for (int i10 = 0; i10 < this.f18487c; i10++) {
            if (Double.doubleToLongBits(this.f18486b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Double.valueOf(this.f18486b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f18487c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f18486b[i11]);
            byte[] bArr = W1.f17788a;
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
        int i10 = this.f18487c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f18486b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        e(i10);
        double[] dArr = this.f18486b;
        double d10 = dArr[i10];
        int i11 = this.f18487c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f18487c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f18486b;
        System.arraycopy(dArr, i11, dArr, i10, this.f18487c - i11);
        this.f18487c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        e(i10);
        double[] dArr = this.f18486b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18487c;
    }
}
