package h;

import h.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: h, reason: collision with root package name */
    private final HashMap f11915h = new HashMap();

    @Override // h.b
    protected b.c b(Object obj) {
        return (b.c) this.f11915h.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f11915h.containsKey(obj);
    }

    @Override // h.b
    public Object f(Object obj, Object obj2) {
        b.c b7 = b(obj);
        if (b7 != null) {
            return b7.f11921e;
        }
        this.f11915h.put(obj, e(obj, obj2));
        return null;
    }

    @Override // h.b
    public Object g(Object obj) {
        Object g6 = super.g(obj);
        this.f11915h.remove(obj);
        return g6;
    }

    public Map.Entry h(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f11915h.get(obj)).f11923g;
        }
        return null;
    }
}
