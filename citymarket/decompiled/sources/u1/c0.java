package u1;

import r1.j;
import v1.c;

/* loaded from: classes.dex */
abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34382a = c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    static r1.j a(v1.c cVar, k1.i iVar, int i10) {
        boolean z10 = i10 == 3;
        String str = null;
        j.a aVar = null;
        q1.b bVar = null;
        q1.m mVar = null;
        q1.b bVar2 = null;
        q1.b bVar3 = null;
        q1.b bVar4 = null;
        q1.b bVar5 = null;
        q1.b bVar6 = null;
        boolean z11 = false;
        while (cVar.f()) {
            switch (cVar.u(f34382a)) {
                case 0:
                    str = cVar.k();
                    break;
                case 1:
                    aVar = j.a.b(cVar.i());
                    break;
                case 2:
                    bVar = d.f(cVar, iVar, false);
                    break;
                case 3:
                    mVar = a.b(cVar, iVar);
                    break;
                case 4:
                    bVar2 = d.f(cVar, iVar, false);
                    break;
                case 5:
                    bVar4 = d.e(cVar, iVar);
                    break;
                case 6:
                    bVar6 = d.f(cVar, iVar, false);
                    break;
                case 7:
                    bVar3 = d.e(cVar, iVar);
                    break;
                case 8:
                    bVar5 = d.f(cVar, iVar, false);
                    break;
                case 9:
                    z11 = cVar.g();
                    break;
                case 10:
                    if (cVar.i() != 3) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                default:
                    cVar.v();
                    cVar.w();
                    break;
            }
        }
        return new r1.j(str, aVar, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6, z11, z10);
    }
}
