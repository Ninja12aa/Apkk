package l3;

import android.content.Context;
import e3.f0;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class b extends i {
    private e3.f l(e3.g gVar, t3.b bVar) {
        e3.f fVar = new e3.f(gVar);
        String a10 = i.a(bVar.l("@Image"));
        String a11 = i.a(bVar.l("@UnselectedImage"));
        String i10 = bVar.i("@Data", "");
        String i11 = bVar.i("@Name", "");
        String i12 = bVar.i("@Class", "");
        String i13 = bVar.i("@Description", "");
        String i14 = bVar.i("@Link", "");
        fVar.g0(bVar);
        fVar.a1(i12);
        t3.a e10 = bVar.e("Item");
        for (int i15 = 0; i15 < e10.length(); i15++) {
            fVar.getItems().add(l(gVar, e10.M(i15)));
        }
        m.r(gVar, fVar.c(), bVar);
        fVar.setName(i11);
        fVar.b1(i13);
        if (i14.length() > 0) {
            fVar.Y0((short) 100);
            fVar.Z0(i14);
        } else {
            fVar.Y0(f3.e.b(i10));
            fVar.Z0(i.a(i10));
        }
        fVar.X0(a10);
        fVar.c1(a11);
        return fVar;
    }

    private e3.g m(t3.b bVar) {
        if (bVar == null) {
            return null;
        }
        e3.g gVar = new e3.g();
        t3.b c10 = bVar.c("Dashboard");
        String a10 = i.a(c10.getString("@Background"));
        String a11 = i.a(c10.getString("@Header"));
        String a12 = i.a(c10.getString("@Title"));
        String l10 = c10.l("@Class");
        gVar.S(a12);
        gVar.c0(l10);
        gVar.T(c10.l("@Control"));
        gVar.Z(c10.l("@TabsBehavior"));
        gVar.b0(c10.l("@ImagePosition"));
        gVar.e0(c10.l("@UserControl"));
        gVar.W(c10.a("@showAds"));
        gVar.P(c10.l("@adsPosition"));
        gVar.R(a10);
        gVar.V(a11);
        gVar.X(c10.a("@showApplicationBars"));
        gVar.Q(c10.l("@applicationBarsClass"));
        gVar.l0().g0(c10.c("instanceProperties"));
        m.K(gVar, c10);
        t3.a e10 = c10.e("Item");
        for (int i10 = 0; i10 < e10.length(); i10++) {
            e3.f l11 = l(gVar, e10.M(i10));
            if (l11 != null) {
                gVar.A().add(l11);
            }
        }
        t3.b c11 = c10.c("events");
        if (c11 != null) {
            for (t3.b bVar2 : c11.e("Item")) {
                e3.f l12 = l(gVar, bVar2);
                if (l12 != null) {
                    e3.a O0 = l12.O0();
                    m.v(gVar, O0.R0(), bVar2);
                    gVar.l().add(O0);
                }
            }
        }
        t3.b c12 = c10.c("subroutines");
        if (c12 != null) {
            for (t3.b bVar3 : c12.e("Item")) {
                e3.f l13 = l(gVar, bVar3);
                if (l13 != null) {
                    e3.a O02 = l13.O0();
                    m.v(gVar, O02.R0(), bVar3);
                    gVar.F().add(O02);
                }
            }
        }
        t3.b c13 = c10.c("notifications");
        if (c13 != null) {
            t3.a e11 = c13.e("Action");
            for (int i11 = 0; i11 < e11.length(); i11++) {
                e3.f l14 = l(gVar, e11.M(i11));
                if (l14 != null) {
                    gVar.B().put(l14.getName(), l14);
                }
            }
        }
        return gVar;
    }

    @Override // l3.i
    public f0 k(Context context, String str) {
        t3.b c10 = i.c(context, v.i(str));
        if (c10 != null) {
            return m(c10);
        }
        g0.f34465j.c("Could not connect to metadata for " + str);
        return null;
    }
}
