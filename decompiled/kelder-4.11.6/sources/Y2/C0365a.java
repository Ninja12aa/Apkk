package Y2;

import X2.AbstractC0363z3;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: Y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0365a extends AbstractSet {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4635S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final AbstractMap f4636T;

    public C0365a(C0383c c0383c) {
        this.f4636T = c0383c;
    }

    public final boolean a(Collection collection) {
        return AbstractC0363z3.a(this, collection);
    }

    public final boolean b(Collection collection) {
        collection.getClass();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4635S) {
            case 0:
                ((C0383c) this.f4636T).clear();
                break;
            default:
                Iterator it = iterator();
                while (true) {
                    C0392d c0392d = (C0392d) it;
                    if (!c0392d.hasNext()) {
                        break;
                    } else {
                        c0392d.next();
                        c0392d.remove();
                    }
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f4635S) {
            case 0:
                try {
                    return ((C0383c) this.f4636T).f4661U.entrySet().contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return ((C0491o) this.f4636T).containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f4635S) {
            case 1:
                return ((C0491o) this.f4636T).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.f4635S) {
            case 1:
                return this == obj || ((C0491o) this.f4636T).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f4635S) {
            case 1:
                return ((C0491o) this.f4636T).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f4635S) {
            case 0:
                return ((C0383c) this.f4636T).isEmpty();
            default:
                return ((C0491o) this.f4636T).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4635S) {
            case 0:
                return new C0374b((C0383c) this.f4636T);
            default:
                return new C0392d(this, ((C0491o) this.f4636T).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.f4635S) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                Object key = entry.getKey();
                C0491o c0491o = ((C0383c) this.f4636T).f4662V.f4753U;
                c0491o.getClass();
                try {
                    obj2 = c0491o.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection != null) {
                    collection.size();
                    collection.clear();
                }
                return true;
            default:
                Collection collection2 = (Collection) ((C0491o) this.f4636T).remove(obj);
                if (collection2 != null) {
                    int size = collection2.size();
                    collection2.clear();
                    if (size > 0) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f4635S) {
            case 0:
                try {
                    if (collection != null) {
                        return AbstractC0363z3.a(this, collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    Iterator it = collection.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        z2 |= remove(it.next());
                    }
                    return z2;
                }
            default:
                return a(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        int ceil;
        switch (this.f4635S) {
            case 0:
                try {
                    if (collection != null) {
                        return b(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    int size = collection.size();
                    if (size >= 3) {
                        ceil = size < 1073741824 ? (int) Math.ceil(size / 0.75d) : Integer.MAX_VALUE;
                    } else {
                        if (size < 0) {
                            throw new IllegalArgumentException(android.support.v4.media.session.a.l(size, "expectedSize cannot be negative but was: "));
                        }
                        ceil = size + 1;
                    }
                    HashSet hashSet = new HashSet(ceil);
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    C0446j c0446j = ((C0383c) this.f4636T).f4662V;
                    C0365a c0365a = c0446j.f4741S;
                    if (c0365a == null) {
                        c0365a = new C0365a(c0446j, c0446j.f4753U);
                        c0446j.f4741S = c0365a;
                    }
                    return c0365a.retainAll(hashSet);
                }
            default:
                return b(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4635S) {
            case 0:
                return ((C0383c) this.f4636T).f4661U.size();
            default:
                return ((C0491o) this.f4636T).size();
        }
    }

    public C0365a(C0446j c0446j, C0491o c0491o) {
        c0491o.getClass();
        this.f4636T = c0491o;
    }
}
