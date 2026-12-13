package f0;

import a7.C0363a;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import x7.C1496e;
import y7.i;
import y7.s;

/* renamed from: f0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0712b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11916a;

    /* renamed from: b, reason: collision with root package name */
    public final C0363a f11917b;

    public C0712b(LinkedHashMap linkedHashMap, boolean z8) {
        this.f11916a = linkedHashMap;
        this.f11917b = new C0363a(z8);
    }

    public final Map a() {
        C1496e c1496e;
        Set<Map.Entry> entrySet = this.f11916a.entrySet();
        int D8 = s.D(i.L(entrySet));
        if (D8 < 16) {
            D8 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(D8);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                k.e(copyOf, "copyOf(this, size)");
                c1496e = new C1496e(key, copyOf);
            } else {
                c1496e = new C1496e(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c1496e.f17658a, c1496e.f17659b);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        k.e(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.f11917b.f8461b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(C0714d key) {
        k.f(key, "key");
        Object obj = this.f11916a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        k.e(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void d(C0714d c0714d, Object obj) {
        b();
        LinkedHashMap linkedHashMap = this.f11916a;
        if (obj == null) {
            b();
            linkedHashMap.remove(c0714d);
            return;
        }
        if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(y7.g.g0((Set) obj));
            k.e(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(c0714d, unmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(c0714d, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            k.e(copyOf, "copyOf(this, size)");
            linkedHashMap.put(c0714d, copyOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002c->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z8;
        if (obj instanceof C0712b) {
            C0712b c0712b = (C0712b) obj;
            LinkedHashMap linkedHashMap = c0712b.f11916a;
            LinkedHashMap linkedHashMap2 = this.f11916a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    LinkedHashMap linkedHashMap3 = c0712b.f11916a;
                    if (!linkedHashMap3.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z8 = k.a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    z8 = true;
                                }
                                if (z8) {
                                }
                            }
                            z8 = false;
                            if (z8) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.f11916a.entrySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i9 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i9;
    }

    public final String toString() {
        return y7.g.T(this.f11916a.entrySet(), ",\n", "{\n", "\n}", C0711a.f11915a, 24);
    }

    public /* synthetic */ C0712b(boolean z8) {
        this(new LinkedHashMap(), z8);
    }
}
