package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class b0 extends AbstractC0586b implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f10842d;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f10843b;

    /* renamed from: c, reason: collision with root package name */
    public int f10844c;

    static {
        b0 b0Var = new b0(new Object[0], 0);
        f10842d = b0Var;
        b0Var.f10841a = false;
    }

    public b0(Object[] objArr, int i9) {
        this.f10843b = objArr;
        this.f10844c = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final A a(int i9) {
        if (i9 >= this.f10844c) {
            return new b0(Arrays.copyOf(this.f10843b, i9), this.f10844c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        int i9 = this.f10844c;
        Object[] objArr = this.f10843b;
        if (i9 == objArr.length) {
            this.f10843b = Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f10843b;
        int i10 = this.f10844c;
        this.f10844c = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        k(i9);
        return this.f10843b[i9];
    }

    public final void k(int i9) {
        if (i9 < 0 || i9 >= this.f10844c) {
            StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
            k2.append(this.f10844c);
            throw new IndexOutOfBoundsException(k2.toString());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0586b, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        i();
        k(i9);
        Object[] objArr = this.f10843b;
        Object obj = objArr[i9];
        if (i9 < this.f10844c - 1) {
            System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f10844c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        i();
        k(i9);
        Object[] objArr = this.f10843b;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10844c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        i();
        if (i9 >= 0 && i9 <= (i10 = this.f10844c)) {
            Object[] objArr = this.f10843b;
            if (i10 < objArr.length) {
                System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
            } else {
                Object[] objArr2 = new Object[U4.e.e(i10, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i9);
                System.arraycopy(this.f10843b, i9, objArr2, i9 + 1, this.f10844c - i9);
                this.f10843b = objArr2;
            }
            this.f10843b[i9] = obj;
            this.f10844c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
        k2.append(this.f10844c);
        throw new IndexOutOfBoundsException(k2.toString());
    }
}
