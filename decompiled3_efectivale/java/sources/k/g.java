package k;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    static Object[] f13105g;

    /* renamed from: h, reason: collision with root package name */
    static int f13106h;

    /* renamed from: i, reason: collision with root package name */
    static Object[] f13107i;

    /* renamed from: j, reason: collision with root package name */
    static int f13108j;

    /* renamed from: b, reason: collision with root package name */
    int[] f13109b;

    /* renamed from: e, reason: collision with root package name */
    Object[] f13110e;

    /* renamed from: f, reason: collision with root package name */
    int f13111f;

    public g() {
        this.f13109b = c.f13074a;
        this.f13110e = c.f13076c;
        this.f13111f = 0;
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (g.class) {
                try {
                    Object[] objArr = f13107i;
                    if (objArr != null) {
                        this.f13110e = objArr;
                        f13107i = (Object[]) objArr[0];
                        this.f13109b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f13108j--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i6 == 4) {
            synchronized (g.class) {
                try {
                    Object[] objArr2 = f13105g;
                    if (objArr2 != null) {
                        this.f13110e = objArr2;
                        f13105g = (Object[]) objArr2[0];
                        this.f13109b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f13106h--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f13109b = new int[i6];
        this.f13110e = new Object[i6 << 1];
    }

    private static int b(int[] iArr, int i6, int i7) {
        try {
            return c.a(iArr, i6, i7);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (g.class) {
                try {
                    if (f13108j < 10) {
                        objArr[0] = f13107i;
                        objArr[1] = iArr;
                        for (int i7 = (i6 << 1) - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f13107i = objArr;
                        f13108j++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (g.class) {
                try {
                    if (f13106h < 10) {
                        objArr[0] = f13105g;
                        objArr[1] = iArr;
                        for (int i8 = (i6 << 1) - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f13105g = objArr;
                        f13106h++;
                    }
                } finally {
                }
            }
        }
    }

    public void c(int i6) {
        int i7 = this.f13111f;
        int[] iArr = this.f13109b;
        if (iArr.length < i6) {
            Object[] objArr = this.f13110e;
            a(i6);
            if (this.f13111f > 0) {
                System.arraycopy(iArr, 0, this.f13109b, 0, i7);
                System.arraycopy(objArr, 0, this.f13110e, 0, i7 << 1);
            }
            d(iArr, objArr, i7);
        }
        if (this.f13111f == i7) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i6 = this.f13111f;
        if (i6 > 0) {
            int[] iArr = this.f13109b;
            Object[] objArr = this.f13110e;
            this.f13109b = c.f13074a;
            this.f13110e = c.f13076c;
            this.f13111f = 0;
            d(iArr, objArr, i6);
        }
        if (this.f13111f <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (f(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    int e(Object obj, int i6) {
        int i7 = this.f13111f;
        if (i7 == 0) {
            return -1;
        }
        int b7 = b(this.f13109b, i7, i6);
        if (b7 < 0 || obj.equals(this.f13110e[b7 << 1])) {
            return b7;
        }
        int i8 = b7 + 1;
        while (i8 < i7 && this.f13109b[i8] == i6) {
            if (obj.equals(this.f13110e[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = b7 - 1; i9 >= 0 && this.f13109b[i9] == i6; i9--) {
            if (obj.equals(this.f13110e[i9 << 1])) {
                return i9;
            }
        }
        return ~i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (size() != gVar.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f13111f; i6++) {
                try {
                    Object i7 = i(i6);
                    Object m6 = m(i6);
                    Object obj2 = gVar.get(i7);
                    if (m6 == null) {
                        if (obj2 != null || !gVar.containsKey(i7)) {
                            return false;
                        }
                    } else if (!m6.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f13111f; i8++) {
                try {
                    Object i9 = i(i8);
                    Object m7 = m(i8);
                    Object obj3 = map.get(i9);
                    if (m7 == null) {
                        if (obj3 != null || !map.containsKey(i9)) {
                            return false;
                        }
                    } else if (!m7.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        if (obj == null) {
            return g();
        }
        return e(obj, obj.hashCode());
    }

    int g() {
        int i6 = this.f13111f;
        if (i6 == 0) {
            return -1;
        }
        int b7 = b(this.f13109b, i6, 0);
        if (b7 < 0 || this.f13110e[b7 << 1] == null) {
            return b7;
        }
        int i7 = b7 + 1;
        while (i7 < i6 && this.f13109b[i7] == 0) {
            if (this.f13110e[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = b7 - 1; i8 >= 0 && this.f13109b[i8] == 0; i8--) {
            if (this.f13110e[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int f6 = f(obj);
        if (f6 >= 0) {
            return this.f13110e[(f6 << 1) + 1];
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(Object obj) {
        int i6 = this.f13111f * 2;
        Object[] objArr = this.f13110e;
        if (obj == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (obj.equals(objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int hashCode;
        int[] iArr = this.f13109b;
        Object[] objArr = this.f13110e;
        int i6 = this.f13111f;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            Object obj = objArr[i7];
            int i10 = iArr[i8];
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i9 += hashCode ^ i10;
            i8++;
            i7 += 2;
        }
        return i9;
    }

    public Object i(int i6) {
        return this.f13110e[i6 << 1];
    }

    public boolean isEmpty() {
        if (this.f13111f <= 0) {
            return true;
        }
        return false;
    }

    public void j(g gVar) {
        int i6 = gVar.f13111f;
        c(this.f13111f + i6);
        if (this.f13111f == 0) {
            if (i6 > 0) {
                System.arraycopy(gVar.f13109b, 0, this.f13109b, 0, i6);
                System.arraycopy(gVar.f13110e, 0, this.f13110e, 0, i6 << 1);
                this.f13111f = i6;
                return;
            }
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            put(gVar.i(i7), gVar.m(i7));
        }
    }

    public Object k(int i6) {
        Object[] objArr = this.f13110e;
        int i7 = i6 << 1;
        Object obj = objArr[i7 + 1];
        int i8 = this.f13111f;
        int i9 = 0;
        if (i8 <= 1) {
            d(this.f13109b, objArr, i8);
            this.f13109b = c.f13074a;
            this.f13110e = c.f13076c;
        } else {
            int i10 = i8 - 1;
            int[] iArr = this.f13109b;
            int i11 = 8;
            if (iArr.length > 8 && i8 < iArr.length / 3) {
                if (i8 > 8) {
                    i11 = i8 + (i8 >> 1);
                }
                a(i11);
                if (i8 == this.f13111f) {
                    if (i6 > 0) {
                        System.arraycopy(iArr, 0, this.f13109b, 0, i6);
                        System.arraycopy(objArr, 0, this.f13110e, 0, i7);
                    }
                    if (i6 < i10) {
                        int i12 = i6 + 1;
                        int i13 = i10 - i6;
                        System.arraycopy(iArr, i12, this.f13109b, i6, i13);
                        System.arraycopy(objArr, i12 << 1, this.f13110e, i7, i13 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i6 < i10) {
                    int i14 = i6 + 1;
                    int i15 = i10 - i6;
                    System.arraycopy(iArr, i14, iArr, i6, i15);
                    Object[] objArr2 = this.f13110e;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i7, i15 << 1);
                }
                Object[] objArr3 = this.f13110e;
                int i16 = i10 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            }
            i9 = i10;
        }
        if (i8 == this.f13111f) {
            this.f13111f = i9;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    public Object l(int i6, Object obj) {
        int i7 = (i6 << 1) + 1;
        Object[] objArr = this.f13110e;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public Object m(int i6) {
        return this.f13110e[(i6 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i6;
        int e6;
        int i7 = this.f13111f;
        if (obj == null) {
            e6 = g();
            i6 = 0;
        } else {
            int hashCode = obj.hashCode();
            i6 = hashCode;
            e6 = e(obj, hashCode);
        }
        if (e6 >= 0) {
            int i8 = (e6 << 1) + 1;
            Object[] objArr = this.f13110e;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~e6;
        int[] iArr = this.f13109b;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            Object[] objArr2 = this.f13110e;
            a(i10);
            if (i7 == this.f13111f) {
                int[] iArr2 = this.f13109b;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f13110e, 0, objArr2.length);
                }
                d(iArr, objArr2, i7);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr3 = this.f13109b;
            int i11 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i11, i7 - i9);
            Object[] objArr3 = this.f13110e;
            System.arraycopy(objArr3, i9 << 1, objArr3, i11 << 1, (this.f13111f - i9) << 1);
        }
        int i12 = this.f13111f;
        if (i7 == i12) {
            int[] iArr4 = this.f13109b;
            if (i9 < iArr4.length) {
                iArr4[i9] = i6;
                Object[] objArr4 = this.f13110e;
                int i13 = i9 << 1;
                objArr4[i13] = obj;
                objArr4[i13 + 1] = obj2;
                this.f13111f = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int f6 = f(obj);
        if (f6 >= 0) {
            return k(f6);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int f6 = f(obj);
        if (f6 >= 0) {
            return l(f6, obj2);
        }
        return null;
    }

    public int size() {
        return this.f13111f;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13111f * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13111f; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object i7 = i(i6);
            if (i7 != this) {
                sb.append(i7);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object m6 = m(i6);
            if (m6 != this) {
                sb.append(m6);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int f6 = f(obj);
        if (f6 < 0) {
            return false;
        }
        Object m6 = m(f6);
        if (obj2 != m6 && (obj2 == null || !obj2.equals(m6))) {
            return false;
        }
        k(f6);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int f6 = f(obj);
        if (f6 < 0) {
            return false;
        }
        Object m6 = m(f6);
        if (m6 != obj2 && (obj2 == null || !obj2.equals(m6))) {
            return false;
        }
        l(f6, obj3);
        return true;
    }

    public g(int i6) {
        if (i6 == 0) {
            this.f13109b = c.f13074a;
            this.f13110e = c.f13076c;
        } else {
            a(i6);
        }
        this.f13111f = 0;
    }

    public g(g gVar) {
        this();
        if (gVar != null) {
            j(gVar);
        }
    }
}
