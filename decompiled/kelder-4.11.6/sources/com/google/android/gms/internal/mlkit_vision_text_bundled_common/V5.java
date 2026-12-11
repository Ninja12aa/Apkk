package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class V5 extends AbstractC1040c5 implements RandomAccess {

    /* renamed from: V, reason: collision with root package name */
    public static final V5 f7786V = new V5(new Object[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public Object[] f7787T;

    /* renamed from: U, reason: collision with root package name */
    public int f7788U;

    public V5(Object[] objArr, int i5, boolean z2) {
        super(z2);
        this.f7787T = objArr;
        this.f7788U = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f7788U)) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7788U, "Index:", ", Size:"));
        }
        int i7 = i5 + 1;
        Object[] objArr = this.f7787T;
        if (i6 < objArr.length) {
            System.arraycopy(objArr, i5, objArr, i7, i6 - i5);
        } else {
            Object[] objArr2 = new Object[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i5);
            System.arraycopy(this.f7787T, i5, objArr2, i7, this.f7788U - i5);
            this.f7787T = objArr2;
        }
        this.f7787T[i5] = obj;
        this.f7788U++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i5) {
        if (i5 < 0 || i5 >= this.f7788U) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, this.f7788U, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5
    public final /* bridge */ /* synthetic */ E5 g(int i5) {
        if (i5 >= this.f7788U) {
            return new V5(Arrays.copyOf(this.f7787T, i5), this.f7788U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        b(i5);
        return this.f7787T[i5];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        b(i5);
        Object[] objArr = this.f7787T;
        Object obj = objArr[i5];
        if (i5 < this.f7788U - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f7788U--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        a();
        b(i5);
        Object[] objArr = this.f7787T;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7788U;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i5 = this.f7788U;
        Object[] objArr = this.f7787T;
        if (i5 == objArr.length) {
            this.f7787T = Arrays.copyOf(objArr, ((i5 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f7787T;
        int i6 = this.f7788U;
        this.f7788U = i6 + 1;
        objArr2[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
