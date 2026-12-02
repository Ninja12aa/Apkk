package O2;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A extends AbstractMap implements Serializable {

    /* renamed from: c0, reason: collision with root package name */
    public static final Object f2295c0 = new Object();

    /* renamed from: H, reason: collision with root package name */
    public transient Object f2296H;

    /* renamed from: L, reason: collision with root package name */
    public transient int[] f2297L;

    /* renamed from: M, reason: collision with root package name */
    public transient Object[] f2298M;

    /* renamed from: Q, reason: collision with root package name */
    public transient Object[] f2299Q;

    /* renamed from: X, reason: collision with root package name */
    public transient int f2300X = Math.min(Math.max(12, 1), 1073741823);

    /* renamed from: Y, reason: collision with root package name */
    public transient int f2301Y;

    /* renamed from: Z, reason: collision with root package name */
    public transient C0393y f2302Z;

    /* renamed from: a0, reason: collision with root package name */
    public transient C0393y f2303a0;

    /* renamed from: b0, reason: collision with root package name */
    public transient C0343t f2304b0;

    public final int[] a() {
        int[] iArr = this.f2297L;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f2298M;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.f2299Q;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f2300X += 32;
        Map d6 = d();
        if (d6 != null) {
            this.f2300X = Math.min(Math.max(size(), 3), 1073741823);
            d6.clear();
            this.f2296H = null;
            this.f2301Y = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f2301Y, (Object) null);
        Arrays.fill(c(), 0, this.f2301Y, (Object) null);
        Object obj = this.f2296H;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f2301Y, 0);
        this.f2301Y = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.containsKey(obj);
        }
        if (h(obj) == -1) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map d6 = d();
        if (d6 == null) {
            for (int i6 = 0; i6 < this.f2301Y; i6++) {
                if (AbstractC0226h1.a(obj, c()[i6])) {
                    return true;
                }
            }
            return false;
        }
        return d6.containsValue(obj);
    }

    public final Map d() {
        Object obj = this.f2296H;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i6, int i7) {
        Object obj = this.f2296H;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        Object[] b6 = b();
        Object[] c6 = c();
        int size = size();
        int i8 = size - 1;
        if (i6 < i8) {
            int i9 = i6 + 1;
            Object obj2 = b6[i8];
            b6[i6] = obj2;
            c6[i6] = c6[i8];
            b6[i8] = null;
            c6[i8] = null;
            a6[i6] = a6[i8];
            a6[i8] = 0;
            int a7 = AbstractC0260k5.a(obj2) & i7;
            int b7 = AbstractC0256k1.b(a7, obj);
            if (b7 == size) {
                AbstractC0256k1.d(obj, a7, i9);
                return;
            }
            while (true) {
                int i10 = b7 - 1;
                int i11 = a6[i10];
                int i12 = i11 & i7;
                if (i12 != size) {
                    b7 = i12;
                } else {
                    a6[i10] = (i11 & (~i7)) | (i7 & i9);
                    return;
                }
            }
        } else {
            b6[i6] = null;
            c6[i6] = null;
            a6[i6] = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0393y c0393y = this.f2303a0;
        if (c0393y == null) {
            C0393y c0393y2 = new C0393y(this, 0);
            this.f2303a0 = c0393y2;
            return c0393y2;
        }
        return c0393y;
    }

    public final boolean f() {
        if (this.f2296H == null) {
            return true;
        }
        return false;
    }

    public final int g() {
        return (1 << (this.f2300X & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.get(obj);
        }
        int h6 = h(obj);
        if (h6 == -1) {
            return null;
        }
        return c()[h6];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int a6 = AbstractC0260k5.a(obj);
        int g6 = g();
        Object obj2 = this.f2296H;
        Objects.requireNonNull(obj2);
        int b6 = AbstractC0256k1.b(a6 & g6, obj2);
        if (b6 != 0) {
            int i6 = ~g6;
            int i7 = a6 & i6;
            do {
                int i8 = b6 - 1;
                int i9 = a()[i8];
                if ((i9 & i6) == i7 && AbstractC0226h1.a(obj, b()[i8])) {
                    return i8;
                }
                b6 = i9 & g6;
            } while (b6 != 0);
        }
        return -1;
    }

    public final int i(int i6, int i7, int i8, int i9) {
        int i10 = i7 - 1;
        Object c6 = AbstractC0256k1.c(i7);
        if (i9 != 0) {
            AbstractC0256k1.d(c6, i8 & i10, i9 + 1);
        }
        Object obj = this.f2296H;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        for (int i11 = 0; i11 <= i6; i11++) {
            int b6 = AbstractC0256k1.b(i11, obj);
            while (b6 != 0) {
                int i12 = b6 - 1;
                int i13 = a6[i12];
                int i14 = ((~i6) & i13) | i11;
                int i15 = i14 & i10;
                int b7 = AbstractC0256k1.b(i15, c6);
                AbstractC0256k1.d(c6, i15, b6);
                a6[i12] = ((~i10) & i14) | (b7 & i10);
                b6 = i13 & i6;
            }
        }
        this.f2296H = c6;
        this.f2300X = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f2300X & (-32));
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int g6 = g();
            Object obj2 = this.f2296H;
            Objects.requireNonNull(obj2);
            int a6 = AbstractC0256k1.a(obj, null, g6, obj2, a(), b(), null);
            if (a6 != -1) {
                Object obj3 = c()[a6];
                e(a6, g6);
                this.f2301Y--;
                this.f2300X += 32;
                return obj3;
            }
        }
        return f2295c0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0393y c0393y = this.f2302Z;
        if (c0393y == null) {
            C0393y c0393y2 = new C0393y(this, 1);
            this.f2302Z = c0393y2;
            return c0393y2;
        }
        return c0393y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i6;
        int i7;
        int i8;
        int i9 = 32;
        if (f()) {
            AbstractC0236i1.c("Arrays already allocated", f());
            int i10 = this.f2300X;
            int max = Math.max(i10 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f2296H = AbstractC0256k1.c(max2);
            this.f2300X = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.f2300X & (-32));
            this.f2297L = new int[i10];
            this.f2298M = new Object[i10];
            this.f2299Q = new Object[i10];
        }
        Map d6 = d();
        if (d6 != null) {
            return d6.put(obj, obj2);
        }
        int[] a6 = a();
        Object[] b6 = b();
        Object[] c6 = c();
        int i11 = this.f2301Y;
        int i12 = i11 + 1;
        int a7 = AbstractC0260k5.a(obj);
        int g6 = g();
        int i13 = a7 & g6;
        Object obj3 = this.f2296H;
        Objects.requireNonNull(obj3);
        int b7 = AbstractC0256k1.b(i13, obj3);
        if (b7 == 0) {
            if (i12 > g6) {
                if (g6 < 32) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                g6 = i(g6, (g6 + 1) * i8, a7, i11);
            } else {
                Object obj4 = this.f2296H;
                Objects.requireNonNull(obj4);
                AbstractC0256k1.d(obj4, i13, i12);
            }
            i6 = 1;
        } else {
            int i14 = ~g6;
            int i15 = a7 & i14;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                int i18 = b7 - 1;
                int i19 = a6[i18];
                i6 = 1;
                int i20 = i19 & i14;
                int i21 = i9;
                if (i20 == i15 && AbstractC0226h1.a(obj, b6[i18])) {
                    Object obj5 = c6[i18];
                    c6[i18] = obj2;
                    return obj5;
                }
                int i22 = i19 & g6;
                int i23 = i17 + 1;
                if (i22 == 0) {
                    if (i23 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                        if (isEmpty()) {
                            i16 = -1;
                        }
                        while (i16 >= 0) {
                            linkedHashMap.put(b()[i16], c()[i16]);
                            int i24 = i16 + 1;
                            if (i24 >= this.f2301Y) {
                                i16 = -1;
                            } else {
                                i16 = i24;
                            }
                        }
                        this.f2296H = linkedHashMap;
                        this.f2297L = null;
                        this.f2298M = null;
                        this.f2299Q = null;
                        this.f2300X += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i12 > g6) {
                        if (g6 < i21) {
                            i7 = 4;
                        } else {
                            i7 = 2;
                        }
                        g6 = i(g6, (g6 + 1) * i7, a7, i11);
                    } else {
                        a6[i18] = (i12 & g6) | i20;
                    }
                } else {
                    i17 = i23;
                    b7 = i22;
                    i9 = i21;
                }
            }
        }
        int length = a().length;
        if (i12 > length) {
            int i25 = i6;
            int min = Math.min(1073741823, (Math.max(i25, length >>> 1) + length) | i25);
            if (min != length) {
                this.f2297L = Arrays.copyOf(a(), min);
                this.f2298M = Arrays.copyOf(b(), min);
                this.f2299Q = Arrays.copyOf(c(), min);
            }
        }
        a()[i11] = (~g6) & a7;
        b()[i11] = obj;
        c()[i11] = obj2;
        this.f2301Y = i12;
        this.f2300X += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.remove(obj);
        }
        Object j = j(obj);
        if (j == f2295c0) {
            return null;
        }
        return j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map d6 = d();
        if (d6 != null) {
            return d6.size();
        }
        return this.f2301Y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0343t c0343t = this.f2304b0;
        if (c0343t == null) {
            C0343t c0343t2 = new C0343t(1, this);
            this.f2304b0 = c0343t2;
            return c0343t2;
        }
        return c0343t;
    }
}
