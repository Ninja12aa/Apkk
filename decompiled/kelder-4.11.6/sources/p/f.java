package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class f implements Iterable {

    /* renamed from: S, reason: collision with root package name */
    public C1671c f11467S;

    /* renamed from: T, reason: collision with root package name */
    public C1671c f11468T;

    /* renamed from: U, reason: collision with root package name */
    public final WeakHashMap f11469U = new WeakHashMap();

    /* renamed from: V, reason: collision with root package name */
    public int f11470V = 0;

    public C1671c a(Object obj) {
        C1671c c1671c = this.f11467S;
        while (c1671c != null && !c1671c.f11460S.equals(obj)) {
            c1671c = c1671c.f11462U;
        }
        return c1671c;
    }

    public Object b(Object obj, Object obj2) {
        C1671c a3 = a(obj);
        if (a3 != null) {
            return a3.f11461T;
        }
        C1671c c1671c = new C1671c(obj, obj2);
        this.f11470V++;
        C1671c c1671c2 = this.f11468T;
        if (c1671c2 == null) {
            this.f11467S = c1671c;
            this.f11468T = c1671c;
            return null;
        }
        c1671c2.f11462U = c1671c;
        c1671c.f11463V = c1671c2;
        this.f11468T = c1671c;
        return null;
    }

    public Object c(Object obj) {
        C1671c a3 = a(obj);
        if (a3 == null) {
            return null;
        }
        this.f11470V--;
        WeakHashMap weakHashMap = this.f11469U;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(a3);
            }
        }
        C1671c c1671c = a3.f11463V;
        if (c1671c != null) {
            c1671c.f11462U = a3.f11462U;
        } else {
            this.f11467S = a3.f11462U;
        }
        C1671c c1671c2 = a3.f11462U;
        if (c1671c2 != null) {
            c1671c2.f11463V = c1671c;
        } else {
            this.f11468T = c1671c;
        }
        a3.f11462U = null;
        a3.f11463V = null;
        return a3.f11461T;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p.C1670b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof p.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p.f r7 = (p.f) r7
            int r1 = r6.f11470V
            int r3 = r7.f11470V
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            p.b r3 = (p.C1670b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            p.b r4 = (p.C1670b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            p.b r7 = (p.C1670b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p.f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i5 = 0;
        while (true) {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                return i5;
            }
            i5 += ((Map.Entry) c1670b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1670b c1670b = new C1670b(this.f11467S, this.f11468T, 0);
        this.f11469U.put(c1670b, Boolean.FALSE);
        return c1670b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c1670b.next()).toString());
            if (c1670b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
