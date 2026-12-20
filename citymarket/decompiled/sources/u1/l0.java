package u1;

import java.util.ArrayList;
import java.util.Collections;
import r1.r;
import v1.c;

/* loaded from: classes.dex */
abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34412a = c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34413b = c.a.a("n", "v");

    static r1.r a(v1.c cVar, k1.i iVar) {
        q1.b bVar;
        ArrayList arrayList = new ArrayList();
        String str = null;
        q1.b bVar2 = null;
        q1.a aVar = null;
        q1.b bVar3 = null;
        q1.d dVar = null;
        float f10 = 0.0f;
        boolean z10 = false;
        r.b bVar4 = null;
        r.c cVar2 = null;
        while (cVar.f()) {
            switch (cVar.u(f34412a)) {
                case 0:
                    str = cVar.k();
                    break;
                case 1:
                    aVar = d.c(cVar, iVar);
                    break;
                case 2:
                    bVar3 = d.e(cVar, iVar);
                    break;
                case 3:
                    dVar = d.h(cVar, iVar);
                    break;
                case 4:
                    bVar4 = r.b.values()[cVar.i() - 1];
                    break;
                case 5:
                    cVar2 = r.c.values()[cVar.i() - 1];
                    break;
                case 6:
                    f10 = (float) cVar.h();
                    break;
                case 7:
                    z10 = cVar.g();
                    break;
                case 8:
                    cVar.b();
                    while (cVar.f()) {
                        cVar.c();
                        String str2 = null;
                        bVar = null;
                        while (cVar.f()) {
                            int u10 = cVar.u(f34413b);
                            if (u10 == 0) {
                                str2 = cVar.k();
                            } else if (u10 != 1) {
                                cVar.v();
                                cVar.w();
                            } else {
                                bVar = d.e(cVar, iVar);
                            }
                        }
                        cVar.e();
                        str2.hashCode();
                        switch (str2) {
                            case "d":
                            case "g":
                                iVar.u(true);
                                arrayList.add(bVar);
                                break;
                            case "o":
                                bVar2 = bVar;
                                break;
                        }
                    }
                    cVar.d();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add((q1.b) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    cVar.w();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new q1.d(Collections.singletonList(new x1.a(100)));
        }
        if (bVar4 == null) {
            bVar4 = r.b.BUTT;
        }
        if (cVar2 == null) {
            cVar2 = r.c.MITER;
        }
        return new r1.r(str, bVar2, arrayList, aVar, dVar, bVar3, bVar4, cVar2, f10, z10);
    }
}
