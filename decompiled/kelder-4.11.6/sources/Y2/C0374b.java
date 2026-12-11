package Y2;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* renamed from: Y2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0374b implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4645S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final Iterator f4646T;

    /* renamed from: U, reason: collision with root package name */
    public Collection f4647U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f4648V;

    public C0374b(C0419g c0419g, ListIterator listIterator) {
        this.f4648V = c0419g;
        this.f4647U = c0419g.f4708T;
        this.f4646T = listIterator;
    }

    public void a() {
        C0419g c0419g = (C0419g) this.f4648V;
        c0419g.b();
        if (c0419g.f4708T != this.f4647U) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4645S) {
            case 0:
                break;
            default:
                a();
                break;
        }
        return this.f4646T.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4645S) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f4646T.next();
                this.f4647U = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                C0446j c0446j = ((C0383c) this.f4648V).f4662V;
                List list = (List) collection;
                return new C0509q(key, list instanceof RandomAccess ? new C0401e(c0446j, key, list, null) : new C0419g(c0446j, key, list, null));
            default:
                a();
                return this.f4646T.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4645S) {
            case 0:
                if (!(this.f4647U != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f4646T.remove();
                this.f4647U.size();
                this.f4647U.clear();
                this.f4647U = null;
                return;
            default:
                this.f4646T.remove();
                C0419g c0419g = (C0419g) this.f4648V;
                c0419g.f4711W.getClass();
                c0419g.c();
                return;
        }
    }

    public C0374b(C0383c c0383c) {
        this.f4648V = c0383c;
        this.f4646T = c0383c.f4661U.entrySet().iterator();
    }

    public C0374b(C0419g c0419g) {
        Iterator it;
        this.f4648V = c0419g;
        Collection collection = c0419g.f4708T;
        this.f4647U = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f4646T = it;
    }
}
