package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class B extends AbstractC1222d implements P, RandomAccess, InterfaceC1260w0 {

    /* renamed from: V, reason: collision with root package name */
    public static final B f8244V = new B(new float[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public float[] f8245T;

    /* renamed from: U, reason: collision with root package name */
    public int f8246U;

    public B(float[] fArr, int i5, boolean z2) {
        super(z2);
        this.f8245T = fArr;
        this.f8246U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f8246U)) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8246U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
        float[] fArr = this.f8245T;
        if (i6 < fArr.length) {
            System.arraycopy(fArr, i5, fArr, i5 + 1, i6 - i5);
        } else {
            float[] fArr2 = new float[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.f8245T, i5, fArr2, i5 + 1, this.f8246U - i5);
            this.f8245T = fArr2;
        }
        this.f8245T[i5] = floatValue;
        this.f8246U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = V.f8300a;
        collection.getClass();
        if (!(collection instanceof B)) {
            return super.addAll(collection);
        }
        B b2 = (B) collection;
        int i5 = b2.f8246U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8246U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        float[] fArr = this.f8245T;
        if (i7 > fArr.length) {
            this.f8245T = Arrays.copyOf(fArr, i7);
        }
        System.arraycopy(b2.f8245T, 0, this.f8245T, this.f8246U, b2.f8246U);
        this.f8246U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(float f6) {
        a();
        int i5 = this.f8246U;
        float[] fArr = this.f8245T;
        if (i5 == fArr.length) {
            float[] fArr2 = new float[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            this.f8245T = fArr2;
        }
        float[] fArr3 = this.f8245T;
        int i6 = this.f8246U;
        this.f8246U = i6 + 1;
        fArr3[i6] = f6;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f8246U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8246U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8246U) {
            return new B(Arrays.copyOf(this.f8245T, i5), this.f8246U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return super.equals(obj);
        }
        B b2 = (B) obj;
        if (this.f8246U != b2.f8246U) {
            return false;
        }
        float[] fArr = b2.f8245T;
        for (int i5 = 0; i5 < this.f8246U; i5++) {
            if (Float.floatToIntBits(this.f8245T[i5]) != Float.floatToIntBits(fArr[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        c(i5);
        return Float.valueOf(this.f8245T[i5]);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f8246U; i6++) {
            i5 = (i5 * 31) + Float.floatToIntBits(this.f8245T[i6]);
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i5 = this.f8246U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f8245T[i6] == floatValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        c(i5);
        float[] fArr = this.f8245T;
        float f6 = fArr[i5];
        if (i5 < this.f8246U - 1) {
            System.arraycopy(fArr, i5 + 1, fArr, i5, (r2 - i5) - 1);
        }
        this.f8246U--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f8245T;
        System.arraycopy(fArr, i6, fArr, i5, this.f8246U - i6);
        this.f8246U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        a();
        c(i5);
        float[] fArr = this.f8245T;
        float f6 = fArr[i5];
        fArr[i5] = floatValue;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8246U;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Float) obj).floatValue());
        return true;
    }
}
