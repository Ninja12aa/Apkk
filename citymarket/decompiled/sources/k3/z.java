package k3;

import android.util.SparseArray;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes.dex */
class z implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final v f30118a;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray f30119b = new SparseArray();

    z(v vVar) {
        this.f30118a = vVar;
    }

    private static Integer a(short s10, short s11) {
        return Integer.valueOf(s10 << (s11 + 16));
    }

    private w b(n3.c cVar, short s10, short s11) {
        w k10;
        if (x3.v.d(cVar.b())) {
            w j10 = this.f30118a.j(cVar.b());
            if (j10 != null && "Data".equalsIgnoreCase(j10.getType()) && j10.u1(s10, s11) && s11 == 0) {
                return null;
            }
            return j10;
        }
        for (e3.b bVar : x3.f.a(cVar.c())) {
            if (bVar.f() && cVar.e(bVar) && (k10 = this.f30118a.k(bVar.c())) != null && !k10.u1(s10, s11)) {
                return k10;
            }
        }
        return null;
    }

    private HashMap e(short s10, short s11) {
        Integer a10 = a(s10, s11);
        HashMap hashMap = (HashMap) this.f30119b.get(a10.intValue());
        if (hashMap == null) {
            hashMap = new HashMap();
            for (n3.c cVar : this.f30118a.o().f0().b(n3.c.class)) {
                w b10 = b(cVar, s10, s11);
                if (b10 != null && !hashMap.containsKey(b10)) {
                    hashMap.put(b10, cVar);
                }
            }
            this.f30119b.put(a10.intValue(), hashMap);
        }
        return hashMap;
    }

    public n3.c c(w wVar, short s10, short s11) {
        if (s11 == 2) {
            return null;
        }
        return (n3.c) e(s10, s11).get(wVar);
    }

    public boolean d(w wVar, short s10, short s11) {
        return c(wVar, s10, s11) != null;
    }
}
