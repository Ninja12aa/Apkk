package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2413f extends AbstractC2410c<Boolean> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f21277d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f21278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21279c;

    static {
        boolean[] zArr = new boolean[0];
        f21277d = zArr;
        new C2413f(zArr, 0, false);
    }

    public C2413f() {
        this(f21277d, 0, true);
    }

    private C2413f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f21278b = zArr;
        this.f21279c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21279c)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21279c, "Index:", ", Size:"));
        }
        boolean[] zArr = this.f21278b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[android.support.v4.media.session.c.a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21278b, 0, zArr2, 0, i10);
            System.arraycopy(this.f21278b, i10, zArr2, i10 + 1, this.f21279c - i10);
            this.f21278b = zArr2;
        }
        this.f21278b[i10] = zBooleanValue;
        this.f21279c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        b();
        Charset charset = C2432z.f21406a;
        collection.getClass();
        if (!(collection instanceof C2413f)) {
            return super.addAll(collection);
        }
        C2413f c2413f = (C2413f) collection;
        int i10 = c2413f.f21279c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21279c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f21278b;
        if (i12 > zArr.length) {
            this.f21278b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2413f.f21278b, 0, this.f21278b, this.f21279c, c2413f.f21279c);
        this.f21279c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(boolean z10) {
        b();
        int i10 = this.f21279c;
        boolean[] zArr = this.f21278b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[android.support.v4.media.session.c.a(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f21278b, 0, zArr2, 0, this.f21279c);
            this.f21278b = zArr2;
        }
        boolean[] zArr3 = this.f21278b;
        int i11 = this.f21279c;
        this.f21279c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f21279c) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, this.f21279c, "Index:", ", Size:"));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2413f)) {
            return super.equals(obj);
        }
        C2413f c2413f = (C2413f) obj;
        if (this.f21279c != c2413f.f21279c) {
            return false;
        }
        boolean[] zArr = c2413f.f21278b;
        for (int i10 = 0; i10 < this.f21279c; i10++) {
            if (this.f21278b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        d(i10);
        return Boolean.valueOf(this.f21278b[i10]);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f21279c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f21278b[i11];
            Charset charset = C2432z.f21406a;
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
        int i10 = this.f21279c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21278b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2432z.d
    public final C2432z.d m(int i10) {
        if (i10 >= this.f21279c) {
            return new C2413f(i10 == 0 ? f21277d : Arrays.copyOf(this.f21278b, i10), this.f21279c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        d(i10);
        boolean[] zArr = this.f21278b;
        boolean z10 = zArr[i10];
        int i11 = this.f21279c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f21279c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f21278b;
        System.arraycopy(zArr, i11, zArr, i10, this.f21279c - i11);
        this.f21279c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2410c, java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        d(i10);
        boolean[] zArr = this.f21278b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21279c;
    }
}
