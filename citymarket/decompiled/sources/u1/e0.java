package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34386a = c.a.a("nm", "c", "o", "tr", "hd");

    static r1.l a(v1.c cVar, k1.i iVar) {
        String str = null;
        q1.b bVar = null;
        q1.b bVar2 = null;
        q1.l lVar = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34386a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                bVar = d.f(cVar, iVar, false);
            } else if (u10 == 2) {
                bVar2 = d.f(cVar, iVar, false);
            } else if (u10 == 3) {
                lVar = c.g(cVar, iVar);
            } else if (u10 != 4) {
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        return new r1.l(str, bVar, bVar2, lVar, z10);
    }
}
