package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0801i0 extends B implements RandomAccess {

    /* renamed from: Q, reason: collision with root package name */
    public static final C0801i0 f6624Q = new C0801i0(new Object[0], 0, false);

    /* renamed from: L, reason: collision with root package name */
    public Object[] f6625L;

    /* renamed from: M, reason: collision with root package name */
    public int f6626M;

    public C0801i0(Object[] objArr, int i6, boolean z3) {
        super(z3);
        this.f6625L = objArr;
        this.f6626M = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f6626M)) {
            Object[] objArr = this.f6625L;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.f6625L, i6, objArr2, i6 + 1, this.f6626M - i6);
                this.f6625L = objArr2;
            }
            this.f6625L[i6] = obj;
            this.f6626M++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6626M, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.auth.M
    public final /* bridge */ /* synthetic */ M b(int i6) {
        if (i6 >= this.f6626M) {
            return new C0801i0(Arrays.copyOf(this.f6625L, i6), this.f6626M, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(int i6) {
        if (i6 >= 0 && i6 < this.f6626M) {
        } else {
            throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, this.f6626M, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        e(i6);
        return this.f6625L[i6];
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        e(i6);
        Object[] objArr = this.f6625L;
        Object obj = objArr[i6];
        if (i6 < this.f6626M - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f6626M--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        e(i6);
        Object[] objArr = this.f6625L;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6626M;
    }

    @Override // com.google.android.gms.internal.auth.B, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i6 = this.f6626M;
        Object[] objArr = this.f6625L;
        if (i6 == objArr.length) {
            this.f6625L = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6625L;
        int i7 = this.f6626M;
        this.f6626M = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
