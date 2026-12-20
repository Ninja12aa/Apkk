package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G1 extends AbstractC1568b1 implements RandomAccess, InterfaceC1958y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f17419d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f17420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17421c;

    static {
        float[] fArr = new float[0];
        f17419d = fArr;
        new G1(fArr, 0, false);
    }

    public G1() {
        this(f17419d, 0, true);
    }

    public G1(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f17420b = fArr;
        this.f17421c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    public final Y1 U0(int i10) {
        if (i10 >= this.f17421c) {
            return new G1(i10 == 0 ? f17419d : Arrays.copyOf(this.f17420b, i10), this.f17421c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f17421c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17421c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f17420b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17420b, 0, fArr2, 0, i10);
            System.arraycopy(this.f17420b, i10, fArr2, i12, this.f17421c - i10);
            this.f17420b = fArr2;
        }
        this.f17420b[i10] = fFloatValue;
        this.f17421c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof G1)) {
            return super.addAll(collection);
        }
        G1 g10 = (G1) collection;
        int i10 = g10.f17421c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f17421c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i10 + i11;
        float[] fArr = this.f17420b;
        int length = fArr.length;
        if (i12 > length) {
            if (i11 == 0) {
                this.f17420b = new float[i12];
            } else {
                this.f17420b = Arrays.copyOf(fArr, Math.max(i12, android.support.v4.media.session.c.a(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(g10.f17420b, 0, this.f17420b, this.f17421c, g10.f17421c);
        this.f17421c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(float f10) {
        b();
        int i10 = this.f17421c;
        int length = this.f17420b.length;
        if (i10 == length) {
            float[] fArr = new float[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17420b, 0, fArr, 0, this.f17421c);
            this.f17420b = fArr;
        }
        float[] fArr2 = this.f17420b;
        int i11 = this.f17421c;
        this.f17421c = i11 + 1;
        fArr2[i11] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        int length = this.f17420b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f17420b = new float[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
        }
        this.f17420b = Arrays.copyOf(this.f17420b, length);
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 >= this.f17421c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17421c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G1)) {
            return super.equals(obj);
        }
        G1 g10 = (G1) obj;
        if (this.f17421c != g10.f17421c) {
            return false;
        }
        float[] fArr = g10.f17420b;
        for (int i10 = 0; i10 < this.f17421c; i10++) {
            if (Float.floatToIntBits(this.f17420b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        e(i10);
        return Float.valueOf(this.f17420b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f17421c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f17420b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f17421c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f17420b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        e(i10);
        float[] fArr = this.f17420b;
        float f10 = fArr[i10];
        int i11 = this.f17421c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f17421c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f17420b;
        System.arraycopy(fArr, i11, fArr, i10, this.f17421c - i11);
        this.f17421c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        e(i10);
        float[] fArr = this.f17420b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17421c;
    }
}
