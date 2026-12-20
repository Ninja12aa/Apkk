package u1;

import r1.i;
import v1.c;

/* loaded from: classes.dex */
abstract class y {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34440a = c.a.a("nm", "mm", "hd");

    static r1.i a(v1.c cVar) {
        String str = null;
        i.a aVar = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34440a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                aVar = i.a.b(cVar.i());
            } else if (u10 != 2) {
                cVar.v();
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        return new r1.i(str, aVar, z10);
    }
}
