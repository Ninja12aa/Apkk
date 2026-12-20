package h2;

/* loaded from: classes.dex */
public abstract class u {
    public static k6.g a(u0 u0Var, int i10) {
        k6.g r10;
        char h10;
        String b10;
        String n10;
        byte m10;
        String l10;
        if (i10 == -1) {
            r10 = l6.v.f30554b.l(l6.v.f30554b.q(u0Var));
        } else {
            r10 = l6.v.f30554b.r(i10);
        }
        l6.a h11 = u0Var.h();
        if (u0Var.k().equalsIgnoreCase((String) l6.v.f30554b.a("LANG_NAME", "English"))) {
            h10 = h11.h();
            b10 = h11.b();
            n10 = h11.n();
            m10 = h11.m();
            l10 = h11.l();
        } else {
            h10 = u0Var.l("decimal_point").charAt(0);
            b10 = u0Var.l("date_fmt");
            n10 = u0Var.l("time_fmt");
            m10 = u0Var.h().m();
            l10 = u0Var.l("code");
        }
        r10.a(h10, b10, n10, m10, l10);
        return r10;
    }
}
