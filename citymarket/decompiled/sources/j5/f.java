package j5;

/* loaded from: classes.dex */
public abstract class f {
    public static final String a(p3.j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("SwitchOffColor");
        aa.k.e(k10, "optStringProperty(\"SwitchOffColor\")");
        return k10;
    }

    public static final String b(p3.j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("SwitchOffTextColor");
        aa.k.e(k10, "optStringProperty(\"SwitchOffTextColor\")");
        return k10;
    }

    public static final String c(p3.j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("SwitchOnColor");
        aa.k.e(k10, "optStringProperty(\"SwitchOnColor\")");
        return k10;
    }

    public static final String d(p3.j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("SwitchOnTextColor");
        aa.k.e(k10, "optStringProperty(\"SwitchOnTextColor\")");
        return k10;
    }

    public static final boolean e(p3.j jVar) {
        aa.k.f(jVar, "<this>");
        return c(jVar).length() == 0 && d(jVar).length() == 0 && a(jVar).length() == 0 && b(jVar).length() == 0;
    }
}
