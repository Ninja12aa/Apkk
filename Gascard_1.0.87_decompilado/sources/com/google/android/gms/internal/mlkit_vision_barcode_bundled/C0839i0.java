package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839i0 extends K implements RandomAccess, InterfaceC0847m0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final C0839i0 f6840Q = new C0839i0(new int[0], 0, false);

    /* renamed from: L, reason: collision with root package name */
    public int[] f6841L;

    /* renamed from: M, reason: collision with root package name */
    public int f6842M;

    public C0839i0(int[] iArr, int i6, boolean z3) {
        super(z3);
        this.f6841L = iArr;
        this.f6842M = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f6842M)) {
            int i8 = i6 + 1;
            int[] iArr = this.f6841L;
            if (i7 < iArr.length) {
                System.arraycopy(iArr, i6, iArr, i8, i7 - i6);
            } else {
                int[] iArr2 = new int[((i7 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i6);
                System.arraycopy(this.f6841L, i6, iArr2, i8, this.f6842M - i6);
                this.f6841L = iArr2;
            }
            this.f6841L[i6] = intValue;
            this.f6842M++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6842M, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = AbstractC0851o0.f6879a;
        collection.getClass();
        if (!(collection instanceof C0839i0)) {
            return super.addAll(collection);
        }
        C0839i0 c0839i0 = (C0839i0) collection;
        int i6 = c0839i0.f6842M;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f6842M;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f6841L;
            if (i8 > iArr.length) {
                this.f6841L = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(c0839i0.f6841L, 0, this.f6841L, this.f6842M, c0839i0.f6842M);
            this.f6842M = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0
    public final /* bridge */ /* synthetic */ InterfaceC0849n0 b(int i6) {
        if (i6 >= this.f6842M) {
            return new C0839i0(Arrays.copyOf(this.f6841L, i6), this.f6842M, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final int e(int i6) {
        g(i6);
        return this.f6841L[i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0839i0)) {
            return super.equals(obj);
        }
        C0839i0 c0839i0 = (C0839i0) obj;
        if (this.f6842M != c0839i0.f6842M) {
            return false;
        }
        int[] iArr = c0839i0.f6841L;
        for (int i6 = 0; i6 < this.f6842M; i6++) {
            if (this.f6841L[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        d();
        int i7 = this.f6842M;
        int[] iArr = this.f6841L;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f6841L = iArr2;
        }
        int[] iArr3 = this.f6841L;
        int i8 = this.f6842M;
        this.f6842M = i8 + 1;
        iArr3[i8] = i6;
    }

    public final void g(int i6) {
        if (i6 >= 0 && i6 < this.f6842M) {
        } else {
            throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6842M, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        g(i6);
        return Integer.valueOf(this.f6841L[i6]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f6842M; i7++) {
            i6 = (i6 * 31) + this.f6841L[i7];
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f6842M;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f6841L[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        d();
        g(i6);
        int[] iArr = this.f6841L;
        int i7 = iArr[i6];
        if (i6 < this.f6842M - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (r2 - i6) - 1);
        }
        this.f6842M--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        d();
        if (i7 >= i6) {
            int[] iArr = this.f6841L;
            System.arraycopy(iArr, i7, iArr, i6, this.f6842M - i7);
            this.f6842M -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        d();
        g(i6);
        int[] iArr = this.f6841L;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6842M;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
