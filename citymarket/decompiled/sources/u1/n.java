package u1;

import v1.c;

/* loaded from: classes.dex */
abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34417a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    static p1.c a(v1.c cVar) {
        cVar.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        float f10 = 0.0f;
        while (cVar.f()) {
            int u10 = cVar.u(f34417a);
            if (u10 == 0) {
                str = cVar.k();
            } else if (u10 == 1) {
                str2 = cVar.k();
            } else if (u10 == 2) {
                str3 = cVar.k();
            } else if (u10 != 3) {
                cVar.v();
                cVar.w();
            } else {
                f10 = (float) cVar.h();
            }
        }
        cVar.e();
        return new p1.c(str, str2, str3, f10);
    }
}
