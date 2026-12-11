package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1253t extends AbstractC1222d implements L, RandomAccess, InterfaceC1260w0 {

    /* renamed from: V, reason: collision with root package name */
    public static final C1253t f8415V = new C1253t(new double[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public double[] f8416T;

    /* renamed from: U, reason: collision with root package name */
    public int f8417U;

    public C1253t(double[] dArr, int i5, boolean z2) {
        super(z2);
        this.f8416T = dArr;
        this.f8417U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        double doubleValue = ((Double) obj).doubleValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f8417U)) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8417U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
        double[] dArr = this.f8416T;
        if (i6 < dArr.length) {
            System.arraycopy(dArr, i5, dArr, i5 + 1, i6 - i5);
        } else {
            double[] dArr2 = new double[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i5);
            System.arraycopy(this.f8416T, i5, dArr2, i5 + 1, this.f8417U - i5);
            this.f8416T = dArr2;
        }
        this.f8416T[i5] = doubleValue;
        this.f8417U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = V.f8300a;
        collection.getClass();
        if (!(collection instanceof C1253t)) {
            return super.addAll(collection);
        }
        C1253t c1253t = (C1253t) collection;
        int i5 = c1253t.f8417U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8417U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        double[] dArr = this.f8416T;
        if (i7 > dArr.length) {
            this.f8416T = Arrays.copyOf(dArr, i7);
        }
        System.arraycopy(c1253t.f8416T, 0, this.f8416T, this.f8417U, c1253t.f8417U);
        this.f8417U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(double d4) {
        a();
        int i5 = this.f8417U;
        double[] dArr = this.f8416T;
        if (i5 == dArr.length) {
            double[] dArr2 = new double[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i5);
            this.f8416T = dArr2;
        }
        double[] dArr3 = this.f8416T;
        int i6 = this.f8417U;
        this.f8417U = i6 + 1;
        dArr3[i6] = d4;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f8417U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8417U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8417U) {
            return new C1253t(Arrays.copyOf(this.f8416T, i5), this.f8417U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1253t)) {
            return super.equals(obj);
        }
        C1253t c1253t = (C1253t) obj;
        if (this.f8417U != c1253t.f8417U) {
            return false;
        }
        double[] dArr = c1253t.f8416T;
        for (int i5 = 0; i5 < this.f8417U; i5++) {
            if (Double.doubleToLongBits(this.f8416T[i5]) != Double.doubleToLongBits(dArr[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        c(i5);
        return Double.valueOf(this.f8416T[i5]);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f8417U; i6++) {
            i5 = (i5 * 31) + V.b(Double.doubleToLongBits(this.f8416T[i6]));
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i5 = this.f8417U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f8416T[i6] == doubleValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        c(i5);
        double[] dArr = this.f8416T;
        double d4 = dArr[i5];
        if (i5 < this.f8417U - 1) {
            System.arraycopy(dArr, i5 + 1, dArr, i5, (r3 - i5) - 1);
        }
        this.f8417U--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d4);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f8416T;
        System.arraycopy(dArr, i6, dArr, i5, this.f8417U - i6);
        this.f8417U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        a();
        c(i5);
        double[] dArr = this.f8416T;
        double d4 = dArr[i5];
        dArr[i5] = doubleValue;
        return Double.valueOf(d4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8417U;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Double) obj).doubleValue());
        return true;
    }
}
