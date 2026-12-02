package H;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0099s0 implements U {

    /* renamed from: L, reason: collision with root package name */
    public static final C0097r0 f1365L;

    /* renamed from: M, reason: collision with root package name */
    public static final C0099s0 f1366M;

    /* renamed from: H, reason: collision with root package name */
    public final TreeMap f1367H;

    static {
        C0097r0 c0097r0 = new C0097r0(0);
        f1365L = c0097r0;
        f1366M = new C0099s0(new TreeMap(c0097r0));
    }

    public C0099s0(TreeMap treeMap) {
        this.f1367H = treeMap;
    }

    public static C0099s0 c(U u6) {
        if (C0099s0.class.equals(u6.getClass())) {
            return (C0099s0) u6;
        }
        TreeMap treeMap = new TreeMap(f1365L);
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

    @Override // H.U
    public final Set a(C0075g c0075g) {
        Map map = (Map) this.f1367H.get(c0075g);
        if (map == null) {
            return Collections.EMPTY_SET;
        }
        return Collections.unmodifiableSet(map.keySet());
    }

    @Override // H.U
    public final Object b(C0075g c0075g) {
        Map map = (Map) this.f1367H.get(c0075g);
        if (map != null) {
            return map.get((T) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + c0075g);
    }

    @Override // H.U
    public final boolean d(C0075g c0075g) {
        return this.f1367H.containsKey(c0075g);
    }

    @Override // H.U
    public final Set e() {
        return Collections.unmodifiableSet(this.f1367H.keySet());
    }

    @Override // H.U
    public final Object f(C0075g c0075g, T t6) {
        Map map = (Map) this.f1367H.get(c0075g);
        if (map != null) {
            if (map.containsKey(t6)) {
                return map.get(t6);
            }
            throw new IllegalArgumentException("Option does not exist: " + c0075g + " with priority=" + t6);
        }
        throw new IllegalArgumentException("Option does not exist: " + c0075g);
    }

    @Override // H.U
    public final void g(A.h hVar) {
        for (Map.Entry entry : this.f1367H.tailMap(new C0075g("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (((C0075g) entry.getKey()).f1313a.startsWith("camera2.captureRequest.option.")) {
                C0075g c0075g = (C0075g) entry.getKey();
                A.i iVar = (A.i) hVar.f19L;
                U u6 = (U) hVar.f20M;
                iVar.f22b.q(c0075g, u6.i(c0075g), u6.b(c0075g));
            } else {
                return;
            }
        }
    }

    @Override // H.U
    public final Object h(C0075g c0075g, Object obj) {
        Map map = (Map) this.f1367H.get(c0075g);
        if (map == null) {
            return obj;
        }
        return map.get((T) Collections.min(map.keySet()));
    }

    @Override // H.U
    public final T i(C0075g c0075g) {
        Map map = (Map) this.f1367H.get(c0075g);
        if (map != null) {
            return (T) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + c0075g);
    }
}
