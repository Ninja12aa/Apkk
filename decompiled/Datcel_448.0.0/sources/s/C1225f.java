package s;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: s.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1225f implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public C1222c f15839a;

    /* renamed from: b, reason: collision with root package name */
    public C1222c f15840b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap f15841c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    public int f15842d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((s.C1221b) r7).hasNext() != false) goto L28;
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
        if (!(obj instanceof C1225f)) {
            return false;
        }
        C1225f c1225f = (C1225f) obj;
        if (this.f15842d != c1225f.f15842d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c1225f.iterator();
        while (true) {
            C1221b c1221b = (C1221b) it;
            if (!c1221b.hasNext()) {
                break;
            }
            C1221b c1221b2 = (C1221b) it2;
            if (!c1221b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c1221b.next();
            Object next = c1221b2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i9 = 0;
        while (true) {
            C1221b c1221b = (C1221b) it;
            if (!c1221b.hasNext()) {
                return i9;
            }
            i9 += ((Map.Entry) c1221b.next()).hashCode();
        }
    }

    public C1222c i(Object obj) {
        C1222c c1222c = this.f15839a;
        while (c1222c != null && !c1222c.f15832a.equals(obj)) {
            c1222c = c1222c.f15834c;
        }
        return c1222c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1221b c1221b = new C1221b(this.f15839a, this.f15840b, 0);
        this.f15841c.put(c1221b, Boolean.FALSE);
        return c1221b;
    }

    public Object k(Object obj) {
        C1222c i9 = i(obj);
        if (i9 == null) {
            return null;
        }
        this.f15842d--;
        WeakHashMap weakHashMap = this.f15841c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1224e) it.next()).a(i9);
            }
        }
        C1222c c1222c = i9.f15835d;
        if (c1222c != null) {
            c1222c.f15834c = i9.f15834c;
        } else {
            this.f15839a = i9.f15834c;
        }
        C1222c c1222c2 = i9.f15834c;
        if (c1222c2 != null) {
            c1222c2.f15835d = c1222c;
        } else {
            this.f15840b = c1222c;
        }
        i9.f15834c = null;
        i9.f15835d = null;
        return i9.f15833b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1221b c1221b = (C1221b) it;
            if (!c1221b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c1221b.next()).toString());
            if (c1221b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
