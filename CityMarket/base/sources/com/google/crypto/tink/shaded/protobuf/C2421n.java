package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2421n extends AbstractC2410c<Double> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f21358d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f21359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21360c;

    static {
        double[] dArr = new double[0];
        f21358d = dArr;
        new C2421n(dArr, 0, false);
    }

    public C2421n() {
        this(f21358d, 0, true);
    }

    private C2421n(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f21359b = dArr;
        this.f21360c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21360c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21360c, "Index:", ", Size:"));
        }
        double[] dArr = this.f21359b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[android.support.v4.media.session.c.a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21359b, 0, dArr2, 0, i10);
            System.arraycopy(this.f21359b, i10, dArr2, i10 + 1, this.f21360c - i10);
            this.f21359b = dArr2;
        }
        this.f21359b[i10] = dDoubleValue;
        this.f21360c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        b();
        Charset charset = C2432z.f21406a;
        collection.getClass();
        if (!(collection instanceof C2421n)) {
            return super.addAll(collection);
        }
        C2421n c2421n = (C2421n) collection;
        int i10 = c2421n.f21360c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21360c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f21359b;
        if (i12 > dArr.length) {
            this.f21359b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2421n.f21359b, 0, this.f21359b, this.f21360c, c2421n.f21360c);
        this.f21360c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(double d10) {
        b();
        int i10 = this.f21360c;
        double[] dArr = this.f21359b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[android.support.v4.media.session.c.a(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21359b, 0, dArr2, 0, this.f21360c);
            this.f21359b = dArr2;
        }
        double[] dArr3 = this.f21359b;
        int i11 = this.f21360c;
        this.f21360c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f21360c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21360c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2421n)) {
            return super.equals(obj);
        }
        C2421n c2421n = (C2421n) obj;
        if (this.f21360c != c2421n.f21360c) {
            return false;
        }
        double[] dArr = c2421n.f21359b;
        for (int i10 = 0; i10 < this.f21360c; i10++) {
            if (Double.doubleToLongBits(this.f21359b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Double.valueOf(this.f21359b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f21360c; i10++) {
            iB = (iB * 31) + C2432z.b(Double.doubleToLongBits(this.f21359b[i10]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f21360c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21359b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21360c) {
            return new C2421n(i10 == 0 ? f21358d : Arrays.copyOf(this.f21359b, i10), this.f21360c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        double[] dArr = this.f21359b;
        double d10 = dArr[i10];
        int i11 = this.f21360c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f21360c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f21359b;
        System.arraycopy(dArr, i11, dArr, i10, this.f21360c - i11);
        this.f21360c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        d(i10);
        double[] dArr = this.f21359b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21360c;
    }
}
