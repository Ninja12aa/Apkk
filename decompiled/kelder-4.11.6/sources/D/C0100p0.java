package D;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: D.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0100p0 extends C0111v0 implements InterfaceC0098o0 {
    public static C0100p0 s() {
        return new C0100p0(new TreeMap(C0111v0.f1183T));
    }

    public static C0100p0 v(S s6) {
        TreeMap treeMap = new TreeMap(C0111v0.f1183T);
        for (C0073c c0073c : s6.c()) {
            Set<Q> a3 = s6.a(c0073c);
            ArrayMap arrayMap = new ArrayMap();
            for (Q q2 : a3) {
                arrayMap.put(q2, s6.e(c0073c, q2));
            }
            treeMap.put(c0073c, arrayMap);
        }
        return new C0100p0(treeMap);
    }

    public final void w(C0073c c0073c, Q q2, Object obj) {
        Q q6;
        TreeMap treeMap = this.f1185S;
        Map map = (Map) treeMap.get(c0073c);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(c0073c, arrayMap);
            arrayMap.put(q2, obj);
            return;
        }
        Q q7 = (Q) Collections.min(map.keySet());
        if (Objects.equals(map.get(q7), obj) || q7 != (q6 = Q.f966U) || q2 != q6) {
            map.put(q2, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + c0073c.f1059a + ", existing value (" + q7 + ")=" + map.get(q7) + ", conflicting (" + q2 + ")=" + obj);
    }

    public final void x(C0073c c0073c, Object obj) {
        w(c0073c, Q.f967V, obj);
    }
}
