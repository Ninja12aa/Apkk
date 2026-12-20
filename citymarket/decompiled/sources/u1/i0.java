package u1;

import android.graphics.Path;
import java.util.Collections;
import v1.c;

/* loaded from: classes.dex */
abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34396a = c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static r1.o a(v1.c cVar, k1.i iVar) {
        q1.d dVar = null;
        String str = null;
        q1.a aVar = null;
        int i10 = 1;
        boolean z10 = false;
        boolean z11 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34396a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                aVar = d.c(cVar, iVar);
            } else if (u10 == 2) {
                dVar = d.h(cVar, iVar);
            } else if (u10 == 3) {
                z10 = cVar.g();
            } else if (u10 == 4) {
                i10 = cVar.i();
            } else if (u10 != 5) {
                cVar.v();
                cVar.w();
            } else {
                z11 = cVar.g();
            }
        }
        if (dVar == null) {
            dVar = new q1.d(Collections.singletonList(new x1.a(100)));
        }
        return new r1.o(str, z10, i10 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVar, dVar, z11);
    }
}
