package D;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: D.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0111v0 implements S {

    /* renamed from: T, reason: collision with root package name */
    public static final C0109u0 f1183T;

    /* renamed from: U, reason: collision with root package name */
    public static final C0111v0 f1184U;

    /* renamed from: S, reason: collision with root package name */
    public final TreeMap f1185S;

    static {
        C0109u0 c0109u0 = new C0109u0(0);
        f1183T = c0109u0;
        f1184U = new C0111v0(new TreeMap(c0109u0));
    }

    public C0111v0(TreeMap treeMap) {
        this.f1185S = treeMap;
    }

    public static C0111v0 q(S s6) {
        if (C0111v0.class.equals(s6.getClass())) {
            return (C0111v0) s6;
        }
        TreeMap treeMap = new TreeMap(f1183T);
        for (C0073c c0073c : s6.c()) {
            Set<Q> a3 = s6.a(c0073c);
            ArrayMap arrayMap = new ArrayMap();
            for (Q q2 : a3) {
                arrayMap.put(q2, s6.e(c0073c, q2));
            }
            treeMap.put(c0073c, arrayMap);
        }
        return new C0111v0(treeMap);
    }

    @Override // D.S
    public final Set a(C0073c c0073c) {
        Map map = (Map) this.f1185S.get(c0073c);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // D.S
    public final Q b(C0073c c0073c) {
        Map map = (Map) this.f1185S.get(c0073c);
        if (map != null) {
            return (Q) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + c0073c);
    }

    @Override // D.S
    public final Set c() {
        return Collections.unmodifiableSet(this.f1185S.keySet());
    }

    @Override // D.S
    public final void d(A.f fVar) {
        for (Map.Entry entry : this.f1185S.tailMap(new C0073c("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((C0073c) entry.getKey()).f1059a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            C0073c c0073c = (C0073c) entry.getKey();
            A.g gVar = (A.g) fVar.f18T;
            S s6 = (S) fVar.f19U;
            gVar.f21b.w(c0073c, s6.b(c0073c), s6.f(c0073c));
        }
    }

    @Override // D.S
    public final Object e(C0073c c0073c, Q q2) {
        Map map = (Map) this.f1185S.get(c0073c);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + c0073c);
        }
        if (map.containsKey(q2)) {
            return map.get(q2);
        }
        throw new IllegalArgumentException("Option does not exist: " + c0073c + " with priority=" + q2);
    }

    @Override // D.S
    public final Object f(C0073c c0073c) {
        Map map = (Map) this.f1185S.get(c0073c);
        if (map != null) {
            return map.get((Q) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + c0073c);
    }

    @Override // D.S
    public final Object g(C0073c c0073c, Object obj) {
        try {
            return f(c0073c);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // D.S
    public final boolean h(C0073c c0073c) {
        return this.f1185S.containsKey(c0073c);
    }
}
