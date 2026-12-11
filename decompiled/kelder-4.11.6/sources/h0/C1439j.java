package h0;

import i0.AbstractC1450a;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.l;

/* renamed from: h0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1439j {

    /* renamed from: S, reason: collision with root package name */
    public int[] f9897S;

    /* renamed from: T, reason: collision with root package name */
    public Object[] f9898T;

    /* renamed from: U, reason: collision with root package name */
    public int f9899U;

    public C1439j(int i5) {
        this.f9897S = i5 == 0 ? AbstractC1450a.f9978a : new int[i5];
        this.f9898T = i5 == 0 ? AbstractC1450a.f9979b : new Object[i5 << 1];
    }

    public final int a(Object obj) {
        int i5 = this.f9899U * 2;
        Object[] objArr = this.f9898T;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (obj.equals(objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i5) {
        int i6 = this.f9899U;
        int[] iArr = this.f9897S;
        if (iArr.length < i5) {
            int[] copyOf = Arrays.copyOf(iArr, i5);
            l.e(copyOf, "copyOf(this, newSize)");
            this.f9897S = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f9898T, i5 * 2);
            l.e(copyOf2, "copyOf(this, newSize)");
            this.f9898T = copyOf2;
        }
        if (this.f9899U != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i5, Object obj) {
        int i6 = this.f9899U;
        if (i6 == 0) {
            return -1;
        }
        int a3 = AbstractC1450a.a(i6, i5, this.f9897S);
        if (a3 < 0 || l.a(obj, this.f9898T[a3 << 1])) {
            return a3;
        }
        int i7 = a3 + 1;
        while (i7 < i6 && this.f9897S[i7] == i5) {
            if (l.a(obj, this.f9898T[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a3 - 1; i8 >= 0 && this.f9897S[i8] == i5; i8--) {
            if (l.a(obj, this.f9898T[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    public final void clear() {
        if (this.f9899U > 0) {
            this.f9897S = AbstractC1450a.f9978a;
            this.f9898T = AbstractC1450a.f9979b;
            this.f9899U = 0;
        }
        if (this.f9899U > 0) {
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
        int i5 = this.f9899U;
        if (i5 == 0) {
            return -1;
        }
        int a3 = AbstractC1450a.a(i5, 0, this.f9897S);
        if (a3 < 0 || this.f9898T[a3 << 1] == null) {
            return a3;
        }
        int i6 = a3 + 1;
        while (i6 < i5 && this.f9897S[i6] == 0) {
            if (this.f9898T[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = a3 - 1; i7 >= 0 && this.f9897S[i7] == 0; i7--) {
            if (this.f9898T[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1439j) {
                int i5 = this.f9899U;
                if (i5 != ((C1439j) obj).f9899U) {
                    return false;
                }
                C1439j c1439j = (C1439j) obj;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object f6 = f(i6);
                    Object i7 = i(i6);
                    Object obj2 = c1439j.get(f6);
                    if (i7 == null) {
                        if (obj2 != null || !c1439j.containsKey(f6)) {
                            return false;
                        }
                    } else if (!i7.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f9899U != ((Map) obj).size()) {
                return false;
            }
            int i8 = this.f9899U;
            for (int i9 = 0; i9 < i8; i9++) {
                Object f7 = f(i9);
                Object i10 = i(i9);
                Object obj3 = ((Map) obj).get(f7);
                if (i10 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f7)) {
                        return false;
                    }
                } else if (!i10.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i5) {
        if (i5 < 0 || i5 >= this.f9899U) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f9898T[i5 << 1];
    }

    public final Object g(int i5) {
        int i6;
        if (i5 < 0 || i5 >= (i6 = this.f9899U)) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f9898T;
        int i7 = i5 << 1;
        Object obj = objArr[i7 + 1];
        if (i6 <= 1) {
            clear();
            return obj;
        }
        int i8 = i6 - 1;
        int[] iArr = this.f9897S;
        if (iArr.length <= 8 || i6 >= iArr.length / 3) {
            if (i5 < i8) {
                int i9 = i5 + 1;
                G4.j.e(i5, i9, i6, iArr, iArr);
                Object[] objArr2 = this.f9898T;
                G4.j.f(i7, i9 << 1, i6 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f9898T;
            int i10 = i8 << 1;
            objArr3[i10] = null;
            objArr3[i10 + 1] = null;
        } else {
            int i11 = i6 > 8 ? i6 + (i6 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i11);
            l.e(copyOf, "copyOf(this, newSize)");
            this.f9897S = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f9898T, i11 << 1);
            l.e(copyOf2, "copyOf(this, newSize)");
            this.f9898T = copyOf2;
            if (i6 != this.f9899U) {
                throw new ConcurrentModificationException();
            }
            if (i5 > 0) {
                G4.j.e(0, 0, i5, iArr, this.f9897S);
                G4.j.f(0, 0, i7, objArr, this.f9898T);
            }
            if (i5 < i8) {
                int i12 = i5 + 1;
                G4.j.e(i5, i12, i6, iArr, this.f9897S);
                G4.j.f(i7, i12 << 1, i6 << 1, objArr, this.f9898T);
            }
        }
        if (i6 != this.f9899U) {
            throw new ConcurrentModificationException();
        }
        this.f9899U = i8;
        return obj;
    }

    public Object get(Object obj) {
        int d4 = d(obj);
        if (d4 >= 0) {
            return this.f9898T[(d4 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d4 = d(obj);
        return d4 >= 0 ? this.f9898T[(d4 << 1) + 1] : obj2;
    }

    public final Object h(int i5, Object obj) {
        if (i5 < 0 || i5 >= this.f9899U) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i6 = (i5 << 1) + 1;
        Object[] objArr = this.f9898T;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f9897S;
        Object[] objArr = this.f9898T;
        int i5 = this.f9899U;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            i8 += (obj != null ? obj.hashCode() : 0) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return i8;
    }

    public final Object i(int i5) {
        if (i5 < 0 || i5 >= this.f9899U) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f9898T[(i5 << 1) + 1];
    }

    public final boolean isEmpty() {
        return this.f9899U <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i5 = this.f9899U;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int c6 = obj != null ? c(hashCode, obj) : e();
        if (c6 >= 0) {
            int i6 = (c6 << 1) + 1;
            Object[] objArr = this.f9898T;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        int i7 = ~c6;
        int[] iArr = this.f9897S;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i8);
            l.e(copyOf, "copyOf(this, newSize)");
            this.f9897S = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f9898T, i8 << 1);
            l.e(copyOf2, "copyOf(this, newSize)");
            this.f9898T = copyOf2;
            if (i5 != this.f9899U) {
                throw new ConcurrentModificationException();
            }
        }
        if (i7 < i5) {
            int[] iArr2 = this.f9897S;
            int i9 = i7 + 1;
            G4.j.e(i9, i7, i5, iArr2, iArr2);
            Object[] objArr2 = this.f9898T;
            G4.j.f(i9 << 1, i7 << 1, this.f9899U << 1, objArr2, objArr2);
        }
        int i10 = this.f9899U;
        if (i5 == i10) {
            int[] iArr3 = this.f9897S;
            if (i7 < iArr3.length) {
                iArr3[i7] = hashCode;
                Object[] objArr3 = this.f9898T;
                int i11 = i7 << 1;
                objArr3[i11] = obj;
                objArr3[i11 + 1] = obj2;
                this.f9899U = i10 + 1;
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
        return this.f9899U;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9899U * 28);
        sb.append('{');
        int i5 = this.f9899U;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object f6 = f(i6);
            if (f6 != sb) {
                sb.append(f6);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object i7 = i(i6);
            if (i7 != sb) {
                sb.append(i7);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d4 = d(obj);
        if (d4 < 0 || !l.a(obj2, i(d4))) {
            return false;
        }
        g(d4);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d4 = d(obj);
        if (d4 < 0 || !l.a(obj2, i(d4))) {
            return false;
        }
        h(d4, obj3);
        return true;
    }
}
