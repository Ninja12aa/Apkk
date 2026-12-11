package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1226f extends AbstractC1222d implements K, RandomAccess, InterfaceC1260w0 {

    /* renamed from: V, reason: collision with root package name */
    public static final C1226f f8342V = new C1226f(new boolean[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public boolean[] f8343T;

    /* renamed from: U, reason: collision with root package name */
    public int f8344U;

    public C1226f(boolean[] zArr, int i5, boolean z2) {
        super(z2);
        this.f8343T = zArr;
        this.f8344U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f8344U)) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8344U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
        boolean[] zArr = this.f8343T;
        if (i6 < zArr.length) {
            System.arraycopy(zArr, i5, zArr, i5 + 1, i6 - i5);
        } else {
            boolean[] zArr2 = new boolean[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i5);
            System.arraycopy(this.f8343T, i5, zArr2, i5 + 1, this.f8344U - i5);
            this.f8343T = zArr2;
        }
        this.f8343T[i5] = booleanValue;
        this.f8344U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = V.f8300a;
        collection.getClass();
        if (!(collection instanceof C1226f)) {
            return super.addAll(collection);
        }
        C1226f c1226f = (C1226f) collection;
        int i5 = c1226f.f8344U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8344U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        boolean[] zArr = this.f8343T;
        if (i7 > zArr.length) {
            this.f8343T = Arrays.copyOf(zArr, i7);
        }
        System.arraycopy(c1226f.f8343T, 0, this.f8343T, this.f8344U, c1226f.f8344U);
        this.f8344U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(boolean z2) {
        a();
        int i5 = this.f8344U;
        boolean[] zArr = this.f8343T;
        if (i5 == zArr.length) {
            boolean[] zArr2 = new boolean[android.support.v4.media.session.a.f(i5, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i5);
            this.f8343T = zArr2;
        }
        boolean[] zArr3 = this.f8343T;
        int i6 = this.f8344U;
        this.f8344U = i6 + 1;
        zArr3[i6] = z2;
    }

    public final void c(int i5) {
        if (i5 < 0 || i5 >= this.f8344U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8344U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8344U) {
            return new C1226f(Arrays.copyOf(this.f8343T, i5), this.f8344U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1226f)) {
            return super.equals(obj);
        }
        C1226f c1226f = (C1226f) obj;
        if (this.f8344U != c1226f.f8344U) {
            return false;
        }
        boolean[] zArr = c1226f.f8343T;
        for (int i5 = 0; i5 < this.f8344U; i5++) {
            if (this.f8343T[i5] != zArr[i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        c(i5);
        return Boolean.valueOf(this.f8343T[i5]);
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f8344U; i6++) {
            int i7 = i5 * 31;
            boolean z2 = this.f8343T[i6];
            Charset charset = V.f8300a;
            i5 = i7 + (z2 ? 1231 : 1237);
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i5 = this.f8344U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f8343T[i6] == booleanValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        c(i5);
        boolean[] zArr = this.f8343T;
        boolean z2 = zArr[i5];
        if (i5 < this.f8344U - 1) {
            System.arraycopy(zArr, i5 + 1, zArr, i5, (r2 - i5) - 1);
        }
        this.f8344U--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f8343T;
        System.arraycopy(zArr, i6, zArr, i5, this.f8344U - i6);
        this.f8344U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        c(i5);
        boolean[] zArr = this.f8343T;
        boolean z2 = zArr[i5];
        zArr[i5] = booleanValue;
        return Boolean.valueOf(z2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8344U;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Boolean) obj).booleanValue());
        return true;
    }
}
