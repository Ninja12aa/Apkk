package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34387a = c.a.a("nm", "p", "s", "hd", "d");

    static r1.b a(v1.c cVar, k1.i iVar, int i10) {
        boolean z10 = i10 == 3;
        String str = null;
        q1.m mVar = null;
        q1.f fVar = null;
        boolean z11 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34387a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                mVar = a.b(cVar, iVar);
            } else if (u10 == 2) {
                fVar = d.i(cVar, iVar);
            } else if (u10 == 3) {
                z11 = cVar.g();
            } else if (u10 != 4) {
                cVar.v();
                cVar.w();
            } else {
                z10 = cVar.i() == 3;
            }
        }
        return new r1.b(str, mVar, fVar, z10, z11);
    }
}
