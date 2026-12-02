package O2;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0274m implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2992H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final Iterator f2993L;

    /* renamed from: M, reason: collision with root package name */
    public Object f2994M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f2995Q;

    public C0274m(C0294o c0294o, Iterator it) {
        this.f2993L = it;
        this.f2995Q = c0294o;
    }

    public void a() {
        r rVar = (r) this.f2995Q;
        rVar.e();
        if (rVar.f3047L == ((Collection) this.f2994M)) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2992H) {
            case 0:
                return this.f2993L.hasNext();
            case 1:
                return this.f2993L.hasNext();
            default:
                a();
                return this.f2993L.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        r rVar;
        switch (this.f2992H) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f2993L.next();
                this.f2994M = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                C0363v c0363v = ((C0284n) this.f2995Q).f3010Q;
                c0363v.getClass();
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    rVar = new r(c0363v, key, list, null);
                } else {
                    rVar = new r(c0363v, key, list, null);
                }
                return new C(key, rVar);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f2993L.next();
                this.f2994M = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f2993L.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z3;
        boolean z4;
        switch (this.f2992H) {
            case 0:
                if (((Collection) this.f2994M) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0236i1.c("no calls to next() since the last call to remove()", z3);
                this.f2993L.remove();
                ((C0284n) this.f2995Q).f3010Q.f3083X -= ((Collection) this.f2994M).size();
                ((Collection) this.f2994M).clear();
                this.f2994M = null;
                return;
            case 1:
                if (((Map.Entry) this.f2994M) != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC0236i1.c("no calls to next() since the last call to remove()", z4);
                Collection collection = (Collection) ((Map.Entry) this.f2994M).getValue();
                this.f2993L.remove();
                ((C0294o) this.f2995Q).f3020L.f3083X -= collection.size();
                collection.clear();
                this.f2994M = null;
                return;
            default:
                this.f2993L.remove();
                r rVar = (r) this.f2995Q;
                C0363v c0363v = rVar.f3050X;
                c0363v.f3083X--;
                rVar.f();
                return;
        }
    }

    public C0274m(r rVar, ListIterator listIterator) {
        this.f2995Q = rVar;
        this.f2994M = rVar.f3047L;
        this.f2993L = listIterator;
    }

    public C0274m(C0284n c0284n) {
        this.f2995Q = c0284n;
        this.f2993L = c0284n.f3009M.entrySet().iterator();
    }

    public C0274m(r rVar) {
        Iterator it;
        this.f2995Q = rVar;
        Collection collection = rVar.f3047L;
        this.f2994M = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f2993L = it;
    }
}
