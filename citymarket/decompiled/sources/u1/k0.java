package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    static c.a f34410a = c.a.a("nm", "ind", "ks", "hd");

    static r1.q a(v1.c cVar, k1.i iVar) {
        String str = null;
        q1.h hVar = null;
        int i10 = 0;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34410a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                i10 = cVar.i();
            } else if (u10 == 2) {
                hVar = d.k(cVar, iVar);
            } else if (u10 != 3) {
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        return new r1.q(str, i10, hVar, z10);
    }
}
