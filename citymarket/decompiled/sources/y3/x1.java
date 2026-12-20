package y3;

import android.net.Uri;
import android.util.Pair;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: g, reason: collision with root package name */
    public static final a f36388g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final e3.z f36389a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadLocal f36390b;

    /* renamed from: c, reason: collision with root package name */
    private final u3.a f36391c;

    /* renamed from: d, reason: collision with root package name */
    private final o5.c f36392d;

    /* renamed from: e, reason: collision with root package name */
    private String f36393e;

    /* renamed from: f, reason: collision with root package name */
    private String f36394f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public enum b {
        NOT_HANDLED,
        CALLED_ACTIVITY,
        FINISHED_ACTIVITY
    }

    public interface c {
        String a(String str);
    }

    public interface d {
        String a(String str);
    }

    public enum e {
        SUCCESS,
        FAILURE,
        CHANGE_PASSWORD,
        OTP_REQUIRED,
        OTP_LINK,
        TFA_REQUIRED
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        private boolean f36406a;

        public final boolean a() {
            return this.f36406a;
        }

        public final void b(boolean z10) {
            this.f36406a = z10;
        }
    }

    public x1(e3.z zVar) {
        aa.k.f(zVar, "app");
        this.f36389a = zVar;
        this.f36390b = new ThreadLocal();
        u3.a d10 = u3.g0.f34456a.d("connection_info");
        aa.k.e(d10, "Application.getClientStorage(STORAGE_KEY)");
        this.f36391c = d10;
        this.f36392d = new o5.c(d10);
        this.f36393e = "";
        this.f36394f = "OAuth";
    }

    private final boolean B() {
        if (this.f36389a.j()) {
            return l(p("device", null, null, null, null), true);
        }
        return false;
    }

    private final boolean E() {
        String d10 = this.f36391c.d("refresh_token", "");
        if (d10 == null || d10.length() == 0) {
            return false;
        }
        this.f36391c.a("refresh_token");
        return l(p("refresh_token", null, null, d10, null), s());
    }

    private final x3.r c(u3.f0 f0Var, boolean z10, boolean z11) {
        if (!f0Var.b()) {
            return i(f0Var);
        }
        String a10 = f0Var.a("user_guid");
        String a11 = f0Var.a("access_token");
        g(a10, a11, f0Var.a("refresh_token"), k(f0Var.a("token_type")), z10, z11);
        if (a11 == null) {
            u3.g0.f34465j.c("Error reading server response: access_token is null");
            return i(f0Var);
        }
        x3.r h10 = x3.r.h(e.SUCCESS);
        aa.k.e(h10, "ok(LoginStatus.SUCCESS)");
        return h10;
    }

    private final boolean f(String str, String str2, String str3, boolean z10, boolean z11) {
        A(str3);
        if (str2 != null && str2.length() != 0) {
            z(str2);
        }
        if (!z10) {
            String d10 = this.f36391c.d("user_guid", "");
            if (str == null || str.length() == 0 || !ha.q.n(str, d10, true)) {
                x4.d.d();
            }
        }
        w("user_guid", str);
        this.f36391c.f("is_anonymous_user", z11);
        this.f36391c.f("disable_anonymous_login", !z11);
        u3.l lVar = u3.g0.f34461f;
        u3.h0 h0Var = this.f36389a.f27247h;
        JSONObject p10 = lVar.p(h0Var != null ? h0Var.v() : null);
        if (p10 != null) {
            this.f36392d.b(p10);
            return true;
        }
        this.f36392d.a(str, z11);
        return false;
    }

    private final void g(String str, String str2, String str3, String str4, boolean z10, boolean z11) {
        w("access_token", str2);
        w("refresh_token", str3);
        w("token_type", str4);
        this.f36391c.a("tokens");
        f(str, str2, str4, z10, z11);
    }

    private final void h(String str, String str2, String str3, String str4) {
        w("tokens", str4);
        this.f36391c.a("access_token");
        this.f36391c.a("refresh_token");
        this.f36391c.a("token_type");
        f(str, str2, str3, false, false);
    }

    private final String k(String str) {
        return (str == null || str.length() == 0) ? "OAuth" : str;
    }

    private final boolean l(Map map, boolean z10) {
        u3.h0 h0Var = this.f36389a.f27247h;
        u3.f0 w10 = u3.g0.f34461f.w(h0Var != null ? h0Var.l() : null, map, null);
        aa.k.e(w10, "loginResponse");
        return c(w10, true, z10).f();
    }

    private final void q(x2.h1 h1Var) {
        if (t() && l.k(h1Var)) {
            l.m(h1Var);
        } else {
            com.genexus.android.core.activities.k.m(h1Var);
        }
    }

    private final void w(String str, String str2) {
        if (str2 != null) {
            this.f36391c.e(str, str2);
        }
    }

    private final void x() {
        z("");
        A("OAuth");
    }

    public final void A(String str) {
        aa.k.f(str, "tokenType");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = aa.k.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        this.f36394f = str.subSequence(i10, length + 1).toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (B() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C() {
        Boolean bool = (Boolean) this.f36390b.get();
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        try {
            this.f36390b.set(Boolean.TRUE);
            if (!E()) {
                if (!this.f36391c.b("disable_anonymous_login", false)) {
                }
                return false;
            }
            return true;
        } finally {
            this.f36390b.set(Boolean.FALSE);
        }
    }

    public final u3.f0 D(String str) {
        Map p10 = p("refresh_token", null, null, str, null);
        u3.h0 h0Var = this.f36389a.f27247h;
        u3.f0 w10 = u3.g0.f34461f.w(h0Var != null ? h0Var.l() : null, p10, null);
        aa.k.e(w10, "HttpService.callAccessMa…i, oauthParameters, null)");
        return w10;
    }

    public final x3.r a(String str) {
        x3.r b10;
        String str2;
        Uri parse = Uri.parse(str);
        if (parse == null) {
            x3.r rVar = x3.r.f36066e;
            aa.k.e(rVar, "FALSE");
            return rVar;
        }
        String queryParameter = parse.getQueryParameter("user_guid");
        String queryParameter2 = parse.getQueryParameter("access_token");
        String queryParameter3 = parse.getQueryParameter("refresh_token");
        String k10 = k(parse.getQueryParameter("token_type"));
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            b10 = x3.r.b(parse.getQueryParameter("error_message"));
            str2 = "{\n            // Read an…r(errorMessage)\n        }";
        } else {
            g(queryParameter, queryParameter2, queryParameter3, k10, false, false);
            b10 = x3.r.f36065d;
            str2 = "{\n            // Success…sultDetail.TRUE\n        }";
        }
        aa.k.e(b10, str2);
        return b10;
    }

    public final x3.r b(u3.f0 f0Var) {
        aa.k.f(f0Var, "response");
        return c(f0Var, false, false);
    }

    public final Pair d(x2.h1 h1Var, c cVar) {
        aa.k.f(cVar, "f");
        String a10 = cVar.a(this.f36391c.d("tokens", ""));
        if (a10 == null || a10.length() == 0) {
            return new Pair(Boolean.FALSE, null);
        }
        l.l(h1Var);
        String[] strArr = (String[]) new ha.f(";").c(a10, 0).toArray(new String[0]);
        String str = strArr[0];
        String str2 = strArr[1];
        return new Pair(Boolean.valueOf(f(str, str2, strArr[3], false, false)), strArr[2]);
    }

    public final x3.r e(x2.h1 h1Var, d dVar, u3.f0 f0Var) {
        x3.r c10;
        String str;
        aa.k.f(dVar, "f");
        aa.k.f(f0Var, "response");
        if (!f0Var.b()) {
            return i(f0Var);
        }
        String a10 = f0Var.a("user_guid");
        String a11 = f0Var.a("access_token");
        String a12 = f0Var.a("refresh_token");
        String k10 = k(f0Var.a("token_type"));
        String a13 = dVar.a(a10 + ';' + a11 + ';' + a12 + ';' + k10);
        if (a13 != null) {
            l.l(h1Var);
            aa.k.e(a10, "userId");
            aa.k.e(a11, "accessToken");
            h(a10, a11, k10, a13);
            c10 = x3.r.h(e.SUCCESS);
            str = "{\n            Biometrics…Status.SUCCESS)\n        }";
        } else {
            u3.g0.f34465j.c("Failed to encrypt in afterLoginBiometrics");
            c10 = x3.r.c("", e.FAILURE);
            str = "{\n            Services.L…Status.FAILURE)\n        }";
        }
        aa.k.e(c10, str);
        return c10;
    }

    public final x3.r i(u3.f0 f0Var) {
        x3.r c10;
        String str;
        aa.k.f(f0Var, "response");
        ArrayList arrayList = new ArrayList();
        String a10 = f0Var.a("error_description");
        if (a10 != null && a10.length() != 0) {
            arrayList.add(f0Var.a("error_description"));
        }
        String str2 = f0Var.f34454f;
        if (str2 != null && str2.length() != 0) {
            arrayList.add(f0Var.f34454f);
        }
        String B = u3.g0.f34473r.B(arrayList, x3.v.f36072a);
        int i10 = f0Var.f34453e;
        if (i10 == 5) {
            c10 = x3.r.c(B, e.CHANGE_PASSWORD);
            str = "error(message, LoginStatus.CHANGE_PASSWORD)";
        } else if (i10 == 7) {
            c10 = x3.r.c(B, e.OTP_REQUIRED);
            str = "error(message, LoginStatus.OTP_REQUIRED)";
        } else if (i10 == 8) {
            c10 = x3.r.c(B, e.OTP_LINK);
            str = "error(message, LoginStatus.OTP_LINK)";
        } else if (i10 != 9) {
            c10 = x3.r.c(B, e.FAILURE);
            str = "error(message, LoginStatus.FAILURE)";
        } else {
            c10 = x3.r.c(B, e.TFA_REQUIRED);
            str = "error(message, LoginStatus.TFA_REQUIRED)";
        }
        aa.k.e(c10, str);
        return c10;
    }

    public final boolean j(x2.h1 h1Var, e3.h0 h0Var) {
        aa.k.f(h1Var, Constants.MessagePayloadKeys.FROM);
        if (!(h0Var != null ? h0Var.r() : this.f36389a.b0()) || this.f36393e.length() != 0 || y() || this.f36389a.j()) {
            return false;
        }
        q(h1Var);
        return true;
    }

    public final String m() {
        return this.f36393e;
    }

    public final String n() {
        return this.f36394f;
    }

    public final o5.d o() {
        return this.f36392d.d();
    }

    public final Map p(String str, String str2, String str3, String str4, r3.b bVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("client_id", this.f36389a.g());
        linkedHashMap.put("grant_type", str);
        if (str4 != null && str4.length() != 0) {
            linkedHashMap.put("refresh_token", str4);
        }
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("username", str2);
            linkedHashMap.put("password", str3);
        }
        if (bVar != null) {
            linkedHashMap.put("additional_parameters", bVar.u0((short) 2).toString());
        }
        linkedHashMap.put("scope", "FullControl");
        return linkedHashMap;
    }

    public final b r(x2.h1 h1Var, int i10, String str, f fVar) {
        aa.k.f(h1Var, Constants.MessagePayloadKeys.FROM);
        if (fVar == null) {
            fVar = new f();
        }
        if (i10 == 3) {
            q(h1Var);
            return b.CALLED_ACTIVITY;
        }
        if (i10 == 4) {
            String q10 = this.f36389a.q();
            if (q10.length() > 0) {
                if (str != null && str.length() != 0) {
                    u3.g0.f34465j.g(str);
                }
                if (fVar.a()) {
                    h1Var.e().finish();
                    return b.FINISHED_ACTIVITY;
                }
                if (com.genexus.android.core.activities.k.e(h1Var, q10)) {
                    fVar.b(true);
                    return b.CALLED_ACTIVITY;
                }
            }
        }
        return b.NOT_HANDLED;
    }

    public final boolean s() {
        return this.f36389a.j() && this.f36391c.b("is_anonymous_user", false);
    }

    public final boolean t() {
        if (!l.i()) {
            return false;
        }
        String d10 = this.f36391c.d("tokens", "");
        return !(d10 == null || d10.length() == 0);
    }

    public final void u() {
        u3.l lVar = u3.g0.f34461f;
        u3.h0 h0Var = this.f36389a.f27247h;
        lVar.w(h0Var != null ? h0Var.m() : null, null, null);
        v();
    }

    public final void v() {
        x();
        this.f36391c.a("tokens");
        this.f36391c.a("access_token");
        this.f36391c.a("refresh_token");
        this.f36391c.a("token_type");
        this.f36391c.a("user_guid");
        this.f36391c.a("is_anonymous_user");
        this.f36391c.a("disable_anonymous_login");
        this.f36392d.c();
        x4.d.d();
    }

    public final boolean y() {
        if (!this.f36389a.b0() || this.f36393e.length() != 0) {
            return false;
        }
        String d10 = this.f36391c.d("access_token", "");
        String d11 = this.f36391c.d("token_type", "OAuth");
        if (d10 == null || d10.length() == 0) {
            return false;
        }
        aa.k.e(d10, "token");
        z(d10);
        aa.k.e(d11, "tokenType");
        A(d11);
        this.f36392d.e();
        return true;
    }

    public final void z(String str) {
        aa.k.f(str, "token");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = aa.k.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        this.f36393e = str.subSequence(i10, length + 1).toString();
    }
}
