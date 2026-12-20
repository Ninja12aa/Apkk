package u1;

import java.util.ArrayList;
import v1.c;

/* loaded from: classes.dex */
abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34402a = c.a.a("nm", "hd", "it");

    static r1.p a(v1.c cVar, k1.i iVar) {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34402a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                z10 = cVar.g();
            } else if (u10 != 2) {
                cVar.w();
            } else {
                cVar.b();
                while (cVar.f()) {
                    r1.c a10 = h.a(cVar, iVar);
                    if (a10 != null) {
                        arrayList.add(a10);
                    }
                }
                cVar.d();
            }
        }
        return new r1.p(str, arrayList, z10);
    }
}
