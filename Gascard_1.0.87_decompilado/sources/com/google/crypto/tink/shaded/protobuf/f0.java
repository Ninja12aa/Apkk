package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f0 extends AbstractC0874b implements RandomAccess {

    /* renamed from: Q, reason: collision with root package name */
    public static final f0 f7009Q;

    /* renamed from: L, reason: collision with root package name */
    public Object[] f7010L;

    /* renamed from: M, reason: collision with root package name */
    public int f7011M;

    static {
        f0 f0Var = new f0(0, new Object[0]);
        f7009Q = f0Var;
        f0Var.f7000H = false;
    }

    public f0(int i6, Object[] objArr) {
        this.f7010L = objArr;
        this.f7011M = i6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i6 = this.f7011M;
        Object[] objArr = this.f7010L;
        if (i6 == objArr.length) {
            this.f7010L = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f7010L;
        int i7 = this.f7011M;
        this.f7011M = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i6) {
        if (i6 >= 0 && i6 < this.f7011M) {
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("Index:", i6, ", Size:");
        p6.append(this.f7011M);
        throw new IndexOutOfBoundsException(p6.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        e(i6);
        return this.f7010L[i6];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final E o(int i6) {
        if (i6 >= this.f7011M) {
            return new f0(this.f7011M, Arrays.copyOf(this.f7010L, i6));
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0874b, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        e(i6);
        Object[] objArr = this.f7010L;
        Object obj = objArr[i6];
        if (i6 < this.f7011M - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f7011M--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        e(i6);
        Object[] objArr = this.f7010L;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7011M;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f7011M)) {
            Object[] objArr = this.f7010L;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.f7010L, i6, objArr2, i6 + 1, this.f7011M - i6);
                this.f7010L = objArr2;
            }
            this.f7010L[i6] = obj;
            this.f7011M++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("Index:", i6, ", Size:");
        p6.append(this.f7011M);
        throw new IndexOutOfBoundsException(p6.toString());
    }
}
