package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H2 extends AbstractMap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile G2 f17457d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17456c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f17454a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17455b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f17458e = true;

    public final E2 a(int i10) {
        d();
        if (i10 < this.f17455b) {
            return (E2) this.f17454a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    public final void b(E1 e10, Object obj) {
        g();
        Objects.requireNonNull(e10);
        boolean z10 = this.f17458e;
        int i10 = this.f17455b;
        if (i10 > 0) {
            int iCompareTo = e10.compareTo(((E2) this.f17454a[i10 - 1]).f17372a);
            if (iCompareTo < 0) {
                z10 = false;
            } else if (iCompareTo == 0) {
                ((E2) this.f17454a[this.f17455b - 1]).setValue(obj);
                return;
            }
        }
        c(this.f17455b + 1);
        Object[] objArr = this.f17454a;
        int i11 = this.f17455b;
        this.f17455b = i11 + 1;
        objArr[i11] = new E2(this, e10, obj);
        this.f17458e = z10;
    }

    public final void c(int i10) {
        int length;
        Object[] objArr = this.f17454a;
        if (objArr == null || (length = objArr.length) == 0) {
            this.f17454a = new Object[Math.max(16, i10)];
            return;
        }
        if (i10 > length) {
            if (!this.f17458e) {
                d();
                if (i10 <= this.f17454a.length) {
                    return;
                }
            }
            Object[] objArr2 = this.f17454a;
            int length2 = objArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if ((-2147483639) + i10 > 0) {
                i10 = 2147483639;
            }
            this.f17454a = Arrays.copyOf(objArr2, i10);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.f17455b != 0) {
            this.f17454a = null;
            this.f17455b = 0;
            this.f17458e = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        d();
        return e((E1) obj) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0041 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:8:0x000a, B:10:0x000e, B:14:0x0012, B:16:0x0017, B:18:0x0019, B:19:0x0020, B:21:0x0024, B:23:0x002c, B:25:0x003c, B:27:0x0047, B:26:0x0041, B:29:0x004c, B:30:0x0055, B:31:0x0057), top: B:36:0x000a }] */
    public final void d() {
        int i10;
        if (this.f17456c || this.f17458e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f17458e) {
                    return;
                }
                int i11 = this.f17455b;
                if (i11 <= 1) {
                    return;
                }
                int i12 = 0;
                Arrays.sort(this.f17454a, 0, i11);
                int i13 = 0;
                while (true) {
                    i10 = this.f17455b;
                    if (i12 >= i10) {
                        break;
                    }
                    Object[] objArr = this.f17454a;
                    E2 e10 = (E2) objArr[i12];
                    if (i13 > 0) {
                        int i14 = i13 - 1;
                        if (((E2) objArr[i14]).f17372a.equals(e10.f17372a)) {
                            this.f17454a[i14] = e10;
                        } else {
                            this.f17454a[i13] = e10;
                            i13++;
                        }
                    } else {
                        this.f17454a[i13] = e10;
                        i13++;
                    }
                    i12++;
                }
                if (i13 < i10) {
                    this.f17455b = i13;
                    Object[] objArr2 = this.f17454a;
                    Arrays.fill(objArr2, i13, objArr2.length, (Object) null);
                }
                this.f17458e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int e(E1 e10) {
        int i10 = this.f17455b - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int iCompareTo = ((E2) this.f17454a[i12]).f17372a.compareTo(e10);
            if (iCompareTo < 0) {
                i11 = i12 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        d();
        if (this.f17457d == null) {
            this.f17457d = new G2(this, null);
        }
        return this.f17457d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H2)) {
            return super.equals(obj);
        }
        H2 h10 = (H2) obj;
        d();
        int i10 = this.f17455b;
        h10.d();
        if (i10 != h10.f17455b) {
            return false;
        }
        Object[] objArr = this.f17454a;
        Object[] objArr2 = h10.f17454a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public final void g() {
        if (this.f17456c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        d();
        int iE = e((E1) obj);
        if (iE >= 0) {
            return ((E2) this.f17454a[iE]).f17373b;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        d();
        int i10 = this.f17455b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f17454a[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f17455b == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        b((E1) obj, obj2);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        g();
        if (!(map instanceof H2)) {
            c(map.size() + this.f17455b);
            for (Map.Entry entry : map.entrySet()) {
                b((E1) entry.getKey(), entry.getValue());
            }
            return;
        }
        H2 h10 = (H2) map;
        c(this.f17455b + h10.f17455b);
        int i10 = this.f17455b;
        int i11 = h10.f17455b + i10;
        for (int i12 = i10; i12 < i11; i12++) {
            E2 e10 = (E2) h10.f17454a[i12 - i10];
            b(e10.f17372a, e10.f17373b);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        d();
        int iE = e((E1) obj);
        if (iE < 0) {
            return null;
        }
        Object[] objArr = this.f17454a;
        Object obj2 = ((E2) objArr[iE]).f17373b;
        System.arraycopy(objArr, iE + 1, objArr, iE, (this.f17455b - iE) - 1);
        Object[] objArr2 = this.f17454a;
        int i10 = this.f17455b - 1;
        this.f17455b = i10;
        objArr2[i10] = null;
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        return this.f17455b;
    }
}
