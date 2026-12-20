package l;

import java.util.HashMap;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f30435e = new HashMap();

    public boolean contains(Object obj) {
        return this.f30435e.containsKey(obj);
    }

    @Override // l.b
    protected b.c m(Object obj) {
        return (b.c) this.f30435e.get(obj);
    }

    @Override // l.b
    public Object t(Object obj, Object obj2) {
        b.c m10 = m(obj);
        if (m10 != null) {
            return m10.f30441b;
        }
        this.f30435e.put(obj, s(obj, obj2));
        return null;
    }

    @Override // l.b
    public Object u(Object obj) {
        Object u10 = super.u(obj);
        this.f30435e.remove(obj);
        return u10;
    }

    public Map.Entry v(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f30435e.get(obj)).f30443d;
        }
        return null;
    }
}
