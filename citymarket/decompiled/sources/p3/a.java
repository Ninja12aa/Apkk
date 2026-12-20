package p3;

/* loaded from: classes.dex */
public abstract class a {
    public static final j a(j jVar) {
        aa.k.f(jVar, "<this>");
        return jVar.V1("application_bar_back_button_class");
    }

    public static final String b(j jVar) {
        aa.k.f(jVar, "<this>");
        String r12 = jVar.r1("application_bar_back_button_image");
        aa.k.e(r12, "getImage(\"application_bar_back_button_image\")");
        return r12;
    }

    public static final j c(j jVar) {
        aa.k.f(jVar, "<this>");
        return jVar.V1("application_bar_default_button_class");
    }

    public static final String d(j jVar) {
        aa.k.f(jVar, "<this>");
        String r12 = jVar.r1("application_bar_icon");
        aa.k.e(r12, "getImage(\"application_bar_icon\")");
        return r12;
    }

    public static final Integer e(j jVar) {
        aa.k.f(jVar, "<this>");
        return n5.t.t(jVar.k("status_bar_color"));
    }

    public static final String f(j jVar) {
        aa.k.f(jVar, "<this>");
        String r12 = jVar.r1("title_image");
        aa.k.e(r12, "getImage(\"title_image\")");
        return r12;
    }
}
