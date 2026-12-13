package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640x extends AbstractC0615b implements InterfaceC0642z, RandomAccess, InterfaceC0616b0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0640x f11409d = new C0640x(new int[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public int[] f11410b;

    /* renamed from: c, reason: collision with root package name */
    public int f11411c;

    public C0640x(int[] iArr, int i9, boolean z8) {
        super(z8);
        this.f11410b = iArr;
        this.f11411c = i9;
    }

    @Override // com.google.protobuf.C
    public final C a(int i9) {
        if (i9 >= this.f11411c) {
            return new C0640x(Arrays.copyOf(this.f11410b, i9), this.f11411c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        int intValue = ((Integer) obj).intValue();
        i();
        if (i9 < 0 || i9 > (i10 = this.f11411c)) {
            StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
            k2.append(this.f11411c);
            throw new IndexOutOfBoundsException(k2.toString());
        }
        int[] iArr = this.f11410b;
        if (i10 < iArr.length) {
            System.arraycopy(iArr, i9, iArr, i9 + 1, i10 - i9);
        } else {
            int[] iArr2 = new int[U4.e.e(i10, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            System.arraycopy(this.f11410b, i9, iArr2, i9 + 1, this.f11411c - i9);
            this.f11410b = iArr2;
        }
        this.f11410b[i9] = intValue;
        this.f11411c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i();
        Charset charset = D.f11274a;
        collection.getClass();
        if (!(collection instanceof C0640x)) {
            return super.addAll(collection);
        }
        C0640x c0640x = (C0640x) collection;
        int i9 = c0640x.f11411c;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11411c;
        if (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        int[] iArr = this.f11410b;
        if (i11 > iArr.length) {
            this.f11410b = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(c0640x.f11410b, 0, this.f11410b, this.f11411c, c0640x.f11411c);
        this.f11411c = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0640x)) {
            return super.equals(obj);
        }
        C0640x c0640x = (C0640x) obj;
        if (this.f11411c != c0640x.f11411c) {
            return false;
        }
        int[] iArr = c0640x.f11410b;
        for (int i9 = 0; i9 < this.f11411c; i9++) {
            if (this.f11410b[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        v(i9);
        return Integer.valueOf(this.f11410b[i9]);
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f11411c; i10++) {
            i9 = (i9 * 31) + this.f11410b[i10];
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i9 = this.f11411c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f11410b[i10] == intValue) {
                return i10;
            }
        }
        return -1;
    }

    public final void k(int i9) {
        i();
        int i10 = this.f11411c;
        int[] iArr = this.f11410b;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[U4.e.e(i10, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f11410b = iArr2;
        }
        int[] iArr3 = this.f11410b;
        int i11 = this.f11411c;
        this.f11411c = i11 + 1;
        iArr3[i11] = i9;
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        i();
        v(i9);
        int[] iArr = this.f11410b;
        int i10 = iArr[i9];
        if (i9 < this.f11411c - 1) {
            System.arraycopy(iArr, i9 + 1, iArr, i9, (r2 - i9) - 1);
        }
        this.f11411c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        i();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f11410b;
        System.arraycopy(iArr, i10, iArr, i9, this.f11411c - i10);
        this.f11411c -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        int intValue = ((Integer) obj).intValue();
        i();
        v(i9);
        int[] iArr = this.f11410b;
        int i10 = iArr[i9];
        iArr[i9] = intValue;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11411c;
    }

    public final void v(int i9) {
        if (i9 < 0 || i9 >= this.f11411c) {
            StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
            k2.append(this.f11411c);
            throw new IndexOutOfBoundsException(k2.toString());
        }
    }

    @Override // com.google.protobuf.AbstractC0615b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k(((Integer) obj).intValue());
        return true;
    }
}
