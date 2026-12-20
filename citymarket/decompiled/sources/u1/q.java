package u1;

import java.util.ArrayList;
import java.util.Collections;
import r1.r;
import v1.c;

/* loaded from: classes.dex */
abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34421a = c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34422b = c.a.a("p", "k");

    /* renamed from: c, reason: collision with root package name */
    private static final c.a f34423c = c.a.a("n", "v");

    static r1.f a(v1.c cVar, k1.i iVar) {
        String str;
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        r1.g gVar = null;
        q1.c cVar2 = null;
        q1.f fVar = null;
        q1.f fVar2 = null;
        q1.b bVar = null;
        r.b bVar2 = null;
        r.c cVar3 = null;
        float f10 = 0.0f;
        q1.b bVar3 = null;
        boolean z10 = false;
        q1.d dVar = null;
        while (cVar.f()) {
            switch (cVar.u(f34421a)) {
                case 0:
                    str2 = cVar.k();
                    continue;
                case 1:
                    str = str2;
                    cVar.c();
                    int i10 = -1;
                    while (cVar.f()) {
                        int u10 = cVar.u(f34422b);
                        q1.c cVar4 = cVar2;
                        if (u10 == 0) {
                            i10 = cVar.i();
                        } else if (u10 != 1) {
                            cVar.v();
                            cVar.w();
                        } else {
                            cVar2 = d.g(cVar, iVar, i10);
                        }
                        cVar2 = cVar4;
                    }
                    cVar.e();
                    break;
                case 2:
                    dVar = d.h(cVar, iVar);
                    continue;
                case 3:
                    str = str2;
                    gVar = cVar.i() == 1 ? r1.g.LINEAR : r1.g.RADIAL;
                    break;
                case 4:
                    fVar = d.i(cVar, iVar);
                    continue;
                case 5:
                    fVar2 = d.i(cVar, iVar);
                    continue;
                case 6:
                    bVar = d.e(cVar, iVar);
                    continue;
                case 7:
                    str = str2;
                    bVar2 = r.b.values()[cVar.i() - 1];
                    break;
                case 8:
                    str = str2;
                    cVar3 = r.c.values()[cVar.i() - 1];
                    break;
                case 9:
                    str = str2;
                    f10 = (float) cVar.h();
                    break;
                case 10:
                    z10 = cVar.g();
                    continue;
                case 11:
                    cVar.b();
                    while (cVar.f()) {
                        cVar.c();
                        String str3 = null;
                        q1.b bVar4 = null;
                        while (cVar.f()) {
                            int u11 = cVar.u(f34423c);
                            q1.b bVar5 = bVar3;
                            if (u11 != 0) {
                                if (u11 != 1) {
                                    cVar.v();
                                    cVar.w();
                                } else {
                                    bVar4 = d.e(cVar, iVar);
                                }
                                bVar3 = bVar5;
                            } else {
                                str3 = cVar.k();
                            }
                        }
                        q1.b bVar6 = bVar3;
                        cVar.e();
                        if (str3.equals("o")) {
                            bVar3 = bVar4;
                        } else {
                            if (str3.equals("d") || str3.equals("g")) {
                                iVar.u(true);
                                arrayList.add(bVar4);
                            }
                            bVar3 = bVar6;
                        }
                    }
                    q1.b bVar7 = bVar3;
                    cVar.d();
                    if (arrayList.size() == 1) {
                        arrayList.add((q1.b) arrayList.get(0));
                    }
                    bVar3 = bVar7;
                    continue;
                default:
                    cVar.v();
                    cVar.w();
                    continue;
            }
            str2 = str;
        }
        String str4 = str2;
        if (dVar == null) {
            dVar = new q1.d(Collections.singletonList(new x1.a(100)));
        }
        return new r1.f(str4, gVar, cVar2, dVar, fVar, fVar2, bVar, bVar2, cVar3, f10, arrayList, bVar3, z10);
    }
}
