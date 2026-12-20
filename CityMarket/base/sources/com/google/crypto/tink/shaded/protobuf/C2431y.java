package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2431y extends AbstractC2410c<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f21403d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f21404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21405c;

    static {
        int[] iArr = new int[0];
        f21403d = iArr;
        new C2431y(iArr, 0, false);
    }

    public C2431y() {
        this(f21403d, 0, true);
    }

    private C2431y(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f21404b = iArr;
        this.f21405c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21405c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21405c, "Index:", ", Size:"));
        }
        int[] iArr = this.f21404b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[android.support.v4.media.session.c.a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21404b, 0, iArr2, 0, i10);
            System.arraycopy(this.f21404b, i10, iArr2, i10 + 1, this.f21405c - i10);
            this.f21404b = iArr2;
        }
        this.f21404b[i10] = iIntValue;
        this.f21405c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        b();
        Charset charset = C2432z.f21406a;
        collection.getClass();
        if (!(collection instanceof C2431y)) {
            return super.addAll(collection);
        }
        C2431y c2431y = (C2431y) collection;
        int i10 = c2431y.f21405c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21405c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f21404b;
        if (i12 > iArr.length) {
            this.f21404b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2431y.f21404b, 0, this.f21404b, this.f21405c, c2431y.f21405c);
        this.f21405c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i10) {
        b();
        int i11 = this.f21405c;
        int[] iArr = this.f21404b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[android.support.v4.media.session.c.a(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21404b, 0, iArr2, 0, this.f21405c);
            this.f21404b = iArr2;
        }
        int[] iArr3 = this.f21404b;
        int i12 = this.f21405c;
        this.f21405c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f21405c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21405c, "Index:", ", Size:"));
        }
    }

    public final int e(int i10) {
        d(i10);
        return this.f21404b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2431y)) {
            return super.equals(obj);
        }
        C2431y c2431y = (C2431y) obj;
        if (this.f21405c != c2431y.f21405c) {
            return false;
        }
        int[] iArr = c2431y.f21404b;
        for (int i10 = 0; i10 < this.f21405c; i10++) {
            if (this.f21404b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(e(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f21405c; i11++) {
            i10 = (i10 * 31) + this.f21404b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f21405c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21404b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21405c) {
            return new C2431y(i10 == 0 ? f21403d : Arrays.copyOf(this.f21404b, i10), this.f21405c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        int[] iArr = this.f21404b;
        int i11 = iArr[i10];
        int i12 = this.f21405c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f21405c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f21404b;
        System.arraycopy(iArr, i11, iArr, i10, this.f21405c - i11);
        this.f21405c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        d(i10);
        int[] iArr = this.f21404b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21405c;
    }
}
