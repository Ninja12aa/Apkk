package r2;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* renamed from: r2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1203q implements Serializable {
    private static final long serialVersionUID = 20160629001L;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f15707a;

    public C1203q() {
        this.f15707a = new HashMap();
    }

    private final Object writeReplace() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            return new C1202p(this.f15707a);
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final void a(C1188b c1188b, List appEvents) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(appEvents, "appEvents");
            HashMap hashMap = this.f15707a;
            if (!hashMap.containsKey(c1188b)) {
                hashMap.put(c1188b, y7.g.e0(appEvents));
                return;
            }
            List list = (List) hashMap.get(c1188b);
            if (list != null) {
                list.addAll(appEvents);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public C1203q(HashMap appEventMap) {
        kotlin.jvm.internal.k.f(appEventMap, "appEventMap");
        HashMap hashMap = new HashMap();
        this.f15707a = hashMap;
        hashMap.putAll(appEventMap);
    }
}
