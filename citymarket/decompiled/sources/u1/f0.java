package u1;

import v1.c;

/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34388a = c.a.a("nm", "r", "hd");

    static r1.m a(v1.c cVar, k1.i iVar) {
        boolean z10 = false;
        String str = null;
        q1.b bVar = null;
        while (cVar.f()) {
            int u10 = cVar.u(f34388a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                bVar = d.f(cVar, iVar, true);
            } else if (u10 != 2) {
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        if (z10) {
            return null;
        }
        return new r1.m(str, bVar);
    }
}
