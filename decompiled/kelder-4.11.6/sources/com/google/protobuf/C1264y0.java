package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1264y0 extends AbstractC1222d implements RandomAccess {

    /* renamed from: V, reason: collision with root package name */
    public static final C1264y0 f8428V = new C1264y0(new Object[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public Object[] f8429T;

    /* renamed from: U, reason: collision with root package name */
    public int f8430U;

    public C1264y0(Object[] objArr, int i5, boolean z2) {
        super(z2);
        this.f8429T = objArr;
        this.f8430U = i5;
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i5 = this.f8430U;
        Object[] objArr = this.f8429T;
        if (i5 == objArr.length) {
            this.f8429T = Arrays.copyOf(objArr, ((i5 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f8429T;
        int i6 = this.f8430U;
        this.f8430U = i6 + 1;
        objArr2[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i5) {
        if (i5 < 0 || i5 >= this.f8430U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f8430U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    @Override // com.google.protobuf.U
    public final U d(int i5) {
        if (i5 >= this.f8430U) {
            return new C1264y0(Arrays.copyOf(this.f8429T, i5), this.f8430U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        b(i5);
        return this.f8429T[i5];
    }

    @Override // com.google.protobuf.AbstractC1222d, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        b(i5);
        Object[] objArr = this.f8429T;
        Object obj = objArr[i5];
        if (i5 < this.f8430U - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f8430U--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        a();
        b(i5);
        Object[] objArr = this.f8429T;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8430U;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        a();
        if (i5 >= 0 && i5 <= (i6 = this.f8430U)) {
            Object[] objArr = this.f8429T;
            if (i6 < objArr.length) {
                System.arraycopy(objArr, i5, objArr, i5 + 1, i6 - i5);
            } else {
                Object[] objArr2 = new Object[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i5);
                System.arraycopy(this.f8429T, i5, objArr2, i5 + 1, this.f8430U - i5);
                this.f8429T = objArr2;
            }
            this.f8429T[i5] = obj;
            this.f8430U++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
        g2.append(this.f8430U);
        throw new IndexOutOfBoundsException(g2.toString());
    }
}
