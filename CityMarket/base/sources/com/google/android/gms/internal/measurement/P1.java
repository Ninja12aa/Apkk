package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P1 extends AbstractC1568b1 implements RandomAccess, T1, InterfaceC1958y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f17627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final P1 f17628e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17630c;

    static {
        int[] iArr = new int[0];
        f17627d = iArr;
        f17628e = new P1(iArr, 0, false);
    }

    public P1() {
        this(f17627d, 0, true);
    }

    private P1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f17629b = iArr;
        this.f17630c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f17630c)) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17630c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f17629b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17629b, 0, iArr2, 0, i10);
            System.arraycopy(this.f17629b, i10, iArr2, i12, this.f17630c - i10);
            this.f17629b = iArr2;
        }
        this.f17629b[i10] = iIntValue;
        this.f17630c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof P1)) {
            return super.addAll(collection);
        }
        P1 p10 = (P1) collection;
        int i10 = p10.f17630c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f17630c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i10 + i11;
        int[] iArr = this.f17629b;
        int length = iArr.length;
        if (i12 > length) {
            if (i11 == 0) {
                this.f17629b = new int[i12];
            } else {
                this.f17629b = Arrays.copyOf(iArr, Math.max(i12, android.support.v4.media.session.c.a(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(p10.f17629b, 0, this.f17629b, this.f17630c, p10.f17630c);
        this.f17630c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.Y1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final P1 U0(int i10) {
        if (i10 >= this.f17630c) {
            return new P1(i10 == 0 ? f17627d : Arrays.copyOf(this.f17629b, i10), this.f17630c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        g(i10);
        return this.f17629b[i10];
    }

    public final void e(int i10) {
        b();
        int i11 = this.f17630c;
        int length = this.f17629b.length;
        if (i11 == length) {
            int[] iArr = new int[android.support.v4.media.session.c.a(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17629b, 0, iArr, 0, this.f17630c);
            this.f17629b = iArr;
        }
        int[] iArr2 = this.f17629b;
        int i12 = this.f17630c;
        this.f17630c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P1)) {
            return super.equals(obj);
        }
        P1 p10 = (P1) obj;
        if (this.f17630c != p10.f17630c) {
            return false;
        }
        int[] iArr = p10.f17629b;
        for (int i10 = 0; i10 < this.f17630c; i10++) {
            if (this.f17629b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        int length = this.f17629b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f17629b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
        }
        this.f17629b = Arrays.copyOf(this.f17629b, length);
    }

    public final void g(int i10) {
        if (i10 < 0 || i10 >= this.f17630c) {
            throw new IndexOutOfBoundsException(C1602d1.a(this.f17630c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        g(i10);
        return Integer.valueOf(this.f17629b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f17630c; i11++) {
            i10 = (i10 * 31) + this.f17629b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f17630c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f17629b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        g(i10);
        int[] iArr = this.f17629b;
        int i11 = iArr[i10];
        int i12 = this.f17630c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f17630c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f17629b;
        System.arraycopy(iArr, i11, iArr, i10, this.f17630c - i11);
        this.f17630c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1568b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        g(i10);
        int[] iArr = this.f17629b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17630c;
    }
}
