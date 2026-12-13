package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class V extends AbstractC0366b implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final V f8912d = new V(new Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public Object[] f8913b;

    /* renamed from: c, reason: collision with root package name */
    public int f8914c;

    public V(Object[] objArr, int i9, boolean z8) {
        this.f8931a = z8;
        this.f8913b = objArr;
        this.f8914c = i9;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        int i9 = this.f8914c;
        Object[] objArr = this.f8913b;
        if (i9 == objArr.length) {
            this.f8913b = Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f8913b;
        int i10 = this.f8914c;
        this.f8914c = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        k(i9);
        return this.f8913b[i9];
    }

    public final void k(int i9) {
        if (i9 < 0 || i9 >= this.f8914c) {
            StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
            k2.append(this.f8914c);
            throw new IndexOutOfBoundsException(k2.toString());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0366b, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        i();
        k(i9);
        Object[] objArr = this.f8913b;
        Object obj = objArr[i9];
        if (i9 < this.f8914c - 1) {
            System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f8914c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        i();
        k(i9);
        Object[] objArr = this.f8913b;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8914c;
    }

    public final V v(int i9) {
        if (i9 >= this.f8914c) {
            return new V(Arrays.copyOf(this.f8913b, i9), this.f8914c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        i();
        if (i9 >= 0 && i9 <= (i10 = this.f8914c)) {
            Object[] objArr = this.f8913b;
            if (i10 < objArr.length) {
                System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
            } else {
                Object[] objArr2 = new Object[U4.e.e(i10, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i9);
                System.arraycopy(this.f8913b, i9, objArr2, i9 + 1, this.f8914c - i9);
                this.f8913b = objArr2;
            }
            this.f8913b[i9] = obj;
            this.f8914c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder k2 = U4.e.k("Index:", i9, ", Size:");
        k2.append(this.f8914c);
        throw new IndexOutOfBoundsException(k2.toString());
    }
}
