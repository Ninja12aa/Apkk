package x4;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: x4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1480p extends AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17587a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17588b;

    public /* synthetic */ C1480p(int i9, Serializable serializable) {
        this.f17587a = i9;
        this.f17588b = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f17587a) {
            case 0:
                ((AbstractC1478n) this.f17588b).c();
                break;
            case 1:
                ((C1488x) this.f17588b).clear();
                break;
            default:
                ((C1469e) this.f17588b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f17587a) {
            case 0:
                return ((AbstractC1478n) this.f17588b).b(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C1469e) this.f17588b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f17587a) {
            case 2:
                return ((C1469e) this.f17588b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f17587a) {
            case 0:
                return new C1466b((AbstractC1478n) this.f17588b);
            case 1:
                C1488x c1488x = (C1488x) this.f17588b;
                Map c3 = c1488x.c();
                return c3 != null ? c3.values().iterator() : new C1485u(c1488x, 2);
            default:
                return new d0(((C1469e) this.f17588b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f17587a) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C1469e c1469e = (C1469e) this.f17588b;
                    for (Map.Entry entry : c1469e.entrySet()) {
                        if (t2.c.i(obj, entry.getValue())) {
                            c1469e.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f17587a) {
            case 2:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C1469e c1469e = (C1469e) this.f17588b;
                    for (Map.Entry entry : c1469e.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c1469e.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f17587a) {
            case 2:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C1469e c1469e = (C1469e) this.f17588b;
                    for (Map.Entry entry : c1469e.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c1469e.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f17587a) {
            case 0:
                return ((AbstractC1478n) this.f17588b).f17575e;
            case 1:
                return ((C1488x) this.f17588b).size();
            default:
                return ((C1469e) this.f17588b).f17543c.size();
        }
    }

    public C1480p(C1469e c1469e) {
        this.f17587a = 2;
        this.f17588b = c1469e;
    }
}
