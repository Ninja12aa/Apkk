package y7;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class u extends AbstractC1547c implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f17867a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17868b;

    /* renamed from: c, reason: collision with root package name */
    public int f17869c;

    /* renamed from: d, reason: collision with root package name */
    public int f17870d;

    public u(Object[] objArr, int i9) {
        this.f17867a = objArr;
        if (i9 < 0) {
            throw new IllegalArgumentException(h.e.i(i9, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i9 <= objArr.length) {
            this.f17868b = objArr.length;
            this.f17870d = i9;
        } else {
            StringBuilder k2 = U4.e.k("ring buffer filled size: ", i9, " cannot be larger than the buffer size: ");
            k2.append(objArr.length);
            throw new IllegalArgumentException(k2.toString().toString());
        }
    }

    @Override // java.util.List
    public final Object get(int i9) {
        int v9 = v();
        if (i9 < 0 || i9 >= v9) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, v9, ", size: "));
        }
        return this.f17867a[(this.f17869c + i9) % this.f17868b];
    }

    @Override // y7.AbstractC1547c, java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new t(this);
    }

    @Override // y7.AbstractC1547c, java.util.List, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[v()]);
    }

    @Override // y7.AbstractC1547c
    public final int v() {
        return this.f17870d;
    }

    public final void w() {
        if (20 > this.f17870d) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 20, size = " + this.f17870d).toString());
        }
        int i9 = this.f17869c;
        int i10 = this.f17868b;
        int i11 = (i9 + 20) % i10;
        Object[] objArr = this.f17867a;
        if (i9 > i11) {
            f.D(objArr, i9, i10);
            f.D(objArr, 0, i11);
        } else {
            f.D(objArr, i9, i11);
        }
        this.f17869c = i11;
        this.f17870d -= 20;
    }

    @Override // y7.AbstractC1547c, java.util.List, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.k.f(array, "array");
        int length = array.length;
        int i9 = this.f17870d;
        if (length < i9) {
            array = Arrays.copyOf(array, i9);
            kotlin.jvm.internal.k.e(array, "copyOf(...)");
        }
        int i10 = this.f17870d;
        int i11 = this.f17869c;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            objArr = this.f17867a;
            if (i13 >= i10 || i11 >= this.f17868b) {
                break;
            }
            array[i13] = objArr[i11];
            i13++;
            i11++;
        }
        while (i13 < i10) {
            array[i13] = objArr[i12];
            i13++;
            i12++;
        }
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }
}
