package x4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: x4.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1488x extends AbstractMap implements Serializable {

    /* renamed from: w, reason: collision with root package name */
    public static final Object f17613w = new Object();

    /* renamed from: a, reason: collision with root package name */
    public transient Object f17614a;

    /* renamed from: b, reason: collision with root package name */
    public transient int[] f17615b;

    /* renamed from: c, reason: collision with root package name */
    public transient Object[] f17616c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object[] f17617d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f17618e;

    /* renamed from: f, reason: collision with root package name */
    public transient int f17619f;

    /* renamed from: t, reason: collision with root package name */
    public transient C1486v f17620t;

    /* renamed from: u, reason: collision with root package name */
    public transient C1486v f17621u;

    /* renamed from: v, reason: collision with root package name */
    public transient C1480p f17622v;

    public static C1488x a() {
        C1488x c1488x = new C1488x();
        c1488x.f(3);
        return c1488x;
    }

    public static C1488x b(int i9) {
        C1488x c1488x = new C1488x();
        c1488x.f(i9);
        return c1488x;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException(h.e.i(readInt, "Invalid size: "));
        }
        f(readInt);
        for (int i9 = 0; i9 < readInt; i9++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map c3 = c();
        Iterator it = c3 != null ? c3.entrySet().iterator() : new C1485u(this, 1);
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public final Map c() {
        Object obj = this.f17614a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (h()) {
            return;
        }
        this.f17618e += 32;
        Map c3 = c();
        if (c3 != null) {
            this.f17618e = Math.min(Math.max(size(), 3), 1073741823);
            c3.clear();
            this.f17614a = null;
            this.f17619f = 0;
            return;
        }
        Arrays.fill(m(), 0, this.f17619f, (Object) null);
        Arrays.fill(n(), 0, this.f17619f, (Object) null);
        Object obj = this.f17614a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(l(), 0, this.f17619f, 0);
        this.f17619f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map c3 = c();
        return c3 != null ? c3.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map c3 = c();
        if (c3 != null) {
            return c3.containsValue(obj);
        }
        for (int i9 = 0; i9 < this.f17619f; i9++) {
            if (t2.c.i(obj, n()[i9])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.f17618e & 31)) - 1;
    }

    public final int e(Object obj) {
        if (h()) {
            return -1;
        }
        int r9 = AbstractC1484t.r(obj);
        int d4 = d();
        Object obj2 = this.f17614a;
        Objects.requireNonNull(obj2);
        int s5 = AbstractC1484t.s(r9 & d4, obj2);
        if (s5 == 0) {
            return -1;
        }
        int i9 = ~d4;
        int i10 = r9 & i9;
        do {
            int i11 = s5 - 1;
            int i12 = l()[i11];
            if ((i12 & i9) == i10 && t2.c.i(obj, m()[i11])) {
                return i11;
            }
            s5 = i12 & d4;
        } while (s5 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1486v c1486v = this.f17621u;
        if (c1486v != null) {
            return c1486v;
        }
        C1486v c1486v2 = new C1486v(this, 0);
        this.f17621u = c1486v2;
        return c1486v2;
    }

    public final void f(int i9) {
        if (!(i9 >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        this.f17618e = Math.min(Math.max(i9, 1), 1073741823);
    }

    public final void g(int i9, int i10) {
        Object obj = this.f17614a;
        Objects.requireNonNull(obj);
        int[] l = l();
        Object[] m = m();
        Object[] n2 = n();
        int size = size();
        int i11 = size - 1;
        if (i9 >= i11) {
            m[i9] = null;
            n2[i9] = null;
            l[i9] = 0;
            return;
        }
        Object obj2 = m[i11];
        m[i9] = obj2;
        n2[i9] = n2[i11];
        m[i11] = null;
        n2[i11] = null;
        l[i9] = l[i11];
        l[i11] = 0;
        int r9 = AbstractC1484t.r(obj2) & i10;
        int s5 = AbstractC1484t.s(r9, obj);
        if (s5 == size) {
            AbstractC1484t.t(obj, r9, i9 + 1);
            return;
        }
        while (true) {
            int i12 = s5 - 1;
            int i13 = l[i12];
            int i14 = i13 & i10;
            if (i14 == size) {
                l[i12] = AbstractC1484t.m(i13, i9 + 1, i10);
                return;
            }
            s5 = i14;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map c3 = c();
        if (c3 != null) {
            return c3.get(obj);
        }
        int e9 = e(obj);
        if (e9 == -1) {
            return null;
        }
        return n()[e9];
    }

    public final boolean h() {
        return this.f17614a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        boolean h9 = h();
        Object obj2 = f17613w;
        if (!h9) {
            int d4 = d();
            Object obj3 = this.f17614a;
            Objects.requireNonNull(obj3);
            int o8 = AbstractC1484t.o(obj, null, d4, obj3, l(), m(), null);
            if (o8 != -1) {
                Object obj4 = n()[o8];
                g(o8, d4);
                this.f17619f--;
                this.f17618e += 32;
                return obj4;
            }
        }
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C1486v c1486v = this.f17620t;
        if (c1486v != null) {
            return c1486v;
        }
        C1486v c1486v2 = new C1486v(this, 1);
        this.f17620t = c1486v2;
        return c1486v2;
    }

    public final int[] l() {
        int[] iArr = this.f17615b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] m() {
        Object[] objArr = this.f17616c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] n() {
        Object[] objArr = this.f17617d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int o(int i9, int i10, int i11, int i12) {
        Object e9 = AbstractC1484t.e(i10);
        int i13 = i10 - 1;
        if (i12 != 0) {
            AbstractC1484t.t(e9, i11 & i13, i12 + 1);
        }
        Object obj = this.f17614a;
        Objects.requireNonNull(obj);
        int[] l = l();
        for (int i14 = 0; i14 <= i9; i14++) {
            int s5 = AbstractC1484t.s(i14, obj);
            while (s5 != 0) {
                int i15 = s5 - 1;
                int i16 = l[i15];
                int i17 = ((~i9) & i16) | i14;
                int i18 = i17 & i13;
                int s9 = AbstractC1484t.s(i18, e9);
                AbstractC1484t.t(e9, i18, s5);
                l[i15] = AbstractC1484t.m(i17, s9, i13);
                s5 = i16 & i9;
            }
        }
        this.f17614a = e9;
        this.f17618e = AbstractC1484t.m(this.f17618e, 32 - Integer.numberOfLeadingZeros(i13), 31);
        return i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0104 -> B:47:0x00ea). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i9;
        int i10;
        int i11 = 32;
        int i12 = 1;
        if (h()) {
            if (!h()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i13 = this.f17618e;
            int max = Math.max(i13 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > ((int) (1.0d * highestOneBit)) && (highestOneBit = highestOneBit << 1) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f17614a = AbstractC1484t.e(max2);
            this.f17618e = AbstractC1484t.m(this.f17618e, 32 - Integer.numberOfLeadingZeros(max2 - 1), 31);
            this.f17615b = new int[i13];
            this.f17616c = new Object[i13];
            this.f17617d = new Object[i13];
        }
        Map c3 = c();
        if (c3 != null) {
            return c3.put(obj, obj2);
        }
        int[] l = l();
        Object[] m = m();
        Object[] n2 = n();
        int i14 = this.f17619f;
        int i15 = i14 + 1;
        int r9 = AbstractC1484t.r(obj);
        int d4 = d();
        int i16 = r9 & d4;
        Object obj3 = this.f17614a;
        Objects.requireNonNull(obj3);
        int s5 = AbstractC1484t.s(i16, obj3);
        if (s5 == 0) {
            if (i15 > d4) {
                d4 = o(d4, (d4 + 1) * (d4 < 32 ? 4 : 2), r9, i14);
            } else {
                Object obj4 = this.f17614a;
                Objects.requireNonNull(obj4);
                AbstractC1484t.t(obj4, i16, i15);
            }
            i9 = 1;
        } else {
            int i17 = ~d4;
            int i18 = r9 & i17;
            int i19 = 0;
            while (true) {
                int i20 = s5 - i12;
                i9 = i12;
                int i21 = l[i20];
                int i22 = i11;
                if ((i21 & i17) == i18 && t2.c.i(obj, m[i20])) {
                    Object obj5 = n2[i20];
                    n2[i20] = obj2;
                    return obj5;
                }
                int i23 = i21 & d4;
                int i24 = i19 + 1;
                if (i23 != 0) {
                    i19 = i24;
                    s5 = i23;
                    i12 = i9;
                    i11 = i22;
                } else {
                    if (i24 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(d() + 1, 1.0f);
                        if (!isEmpty()) {
                            i10 = 0;
                            while (i10 >= 0) {
                                linkedHashMap.put(m()[i10], n()[i10]);
                                int i25 = i10 + 1;
                                if (i25 < this.f17619f) {
                                    i10 = i25;
                                }
                            }
                            this.f17614a = linkedHashMap;
                            this.f17615b = null;
                            this.f17616c = null;
                            this.f17617d = null;
                            this.f17618e += 32;
                            return linkedHashMap.put(obj, obj2);
                        }
                        i10 = -1;
                        while (i10 >= 0) {
                        }
                        this.f17614a = linkedHashMap;
                        this.f17615b = null;
                        this.f17616c = null;
                        this.f17617d = null;
                        this.f17618e += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i15 > d4) {
                        d4 = o(d4, (d4 + 1) * (d4 < i22 ? 4 : 2), r9, i14);
                    } else {
                        l[i20] = AbstractC1484t.m(i21, i15, d4);
                    }
                }
            }
        }
        int length = l().length;
        if (i15 > length) {
            int i26 = i9;
            int min = Math.min(1073741823, (Math.max(i26, length >>> 1) + length) | i26);
            if (min != length) {
                this.f17615b = Arrays.copyOf(l(), min);
                this.f17616c = Arrays.copyOf(m(), min);
                this.f17617d = Arrays.copyOf(n(), min);
            }
        }
        l()[i14] = AbstractC1484t.m(r9, 0, d4);
        m()[i14] = obj;
        n()[i14] = obj2;
        this.f17619f = i15;
        this.f17618e += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map c3 = c();
        if (c3 != null) {
            return c3.remove(obj);
        }
        Object j9 = j(obj);
        if (j9 == f17613w) {
            return null;
        }
        return j9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map c3 = c();
        return c3 != null ? c3.size() : this.f17619f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C1480p c1480p = this.f17622v;
        if (c1480p != null) {
            return c1480p;
        }
        C1480p c1480p2 = new C1480p(1, this);
        this.f17622v = c1480p2;
        return c1480p2;
    }
}
