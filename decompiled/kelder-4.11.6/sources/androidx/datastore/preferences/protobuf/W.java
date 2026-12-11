package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class W extends AbstractC0619b implements RandomAccess {

    /* renamed from: V, reason: collision with root package name */
    public static final W f5694V = new W(new Object[0], 0, false);

    /* renamed from: T, reason: collision with root package name */
    public Object[] f5695T;

    /* renamed from: U, reason: collision with root package name */
    public int f5696U;

    public W(Object[] objArr, int i5, boolean z2) {
        this.f5710S = z2;
        this.f5695T = objArr;
        this.f5696U = i5;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i5 = this.f5696U;
        Object[] objArr = this.f5695T;
        if (i5 == objArr.length) {
            this.f5695T = Arrays.copyOf(objArr, ((i5 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f5695T;
        int i6 = this.f5696U;
        this.f5696U = i6 + 1;
        objArr2[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i5) {
        if (i5 < 0 || i5 >= this.f5696U) {
            StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
            g2.append(this.f5696U);
            throw new IndexOutOfBoundsException(g2.toString());
        }
    }

    public final W c(int i5) {
        if (i5 >= this.f5696U) {
            return new W(Arrays.copyOf(this.f5695T, i5), this.f5696U, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        b(i5);
        return this.f5695T[i5];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0619b, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        a();
        b(i5);
        Object[] objArr = this.f5695T;
        Object obj = objArr[i5];
        if (i5 < this.f5696U - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f5696U--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        a();
        b(i5);
        Object[] objArr = this.f5695T;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5696U;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        a();
        if (i5 >= 0 && i5 <= (i6 = this.f5696U)) {
            Object[] objArr = this.f5695T;
            if (i6 < objArr.length) {
                System.arraycopy(objArr, i5, objArr, i5 + 1, i6 - i5);
            } else {
                Object[] objArr2 = new Object[android.support.v4.media.session.a.f(i6, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i5);
                System.arraycopy(this.f5695T, i5, objArr2, i5 + 1, this.f5696U - i5);
                this.f5695T = objArr2;
            }
            this.f5695T[i5] = obj;
            this.f5696U++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder g2 = AbstractC1781v.g(i5, "Index:", ", Size:");
        g2.append(this.f5696U);
        throw new IndexOutOfBoundsException(g2.toString());
    }
}
