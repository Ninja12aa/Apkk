package Y2;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Y2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0482n extends AbstractCollection {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4807S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final AbstractMap f4808T;

    public C0482n(C0383c c0383c) {
        this.f4808T = c0383c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f4807S) {
            case 0:
                ((C0491o) this.f4808T).clear();
                break;
            default:
                ((C0383c) this.f4808T).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f4807S) {
            case 1:
                return ((C0383c) this.f4808T).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f4807S) {
            case 1:
                return ((C0383c) this.f4808T).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f4807S) {
            case 0:
                C0491o c0491o = (C0491o) this.f4808T;
                Map d4 = c0491o.d();
                return d4 != null ? d4.values().iterator() : new C0455k(c0491o, 2);
            default:
                return new C0580y(((C0383c) this.f4808T).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f4807S) {
            case 1:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C0383c c0383c = (C0383c) this.f4808T;
                    for (Map.Entry entry : c0383c.entrySet()) {
                        if (X2.B3.a(obj, entry.getValue())) {
                            c0383c.remove(entry.getKey());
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
        switch (this.f4807S) {
            case 1:
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C0383c c0383c = (C0383c) this.f4808T;
                    for (Map.Entry entry : c0383c.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0383c.f4662V.b().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f4807S) {
            case 1:
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C0383c c0383c = (C0383c) this.f4808T;
                    for (Map.Entry entry : c0383c.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0383c.f4662V.b().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f4807S) {
            case 0:
                return ((C0491o) this.f4808T).size();
            default:
                return ((C0383c) this.f4808T).size();
        }
    }

    public C0482n(C0491o c0491o) {
        this.f4808T = c0491o;
    }
}
