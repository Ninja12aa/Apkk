package u5;

import G5.i;
import O2.AbstractC0253j8;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1817c implements Map, Serializable, H5.d {

    /* renamed from: g0, reason: collision with root package name */
    public static final C1817c f13624g0;

    /* renamed from: H, reason: collision with root package name */
    public Object[] f13625H;

    /* renamed from: L, reason: collision with root package name */
    public Object[] f13626L;

    /* renamed from: M, reason: collision with root package name */
    public int[] f13627M;

    /* renamed from: Q, reason: collision with root package name */
    public int[] f13628Q;

    /* renamed from: X, reason: collision with root package name */
    public int f13629X;

    /* renamed from: Y, reason: collision with root package name */
    public int f13630Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f13631Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f13632a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f13633b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1818d f13634c0;

    /* renamed from: d0, reason: collision with root package name */
    public C1819e f13635d0;

    /* renamed from: e0, reason: collision with root package name */
    public C1818d f13636e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f13637f0;

    static {
        C1817c c1817c = new C1817c(0);
        c1817c.f13637f0 = true;
        f13624g0 = c1817c;
    }

    public C1817c(int i6) {
        if (i6 >= 0) {
            Object[] objArr = new Object[i6];
            int[] iArr = new int[i6];
            int highestOneBit = Integer.highestOneBit((i6 < 1 ? 1 : i6) * 3);
            this.f13625H = objArr;
            this.f13626L = null;
            this.f13627M = iArr;
            this.f13628Q = new int[highestOneBit];
            this.f13629X = 2;
            this.f13630Y = 0;
            this.f13631Z = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, u5.f] */
    private final Object writeReplace() {
        if (this.f13637f0) {
            ?? obj = new Object();
            obj.f13641H = this;
            return obj;
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int i6 = i(obj);
            int i7 = this.f13629X * 2;
            int length = this.f13628Q.length / 2;
            if (i7 > length) {
                i7 = length;
            }
            int i8 = 0;
            while (true) {
                int[] iArr = this.f13628Q;
                int i9 = iArr[i6];
                if (i9 <= 0) {
                    int i10 = this.f13630Y;
                    Object[] objArr = this.f13625H;
                    if (i10 >= objArr.length) {
                        f(1);
                    } else {
                        int i11 = i10 + 1;
                        this.f13630Y = i11;
                        objArr[i10] = obj;
                        this.f13627M[i10] = i6;
                        iArr[i6] = i11;
                        this.f13633b0++;
                        this.f13632a0++;
                        if (i8 > this.f13629X) {
                            this.f13629X = i8;
                        }
                        return i10;
                    }
                } else {
                    if (i.a(this.f13625H[i9 - 1], obj)) {
                        return -i9;
                    }
                    i8++;
                    if (i8 > i7) {
                        j(this.f13628Q.length * 2);
                        break;
                    }
                    int i12 = i6 - 1;
                    if (i6 == 0) {
                        i6 = this.f13628Q.length - 1;
                    } else {
                        i6 = i12;
                    }
                }
            }
        }
    }

    public final void b() {
        if (!this.f13637f0) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(boolean z3) {
        int i6;
        Object[] objArr = this.f13626L;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i6 = this.f13630Y;
            if (i7 >= i6) {
                break;
            }
            int[] iArr = this.f13627M;
            int i9 = iArr[i7];
            if (i9 >= 0) {
                Object[] objArr2 = this.f13625H;
                objArr2[i8] = objArr2[i7];
                if (objArr != null) {
                    objArr[i8] = objArr[i7];
                }
                if (z3) {
                    iArr[i8] = i9;
                    this.f13628Q[i9] = i8 + 1;
                }
                i8++;
            }
            i7++;
        }
        AbstractC0253j8.a(this.f13625H, i8, i6);
        if (objArr != null) {
            AbstractC0253j8.a(objArr, i8, this.f13630Y);
        }
        this.f13630Y = i8;
    }

    @Override // java.util.Map
    public final void clear() {
        b();
        int i6 = this.f13630Y - 1;
        if (i6 >= 0) {
            int i7 = 0;
            while (true) {
                int[] iArr = this.f13627M;
                int i8 = iArr[i7];
                if (i8 >= 0) {
                    this.f13628Q[i8] = 0;
                    iArr[i7] = -1;
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        AbstractC0253j8.a(this.f13625H, 0, this.f13630Y);
        Object[] objArr = this.f13626L;
        if (objArr != null) {
            AbstractC0253j8.a(objArr, 0, this.f13630Y);
        }
        this.f13633b0 = 0;
        this.f13630Y = 0;
        this.f13632a0++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean d(Collection collection) {
        i.f("m", collection);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!e((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean e(Map.Entry entry) {
        i.f("entry", entry);
        int g6 = g(entry.getKey());
        if (g6 < 0) {
            return false;
        }
        Object[] objArr = this.f13626L;
        i.c(objArr);
        return i.a(objArr[g6], entry.getValue());
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1818d c1818d = this.f13636e0;
        if (c1818d == null) {
            C1818d c1818d2 = new C1818d(this, 0);
            this.f13636e0 = c1818d2;
            return c1818d2;
        }
        return c1818d;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f13633b0 != map.size() || !d(map.entrySet())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void f(int i6) {
        Object[] objArr;
        Object[] objArr2 = this.f13625H;
        int length = objArr2.length;
        int i7 = this.f13630Y;
        int i8 = length - i7;
        int i9 = i7 - this.f13633b0;
        int i10 = 1;
        if (i8 < i6 && i8 + i9 >= i6 && i9 >= objArr2.length / 4) {
            c(true);
            return;
        }
        int i11 = i7 + i6;
        if (i11 >= 0) {
            if (i11 > objArr2.length) {
                int length2 = objArr2.length;
                int i12 = length2 + (length2 >> 1);
                if (i12 - i11 < 0) {
                    i12 = i11;
                }
                if (i12 - 2147483639 > 0) {
                    if (i11 > 2147483639) {
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i12 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i12);
                i.e("copyOf(...)", copyOf);
                this.f13625H = copyOf;
                Object[] objArr3 = this.f13626L;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i12);
                    i.e("copyOf(...)", objArr);
                } else {
                    objArr = null;
                }
                this.f13626L = objArr;
                int[] copyOf2 = Arrays.copyOf(this.f13627M, i12);
                i.e("copyOf(...)", copyOf2);
                this.f13627M = copyOf2;
                if (i12 >= 1) {
                    i10 = i12;
                }
                int highestOneBit = Integer.highestOneBit(i10 * 3);
                if (highestOneBit > this.f13628Q.length) {
                    j(highestOneBit);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    public final int g(Object obj) {
        int i6 = i(obj);
        int i7 = this.f13629X;
        while (true) {
            int i8 = this.f13628Q[i6];
            if (i8 == 0) {
                return -1;
            }
            if (i8 > 0) {
                int i9 = i8 - 1;
                if (i.a(this.f13625H[i9], obj)) {
                    return i9;
                }
            }
            i7--;
            if (i7 < 0) {
                return -1;
            }
            int i10 = i6 - 1;
            if (i6 == 0) {
                i6 = this.f13628Q.length - 1;
            } else {
                i6 = i10;
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int g6 = g(obj);
        if (g6 < 0) {
            return null;
        }
        Object[] objArr = this.f13626L;
        i.c(objArr);
        return objArr[g6];
    }

    public final int h(Object obj) {
        int i6 = this.f13630Y;
        while (true) {
            i6--;
            if (i6 < 0) {
                return -1;
            }
            if (this.f13627M[i6] >= 0) {
                Object[] objArr = this.f13626L;
                i.c(objArr);
                if (i.a(objArr[i6], obj)) {
                    return i6;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i6;
        int i7;
        C1815a c1815a = new C1815a(this, 0);
        int i8 = 0;
        while (c1815a.hasNext()) {
            int i9 = c1815a.f12097H;
            C1817c c1817c = (C1817c) c1815a.f12100Q;
            if (i9 < c1817c.f13630Y) {
                c1815a.f12097H = i9 + 1;
                c1815a.f12098L = i9;
                Object obj = c1817c.f13625H[i9];
                if (obj != null) {
                    i6 = obj.hashCode();
                } else {
                    i6 = 0;
                }
                Object[] objArr = c1817c.f13626L;
                i.c(objArr);
                Object obj2 = objArr[c1815a.f12098L];
                if (obj2 != null) {
                    i7 = obj2.hashCode();
                } else {
                    i7 = 0;
                }
                c1815a.e();
                i8 += i6 ^ i7;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i8;
    }

    public final int i(Object obj) {
        int i6;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        return (i6 * (-1640531527)) >>> this.f13631Z;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.f13633b0 == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f13627M[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i6) {
        this.f13632a0++;
        int i7 = 0;
        if (this.f13630Y > this.f13633b0) {
            c(false);
        }
        this.f13628Q = new int[i6];
        this.f13631Z = Integer.numberOfLeadingZeros(i6) + 1;
        while (i7 < this.f13630Y) {
            int i8 = i7 + 1;
            int i9 = i(this.f13625H[i7]);
            int i10 = this.f13629X;
            while (true) {
                int[] iArr = this.f13628Q;
                if (iArr[i9] == 0) {
                    break;
                }
                i10--;
                if (i10 >= 0) {
                    int i11 = i9 - 1;
                    if (i9 == 0) {
                        i9 = iArr.length - 1;
                    } else {
                        i9 = i11;
                    }
                } else {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i6) {
        Object[] objArr = this.f13625H;
        i.f("<this>", objArr);
        objArr[i6] = null;
        Object[] objArr2 = this.f13626L;
        if (objArr2 != null) {
            objArr2[i6] = null;
        }
        int i7 = this.f13627M[i6];
        int i8 = this.f13629X * 2;
        int length = this.f13628Q.length / 2;
        if (i8 > length) {
            i8 = length;
        }
        int i9 = i8;
        int i10 = 0;
        int i11 = i7;
        while (true) {
            int i12 = i7 - 1;
            if (i7 == 0) {
                i7 = this.f13628Q.length - 1;
            } else {
                i7 = i12;
            }
            i10++;
            if (i10 > this.f13629X) {
                this.f13628Q[i11] = 0;
                break;
            }
            int[] iArr = this.f13628Q;
            int i13 = iArr[i7];
            if (i13 == 0) {
                iArr[i11] = 0;
                break;
            }
            if (i13 < 0) {
                iArr[i11] = -1;
            } else {
                int i14 = i13 - 1;
                int i15 = i(this.f13625H[i14]) - i7;
                int[] iArr2 = this.f13628Q;
                if ((i15 & (iArr2.length - 1)) >= i10) {
                    iArr2[i11] = i13;
                    this.f13627M[i14] = i11;
                }
                i9--;
                if (i9 >= 0) {
                    this.f13628Q[i11] = -1;
                    break;
                }
            }
            i11 = i7;
            i10 = 0;
            i9--;
            if (i9 >= 0) {
            }
        }
        this.f13627M[i6] = -1;
        this.f13633b0--;
        this.f13632a0++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1818d c1818d = this.f13634c0;
        if (c1818d == null) {
            C1818d c1818d2 = new C1818d(this, 1);
            this.f13634c0 = c1818d2;
            return c1818d2;
        }
        return c1818d;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b();
        int a6 = a(obj);
        Object[] objArr = this.f13626L;
        if (objArr == null) {
            int length = this.f13625H.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.f13626L = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        if (a6 < 0) {
            int i6 = (-a6) - 1;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        objArr[a6] = obj2;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        i.f("from", map);
        b();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            f(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a6 = a(entry.getKey());
                Object[] objArr = this.f13626L;
                if (objArr == null) {
                    int length = this.f13625H.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.f13626L = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                }
                if (a6 >= 0) {
                    objArr[a6] = entry.getValue();
                } else {
                    int i6 = (-a6) - 1;
                    if (!i.a(entry.getValue(), objArr[i6])) {
                        objArr[i6] = entry.getValue();
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b();
        int g6 = g(obj);
        if (g6 < 0) {
            return null;
        }
        Object[] objArr = this.f13626L;
        i.c(objArr);
        Object obj2 = objArr[g6];
        k(g6);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f13633b0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f13633b0 * 3) + 2);
        sb.append("{");
        int i6 = 0;
        C1815a c1815a = new C1815a(this, 0);
        while (c1815a.hasNext()) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i7 = c1815a.f12097H;
            C1817c c1817c = (C1817c) c1815a.f12100Q;
            if (i7 < c1817c.f13630Y) {
                c1815a.f12097H = i7 + 1;
                c1815a.f12098L = i7;
                Object obj = c1817c.f13625H[i7];
                if (obj == c1817c) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = c1817c.f13626L;
                i.c(objArr);
                Object obj2 = objArr[c1815a.f12098L];
                if (obj2 == c1817c) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                c1815a.e();
                i6++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        i.e("toString(...)", sb2);
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        C1819e c1819e = this.f13635d0;
        if (c1819e == null) {
            C1819e c1819e2 = new C1819e(this);
            this.f13635d0 = c1819e2;
            return c1819e2;
        }
        return c1819e;
    }
}
