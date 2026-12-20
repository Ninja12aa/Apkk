package u1;

import v1.c;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34377a = c.a.a("a");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34378b = c.a.a("fc", "sc", "sw", "t");

    public static q1.k a(v1.c cVar, k1.i iVar) {
        cVar.c();
        q1.k kVar = null;
        while (cVar.f()) {
            if (cVar.u(f34377a) != 0) {
                cVar.v();
                cVar.w();
            } else {
                kVar = b(cVar, iVar);
            }
        }
        cVar.e();
        return kVar == null ? new q1.k(null, null, null, null) : kVar;
    }

    private static q1.k b(v1.c cVar, k1.i iVar) {
        cVar.c();
        q1.a aVar = null;
        q1.a aVar2 = null;
        q1.b bVar = null;
        q1.b bVar2 = null;
        while (cVar.f()) {
            int u10 = cVar.u(f34378b);
            if (u10 == 0) {
                aVar = d.c(cVar, iVar);
            } else if (u10 == 1) {
                aVar2 = d.c(cVar, iVar);
            } else if (u10 == 2) {
                bVar = d.e(cVar, iVar);
            } else if (u10 != 3) {
                cVar.v();
                cVar.w();
            } else {
                bVar2 = d.e(cVar, iVar);
            }
        }
        cVar.e();
        return new q1.k(aVar, aVar2, bVar, bVar2);
    }
}
