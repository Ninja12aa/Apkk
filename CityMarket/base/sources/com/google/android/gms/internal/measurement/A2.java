package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C1443e;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A2<E> extends AbstractC1568b1<E> implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f17268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final A2 f17269e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f17270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17271c;

    static {
        Object[] objArr = new Object[0];
        f17268d = objArr;
        f17269e = new A2(objArr, 0, false);
    }

    public A2() {
        this(f17268d, 0, true);
    }

    private A2(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f17270b = objArr;
        this.f17271c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    public final /* bridge */ /* synthetic */ Y1 U0(int i10) {
        if (i10 >= this.f17271c) {
            return new A2(i10 == 0 ? f17268d : Arrays.copyOf(this.f17270b, i10), this.f17271c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f17271c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17271c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f17270b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[C1443e.i(length, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f17270b, i10, objArr2, i12, this.f17271c - i10);
            this.f17270b = objArr2;
        }
        this.f17270b[i10] = obj;
        this.f17271c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i10 = this.f17271c;
        Object[] objArr = this.f17270b;
        int length = objArr.length;
        if (i10 == length) {
            this.f17270b = Arrays.copyOf(objArr, ((length * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f17270b;
        int i11 = this.f17271c;
        this.f17271c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i10) {
        if (i10 < 0 || i10 >= this.f17271c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17271c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f17271c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof A2)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f17270b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        A2 a10 = (A2) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f17270b[i12].equals(a10.f17270b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        c(i10);
        return (E) this.f17270b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f17271c;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f17270b[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        c(i10);
        Object[] objArr = this.f17270b;
        Object obj = objArr[i10];
        int i11 = this.f17271c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f17271c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        b();
        c(i10);
        Object[] objArr = this.f17270b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17271c;
    }
}
