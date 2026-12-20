package y3;

import android.view.View;

/* loaded from: classes.dex */
public abstract class v1 {
    public static String a(String str, e3.p0 p0Var) {
        for (int i10 = 0; i10 < p0Var.c().size(); i10++) {
            String str2 = (String) p0Var.c().get(i10);
            e3.d e10 = u3.g0.f34456a.getDefinition().e(str2);
            if (str2.equals(str)) {
                return str;
            }
            if (e10.O0() != null && e10.O0().equals(str)) {
                return str2;
            }
        }
        for (int i11 = 0; i11 < p0Var.b().size(); i11++) {
            String str3 = (String) p0Var.b().get(i11);
            if (str3.equals(str)) {
                return str;
            }
            e3.d e11 = u3.g0.f34456a.getDefinition().e(str3);
            if (e11.O0() != null && e11.O0().equals(str)) {
                return str3;
            }
        }
        return str;
    }

    public static boolean b(d5.c cVar, View view) {
        n3.c cVar2 = (n3.c) view.getTag(com.genexus.android.layout.s.f7722c);
        if (cVar2 == null) {
            return false;
        }
        return cVar.a(cVar2.d(), new d5.b(view));
    }

    public static boolean c(x2.h1 h1Var, e3.p0 p0Var) {
        e3.x0 y10;
        if (p0Var == null || (y10 = u3.g0.f34456a.getDefinition().y(p0Var.a())) == null || y10.e(0).b() == null) {
            return false;
        }
        com.genexus.android.core.activities.k.i(h1Var, y10.e(0).b(), null, 3, true);
        return true;
    }

    public static boolean d(View view) {
        return view.getTag(com.genexus.android.layout.s.f7722c) != null;
    }

    public static void e(View view, n3.c cVar) {
        view.setTag(com.genexus.android.layout.s.f7722c, cVar);
    }
}
