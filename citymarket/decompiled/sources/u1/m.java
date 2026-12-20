package u1;

import java.util.ArrayList;
import v1.c;

/* loaded from: classes.dex */
abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34414a = c.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34415b = c.a.a("shapes");

    static p1.d a(v1.c cVar, k1.i iVar) {
        ArrayList arrayList = new ArrayList();
        cVar.c();
        double d10 = 0.0d;
        String str = null;
        String str2 = null;
        double d11 = 0.0d;
        char c10 = 0;
        while (cVar.f()) {
            int u10 = cVar.u(f34414a);
            if (u10 == 0) {
                c10 = cVar.k().charAt(0);
            } else if (u10 == 1) {
                d11 = cVar.h();
            } else if (u10 == 2) {
                d10 = cVar.h();
            } else if (u10 == 3) {
                str = cVar.k();
            } else if (u10 == 4) {
                str2 = cVar.k();
            } else if (u10 != 5) {
                cVar.v();
                cVar.w();
            } else {
                cVar.c();
                while (cVar.f()) {
                    if (cVar.u(f34415b) != 0) {
                        cVar.v();
                        cVar.w();
                    } else {
                        cVar.b();
                        while (cVar.f()) {
                            arrayList.add((r1.p) h.a(cVar, iVar));
                        }
                        cVar.d();
                    }
                }
                cVar.e();
            }
        }
        cVar.e();
        return new p1.d(arrayList, c10, d11, d10, str, str2);
    }
}
