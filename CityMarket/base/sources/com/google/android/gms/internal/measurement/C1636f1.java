package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1636f1 extends AbstractC1568b1 implements RandomAccess, InterfaceC1958y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f17997d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f17998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17999c;

    static {
        boolean[] zArr = new boolean[0];
        f17997d = zArr;
        new C1636f1(zArr, 0, false);
    }

    public C1636f1() {
        this(f17997d, 0, true);
    }

    private C1636f1(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f17998b = zArr;
        this.f17999c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    public final Y1 U0(int i10) {
        if (i10 >= this.f17999c) {
            return new C1636f1(i10 == 0 ? f17997d : Arrays.copyOf(this.f17998b, i10), this.f17999c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f17999c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17999c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f17998b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17998b, 0, zArr2, 0, i10);
            System.arraycopy(this.f17998b, i10, zArr2, i12, this.f17999c - i10);
            this.f17998b = zArr2;
        }
        this.f17998b[i10] = zBooleanValue;
        this.f17999c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof C1636f1)) {
            return super.addAll(collection);
        }
        C1636f1 c1636f1 = (C1636f1) collection;
        int i10 = c1636f1.f17999c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f17999c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i10 + i11;
        boolean[] zArr = this.f17998b;
        int length = zArr.length;
        if (i12 > length) {
            if (i11 == 0) {
                this.f17998b = new boolean[i12];
            } else {
                this.f17998b = Arrays.copyOf(zArr, Math.max(i12, android.support.v4.media.session.c.a(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(c1636f1.f17998b, 0, this.f17998b, this.f17999c, c1636f1.f17999c);
        this.f17999c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(boolean z10) {
        b();
        int i10 = this.f17999c;
        int length = this.f17998b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17998b, 0, zArr, 0, this.f17999c);
            this.f17998b = zArr;
        }
        boolean[] zArr2 = this.f17998b;
        int i11 = this.f17999c;
        this.f17999c = i11 + 1;
        zArr2[i11] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= this.f17999c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17999c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1636f1)) {
            return super.equals(obj);
        }
        C1636f1 c1636f1 = (C1636f1) obj;
        if (this.f17999c != c1636f1.f17999c) {
            return false;
        }
        boolean[] zArr = c1636f1.f17998b;
        for (int i10 = 0; i10 < this.f17999c; i10++) {
            if (this.f17998b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        d(i10);
        return Boolean.valueOf(this.f17998b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f17999c; i11++) {
            int i12 = i10 * 31;
            boolean z10 = this.f17998b[i11];
            byte[] bArr = W1.f17788a;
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
        int i10 = this.f17999c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f17998b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        d(i10);
        boolean[] zArr = this.f17998b;
        boolean z10 = zArr[i10];
        int i11 = this.f17999c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f17999c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f17998b;
        System.arraycopy(zArr, i11, zArr, i10, this.f17999c - i11);
        this.f17999c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        d(i10);
        boolean[] zArr = this.f17998b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17999c;
    }
}
