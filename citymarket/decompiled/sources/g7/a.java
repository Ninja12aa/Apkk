package g7;

import com.onesignal.a3;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static a f28202b;

    /* renamed from: a, reason: collision with root package name */
    private b f28203a;

    public a(a3 a3Var) {
        f28202b = this;
        if (a3Var.e(a3Var.f(), "PREFS_OS_LANGUAGE", null) != null) {
            this.f28203a = new c(a3Var);
        } else {
            this.f28203a = new d();
        }
    }

    public static a a() {
        return f28202b;
    }

    public String b() {
        return this.f28203a.getLanguage();
    }
}
