package Y2;

import X2.AbstractC0345w3;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: Y2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0464l extends AbstractSet {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4789S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0491o f4790T;

    public /* synthetic */ C0464l(C0491o c0491o, int i5) {
        this.f4789S = i5;
        this.f4790T = c0491o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4789S) {
            case 0:
                this.f4790T.clear();
                break;
            default:
                this.f4790T.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f4789S) {
            case 0:
                C0491o c0491o = this.f4790T;
                Map d4 = c0491o.d();
                if (d4 != null) {
                    return d4.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int h6 = c0491o.h(entry.getKey());
                    if (h6 != -1 && X2.B3.a(c0491o.c()[h6], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f4790T.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4789S) {
            case 0:
                C0491o c0491o = this.f4790T;
                Map d4 = c0491o.d();
                return d4 != null ? d4.entrySet().iterator() : new C0455k(c0491o, 1);
            default:
                C0491o c0491o2 = this.f4790T;
                Map d6 = c0491o2.d();
                return d6 != null ? d6.keySet().iterator() : new C0455k(c0491o2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f4789S) {
            case 0:
                C0491o c0491o = this.f4790T;
                Map d4 = c0491o.d();
                if (d4 != null) {
                    return d4.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0491o.f()) {
                        int g2 = c0491o.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0491o.f4823S;
                        Objects.requireNonNull(obj2);
                        int a3 = AbstractC0345w3.a(key, value, g2, obj2, c0491o.a(), c0491o.b(), c0491o.c());
                        if (a3 != -1) {
                            c0491o.e(a3, g2);
                            c0491o.f4828X--;
                            c0491o.f4827W += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C0491o c0491o2 = this.f4790T;
                Map d6 = c0491o2.d();
                return d6 != null ? d6.keySet().remove(obj) : c0491o2.j(obj) != C0491o.f4822b0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4789S) {
        }
        return this.f4790T.size();
    }
}
