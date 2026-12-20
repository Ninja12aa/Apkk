package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34383a = c.a.a("nm", "p", "s", "r", "hd");

    static r1.k a(v1.c cVar, k1.i iVar) {
        String str = null;
        q1.m mVar = null;
        q1.f fVar = null;
        q1.b bVar = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34383a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                mVar = a.b(cVar, iVar);
            } else if (u10 == 2) {
                fVar = d.i(cVar, iVar);
            } else if (u10 == 3) {
                bVar = d.e(cVar, iVar);
            } else if (u10 != 4) {
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        return new r1.k(str, mVar, fVar, bVar, z10);
    }
}
