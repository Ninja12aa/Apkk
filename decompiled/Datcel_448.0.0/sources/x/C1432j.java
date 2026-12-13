package x;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import y.AbstractC1503a;

/* renamed from: x.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1432j {

    /* renamed from: a, reason: collision with root package name */
    public int[] f17362a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f17363b;

    /* renamed from: c, reason: collision with root package name */
    public int f17364c;

    public C1432j(int i9) {
        this.f17362a = i9 == 0 ? AbstractC1503a.f17667a : new int[i9];
        this.f17363b = i9 == 0 ? AbstractC1503a.f17668b : new Object[i9 << 1];
    }

    public final int a(Object obj) {
        int i9 = this.f17364c * 2;
        Object[] objArr = this.f17363b;
        if (obj == null) {
            for (int i10 = 1; i10 < i9; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i9; i11 += 2) {
            if (obj.equals(objArr[i11])) {
                return i11 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i9) {
        int i10 = this.f17364c;
        int[] iArr = this.f17362a;
        if (iArr.length < i9) {
            int[] copyOf = Arrays.copyOf(iArr, i9);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17362a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17363b, i9 * 2);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17363b = copyOf2;
        }
        if (this.f17364c != i10) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i9, Object obj) {
        int i10 = this.f17364c;
        if (i10 == 0) {
            return -1;
        }
        int a2 = AbstractC1503a.a(i10, i9, this.f17362a);
        if (a2 < 0 || kotlin.jvm.internal.k.a(obj, this.f17363b[a2 << 1])) {
            return a2;
        }
        int i11 = a2 + 1;
        while (i11 < i10 && this.f17362a[i11] == i9) {
            if (kotlin.jvm.internal.k.a(obj, this.f17363b[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a2 - 1; i12 >= 0 && this.f17362a[i12] == i9; i12--) {
            if (kotlin.jvm.internal.k.a(obj, this.f17363b[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    public final void clear() {
        if (this.f17364c > 0) {
            this.f17362a = AbstractC1503a.f17667a;
            this.f17363b = AbstractC1503a.f17668b;
            this.f17364c = 0;
        }
        if (this.f17364c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i9 = this.f17364c;
        if (i9 == 0) {
            return -1;
        }
        int a2 = AbstractC1503a.a(i9, 0, this.f17362a);
        if (a2 < 0 || this.f17363b[a2 << 1] == null) {
            return a2;
        }
        int i10 = a2 + 1;
        while (i10 < i9 && this.f17362a[i10] == 0) {
            if (this.f17363b[i10 << 1] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = a2 - 1; i11 >= 0 && this.f17362a[i11] == 0; i11--) {
            if (this.f17363b[i11 << 1] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1432j) {
                int i9 = this.f17364c;
                if (i9 != ((C1432j) obj).f17364c) {
                    return false;
                }
                C1432j c1432j = (C1432j) obj;
                for (int i10 = 0; i10 < i9; i10++) {
                    Object f9 = f(i10);
                    Object j9 = j(i10);
                    Object obj2 = c1432j.get(f9);
                    if (j9 == null) {
                        if (obj2 != null || !c1432j.containsKey(f9)) {
                            return false;
                        }
                    } else if (!j9.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f17364c != ((Map) obj).size()) {
                return false;
            }
            int i11 = this.f17364c;
            for (int i12 = 0; i12 < i11; i12++) {
                Object f10 = f(i12);
                Object j10 = j(i12);
                Object obj3 = ((Map) obj).get(f10);
                if (j10 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f10)) {
                        return false;
                    }
                } else if (!j10.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i9) {
        if (i9 < 0 || i9 >= this.f17364c) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f17363b[i9 << 1];
    }

    public final Object g(int i9) {
        int i10;
        if (i9 < 0 || i9 >= (i10 = this.f17364c)) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f17363b;
        int i11 = i9 << 1;
        Object obj = objArr[i11 + 1];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i12 = i10 - 1;
        int[] iArr = this.f17362a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i9 < i12) {
                int i13 = i9 + 1;
                y7.f.A(i9, i13, i10, iArr, iArr);
                Object[] objArr2 = this.f17363b;
                y7.f.B(objArr2, i11, objArr2, i13 << 1, i10 << 1);
            }
            Object[] objArr3 = this.f17363b;
            int i14 = i12 << 1;
            objArr3[i14] = null;
            objArr3[i14 + 1] = null;
        } else {
            int i15 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i15);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17362a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17363b, i15 << 1);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17363b = copyOf2;
            if (i10 != this.f17364c) {
                throw new ConcurrentModificationException();
            }
            if (i9 > 0) {
                y7.f.A(0, 0, i9, iArr, this.f17362a);
                y7.f.B(objArr, 0, this.f17363b, 0, i11);
            }
            if (i9 < i12) {
                int i16 = i9 + 1;
                y7.f.A(i9, i16, i10, iArr, this.f17362a);
                y7.f.B(objArr, i11, this.f17363b, i16 << 1, i10 << 1);
            }
        }
        if (i10 != this.f17364c) {
            throw new ConcurrentModificationException();
        }
        this.f17364c = i12;
        return obj;
    }

    public Object get(Object obj) {
        int d4 = d(obj);
        if (d4 >= 0) {
            return this.f17363b[(d4 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d4 = d(obj);
        return d4 >= 0 ? this.f17363b[(d4 << 1) + 1] : obj2;
    }

    public final Object h(int i9, Object obj) {
        if (i9 < 0 || i9 >= this.f17364c) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i10 = (i9 << 1) + 1;
        Object[] objArr = this.f17363b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f17362a;
        Object[] objArr = this.f17363b;
        int i9 = this.f17364c;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            Object obj = objArr[i10];
            i12 += (obj != null ? obj.hashCode() : 0) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return i12;
    }

    public final boolean isEmpty() {
        return this.f17364c <= 0;
    }

    public final Object j(int i9) {
        if (i9 < 0 || i9 >= this.f17364c) {
            throw new IllegalArgumentException(h.e.i(i9, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f17363b[(i9 << 1) + 1];
    }

    public final Object put(Object obj, Object obj2) {
        int i9 = this.f17364c;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int c3 = obj != null ? c(hashCode, obj) : e();
        if (c3 >= 0) {
            int i10 = (c3 << 1) + 1;
            Object[] objArr = this.f17363b;
            Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        int i11 = ~c3;
        int[] iArr = this.f17362a;
        if (i9 >= iArr.length) {
            int i12 = 8;
            if (i9 >= 8) {
                i12 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i12 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i12);
            kotlin.jvm.internal.k.e(copyOf, "copyOf(this, newSize)");
            this.f17362a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17363b, i12 << 1);
            kotlin.jvm.internal.k.e(copyOf2, "copyOf(this, newSize)");
            this.f17363b = copyOf2;
            if (i9 != this.f17364c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i9) {
            int[] iArr2 = this.f17362a;
            int i13 = i11 + 1;
            y7.f.A(i13, i11, i9, iArr2, iArr2);
            Object[] objArr2 = this.f17363b;
            y7.f.B(objArr2, i13 << 1, objArr2, i11 << 1, this.f17364c << 1);
        }
        int i14 = this.f17364c;
        if (i9 == i14) {
            int[] iArr3 = this.f17362a;
            if (i11 < iArr3.length) {
                iArr3[i11] = hashCode;
                Object[] objArr3 = this.f17363b;
                int i15 = i11 << 1;
                objArr3[i15] = obj;
                objArr3[i15 + 1] = obj2;
                this.f17364c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int d4 = d(obj);
        if (d4 >= 0) {
            return g(d4);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d4 = d(obj);
        if (d4 >= 0) {
            return h(d4, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f17364c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f17364c * 28);
        sb.append('{');
        int i9 = this.f17364c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            Object f9 = f(i10);
            if (f9 != sb) {
                sb.append(f9);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object j9 = j(i10);
            if (j9 != sb) {
                sb.append(j9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d4 = d(obj);
        if (d4 < 0 || !kotlin.jvm.internal.k.a(obj2, j(d4))) {
            return false;
        }
        g(d4);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d4 = d(obj);
        if (d4 < 0 || !kotlin.jvm.internal.k.a(obj2, j(d4))) {
            return false;
        }
        h(d4, obj3);
        return true;
    }
}
