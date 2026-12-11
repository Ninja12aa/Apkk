package h0;

import U2.C0184d;
import g3.C1346A;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* renamed from: h0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1438i {

    /* renamed from: a, reason: collision with root package name */
    public final int f9891a;

    /* renamed from: b, reason: collision with root package name */
    public final C0184d f9892b;

    /* renamed from: c, reason: collision with root package name */
    public final C1346A f9893c;

    /* renamed from: d, reason: collision with root package name */
    public int f9894d;

    /* renamed from: e, reason: collision with root package name */
    public int f9895e;

    /* renamed from: f, reason: collision with root package name */
    public int f9896f;

    public C1438i(int i5) {
        this.f9891a = i5;
        if (i5 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f9892b = new C0184d(27);
        this.f9893c = new C1346A(12);
    }

    public static void d(Object key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
    }

    public Object a(Object key) {
        l.f(key, "key");
        return null;
    }

    public final Object b(Object key) {
        Object put;
        l.f(key, "key");
        synchronized (this.f9893c) {
            C0184d c0184d = this.f9892b;
            c0184d.getClass();
            Object obj = ((LinkedHashMap) c0184d.f3142T).get(key);
            if (obj != null) {
                this.f9895e++;
                return obj;
            }
            this.f9896f++;
            Object a3 = a(key);
            if (a3 == null) {
                return null;
            }
            synchronized (this.f9893c) {
                try {
                    C0184d c0184d2 = this.f9892b;
                    c0184d2.getClass();
                    put = ((LinkedHashMap) c0184d2.f3142T).put(key, a3);
                    if (put != null) {
                        C0184d c0184d3 = this.f9892b;
                        c0184d3.getClass();
                        ((LinkedHashMap) c0184d3.f3142T).put(key, put);
                    } else {
                        int i5 = this.f9894d;
                        d(key, a3);
                        this.f9894d = i5 + 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (put != null) {
                return put;
            }
            e(this.f9891a);
            return a3;
        }
    }

    public final Object c(Object key, Object value) {
        Object put;
        l.f(key, "key");
        l.f(value, "value");
        synchronized (this.f9893c) {
            int i5 = this.f9894d;
            d(key, value);
            this.f9894d = i5 + 1;
            C0184d c0184d = this.f9892b;
            c0184d.getClass();
            put = ((LinkedHashMap) c0184d.f3142T).put(key, value);
            if (put != null) {
                int i6 = this.f9894d;
                d(key, put);
                this.f9894d = i6 - 1;
            }
        }
        e(this.f9891a);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0097, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(int r6) {
        /*
            r5 = this;
        L0:
            g3.A r0 = r5.f9893c
            monitor-enter(r0)
            int r1 = r5.f9894d     // Catch: java.lang.Throwable -> L18
            if (r1 < 0) goto L90
            U2.d r1 = r5.f9892b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.f3142T     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L18
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L1b
            int r1 = r5.f9894d     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L90
            goto L1b
        L18:
            r6 = move-exception
            goto L98
        L1b:
            int r1 = r5.f9894d     // Catch: java.lang.Throwable -> L18
            if (r1 <= r6) goto L8e
            U2.d r1 = r5.f9892b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.f3142T     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L18
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L2c
            goto L8e
        L2c:
            U2.d r1 = r5.f9892b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.f3142T     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L18
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = "map.entries"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L18
            boolean r2 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L18
            r3 = 0
            if (r2 == 0) goto L4f
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L18
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L49
            goto L5e
        L49:
            r2 = 0
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L18
            goto L5e
        L4f:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L18
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L18
            if (r2 != 0) goto L5a
            goto L5e
        L5a:
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L18
        L5e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L18
            if (r3 != 0) goto L64
            monitor-exit(r0)
            return
        L64:
            java.lang.Object r1 = r3.getKey()     // Catch: java.lang.Throwable -> L18
            java.lang.Object r2 = r3.getValue()     // Catch: java.lang.Throwable -> L18
            U2.d r3 = r5.f9892b     // Catch: java.lang.Throwable -> L18
            r3.getClass()     // Catch: java.lang.Throwable -> L18
            java.lang.String r4 = "key"
            kotlin.jvm.internal.l.f(r1, r4)     // Catch: java.lang.Throwable -> L18
            java.lang.Object r3 = r3.f3142T     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L18
            r3.remove(r1)     // Catch: java.lang.Throwable -> L18
            int r3 = r5.f9894d     // Catch: java.lang.Throwable -> L18
            d(r1, r2)     // Catch: java.lang.Throwable -> L18
            int r3 = r3 + (-1)
            r5.f9894d = r3     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            java.lang.String r0 = "oldValue"
            kotlin.jvm.internal.l.f(r2, r0)
            goto L0
        L8e:
            monitor-exit(r0)
            return
        L90:
            java.lang.String r6 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L18
            throw r1     // Catch: java.lang.Throwable -> L18
        L98:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1438i.e(int):void");
    }

    public final String toString() {
        String str;
        synchronized (this.f9893c) {
            try {
                int i5 = this.f9895e;
                int i6 = this.f9896f + i5;
                str = "LruCache[maxSize=" + this.f9891a + ",hits=" + this.f9895e + ",misses=" + this.f9896f + ",hitRate=" + (i6 != 0 ? (i5 * 100) / i6 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
