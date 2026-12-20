package v4;

import java.util.ArrayList;
import u3.f0;
import u3.g0;
import y3.o0;

/* loaded from: classes.dex */
abstract class r {
    public static String a(String str) {
        return String.format("The definition for object '%s' was not found in the application.", str);
    }

    public static c3.g b(String str) {
        return c3.g.a(a(str));
    }

    public static c3.g c(f0 f0Var) {
        t3.b bVar;
        ArrayList arrayList = new ArrayList();
        if (g0.f34473r.i(f0Var.f34455g)) {
            arrayList.add(new c3.e(c3.d.WARNING, f0Var.f34455g));
        }
        if (g0.f34473r.i(f0Var.f34454f)) {
            arrayList.add(new c3.e(c3.d.ERROR, f0Var.f34454f));
        }
        if (f0Var.b() && (bVar = f0Var.f34452d) != null) {
            String l10 = bVar.l("message");
            if (g0.f34473r.i(l10)) {
                arrayList.add(new c3.e(c3.d.ERROR, l10));
            }
            t3.a<t3.b> e10 = f0Var.f34452d.e("Messages");
            if (e10.length() == 0) {
                e10 = f0Var.f34452d.e("messages");
            }
            for (t3.b bVar2 : e10) {
                String l11 = bVar2.l("gxmessage");
                if (!g0.f34473r.i(l11)) {
                    l11 = bVar2.l("Description");
                }
                arrayList.add(new c3.e(b.e(bVar2.l("Type")), l11));
            }
        }
        return new c3.h(f0Var.f34453e, arrayList, f0Var.f34449a);
    }

    public static c3.g d(o0 o0Var) {
        if (o0Var.c()) {
            return c3.g.g();
        }
        return new c3.g(o0Var.b(), new c3.e(c3.d.ERROR, o0Var.a()));
    }
}
