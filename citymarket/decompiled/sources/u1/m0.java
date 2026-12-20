package u1;

import r1.s;
import v1.c;

/* loaded from: classes.dex */
abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34416a = c.a.a("s", "e", "o", "nm", "m", "hd");

    static r1.s a(v1.c cVar, k1.i iVar) {
        String str = null;
        s.a aVar = null;
        q1.b bVar = null;
        q1.b bVar2 = null;
        q1.b bVar3 = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34416a);
            if (u10 == 0) {
                bVar = d.f(cVar, iVar, false);
            } else if (u10 == 1) {
                bVar2 = d.f(cVar, iVar, false);
            } else if (u10 == 2) {
                bVar3 = d.f(cVar, iVar, false);
            } else if (u10 == 3) {
                str = cVar.k();
            } else if (u10 == 4) {
                aVar = s.a.b(cVar.i());
            } else if (u10 != 5) {
                cVar.w();
            } else {
                z10 = cVar.g();
            }
        }
        return new r1.s(str, aVar, bVar, bVar2, bVar3, z10);
    }
}
