package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1534f implements Iterable {

    /* renamed from: H, reason: collision with root package name */
    public C1531c f12334H;

    /* renamed from: L, reason: collision with root package name */
    public C1531c f12335L;

    /* renamed from: M, reason: collision with root package name */
    public final WeakHashMap f12336M = new WeakHashMap();

    /* renamed from: Q, reason: collision with root package name */
    public int f12337Q = 0;

    public C1531c d(Object obj) {
        C1531c c1531c = this.f12334H;
        while (c1531c != null && !c1531c.f12327H.equals(obj)) {
            c1531c = c1531c.f12329M;
        }
        return c1531c;
    }

    public Object e(Object obj) {
        C1531c d6 = d(obj);
        if (d6 == null) {
            return null;
        }
        this.f12337Q--;
        WeakHashMap weakHashMap = this.f12336M;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1533e) it.next()).a(d6);
            }
        }
        C1531c c1531c = d6.f12330Q;
        if (c1531c != null) {
            c1531c.f12329M = d6.f12329M;
        } else {
            this.f12334H = d6.f12329M;
        }
        C1531c c1531c2 = d6.f12329M;
        if (c1531c2 != null) {
            c1531c2.f12330Q = c1531c;
        } else {
            this.f12335L = c1531c;
        }
        d6.f12329M = null;
        d6.f12330Q = null;
        return d6.f12328L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p.C1530b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1534f)) {
            return false;
        }
        C1534f c1534f = (C1534f) obj;
        if (this.f12337Q != c1534f.f12337Q) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c1534f.iterator();
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (!c1530b.hasNext()) {
                break;
            }
            C1530b c1530b2 = (C1530b) it2;
            if (!c1530b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c1530b.next();
            Object next = c1530b2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i6 = 0;
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                i6 += ((Map.Entry) c1530b.next()).hashCode();
            } else {
                return i6;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1530b c1530b = new C1530b(this.f12334H, this.f12335L, 0);
        this.f12336M.put(c1530b, Boolean.FALSE);
        return c1530b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                sb.append(((Map.Entry) c1530b.next()).toString());
                if (c1530b.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
