package O2;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393y extends AbstractSet {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3132H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ A f3133L;

    public /* synthetic */ C0393y(A a6, int i6) {
        this.f3132H = i6;
        this.f3133L = a6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3132H) {
            case 0:
                this.f3133L.clear();
                return;
            default:
                this.f3133L.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3132H) {
            case 0:
                A a6 = this.f3133L;
                Map d6 = a6.d();
                if (d6 != null) {
                    return d6.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int h6 = a6.h(entry.getKey());
                    if (h6 != -1 && AbstractC0226h1.a(a6.c()[h6], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f3133L.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3132H) {
            case 0:
                A a6 = this.f3133L;
                Map d6 = a6.d();
                if (d6 != null) {
                    return d6.entrySet().iterator();
                }
                return new C0373w(a6, 1);
            default:
                A a7 = this.f3133L;
                Map d7 = a7.d();
                if (d7 != null) {
                    return d7.keySet().iterator();
                }
                return new C0373w(a7, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3132H) {
            case 0:
                A a6 = this.f3133L;
                Map d6 = a6.d();
                if (d6 != null) {
                    return d6.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!a6.f()) {
                        int g6 = a6.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = a6.f2296H;
                        Objects.requireNonNull(obj2);
                        int a7 = AbstractC0256k1.a(key, value, g6, obj2, a6.a(), a6.b(), a6.c());
                        if (a7 != -1) {
                            a6.e(a7, g6);
                            a6.f2301Y--;
                            a6.f2300X += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                A a8 = this.f3133L;
                Map d7 = a8.d();
                if (d7 != null) {
                    return d7.keySet().remove(obj);
                }
                if (a8.j(obj) == A.f2295c0) {
                    return false;
                }
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3132H) {
            case 0:
                return this.f3133L.size();
            default:
                return this.f3133L.size();
        }
    }
}
