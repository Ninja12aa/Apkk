package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a0 extends AbstractC0679b implements RandomAccess {

    /* renamed from: Q, reason: collision with root package name */
    public static final a0 f5876Q = new a0(new Object[0], 0, false);

    /* renamed from: L, reason: collision with root package name */
    public Object[] f5877L;

    /* renamed from: M, reason: collision with root package name */
    public int f5878M;

    public a0(Object[] objArr, int i6, boolean z3) {
        this.f5879H = z3;
        this.f5877L = objArr;
        this.f5878M = i6;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i6 = this.f5878M;
        Object[] objArr = this.f5877L;
        if (i6 == objArr.length) {
            this.f5877L = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f5877L;
        int i7 = this.f5878M;
        this.f5878M = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i6) {
        if (i6 >= 0 && i6 < this.f5878M) {
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("Index:", i6, ", Size:");
        p6.append(this.f5878M);
        throw new IndexOutOfBoundsException(p6.toString());
    }

    public final a0 f(int i6) {
        if (i6 >= this.f5878M) {
            return new a0(Arrays.copyOf(this.f5877L, i6), this.f5878M, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        e(i6);
        return this.f5877L[i6];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0679b, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        d();
        e(i6);
        Object[] objArr = this.f5877L;
        Object obj = objArr[i6];
        if (i6 < this.f5878M - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f5878M--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        d();
        e(i6);
        Object[] objArr = this.f5877L;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5878M;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        d();
        if (i6 >= 0 && i6 <= (i7 = this.f5878M)) {
            Object[] objArr = this.f5877L;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.f5877L, i6, objArr2, i6 + 1, this.f5878M - i6);
                this.f5877L = objArr2;
            }
            this.f5877L[i6] = obj;
            this.f5878M++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("Index:", i6, ", Size:");
        p6.append(this.f5878M);
        throw new IndexOutOfBoundsException(p6.toString());
    }
}
