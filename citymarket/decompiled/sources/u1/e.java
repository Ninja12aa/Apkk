package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34384a = c.a.a("ef");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34385b = c.a.a("ty", "v");

    private static r1.a a(v1.c cVar, k1.i iVar) {
        cVar.c();
        r1.a aVar = null;
        while (true) {
            boolean z10 = false;
            while (cVar.f()) {
                int u10 = cVar.u(f34385b);
                if (u10 != 0) {
                    if (u10 != 1) {
                        cVar.v();
                    } else if (z10) {
                        aVar = new r1.a(d.e(cVar, iVar));
                    }
                    cVar.w();
                } else if (cVar.i() == 0) {
                    z10 = true;
                }
            }
            cVar.e();
            return aVar;
        }
    }

    static r1.a b(v1.c cVar, k1.i iVar) {
        r1.a aVar = null;
        while (cVar.f()) {
            if (cVar.u(f34384a) != 0) {
                cVar.v();
                cVar.w();
            } else {
                cVar.b();
                while (cVar.f()) {
                    r1.a a10 = a(cVar, iVar);
                    if (a10 != null) {
                        aVar = a10;
                    }
                }
                cVar.d();
            }
        }
        return aVar;
    }
}
