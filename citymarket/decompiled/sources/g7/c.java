package g7;

import com.onesignal.a3;

/* loaded from: classes3.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private final a3 f28204a;

    public c(a3 a3Var) {
        this.f28204a = a3Var;
    }

    @Override // g7.b
    public String getLanguage() {
        a3 a3Var = this.f28204a;
        return a3Var.e(a3Var.f(), "PREFS_OS_LANGUAGE", "en");
    }
}
