package u1;

import android.graphics.Path;
import java.util.Collections;
import v1.c;

/* loaded from: classes.dex */
abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34419a = c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34420b = c.a.a("p", "k");

    static r1.e a(v1.c cVar, k1.i iVar) {
        q1.d dVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String str = null;
        r1.g gVar = null;
        q1.c cVar2 = null;
        q1.f fVar = null;
        q1.f fVar2 = null;
        boolean z10 = false;
        while (cVar.f()) {
            switch (cVar.u(f34419a)) {
                case 0:
                    str = cVar.k();
                    break;
                case 1:
                    cVar.c();
                    int i10 = -1;
                    while (cVar.f()) {
                        int u10 = cVar.u(f34420b);
                        if (u10 == 0) {
                            i10 = cVar.i();
                        } else if (u10 != 1) {
                            cVar.v();
                            cVar.w();
                        } else {
                            cVar2 = d.g(cVar, iVar, i10);
                        }
                    }
                    cVar.e();
                    break;
                case 2:
                    dVar = d.h(cVar, iVar);
                    break;
                case 3:
                    gVar = cVar.i() == 1 ? r1.g.LINEAR : r1.g.RADIAL;
                    break;
                case 4:
                    fVar = d.i(cVar, iVar);
                    break;
                case 5:
                    fVar2 = d.i(cVar, iVar);
                    break;
                case 6:
                    fillType = cVar.i() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    z10 = cVar.g();
                    break;
                default:
                    cVar.v();
                    cVar.w();
                    break;
            }
        }
        return new r1.e(str, gVar, fillType, cVar2, dVar == null ? new q1.d(Collections.singletonList(new x1.a(100))) : dVar, fVar, fVar2, null, null, z10);
    }
}
