package H4;

import X2.AbstractC0350x2;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class g implements Map, Serializable, S4.c {

    /* renamed from: f0, reason: collision with root package name */
    public static final g f2036f0;

    /* renamed from: S, reason: collision with root package name */
    public Object[] f2037S;

    /* renamed from: T, reason: collision with root package name */
    public Object[] f2038T;

    /* renamed from: U, reason: collision with root package name */
    public int[] f2039U;

    /* renamed from: V, reason: collision with root package name */
    public int[] f2040V;

    /* renamed from: W, reason: collision with root package name */
    public int f2041W;

    /* renamed from: X, reason: collision with root package name */
    public int f2042X;

    /* renamed from: Y, reason: collision with root package name */
    public int f2043Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f2044Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f2045a0;

    /* renamed from: b0, reason: collision with root package name */
    public h f2046b0;

    /* renamed from: c0, reason: collision with root package name */
    public i f2047c0;

    /* renamed from: d0, reason: collision with root package name */
    public h f2048d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f2049e0;

    static {
        g gVar = new g(0);
        gVar.f2049e0 = true;
        f2036f0 = gVar;
    }

    public g(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i5];
        int[] iArr = new int[i5];
        int highestOneBit = Integer.highestOneBit((i5 < 1 ? 1 : i5) * 3);
        this.f2037S = objArr;
        this.f2038T = null;
        this.f2039U = iArr;
        this.f2040V = new int[highestOneBit];
        this.f2041W = 2;
        this.f2042X = 0;
        this.f2043Y = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (!this.f2049e0) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        k kVar = new k();
        kVar.f2055S = this;
        return kVar;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int j = j(obj);
            int i5 = this.f2041W * 2;
            int length = this.f2040V.length / 2;
            if (i5 > length) {
                i5 = length;
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f2040V;
                int i7 = iArr[j];
                if (i7 <= 0) {
                    int i8 = this.f2042X;
                    Object[] objArr = this.f2037S;
                    if (i8 < objArr.length) {
                        int i9 = i8 + 1;
                        this.f2042X = i9;
                        objArr[i8] = obj;
                        this.f2039U[i8] = j;
                        iArr[j] = i9;
                        this.f2045a0++;
                        this.f2044Z++;
                        if (i6 > this.f2041W) {
                            this.f2041W = i6;
                        }
                        return i8;
                    }
                    g(1);
                } else {
                    if (kotlin.jvm.internal.l.a(this.f2037S[i7 - 1], obj)) {
                        return -i7;
                    }
                    i6++;
                    if (i6 > i5) {
                        k(this.f2040V.length * 2);
                        break;
                    }
                    j = j == 0 ? this.f2040V.length - 1 : j - 1;
                }
            }
        }
    }

    public final g b() {
        c();
        this.f2049e0 = true;
        if (this.f2045a0 > 0) {
            return this;
        }
        g gVar = f2036f0;
        kotlin.jvm.internal.l.d(gVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return gVar;
    }

    public final void c() {
        if (this.f2049e0) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i5 = this.f2042X - 1;
        if (i5 >= 0) {
            int i6 = 0;
            while (true) {
                int[] iArr = this.f2039U;
                int i7 = iArr[i6];
                if (i7 >= 0) {
                    this.f2040V[i7] = 0;
                    iArr[i6] = -1;
                }
                if (i6 == i5) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        AbstractC0350x2.c(this.f2037S, 0, this.f2042X);
        Object[] objArr = this.f2038T;
        if (objArr != null) {
            AbstractC0350x2.c(objArr, 0, this.f2042X);
        }
        this.f2045a0 = 0;
        this.f2042X = 0;
        this.f2044Z++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z2) {
        int i5;
        Object[] objArr = this.f2038T;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i5 = this.f2042X;
            if (i6 >= i5) {
                break;
            }
            int[] iArr = this.f2039U;
            int i8 = iArr[i6];
            if (i8 >= 0) {
                Object[] objArr2 = this.f2037S;
                objArr2[i7] = objArr2[i6];
                if (objArr != null) {
                    objArr[i7] = objArr[i6];
                }
                if (z2) {
                    iArr[i7] = i8;
                    this.f2040V[i8] = i7 + 1;
                }
                i7++;
            }
            i6++;
        }
        AbstractC0350x2.c(this.f2037S, i7, i5);
        if (objArr != null) {
            AbstractC0350x2.c(objArr, i7, this.f2042X);
        }
        this.f2042X = i7;
    }

    public final boolean e(Collection m6) {
        kotlin.jvm.internal.l.f(m6, "m");
        for (Object obj : m6) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        h hVar = this.f2048d0;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 0);
        this.f2048d0 = hVar2;
        return hVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f2045a0 == map.size() && e(map.entrySet());
    }

    public final boolean f(Map.Entry entry) {
        kotlin.jvm.internal.l.f(entry, "entry");
        int h6 = h(entry.getKey());
        if (h6 < 0) {
            return false;
        }
        Object[] objArr = this.f2038T;
        kotlin.jvm.internal.l.c(objArr);
        return kotlin.jvm.internal.l.a(objArr[h6], entry.getValue());
    }

    public final void g(int i5) {
        Object[] objArr;
        Object[] objArr2 = this.f2037S;
        int length = objArr2.length;
        int i6 = this.f2042X;
        int i7 = length - i6;
        int i8 = i6 - this.f2045a0;
        if (i7 < i5 && i7 + i8 >= i5 && i8 >= objArr2.length / 4) {
            d(true);
            return;
        }
        int i9 = i6 + i5;
        if (i9 < 0) {
            throw new OutOfMemoryError();
        }
        if (i9 > objArr2.length) {
            int length2 = objArr2.length;
            int i10 = length2 + (length2 >> 1);
            if (i10 - i9 < 0) {
                i10 = i9;
            }
            if (i10 - 2147483639 > 0) {
                i10 = i9 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr2, i10);
            kotlin.jvm.internal.l.e(copyOf, "copyOf(...)");
            this.f2037S = copyOf;
            Object[] objArr3 = this.f2038T;
            if (objArr3 != null) {
                objArr = Arrays.copyOf(objArr3, i10);
                kotlin.jvm.internal.l.e(objArr, "copyOf(...)");
            } else {
                objArr = null;
            }
            this.f2038T = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f2039U, i10);
            kotlin.jvm.internal.l.e(copyOf2, "copyOf(...)");
            this.f2039U = copyOf2;
            int highestOneBit = Integer.highestOneBit((i10 >= 1 ? i10 : 1) * 3);
            if (highestOneBit > this.f2040V.length) {
                k(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f2038T;
        kotlin.jvm.internal.l.c(objArr);
        return objArr[h6];
    }

    public final int h(Object obj) {
        int j = j(obj);
        int i5 = this.f2041W;
        while (true) {
            int i6 = this.f2040V[j];
            if (i6 == 0) {
                return -1;
            }
            if (i6 > 0) {
                int i7 = i6 - 1;
                if (kotlin.jvm.internal.l.a(this.f2037S[i7], obj)) {
                    return i7;
                }
            }
            i5--;
            if (i5 < 0) {
                return -1;
            }
            j = j == 0 ? this.f2040V.length - 1 : j - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        d dVar = new d(this, 0);
        int i5 = 0;
        while (dVar.hasNext()) {
            int i6 = dVar.f2032S;
            g gVar = (g) dVar.f2035V;
            if (i6 >= gVar.f2042X) {
                throw new NoSuchElementException();
            }
            dVar.f2032S = i6 + 1;
            dVar.f2033T = i6;
            Object obj = gVar.f2037S[i6];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = gVar.f2038T;
            kotlin.jvm.internal.l.c(objArr);
            Object obj2 = objArr[dVar.f2033T];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dVar.e();
            i5 += hashCode ^ hashCode2;
        }
        return i5;
    }

    public final int i(Object obj) {
        int i5 = this.f2042X;
        while (true) {
            i5--;
            if (i5 < 0) {
                return -1;
            }
            if (this.f2039U[i5] >= 0) {
                Object[] objArr = this.f2038T;
                kotlin.jvm.internal.l.c(objArr);
                if (kotlin.jvm.internal.l.a(objArr[i5], obj)) {
                    return i5;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f2045a0 == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f2043Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f2039U[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r6) {
        /*
            r5 = this;
            int r0 = r5.f2044Z
            int r0 = r0 + 1
            r5.f2044Z = r0
            int r0 = r5.f2042X
            int r1 = r5.f2045a0
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f2040V = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f2043Y = r6
        L1c:
            int r6 = r5.f2042X
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f2037S
            r0 = r0[r2]
            int r0 = r5.j(r0)
            int r1 = r5.f2041W
        L2c:
            int[] r3 = r5.f2040V
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f2039U
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H4.g.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        h hVar = this.f2046b0;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 1);
        this.f2046b0 = hVar2;
        return hVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f2037S
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f2038T
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f2039U
            r0 = r0[r12]
            int r1 = r11.f2041W
            int r1 = r1 * 2
            int[] r2 = r11.f2040V
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f2040V
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f2041W
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f2040V
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f2040V
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f2037S
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.j(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f2040V
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f2039U
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f2040V
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f2039U
            r0[r12] = r6
            int r12 = r11.f2045a0
            int r12 = r12 + r6
            r11.f2045a0 = r12
            int r12 = r11.f2044Z
            int r12 = r12 + 1
            r11.f2044Z = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H4.g.l(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a3 = a(obj);
        Object[] objArr = this.f2038T;
        if (objArr == null) {
            int length = this.f2037S.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f2038T = objArr;
        }
        if (a3 >= 0) {
            objArr[a3] = obj2;
            return null;
        }
        int i5 = (-a3) - 1;
        Object obj3 = objArr[i5];
        objArr[i5] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        kotlin.jvm.internal.l.f(from, "from");
        c();
        Set<Map.Entry> entrySet = from.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        g(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a3 = a(entry.getKey());
            Object[] objArr = this.f2038T;
            if (objArr == null) {
                int length = this.f2037S.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f2038T = objArr;
            }
            if (a3 >= 0) {
                objArr[a3] = entry.getValue();
            } else {
                int i5 = (-a3) - 1;
                if (!kotlin.jvm.internal.l.a(entry.getValue(), objArr[i5])) {
                    objArr[i5] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f2038T;
        kotlin.jvm.internal.l.c(objArr);
        Object obj2 = objArr[h6];
        l(h6);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2045a0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f2045a0 * 3) + 2);
        sb.append("{");
        d dVar = new d(this, 0);
        int i5 = 0;
        while (dVar.hasNext()) {
            if (i5 > 0) {
                sb.append(", ");
            }
            int i6 = dVar.f2032S;
            g gVar = (g) dVar.f2035V;
            if (i6 >= gVar.f2042X) {
                throw new NoSuchElementException();
            }
            dVar.f2032S = i6 + 1;
            dVar.f2033T = i6;
            Object obj = gVar.f2037S[i6];
            if (obj == gVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = gVar.f2038T;
            kotlin.jvm.internal.l.c(objArr);
            Object obj2 = objArr[dVar.f2033T];
            if (obj2 == gVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            dVar.e();
            i5++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.f2047c0;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.f2047c0 = iVar2;
        return iVar2;
    }
}
