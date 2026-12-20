package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1460w extends AbstractC1441c<Float> implements RandomAccess, b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f14832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14833c;

    static {
        new C1460w(new float[0], 0, false);
    }

    public C1460w() {
        this(new float[10], 0, true);
    }

    private C1460w(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f14832b = fArr;
        this.f14833c = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f14833c)) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14833c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        float[] fArr = this.f14832b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[C1443e.i(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f14832b, i10, fArr2, i10 + 1, this.f14833c - i10);
            this.f14832b = fArr2;
        }
        this.f14832b[i10] = fFloatValue;
        this.f14833c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        b();
        Charset charset = C1463z.f14837a;
        collection.getClass();
        if (!(collection instanceof C1460w)) {
            return super.addAll(collection);
        }
        C1460w c1460w = (C1460w) collection;
        int i10 = c1460w.f14833c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14833c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f14832b;
        if (i12 > fArr.length) {
            this.f14832b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c1460w.f14832b, 0, this.f14832b, this.f14833c, c1460w.f14833c);
        this.f14833c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(float f10) {
        b();
        int i10 = this.f14833c;
        float[] fArr = this.f14832b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[C1443e.i(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f14832b = fArr2;
        }
        float[] fArr3 = this.f14832b;
        int i11 = this.f14833c;
        this.f14833c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f14833c) {
            StringBuilder sbK = E.z.k(i10, "Index:", ", Size:");
            sbK.append(this.f14833c);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1460w)) {
            return super.equals(obj);
        }
        C1460w c1460w = (C1460w) obj;
        if (this.f14833c != c1460w.f14833c) {
            return false;
        }
        float[] fArr = c1460w.f14832b;
        for (int i10 = 0; i10 < this.f14833c; i10++) {
            if (Float.floatToIntBits(this.f14832b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Float.valueOf(this.f14832b[i10]);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f14833c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f14832b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f14833c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f14832b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.C1463z.d
    public final C1463z.d m(int i10) {
        if (i10 >= this.f14833c) {
            return new C1460w(Arrays.copyOf(this.f14832b, i10), this.f14833c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        float[] fArr = this.f14832b;
        float f10 = fArr[i10];
        int i11 = this.f14833c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f14833c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f14832b;
        System.arraycopy(fArr, i11, fArr, i10, this.f14833c - i11);
        this.f14833c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1441c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        d(i10);
        float[] fArr = this.f14832b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14833c;
    }
}
