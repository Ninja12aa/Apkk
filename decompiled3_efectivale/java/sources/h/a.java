package h;

import h.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: h, reason: collision with root package name */
    private final HashMap f11912h = new HashMap();

    @Override // h.b
    protected b.c b(Object obj) {
        return (b.c) this.f11912h.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f11912h.containsKey(obj);
    }

    @Override // h.b
    public Object f(Object obj, Object obj2) {
        b.c b7 = b(obj);
        if (b7 != null) {
            return b7.f11918e;
        }
        this.f11912h.put(obj, e(obj, obj2));
        return null;
    }

    @Override // h.b
    public Object g(Object obj) {
        Object g6 = super.g(obj);
        this.f11912h.remove(obj);
        return g6;
    }

    public Map.Entry h(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f11912h.get(obj)).f11920g;
        }
        return null;
    }
}
