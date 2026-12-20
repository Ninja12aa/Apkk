package ge;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class b extends ConcurrentHashMap implements a {
    @Override // ge.a
    public Object a(Object obj) {
        return get(obj);
    }

    @Override // ge.a
    public void b(Object obj, Object obj2) {
        put(obj, obj2);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, ge.a
    public boolean contains(Object obj) {
        return containsKey(obj);
    }
}
