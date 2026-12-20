package p3;

/* loaded from: classes.dex */
public abstract class e {
    public static final String a(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("call_type");
        aa.k.e(k10, "optStringProperty(\"call_type\")");
        return k10;
    }

    public static final String b(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("enter_effect");
        aa.k.e(k10, "optStringProperty(\"enter_effect\")");
        return k10;
    }

    public static final String c(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("close_effect");
        aa.k.e(k10, "optStringProperty(\"close_effect\")");
        return k10;
    }

    public static final String d(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("target_name");
        aa.k.e(k10, "optStringProperty(\"target_name\")");
        return k10;
    }

    public static final i e(j jVar) {
        aa.k.f(jVar, "<this>");
        String k10 = jVar.k("target_size");
        aa.k.e(k10, "optStringProperty(\"target_size\")");
        String k11 = jVar.k("target_width");
        aa.k.e(k11, "optStringProperty(\"target_width\")");
        String k12 = jVar.k("target_height");
        aa.k.e(k12, "optStringProperty(\"target_height\")");
        return new i(k10, e3.u.a(k11), e3.u.a(k12));
    }

    public static final boolean f(k3.v vVar) {
        return (vVar != null ? vVar.s() : null) == null || aa.k.a(vVar.s().k("content_size_change"), "gx_default");
    }

    public static final boolean g(k3.v vVar) {
        j s10;
        return aa.k.a((vVar == null || (s10 = vVar.s()) == null) ? null : s10.k("content_size_change"), "resize");
    }

    public static final boolean h(k3.v vVar) {
        j s10;
        return aa.k.a((vVar == null || (s10 = vVar.s()) == null) ? null : s10.k("content_size_change"), "scroll");
    }
}
