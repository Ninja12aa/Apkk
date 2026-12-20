package u6;

import h2.s0;
import h2.u;
import h2.u0;
import java.util.Date;
import l6.v;
import m6.x;

/* loaded from: classes.dex */
public abstract class c {

    static class a implements m9.a {
        a() {
        }

        @Override // m9.a
        public String a(Date date) {
            if (date == null) {
                throw new m9.d("Null pointer");
            }
            x xVar = (x) u.a(new u0(u0.o()), -1);
            s0 e10 = xVar.e();
            String format = e10.format(date, e10.getDateFormat() + " " + e10.getTimeFormat());
            try {
                m6.d.l().e(xVar.d());
            } catch (Throwable unused) {
            }
            return format;
        }
    }

    public static void a() {
        v.f30553a = new e();
        v.f30554b = new b();
        v.f30570r = new u6.a();
        v.f30555c = new n();
        v.f30556d = new s();
        v.f30557e = new k();
        v.f30559g = new f();
        v.f30560h = new g();
        v.f30562j = new i();
        v.f30563k = new j();
        v.f30557e = new k();
        v.f30564l = new l();
        v.f30565m = new m();
        v.f30566n = new o();
        v.f30558f = new p();
        v.f30567o = new q();
        v.f30569q = new d();
        v.f30561i = new h();
        v.f30568p = new r();
        v.f30571s = true;
        v.f30572t = "SSS";
        v.f30573u = true;
        v.f30574v = "EEEE";
        v.f30576x = "8859_1";
        v.f30577y = false;
        m9.e.f31289d = new a();
    }
}
