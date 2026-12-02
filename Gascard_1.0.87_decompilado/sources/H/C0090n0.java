package H;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0090n0 extends C0099s0 implements InterfaceC0088m0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final T f1356Q = T.OPTIONAL;

    /* JADX WARN: Type inference failed for: r0v0, types: [H.s0, H.n0] */
    public static C0090n0 k() {
        return new C0099s0(new TreeMap(C0099s0.f1365L));
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [H.s0, H.n0] */
    public static C0090n0 p(U u6) {
        TreeMap treeMap = new TreeMap(C0099s0.f1365L);
        for (C0075g c0075g : u6.e()) {
            Set<T> a6 = u6.a(c0075g);
            ArrayMap arrayMap = new ArrayMap();
            for (T t6 : a6) {
                arrayMap.put(t6, u6.f(c0075g, t6));
            }
            treeMap.put(c0075g, arrayMap);
        }
        return new C0099s0(treeMap);
    }

    public final void q(C0075g c0075g, T t6, Object obj) {
        T t7;
        TreeMap treeMap = this.f1367H;
        Map map = (Map) treeMap.get(c0075g);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(c0075g, arrayMap);
            arrayMap.put(t6, obj);
            return;
        }
        T t8 = (T) Collections.min(map.keySet());
        if (!Objects.equals(map.get(t8), obj) && t8 == (t7 = T.REQUIRED) && t6 == t7) {
            throw new IllegalArgumentException("Option values conflicts: " + c0075g.f1313a + ", existing value (" + t8 + ")=" + map.get(t8) + ", conflicting (" + t6 + ")=" + obj);
        }
        map.put(t6, obj);
    }

    public final void r(C0075g c0075g, Object obj) {
        q(c0075g, f1356Q, obj);
    }
}
