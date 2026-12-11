package Y2;

import X2.AbstractC0345w3;
import X2.AbstractC0351x3;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: Y2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491o extends AbstractMap implements Serializable {

    /* renamed from: b0, reason: collision with root package name */
    public static final Object f4822b0 = new Object();

    /* renamed from: S, reason: collision with root package name */
    public transient Object f4823S;

    /* renamed from: T, reason: collision with root package name */
    public transient int[] f4824T;

    /* renamed from: U, reason: collision with root package name */
    public transient Object[] f4825U;

    /* renamed from: V, reason: collision with root package name */
    public transient Object[] f4826V;

    /* renamed from: W, reason: collision with root package name */
    public transient int f4827W = Math.min(Math.max(12, 1), 1073741823);

    /* renamed from: X, reason: collision with root package name */
    public transient int f4828X;

    /* renamed from: Y, reason: collision with root package name */
    public transient C0464l f4829Y;

    /* renamed from: Z, reason: collision with root package name */
    public transient C0464l f4830Z;

    /* renamed from: a0, reason: collision with root package name */
    public transient C0482n f4831a0;

    public final int[] a() {
        int[] iArr = this.f4824T;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f4825U;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.f4826V;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f4827W += 32;
        Map d4 = d();
        if (d4 != null) {
            this.f4827W = Math.min(Math.max(size(), 3), 1073741823);
            d4.clear();
            this.f4823S = null;
            this.f4828X = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f4828X, (Object) null);
        Arrays.fill(c(), 0, this.f4828X, (Object) null);
        Object obj = this.f4823S;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f4828X, 0);
        this.f4828X = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map d4 = d();
        return d4 != null ? d4.containsKey(obj) : h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map d4 = d();
        if (d4 != null) {
            return d4.containsValue(obj);
        }
        for (int i5 = 0; i5 < this.f4828X; i5++) {
            if (X2.B3.a(obj, c()[i5])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.f4823S;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i5, int i6) {
        Object obj = this.f4823S;
        Objects.requireNonNull(obj);
        int[] a3 = a();
        Object[] b2 = b();
        Object[] c6 = c();
        int size = size();
        int i7 = size - 1;
        if (i5 >= i7) {
            b2[i5] = null;
            c6[i5] = null;
            a3[i5] = 0;
            return;
        }
        int i8 = i5 + 1;
        Object obj2 = b2[i7];
        b2[i5] = obj2;
        c6[i5] = c6[i7];
        b2[i7] = null;
        c6[i7] = null;
        a3[i5] = a3[i7];
        a3[i7] = 0;
        int a6 = AbstractC0351x3.a(obj2) & i6;
        int b4 = AbstractC0345w3.b(a6, obj);
        if (b4 == size) {
            AbstractC0345w3.d(obj, a6, i8);
            return;
        }
        while (true) {
            int i9 = b4 - 1;
            int i10 = a3[i9];
            int i11 = i10 & i6;
            if (i11 == size) {
                a3[i9] = (i10 & (~i6)) | (i6 & i8);
                return;
            }
            b4 = i11;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0464l c0464l = this.f4830Z;
        if (c0464l != null) {
            return c0464l;
        }
        C0464l c0464l2 = new C0464l(this, 0);
        this.f4830Z = c0464l2;
        return c0464l2;
    }

    public final boolean f() {
        return this.f4823S == null;
    }

    public final int g() {
        return (1 << (this.f4827W & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map d4 = d();
        if (d4 != null) {
            return d4.get(obj);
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
        int a3 = AbstractC0351x3.a(obj);
        int g2 = g();
        Object obj2 = this.f4823S;
        Objects.requireNonNull(obj2);
        int b2 = AbstractC0345w3.b(a3 & g2, obj2);
        if (b2 != 0) {
            int i5 = ~g2;
            int i6 = a3 & i5;
            do {
                int i7 = b2 - 1;
                int i8 = a()[i7];
                if ((i8 & i5) == i6 && X2.B3.a(obj, b()[i7])) {
                    return i7;
                }
                b2 = i8 & g2;
            } while (b2 != 0);
        }
        return -1;
    }

    public final int i(int i5, int i6, int i7, int i8) {
        int i9 = i6 - 1;
        Object c6 = AbstractC0345w3.c(i6);
        if (i8 != 0) {
            AbstractC0345w3.d(c6, i7 & i9, i8 + 1);
        }
        Object obj = this.f4823S;
        Objects.requireNonNull(obj);
        int[] a3 = a();
        for (int i10 = 0; i10 <= i5; i10++) {
            int b2 = AbstractC0345w3.b(i10, obj);
            while (b2 != 0) {
                int i11 = b2 - 1;
                int i12 = a3[i11];
                int i13 = ((~i5) & i12) | i10;
                int i14 = i13 & i9;
                int b4 = AbstractC0345w3.b(i14, c6);
                AbstractC0345w3.d(c6, i14, b2);
                a3[i11] = ((~i9) & i13) | (b4 & i9);
                b2 = i12 & i5;
            }
        }
        this.f4823S = c6;
        this.f4827W = ((32 - Integer.numberOfLeadingZeros(i9)) & 31) | (this.f4827W & (-32));
        return i9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int g2 = g();
            Object obj2 = this.f4823S;
            Objects.requireNonNull(obj2);
            int a3 = AbstractC0345w3.a(obj, null, g2, obj2, a(), b(), null);
            if (a3 != -1) {
                Object obj3 = c()[a3];
                e(a3, g2);
                this.f4828X--;
                this.f4827W += 32;
                return obj3;
            }
        }
        return f4822b0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0464l c0464l = this.f4829Y;
        if (c0464l != null) {
            return c0464l;
        }
        C0464l c0464l2 = new C0464l(this, 1);
        this.f4829Y = c0464l2;
        return c0464l2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i5;
        int i6 = 32;
        if (f()) {
            if (!f()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i7 = this.f4827W;
            int max = Math.max(i7 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f4823S = AbstractC0345w3.c(max2);
            this.f4827W = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.f4827W & (-32));
            this.f4824T = new int[i7];
            this.f4825U = new Object[i7];
            this.f4826V = new Object[i7];
        }
        Map d4 = d();
        if (d4 != null) {
            return d4.put(obj, obj2);
        }
        int[] a3 = a();
        Object[] b2 = b();
        Object[] c6 = c();
        int i8 = this.f4828X;
        int i9 = i8 + 1;
        int a6 = AbstractC0351x3.a(obj);
        int g2 = g();
        int i10 = a6 & g2;
        Object obj3 = this.f4823S;
        Objects.requireNonNull(obj3);
        int b4 = AbstractC0345w3.b(i10, obj3);
        if (b4 == 0) {
            if (i9 > g2) {
                g2 = i(g2, (g2 + 1) * (g2 < 32 ? 4 : 2), a6, i8);
            } else {
                Object obj4 = this.f4823S;
                Objects.requireNonNull(obj4);
                AbstractC0345w3.d(obj4, i10, i9);
            }
            i5 = 1;
        } else {
            int i11 = ~g2;
            int i12 = a6 & i11;
            int i13 = 0;
            while (true) {
                int i14 = b4 - 1;
                int i15 = a3[i14];
                i5 = 1;
                int i16 = i15 & i11;
                int i17 = i6;
                if (i16 == i12 && X2.B3.a(obj, b2[i14])) {
                    Object obj5 = c6[i14];
                    c6[i14] = obj2;
                    return obj5;
                }
                int i18 = i15 & g2;
                int i19 = i13 + 1;
                if (i18 != 0) {
                    i13 = i19;
                    b4 = i18;
                    i6 = i17;
                } else {
                    if (i19 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                        int i20 = isEmpty() ? -1 : 0;
                        while (i20 >= 0) {
                            linkedHashMap.put(b()[i20], c()[i20]);
                            int i21 = i20 + 1;
                            i20 = i21 < this.f4828X ? i21 : -1;
                        }
                        this.f4823S = linkedHashMap;
                        this.f4824T = null;
                        this.f4825U = null;
                        this.f4826V = null;
                        this.f4827W += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i9 > g2) {
                        g2 = i(g2, (g2 + 1) * (g2 < i17 ? 4 : 2), a6, i8);
                    } else {
                        a3[i14] = i16 | (i9 & g2);
                    }
                }
            }
        }
        int length = a().length;
        if (i9 > length) {
            int i22 = i5;
            int min = Math.min(1073741823, (Math.max(i22, length >>> 1) + length) | i22);
            if (min != length) {
                this.f4824T = Arrays.copyOf(a(), min);
                this.f4825U = Arrays.copyOf(b(), min);
                this.f4826V = Arrays.copyOf(c(), min);
            }
        }
        a()[i8] = (~g2) & a6;
        b()[i8] = obj;
        c()[i8] = obj2;
        this.f4828X = i9;
        this.f4827W += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map d4 = d();
        if (d4 != null) {
            return d4.remove(obj);
        }
        Object j = j(obj);
        if (j == f4822b0) {
            return null;
        }
        return j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map d4 = d();
        return d4 != null ? d4.size() : this.f4828X;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0482n c0482n = this.f4831a0;
        if (c0482n != null) {
            return c0482n;
        }
        C0482n c0482n2 = new C0482n(this);
        this.f4831a0 = c0482n2;
        return c0482n2;
    }
}
