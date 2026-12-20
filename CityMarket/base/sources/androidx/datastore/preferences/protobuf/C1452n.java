package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1452n extends AbstractC1441c<Double> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f14786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14787c;

    static {
        new C1452n(new double[0], 0, false);
    }

    public C1452n() {
        this(new double[10], 0, true);
    }

    private C1452n(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f14786b = dArr;
        this.f14787c = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f14787c)) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14787c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        double[] dArr = this.f14786b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f14786b, i10, dArr2, i10 + 1, this.f14787c - i10);
            this.f14786b = dArr2;
        }
        this.f14786b[i10] = dDoubleValue;
        this.f14787c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        b();
        Charset charset = C1463z.f14837a;
        collection.getClass();
        if (!(collection instanceof C1452n)) {
            return super.addAll(collection);
        }
        C1452n c1452n = (C1452n) collection;
        int i10 = c1452n.f14787c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14787c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f14786b;
        if (i12 > dArr.length) {
            this.f14786b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c1452n.f14786b, 0, this.f14786b, this.f14787c, c1452n.f14787c);
        this.f14787c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(double d10) {
        b();
        int i10 = this.f14787c;
        double[] dArr = this.f14786b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f14786b = dArr2;
        }
        double[] dArr3 = this.f14786b;
        int i11 = this.f14787c;
        this.f14787c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f14787c) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14787c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1452n)) {
            return super.equals(obj);
        }
        C1452n c1452n = (C1452n) obj;
        if (this.f14787c != c1452n.f14787c) {
            return false;
        }
        double[] dArr = c1452n.f14786b;
        for (int i10 = 0; i10 < this.f14787c; i10++) {
            if (Double.doubleToLongBits(this.f14786b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Double.valueOf(this.f14786b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i10 = 0; i10 < this.f14787c; i10++) {
            iB = (iB * 31) + C1463z.b(Double.doubleToLongBits(this.f14786b[i10]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f14787c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f14786b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.d
    public final C1463z.d m(int i10) {
        if (i10 >= this.f14787c) {
            return new C1452n(Arrays.copyOf(this.f14786b, i10), this.f14787c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        double[] dArr = this.f14786b;
        double d10 = dArr[i10];
        int i11 = this.f14787c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f14787c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f14786b;
        System.arraycopy(dArr, i11, dArr, i10, this.f14787c - i11);
        this.f14787c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        d(i10);
        double[] dArr = this.f14786b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14787c;
    }
}
