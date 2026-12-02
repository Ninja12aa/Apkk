package v0;

import G5.i;
import N5.h;
import io.flutter.plugins.googlemaps.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import s5.C1678f;
import t5.AbstractC1729h;
import t5.AbstractC1731j;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1827a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13683a;

    /* renamed from: b, reason: collision with root package name */
    public final r f13684b;

    /* JADX WARN: Type inference failed for: r2v1, types: [io.flutter.plugins.googlemaps.r, java.lang.Object] */
    public C1827a(LinkedHashMap linkedHashMap, boolean z3) {
        this.f13683a = linkedHashMap;
        ?? obj = new Object();
        obj.f8262H = new AtomicBoolean(z3);
        this.f13684b = obj;
    }

    public final Map a() {
        C1678f c1678f;
        Set<Map.Entry> entrySet = this.f13683a.entrySet();
        int c6 = s.c(AbstractC1731j.f(entrySet));
        if (c6 < 16) {
            c6 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(c6);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                i.e("copyOf(...)", copyOf);
                c1678f = new C1678f(key, copyOf);
            } else {
                c1678f = new C1678f(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c1678f.f12839H, c1678f.f12840L);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        i.e("unmodifiableMap(...)", unmodifiableMap);
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.f13684b.f8262H).get()) {
        } else {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(c cVar) {
        i.f("key", cVar);
        Object obj = this.f13683a.get(cVar);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            i.e("copyOf(...)", copyOf);
            return copyOf;
        }
        return obj;
    }

    public final void d(c cVar, Object obj) {
        b();
        LinkedHashMap linkedHashMap = this.f13683a;
        if (obj == null) {
            b();
            linkedHashMap.remove(cVar);
            return;
        }
        if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(AbstractC1729h.A((Set) obj));
            i.e("unmodifiableSet(...)", unmodifiableSet);
            linkedHashMap.put(cVar, unmodifiableSet);
        } else {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                i.e("copyOf(...)", copyOf);
                linkedHashMap.put(cVar, copyOf);
                return;
            }
            linkedHashMap.put(cVar, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002a->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z3;
        if (obj instanceof C1827a) {
            LinkedHashMap linkedHashMap = ((C1827a) obj).f13683a;
            LinkedHashMap linkedHashMap2 = this.f13683a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (value instanceof byte[]) {
                                    if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                        z3 = true;
                                    }
                                } else {
                                    z3 = i.a(value, obj2);
                                }
                                if (z3) {
                                }
                            }
                            z3 = false;
                            if (z3) {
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
        int hashCode;
        Iterator it = this.f13683a.entrySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof byte[]) {
                hashCode = Arrays.hashCode((byte[]) value);
            } else {
                hashCode = value.hashCode();
            }
            i6 += hashCode;
        }
        return i6;
    }

    public final String toString() {
        return AbstractC1729h.q(this.f13683a.entrySet(), ",\n", "{\n", "\n}", new h(7), 24);
    }

    public /* synthetic */ C1827a(boolean z3) {
        this(new LinkedHashMap(), z3);
    }
}
