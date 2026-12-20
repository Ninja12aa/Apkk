package p3;

import u3.g0;

/* loaded from: classes.dex */
public abstract class h {
    public static final Integer a(j jVar) {
        aa.k.f(jVar, "<this>");
        return n5.t.t(jVar.k("tab_strip_indicator_color"));
    }

    public static final j b(j jVar) {
        aa.k.f(jVar, "<this>");
        return jVar.V1("ThemeSelectedTabPageClassReference");
    }

    public static final Integer c(j jVar) {
        aa.k.f(jVar, "<this>");
        return n5.t.t(jVar.k("tab_strip_background_color"));
    }

    public static final Integer d(j jVar) {
        aa.k.f(jVar, "<this>");
        Integer o10 = g0.f34473r.o(jVar.k("tab_strip_elevation"));
        if (o10 != null) {
            return Integer.valueOf(g0.f34458c.f(o10.intValue()));
        }
        return null;
    }

    public static final int e(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("tab_strip_height");
        aa.k.e(k10, "optStringProperty(\"tab_strip_height\")");
        Integer H = g0.f34473r.H(k10, "dip");
        if (H != null) {
            return g0.f34458c.f(H.intValue());
        }
        return 0;
    }

    public static final int f(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("tabs_position");
        aa.k.e(k10, "optStringProperty(\"tabs_position\")");
        return (x3.v.d(k10) && ha.q.n(k10, "bottom", true)) ? 1 : 0;
    }

    public static final j g(j jVar) {
        aa.k.f(jVar, "<this>");
        return jVar.V1("ThemeUnselectedTabPageClassReference");
    }
}
