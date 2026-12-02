package O2;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0343t extends AbstractCollection {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3067H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f3068L;

    public /* synthetic */ C0343t(int i6, Object obj) {
        this.f3067H = i6;
        this.f3068L = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f3067H) {
            case 0:
                ((C0363v) ((AbstractC0353u) this.f3068L)).c();
                return;
            case 1:
                ((A) this.f3068L).clear();
                return;
            default:
                ((C0284n) this.f3068L).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f3067H) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    AbstractC0353u abstractC0353u = (AbstractC0353u) this.f3068L;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    r rVar = ((C0284n) abstractC0353u.a()).get(key);
                    if (rVar != null && rVar.contains(value)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C0284n) this.f3068L).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f3067H) {
            case 2:
                return ((C0284n) this.f3068L).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3067H) {
            case 0:
                C0363v c0363v = (C0363v) ((AbstractC0353u) this.f3068L);
                c0363v.getClass();
                return new C0254k(c0363v);
            case 1:
                A a6 = (A) this.f3068L;
                Map d6 = a6.d();
                if (d6 != null) {
                    return d6.values().iterator();
                }
                return new C0373w(a6, 2);
            default:
                return new J(((C0284n) this.f3068L).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f3067H) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    AbstractC0353u abstractC0353u = (AbstractC0353u) this.f3068L;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    r rVar = ((C0284n) abstractC0353u.a()).get(key);
                    if (rVar != null && rVar.remove(value)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.remove(obj);
            case 2:
                C0284n c0284n = (C0284n) this.f3068L;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry2 : c0284n.entrySet()) {
                        if (AbstractC0226h1.a(obj, entry2.getValue())) {
                            c0284n.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f3067H) {
            case 2:
                C0284n c0284n = (C0284n) this.f3068L;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c0284n.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0284n.f3010Q.b().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f3067H) {
            case 2:
                C0284n c0284n = (C0284n) this.f3068L;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c0284n.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0284n.f3010Q.b().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f3067H) {
            case 0:
                return ((C0363v) ((AbstractC0353u) this.f3068L)).f3083X;
            case 1:
                return ((A) this.f3068L).size();
            default:
                return ((C0284n) this.f3068L).f3009M.size();
        }
    }

    public C0343t(C0284n c0284n) {
        this.f3067H = 2;
        this.f3068L = c0284n;
    }
}
