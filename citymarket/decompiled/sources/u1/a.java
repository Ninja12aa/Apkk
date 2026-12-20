package u1;

import java.util.ArrayList;
import v1.c;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34375a = c.a.a("k", "x", "y");

    public static q1.e a(v1.c cVar, k1.i iVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.p() == c.b.BEGIN_ARRAY) {
            cVar.b();
            while (cVar.f()) {
                arrayList.add(z.a(cVar, iVar));
            }
            cVar.d();
            u.b(arrayList);
        } else {
            arrayList.add(new x1.a(s.e(cVar, w1.l.e())));
        }
        return new q1.e(arrayList);
    }

    static q1.m b(v1.c cVar, k1.i iVar) {
        cVar.c();
        q1.e eVar = null;
        q1.b bVar = null;
        q1.b bVar2 = null;
        boolean z10 = false;
        while (cVar.p() != c.b.END_OBJECT) {
            int u10 = cVar.u(f34375a);
            if (u10 == 0) {
                eVar = a(cVar, iVar);
            } else if (u10 != 1) {
                if (u10 != 2) {
                    cVar.v();
                    cVar.w();
                } else if (cVar.p() == c.b.STRING) {
                    cVar.w();
                    z10 = true;
                } else {
                    bVar2 = d.e(cVar, iVar);
                }
            } else if (cVar.p() == c.b.STRING) {
                cVar.w();
                z10 = true;
            } else {
                bVar = d.e(cVar, iVar);
            }
        }
        cVar.e();
        if (z10) {
            iVar.a("Lottie doesn't support expressions.");
        }
        return eVar != null ? eVar : new q1.i(bVar, bVar2);
    }
}
