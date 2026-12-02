package Y;

import B.AbstractC0025m0;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class k {

    /* renamed from: H, reason: collision with root package name */
    public int[] f5257H;

    /* renamed from: L, reason: collision with root package name */
    public Object[] f5258L;

    /* renamed from: M, reason: collision with root package name */
    public int f5259M;

    public k(int i6) {
        int[] iArr;
        Object[] objArr;
        if (i6 == 0) {
            iArr = Z.a.f5300a;
        } else {
            iArr = new int[i6];
        }
        this.f5257H = iArr;
        if (i6 == 0) {
            objArr = Z.a.f5301b;
        } else {
            objArr = new Object[i6 << 1];
        }
        this.f5258L = objArr;
    }

    public final int a(Object obj) {
        int i6 = this.f5259M * 2;
        Object[] objArr = this.f5258L;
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

    public final int b(int i6, Object obj) {
        int i7 = this.f5259M;
        if (i7 == 0) {
            return -1;
        }
        int a6 = Z.a.a(i7, i6, this.f5257H);
        if (a6 < 0 || G5.i.a(obj, this.f5258L[a6 << 1])) {
            return a6;
        }
        int i8 = a6 + 1;
        while (i8 < i7 && this.f5257H[i8] == i6) {
            if (G5.i.a(obj, this.f5258L[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = a6 - 1; i9 >= 0 && this.f5257H[i9] == i6; i9--) {
            if (G5.i.a(obj, this.f5258L[i9 << 1])) {
                return i9;
            }
        }
        return ~i8;
    }

    public final int c(Object obj) {
        if (obj == null) {
            return d();
        }
        return b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f5259M > 0) {
            this.f5257H = Z.a.f5300a;
            this.f5258L = Z.a.f5301b;
            this.f5259M = 0;
        }
        if (this.f5259M <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (c(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d() {
        int i6 = this.f5259M;
        if (i6 == 0) {
            return -1;
        }
        int a6 = Z.a.a(i6, 0, this.f5257H);
        if (a6 < 0 || this.f5258L[a6 << 1] == null) {
            return a6;
        }
        int i7 = a6 + 1;
        while (i7 < i6 && this.f5257H[i7] == 0) {
            if (this.f5258L[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a6 - 1; i8 >= 0 && this.f5257H[i8] == 0; i8--) {
            if (this.f5258L[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public final Object e(int i6) {
        if (i6 >= 0 && i6 < this.f5259M) {
            return this.f5258L[i6 << 1];
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof k) {
                int i6 = this.f5259M;
                if (i6 != ((k) obj).f5259M) {
                    return false;
                }
                k kVar = (k) obj;
                for (int i7 = 0; i7 < i6; i7++) {
                    Object e5 = e(i7);
                    Object h6 = h(i7);
                    Object obj2 = kVar.get(e5);
                    if (h6 == null) {
                        if (obj2 != null || !kVar.containsKey(e5)) {
                            return false;
                        }
                    } else if (!h6.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f5259M != ((Map) obj).size()) {
                return false;
            }
            int i8 = this.f5259M;
            for (int i9 = 0; i9 < i8; i9++) {
                Object e6 = e(i9);
                Object h7 = h(i9);
                Object obj3 = ((Map) obj).get(e6);
                if (h7 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(e6)) {
                        return false;
                    }
                } else if (!h7.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i6) {
        int i7;
        if (i6 >= 0 && i6 < (i7 = this.f5259M)) {
            Object[] objArr = this.f5258L;
            int i8 = i6 << 1;
            Object obj = objArr[i8 + 1];
            if (i7 <= 1) {
                clear();
                return obj;
            }
            int i9 = i7 - 1;
            int[] iArr = this.f5257H;
            int i10 = 8;
            if (iArr.length > 8 && i7 < iArr.length / 3) {
                if (i7 > 8) {
                    i10 = i7 + (i7 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i10);
                G5.i.e("copyOf(this, newSize)", copyOf);
                this.f5257H = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f5258L, i10 << 1);
                G5.i.e("copyOf(this, newSize)", copyOf2);
                this.f5258L = copyOf2;
                if (i7 == this.f5259M) {
                    if (i6 > 0) {
                        AbstractC1728g.c(0, 0, i6, iArr, this.f5257H);
                        AbstractC1728g.d(objArr, this.f5258L, 0, 0, i8);
                    }
                    if (i6 < i9) {
                        int i11 = i6 + 1;
                        AbstractC1728g.c(i6, i11, i7, iArr, this.f5257H);
                        AbstractC1728g.d(objArr, this.f5258L, i8, i11 << 1, i7 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i6 < i9) {
                    int i12 = i6 + 1;
                    AbstractC1728g.c(i6, i12, i7, iArr, iArr);
                    Object[] objArr2 = this.f5258L;
                    AbstractC1728g.d(objArr2, objArr2, i8, i12 << 1, i7 << 1);
                }
                Object[] objArr3 = this.f5258L;
                int i13 = i9 << 1;
                objArr3[i13] = null;
                objArr3[i13 + 1] = null;
            }
            if (i7 == this.f5259M) {
                this.f5259M = i9;
                return obj;
            }
            throw new ConcurrentModificationException();
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final Object g(int i6, Object obj) {
        if (i6 >= 0 && i6 < this.f5259M) {
            int i7 = (i6 << 1) + 1;
            Object[] objArr = this.f5258L;
            Object obj2 = objArr[i7];
            objArr[i7] = obj;
            return obj2;
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public Object get(Object obj) {
        int c6 = c(obj);
        if (c6 >= 0) {
            return this.f5258L[(c6 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int c6 = c(obj);
        if (c6 >= 0) {
            return this.f5258L[(c6 << 1) + 1];
        }
        return obj2;
    }

    public final Object h(int i6) {
        if (i6 >= 0 && i6 < this.f5259M) {
            return this.f5258L[(i6 << 1) + 1];
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final int hashCode() {
        int i6;
        int[] iArr = this.f5257H;
        Object[] objArr = this.f5258L;
        int i7 = this.f5259M;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            Object obj = objArr[i8];
            int i11 = iArr[i9];
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i10 += i6 ^ i11;
            i9++;
            i8 += 2;
        }
        return i10;
    }

    public final boolean isEmpty() {
        if (this.f5259M <= 0) {
            return true;
        }
        return false;
    }

    public final Object put(Object obj, Object obj2) {
        int i6;
        int d6;
        int i7 = this.f5259M;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        if (obj != null) {
            d6 = b(i6, obj);
        } else {
            d6 = d();
        }
        if (d6 >= 0) {
            int i8 = (d6 << 1) + 1;
            Object[] objArr = this.f5258L;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~d6;
        int[] iArr = this.f5257H;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i10);
            G5.i.e("copyOf(this, newSize)", copyOf);
            this.f5257H = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5258L, i10 << 1);
            G5.i.e("copyOf(this, newSize)", copyOf2);
            this.f5258L = copyOf2;
            if (i7 != this.f5259M) {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr2 = this.f5257H;
            int i11 = i9 + 1;
            AbstractC1728g.c(i11, i9, i7, iArr2, iArr2);
            Object[] objArr2 = this.f5258L;
            AbstractC1728g.d(objArr2, objArr2, i11 << 1, i9 << 1, this.f5259M << 1);
        }
        int i12 = this.f5259M;
        if (i7 == i12) {
            int[] iArr3 = this.f5257H;
            if (i9 < iArr3.length) {
                iArr3[i9] = i6;
                Object[] objArr3 = this.f5258L;
                int i13 = i9 << 1;
                objArr3[i13] = obj;
                objArr3[i13 + 1] = obj2;
                this.f5259M = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int c6 = c(obj);
        if (c6 >= 0) {
            return f(c6);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int c6 = c(obj);
        if (c6 >= 0) {
            return g(c6, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f5259M;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5259M * 28);
        sb.append('{');
        int i6 = this.f5259M;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object e5 = e(i7);
            if (e5 != sb) {
                sb.append(e5);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object h6 = h(i7);
            if (h6 != sb) {
                sb.append(h6);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        G5.i.e("StringBuilder(capacity).…builderAction).toString()", sb2);
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int c6 = c(obj);
        if (c6 < 0 || !G5.i.a(obj2, h(c6))) {
            return false;
        }
        f(c6);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int c6 = c(obj);
        if (c6 < 0 || !G5.i.a(obj2, h(c6))) {
            return false;
        }
        g(c6, obj3);
        return true;
    }
}
