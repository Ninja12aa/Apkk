package G0;

import G4.k;
import G4.m;
import G4.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1690a;

    /* renamed from: b, reason: collision with root package name */
    public final J3.c f1691b;

    public b(LinkedHashMap linkedHashMap, boolean z2) {
        this.f1690a = linkedHashMap;
        this.f1691b = new J3.c(z2);
    }

    @Override // G0.g
    public final Map a() {
        F4.h hVar;
        Set<Map.Entry> entrySet = this.f1690a.entrySet();
        int c6 = v.c(m.i(entrySet, 10));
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
                l.e(copyOf, "copyOf(this, size)");
                hVar = new F4.h(key, copyOf);
            } else {
                hVar = new F4.h(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(hVar.f1646S, hVar.f1647T);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        l.e(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    @Override // G0.g
    public final Object b(e key) {
        l.f(key, "key");
        Object obj = this.f1690a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        l.e(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void c() {
        if (((AtomicBoolean) this.f1691b.f2167T).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void d(e key) {
        l.f(key, "key");
        c();
        this.f1690a.remove(key);
    }

    public final void e(e key, Object obj) {
        l.f(key, "key");
        f(key, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002c->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof G0.b
            r1 = 0
            if (r0 != 0) goto L6
            goto L62
        L6:
            G0.b r7 = (G0.b) r7
            java.util.LinkedHashMap r0 = r7.f1690a
            java.util.LinkedHashMap r2 = r6.f1690a
            r3 = 1
            if (r0 != r2) goto L10
            goto L63
        L10:
            int r0 = r0.size()
            int r4 = r2.size()
            if (r0 == r4) goto L1b
            goto L62
        L1b:
            java.util.LinkedHashMap r7 = r7.f1690a
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L24
            goto L63
        L24:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r4 = r2.get(r4)
            if (r4 == 0) goto L5f
            java.lang.Object r0 = r0.getValue()
            boolean r5 = r0 instanceof byte[]
            if (r5 == 0) goto L5a
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L5f
            byte[] r0 = (byte[]) r0
            byte[] r4 = (byte[]) r4
            boolean r0 = java.util.Arrays.equals(r0, r4)
            if (r0 == 0) goto L5f
            r0 = r3
            goto L60
        L5a:
            boolean r0 = kotlin.jvm.internal.l.a(r0, r4)
            goto L60
        L5f:
            r0 = r1
        L60:
            if (r0 != 0) goto L2c
        L62:
            return r1
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: G0.b.equals(java.lang.Object):boolean");
    }

    public final void f(e key, Object obj) {
        l.f(key, "key");
        c();
        if (obj == null) {
            d(key);
            return;
        }
        boolean z2 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f1690a;
        if (z2) {
            Set unmodifiableSet = Collections.unmodifiableSet(k.v((Set) obj));
            l.e(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(key, unmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            l.e(copyOf, "copyOf(this, size)");
            linkedHashMap.put(key, copyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f1690a.entrySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i5 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i5;
    }

    public final String toString() {
        return k.p(this.f1690a.entrySet(), ",\n", "{\n", "\n}", a.f1689S, 24);
    }

    public /* synthetic */ b(boolean z2) {
        this(new LinkedHashMap(), z2);
    }
}
