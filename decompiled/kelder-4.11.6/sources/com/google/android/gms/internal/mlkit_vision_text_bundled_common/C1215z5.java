package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.z5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1215z5 extends AbstractC1040c5 implements RandomAccess, C5 {

    /* renamed from: V, reason: collision with root package name */
    public static final C1215z5 f7965V = new C1215z5(new int[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public int[] f7966T;

    /* renamed from: U, reason: collision with root package name */
    public int f7967U;

    public C1215z5(int[] iArr, int i5, boolean z2) {
        super(z2);
        this.f7966T = iArr;
        this.f7967U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i5 < 0 || i5 > (i6 = this.f7967U)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7967U, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        int[] iArr = this.f7966T;
        if (i6 < iArr.length) {
            System.arraycopy(iArr, i5, iArr, i7, i6 - i5);
        } else {
            int[] iArr2 = new int[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i5);
            System.arraycopy(this.f7966T, i5, iArr2, i7, this.f7967U - i5);
            this.f7966T = iArr2;
        }
        this.f7966T[i5] = intValue;
        this.f7967U++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = F5.f7706a;
        collection.getClass();
        if (!(collection instanceof C1215z5)) {
            return super.addAll(collection);
        }
        C1215z5 c1215z5 = (C1215z5) collection;
        int i5 = c1215z5.f7967U;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f7967U;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f7966T;
        if (i7 > iArr.length) {
            this.f7966T = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(c1215z5.f7966T, 0, this.f7966T, this.f7967U, c1215z5.f7967U);
        this.f7967U = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int b(int i5) {
        f(i5);
        return this.f7966T[i5];
    }

    public final void c(int i5) {
        a();
        int i6 = this.f7967U;
        int[] iArr = this.f7966T;
        if (i6 == iArr.length) {
            int[] iArr2 = new int[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.f7966T = iArr2;
        }
        int[] iArr3 = this.f7966T;
        int i7 = this.f7967U;
        this.f7967U = i7 + 1;
        iArr3[i7] = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1215z5)) {
            return super.equals(obj);
        }
        C1215z5 c1215z5 = (C1215z5) obj;
        if (this.f7967U != c1215z5.f7967U) {
            return false;
        }
        int[] iArr = c1215z5.f7966T;
        for (int i5 = 0; i5 < this.f7967U; i5++) {
            if (this.f7966T[i5] != iArr[i5]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i5) {
        if (i5 < 0 || i5 >= this.f7967U) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7967U, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5
    public final /* bridge */ /* synthetic */ E5 g(int i5) {
        if (i5 >= this.f7967U) {
            return new C1215z5(Arrays.copyOf(this.f7966T, i5), this.f7967U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        f(i5);
        return Integer.valueOf(this.f7966T[i5]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f7967U; i6++) {
            i5 = (i5 * 31) + this.f7966T[i6];
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f7967U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f7966T[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        a();
        f(i5);
        int[] iArr = this.f7966T;
        int i6 = iArr[i5];
        if (i5 < this.f7967U - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (r2 - i5) - 1);
        }
        this.f7967U--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f7966T;
        System.arraycopy(iArr, i6, iArr, i5, this.f7967U - i6);
        this.f7967U -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        a();
        f(i5);
        int[] iArr = this.f7966T;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7967U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
