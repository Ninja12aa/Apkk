package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E0 extends K implements RandomAccess {

    /* renamed from: Q, reason: collision with root package name */
    public static final E0 f6714Q = new E0(new Object[0], 0, false);

    /* renamed from: L, reason: collision with root package name */
    public Object[] f6715L;

    /* renamed from: M, reason: collision with root package name */
    public int f6716M;

    public E0(Object[] objArr, int i6, boolean z3) {
        super(z3);
        this.f6715L = objArr;
        this.f6716M = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f6716M)) {
            int i8 = i6 + 1;
            Object[] objArr = this.f6715L;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i8, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.f6715L, i6, objArr2, i8, this.f6716M - i6);
                this.f6715L = objArr2;
            }
            this.f6715L[i6] = obj;
            this.f6716M++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6716M, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0
    public final /* bridge */ /* synthetic */ InterfaceC0849n0 b(int i6) {
        if (i6 >= this.f6716M) {
            return new E0(Arrays.copyOf(this.f6715L, i6), this.f6716M, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(int i6) {
        if (i6 >= 0 && i6 < this.f6716M) {
        } else {
            throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6716M, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        e(i6);
        return this.f6715L[i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        e(i6);
        Object[] objArr = this.f6715L;
        Object obj = objArr[i6];
        if (i6 < this.f6716M - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f6716M--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        e(i6);
        Object[] objArr = this.f6715L;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6716M;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i6 = this.f6716M;
        Object[] objArr = this.f6715L;
        if (i6 == objArr.length) {
            this.f6715L = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6715L;
        int i7 = this.f6716M;
        this.f6716M = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
