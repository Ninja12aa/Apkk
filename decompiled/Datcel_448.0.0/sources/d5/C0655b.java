package d5;

import J5.B;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r2.AbstractC1192f;

/* renamed from: d5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0655b extends AbstractC0656c {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f11443a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f11444b;

    /* renamed from: c, reason: collision with root package name */
    public final Comparator f11445c;

    public C0655b(Comparator comparator) {
        this.f11443a = new Object[0];
        this.f11444b = new Object[0];
        this.f11445c = comparator;
    }

    public static C0655b C(List list, Map map, Comparator comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i9 = 0;
        for (Object obj : list) {
            objArr[i9] = obj;
            objArr2[i9] = map.get(obj);
            i9++;
        }
        return new C0655b(comparator, objArr, objArr2);
    }

    @Override // d5.AbstractC0656c
    public final AbstractC0656c A(Iterable iterable, Object obj) {
        int D8 = D(obj);
        Object[] objArr = this.f11444b;
        Object[] objArr2 = this.f11443a;
        Comparator comparator = this.f11445c;
        if (D8 != -1) {
            if (objArr2[D8] == obj && objArr[D8] == iterable) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[D8] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[D8] = iterable;
            return new C0655b(comparator, objArr3, objArr4);
        }
        if (objArr2.length > 25) {
            HashMap hashMap = new HashMap(objArr2.length + 1);
            for (int i9 = 0; i9 < objArr2.length; i9++) {
                hashMap.put(objArr2[i9], objArr[i9]);
            }
            hashMap.put(obj, iterable);
            return B.k(new ArrayList(hashMap.keySet()), hashMap, comparator);
        }
        int i10 = 0;
        while (i10 < objArr2.length && comparator.compare(objArr2[i10], obj) < 0) {
            i10++;
        }
        Object[] objArr5 = new Object[objArr2.length + 1];
        System.arraycopy(objArr2, 0, objArr5, 0, i10);
        objArr5[i10] = obj;
        int i11 = i10 + 1;
        System.arraycopy(objArr2, i10, objArr5, i11, (r4 - i10) - 1);
        Object[] objArr6 = new Object[objArr.length + 1];
        System.arraycopy(objArr, 0, objArr6, 0, i10);
        objArr6[i10] = iterable;
        System.arraycopy(objArr, i10, objArr6, i11, (r2 - i10) - 1);
        return new C0655b(comparator, objArr5, objArr6);
    }

    @Override // d5.AbstractC0656c
    public final AbstractC0656c B(Object obj) {
        int D8 = D(obj);
        if (D8 == -1) {
            return this;
        }
        Object[] objArr = this.f11443a;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, D8);
        int i9 = D8 + 1;
        System.arraycopy(objArr, i9, objArr2, D8, length - D8);
        Object[] objArr3 = this.f11444b;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, D8);
        System.arraycopy(objArr3, i9, objArr4, D8, length2 - D8);
        return new C0655b(this.f11445c, objArr2, objArr4);
    }

    public final int D(Object obj) {
        int i9 = 0;
        for (Object obj2 : this.f11443a) {
            if (this.f11445c.compare(obj, obj2) == 0) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    @Override // d5.AbstractC0656c
    public final boolean i(Object obj) {
        return D(obj) != -1;
    }

    @Override // d5.AbstractC0656c
    public final boolean isEmpty() {
        return this.f11443a.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0654a(this, 0, false);
    }

    @Override // d5.AbstractC0656c
    public final Object k(o5.c cVar) {
        int D8 = D(cVar);
        if (D8 != -1) {
            return this.f11444b[D8];
        }
        return null;
    }

    @Override // d5.AbstractC0656c
    public final int size() {
        return this.f11443a.length;
    }

    @Override // d5.AbstractC0656c
    public final Iterator t() {
        return new C0654a(this, this.f11443a.length - 1, true);
    }

    @Override // d5.AbstractC0656c
    public final Comparator v() {
        return this.f11445c;
    }

    @Override // d5.AbstractC0656c
    public final Object w() {
        Object[] objArr = this.f11443a;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // d5.AbstractC0656c
    public final Object x() {
        Object[] objArr = this.f11443a;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // d5.AbstractC0656c
    public final Object y(Object obj) {
        int D8 = D(obj);
        if (D8 == -1) {
            throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
        }
        if (D8 <= 0) {
            return null;
        }
        return this.f11443a[D8 - 1];
    }

    @Override // d5.AbstractC0656c
    public final void z(AbstractC1192f abstractC1192f) {
        int i9 = 0;
        while (true) {
            Object[] objArr = this.f11443a;
            if (i9 >= objArr.length) {
                return;
            }
            abstractC1192f.v(objArr[i9], this.f11444b[i9]);
            i9++;
        }
    }

    public C0655b(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f11443a = objArr;
        this.f11444b = objArr2;
        this.f11445c = comparator;
    }
}
