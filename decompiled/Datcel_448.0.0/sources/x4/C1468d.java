package x4;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: x4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1468d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17537a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f17538b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f17540d;

    public C1468d(C1477m c1477m) {
        this.f17540d = c1477m;
        Collection collection = c1477m.f17566b;
        this.f17539c = collection;
        this.f17538b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        C1477m c1477m = (C1477m) this.f17540d;
        c1477m.k();
        if (c1477m.f17566b != ((Collection) this.f17539c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f17537a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f17538b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f17537a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f17538b.next();
                this.f17539c = (Collection) entry.getValue();
                return ((C1469e) this.f17540d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f17538b.next();
                this.f17539c = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f17538b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f17537a) {
            case 0:
                if (!(((Collection) this.f17539c) != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f17538b.remove();
                C1469e c1469e = (C1469e) this.f17540d;
                c1469e.f17544d.f17575e -= ((Collection) this.f17539c).size();
                ((Collection) this.f17539c).clear();
                this.f17539c = null;
                return;
            case 1:
                Map.Entry entry = (Map.Entry) this.f17539c;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection = (Collection) entry.getValue();
                this.f17538b.remove();
                C1470f c1470f = (C1470f) this.f17540d;
                c1470f.f17547b.f17575e -= collection.size();
                collection.clear();
                this.f17539c = null;
                return;
            default:
                this.f17538b.remove();
                C1477m c1477m = (C1477m) this.f17540d;
                AbstractC1478n abstractC1478n = c1477m.f17569e;
                abstractC1478n.f17575e--;
                c1477m.v();
                return;
        }
    }

    public C1468d(C1477m c1477m, ListIterator listIterator) {
        this.f17540d = c1477m;
        this.f17539c = c1477m.f17566b;
        this.f17538b = listIterator;
    }

    public C1468d(C1470f c1470f, Iterator it) {
        this.f17538b = it;
        this.f17540d = c1470f;
    }

    public C1468d(C1469e c1469e) {
        this.f17540d = c1469e;
        this.f17538b = c1469e.f17543c.entrySet().iterator();
    }
}
