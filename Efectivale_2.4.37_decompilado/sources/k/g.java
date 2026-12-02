package k;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    static Object[] f13108g;

    /* renamed from: h, reason: collision with root package name */
    static int f13109h;

    /* renamed from: i, reason: collision with root package name */
    static Object[] f13110i;

    /* renamed from: j, reason: collision with root package name */
    static int f13111j;

    /* renamed from: b, reason: collision with root package name */
    int[] f13112b;

    /* renamed from: e, reason: collision with root package name */
    Object[] f13113e;

    /* renamed from: f, reason: collision with root package name */
    int f13114f;

    public g() {
        this.f13112b = c.f13077a;
        this.f13113e = c.f13079c;
        this.f13114f = 0;
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (g.class) {
                try {
                    Object[] objArr = f13110i;
                    if (objArr != null) {
                        this.f13113e = objArr;
                        f13110i = (Object[]) objArr[0];
                        this.f13112b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f13111j--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i6 == 4) {
            synchronized (g.class) {
                try {
                    Object[] objArr2 = f13108g;
                    if (objArr2 != null) {
                        this.f13113e = objArr2;
                        f13108g = (Object[]) objArr2[0];
                        this.f13112b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f13109h--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f13112b = new int[i6];
        this.f13113e = new Object[i6 << 1];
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
                    if (f13111j < 10) {
                        objArr[0] = f13110i;
                        objArr[1] = iArr;
                        for (int i7 = (i6 << 1) - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f13110i = objArr;
                        f13111j++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (g.class) {
                try {
                    if (f13109h < 10) {
                        objArr[0] = f13108g;
                        objArr[1] = iArr;
                        for (int i8 = (i6 << 1) - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f13108g = objArr;
                        f13109h++;
                    }
                } finally {
                }
            }
        }
    }

    public void c(int i6) {
        int i7 = this.f13114f;
        int[] iArr = this.f13112b;
        if (iArr.length < i6) {
            Object[] objArr = this.f13113e;
            a(i6);
            if (this.f13114f > 0) {
                System.arraycopy(iArr, 0, this.f13112b, 0, i7);
                System.arraycopy(objArr, 0, this.f13113e, 0, i7 << 1);
            }
            d(iArr, objArr, i7);
        }
        if (this.f13114f == i7) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i6 = this.f13114f;
        if (i6 > 0) {
            int[] iArr = this.f13112b;
            Object[] objArr = this.f13113e;
            this.f13112b = c.f13077a;
            this.f13113e = c.f13079c;
            this.f13114f = 0;
            d(iArr, objArr, i6);
        }
        if (this.f13114f <= 0) {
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
        int i7 = this.f13114f;
        if (i7 == 0) {
            return -1;
        }
        int b7 = b(this.f13112b, i7, i6);
        if (b7 < 0 || obj.equals(this.f13113e[b7 << 1])) {
            return b7;
        }
        int i8 = b7 + 1;
        while (i8 < i7 && this.f13112b[i8] == i6) {
            if (obj.equals(this.f13113e[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = b7 - 1; i9 >= 0 && this.f13112b[i9] == i6; i9--) {
            if (obj.equals(this.f13113e[i9 << 1])) {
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
            for (int i6 = 0; i6 < this.f13114f; i6++) {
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
            for (int i8 = 0; i8 < this.f13114f; i8++) {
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
        int i6 = this.f13114f;
        if (i6 == 0) {
            return -1;
        }
        int b7 = b(this.f13112b, i6, 0);
        if (b7 < 0 || this.f13113e[b7 << 1] == null) {
            return b7;
        }
        int i7 = b7 + 1;
        while (i7 < i6 && this.f13112b[i7] == 0) {
            if (this.f13113e[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = b7 - 1; i8 >= 0 && this.f13112b[i8] == 0; i8--) {
            if (this.f13113e[i8 << 1] == null) {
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
            return this.f13113e[(f6 << 1) + 1];
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(Object obj) {
        int i6 = this.f13114f * 2;
        Object[] objArr = this.f13113e;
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
        int[] iArr = this.f13112b;
        Object[] objArr = this.f13113e;
        int i6 = this.f13114f;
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
        return this.f13113e[i6 << 1];
    }

    public boolean isEmpty() {
        if (this.f13114f <= 0) {
            return true;
        }
        return false;
    }

    public void j(g gVar) {
        int i6 = gVar.f13114f;
        c(this.f13114f + i6);
        if (this.f13114f == 0) {
            if (i6 > 0) {
                System.arraycopy(gVar.f13112b, 0, this.f13112b, 0, i6);
                System.arraycopy(gVar.f13113e, 0, this.f13113e, 0, i6 << 1);
                this.f13114f = i6;
                return;
            }
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            put(gVar.i(i7), gVar.m(i7));
        }
    }

    public Object k(int i6) {
        Object[] objArr = this.f13113e;
        int i7 = i6 << 1;
        Object obj = objArr[i7 + 1];
        int i8 = this.f13114f;
        int i9 = 0;
        if (i8 <= 1) {
            d(this.f13112b, objArr, i8);
            this.f13112b = c.f13077a;
            this.f13113e = c.f13079c;
        } else {
            int i10 = i8 - 1;
            int[] iArr = this.f13112b;
            int i11 = 8;
            if (iArr.length > 8 && i8 < iArr.length / 3) {
                if (i8 > 8) {
                    i11 = i8 + (i8 >> 1);
                }
                a(i11);
                if (i8 == this.f13114f) {
                    if (i6 > 0) {
                        System.arraycopy(iArr, 0, this.f13112b, 0, i6);
                        System.arraycopy(objArr, 0, this.f13113e, 0, i7);
                    }
                    if (i6 < i10) {
                        int i12 = i6 + 1;
                        int i13 = i10 - i6;
                        System.arraycopy(iArr, i12, this.f13112b, i6, i13);
                        System.arraycopy(objArr, i12 << 1, this.f13113e, i7, i13 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i6 < i10) {
                    int i14 = i6 + 1;
                    int i15 = i10 - i6;
                    System.arraycopy(iArr, i14, iArr, i6, i15);
                    Object[] objArr2 = this.f13113e;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i7, i15 << 1);
                }
                Object[] objArr3 = this.f13113e;
                int i16 = i10 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            }
            i9 = i10;
        }
        if (i8 == this.f13114f) {
            this.f13114f = i9;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    public Object l(int i6, Object obj) {
        int i7 = (i6 << 1) + 1;
        Object[] objArr = this.f13113e;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public Object m(int i6) {
        return this.f13113e[(i6 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i6;
        int e6;
        int i7 = this.f13114f;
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
            Object[] objArr = this.f13113e;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~e6;
        int[] iArr = this.f13112b;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            Object[] objArr2 = this.f13113e;
            a(i10);
            if (i7 == this.f13114f) {
                int[] iArr2 = this.f13112b;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f13113e, 0, objArr2.length);
                }
                d(iArr, objArr2, i7);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr3 = this.f13112b;
            int i11 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i11, i7 - i9);
            Object[] objArr3 = this.f13113e;
            System.arraycopy(objArr3, i9 << 1, objArr3, i11 << 1, (this.f13114f - i9) << 1);
        }
        int i12 = this.f13114f;
        if (i7 == i12) {
            int[] iArr4 = this.f13112b;
            if (i9 < iArr4.length) {
                iArr4[i9] = i6;
                Object[] objArr4 = this.f13113e;
                int i13 = i9 << 1;
                objArr4[i13] = obj;
                objArr4[i13 + 1] = obj2;
                this.f13114f = i12 + 1;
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
        return this.f13114f;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13114f * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13114f; i6++) {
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
            this.f13112b = c.f13077a;
            this.f13113e = c.f13079c;
        } else {
            a(i6);
        }
        this.f13114f = 0;
    }

    public g(g gVar) {
        this();
        if (gVar != null) {
            j(gVar);
        }
    }
}
