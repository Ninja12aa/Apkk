package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1444f extends AbstractC1441c<Boolean> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f14709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14710c;

    static {
        new C1444f(new boolean[0], 0, false);
    }

    public C1444f() {
        this(new boolean[10], 0, true);
    }

    private C1444f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f14709b = zArr;
        this.f14710c = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f14710c)) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14710c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        boolean[] zArr = this.f14709b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f14709b, i10, zArr2, i10 + 1, this.f14710c - i10);
            this.f14709b = zArr2;
        }
        this.f14709b[i10] = zBooleanValue;
        this.f14710c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        b();
        Charset charset = C1463z.f14837a;
        collection.getClass();
        if (!(collection instanceof C1444f)) {
            return super.addAll(collection);
        }
        C1444f c1444f = (C1444f) collection;
        int i10 = c1444f.f14710c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14710c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f14709b;
        if (i12 > zArr.length) {
            this.f14709b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c1444f.f14709b, 0, this.f14709b, this.f14710c, c1444f.f14710c);
        this.f14710c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(boolean z10) {
        b();
        int i10 = this.f14710c;
        boolean[] zArr = this.f14709b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f14709b = zArr2;
        }
        boolean[] zArr3 = this.f14709b;
        int i11 = this.f14710c;
        this.f14710c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f14710c) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14710c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1444f)) {
            return super.equals(obj);
        }
        C1444f c1444f = (C1444f) obj;
        if (this.f14710c != c1444f.f14710c) {
            return false;
        }
        boolean[] zArr = c1444f.f14709b;
        for (int i10 = 0; i10 < this.f14710c; i10++) {
            if (this.f14709b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Boolean.valueOf(this.f14709b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f14710c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f14709b[i11];
            Charset charset = C1463z.f14837a;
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
        int i10 = this.f14710c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f14709b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.d
    public final C1463z.d m(int i10) {
        if (i10 >= this.f14710c) {
            return new C1444f(Arrays.copyOf(this.f14709b, i10), this.f14710c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        boolean[] zArr = this.f14709b;
        boolean z10 = zArr[i10];
        int i11 = this.f14710c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f14710c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f14709b;
        System.arraycopy(zArr, i11, zArr, i10, this.f14710c - i11);
        this.f14710c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        d(i10);
        boolean[] zArr = this.f14709b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14710c;
    }
}
