package u5;

import G5.i;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1818d extends AbstractSet implements Set, H5.b {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13638H;

    /* renamed from: L, reason: collision with root package name */
    public final C1817c f13639L;

    public /* synthetic */ C1818d(C1817c c1817c, int i6) {
        this.f13638H = i6;
        this.f13639L = c1817c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f13638H) {
            case 0:
                i.f("element", (Map.Entry) obj);
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f13638H) {
            case 0:
                i.f("elements", collection);
                throw new UnsupportedOperationException();
            default:
                i.f("elements", collection);
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f13638H) {
            case 0:
                this.f13639L.clear();
                return;
            default:
                this.f13639L.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f13638H) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f13639L.e((Map.Entry) obj);
            default:
                return this.f13639L.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f13638H) {
            case 0:
                i.f("elements", collection);
                return this.f13639L.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f13638H) {
            case 0:
                return this.f13639L.isEmpty();
            default:
                return this.f13639L.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f13638H) {
            case 0:
                C1817c c1817c = this.f13639L;
                c1817c.getClass();
                return new C1815a(c1817c, 0);
            default:
                C1817c c1817c2 = this.f13639L;
                c1817c2.getClass();
                return new C1815a(c1817c2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f13638H) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C1817c c1817c = this.f13639L;
                c1817c.getClass();
                c1817c.b();
                int g6 = c1817c.g(entry.getKey());
                if (g6 < 0) {
                    return false;
                }
                Object[] objArr = c1817c.f13626L;
                i.c(objArr);
                if (!i.a(objArr[g6], entry.getValue())) {
                    return false;
                }
                c1817c.k(g6);
                return true;
            default:
                C1817c c1817c2 = this.f13639L;
                c1817c2.b();
                int g7 = c1817c2.g(obj);
                if (g7 < 0) {
                    return false;
                }
                c1817c2.k(g7);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f13638H) {
            case 0:
                i.f("elements", collection);
                this.f13639L.b();
                return super.removeAll(collection);
            default:
                i.f("elements", collection);
                this.f13639L.b();
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f13638H) {
            case 0:
                i.f("elements", collection);
                this.f13639L.b();
                return super.retainAll(collection);
            default:
                i.f("elements", collection);
                this.f13639L.b();
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f13638H) {
            case 0:
                return this.f13639L.f13633b0;
            default:
                return this.f13639L.f13633b0;
        }
    }
}
