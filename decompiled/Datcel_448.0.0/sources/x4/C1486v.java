package x4;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: x4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1486v extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1488x f17607b;

    public /* synthetic */ C1486v(C1488x c1488x, int i9) {
        this.f17606a = i9;
        this.f17607b = c1488x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f17606a) {
            case 0:
                this.f17607b.clear();
                break;
            default:
                this.f17607b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f17606a) {
            case 0:
                C1488x c1488x = this.f17607b;
                Map c3 = c1488x.c();
                if (c3 != null) {
                    return c3.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int e9 = c1488x.e(entry.getKey());
                    if (e9 != -1 && t2.c.i(c1488x.n()[e9], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f17607b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f17606a) {
            case 0:
                C1488x c1488x = this.f17607b;
                Map c3 = c1488x.c();
                return c3 != null ? c3.entrySet().iterator() : new C1485u(c1488x, 1);
            default:
                C1488x c1488x2 = this.f17607b;
                Map c9 = c1488x2.c();
                return c9 != null ? c9.keySet().iterator() : new C1485u(c1488x2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f17606a) {
            case 0:
                C1488x c1488x = this.f17607b;
                Map c3 = c1488x.c();
                if (c3 != null) {
                    return c3.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c1488x.h()) {
                        int d4 = c1488x.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c1488x.f17614a;
                        Objects.requireNonNull(obj2);
                        int o8 = AbstractC1484t.o(key, value, d4, obj2, c1488x.l(), c1488x.m(), c1488x.n());
                        if (o8 != -1) {
                            c1488x.g(o8, d4);
                            c1488x.f17619f--;
                            c1488x.f17618e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C1488x c1488x2 = this.f17607b;
                Map c9 = c1488x2.c();
                return c9 != null ? c9.keySet().remove(obj) : c1488x2.j(obj) != C1488x.f17613w;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f17606a) {
        }
        return this.f17607b.size();
    }
}
