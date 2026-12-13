package R2;

import J2.AbstractC0082i;
import J2.N;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.CustomTabMainActivity;
import java.math.BigInteger;
import java.util.Random;
import l0.AbstractActivityC0918A;
import o4.AbstractC1032b;
import org.json.JSONException;
import org.json.JSONObject;
import q2.EnumC1160e;

/* renamed from: R2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0248b extends B {
    public static final Parcelable.Creator<C0248b> CREATOR = new C0247a(0);

    /* renamed from: w, reason: collision with root package name */
    public static boolean f5724w;

    /* renamed from: e, reason: collision with root package name */
    public String f5725e;

    /* renamed from: f, reason: collision with root package name */
    public final String f5726f;

    /* renamed from: t, reason: collision with root package name */
    public final String f5727t;

    /* renamed from: u, reason: collision with root package name */
    public final String f5728u;

    /* renamed from: v, reason: collision with root package name */
    public final EnumC1160e f5729v;

    public C0248b(Parcel parcel) {
        super(1, parcel);
        this.f5728u = "custom_tab";
        this.f5729v = EnumC1160e.CHROME_CUSTOM_TAB;
        this.f5726f = parcel.readString();
        this.f5727t = AbstractC0082i.e(super.f());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5728u;
    }

    @Override // R2.y
    public final String f() {
        return this.f5727t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r9.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0100  */
    @Override // R2.B, R2.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i9, int i10, Intent intent) {
        o oVar;
        String str;
        int parseInt;
        boolean z8 = false;
        if (intent != null) {
            int i11 = CustomTabMainActivity.f9902c;
        }
        if (i9 == 1 && (oVar = d().f5803t) != null) {
            if (i10 != -1) {
                q(oVar, null, new q2.o());
                return false;
            }
            if (intent != null) {
                int i12 = CustomTabMainActivity.f9902c;
                str = intent.getStringExtra("CustomTabMainActivity.extra_url");
            } else {
                str = null;
            }
            if (str != null && (P7.p.D(str, "fbconnect://cct.") || P7.p.D(str, super.f()))) {
                Uri parse = Uri.parse(str);
                Bundle H8 = N.H(parse.getQuery());
                H8.putAll(N.H(parse.getFragment()));
                try {
                    String string = H8.getString("state");
                    if (string != null) {
                        z8 = kotlin.jvm.internal.k.a(new JSONObject(string).getString("7_challenge"), this.f5726f);
                    }
                } catch (JSONException unused) {
                }
                if (z8) {
                    String string2 = H8.getString("error");
                    if (string2 == null) {
                        string2 = H8.getString("error_type");
                    }
                    String string3 = H8.getString("error_msg");
                    if (string3 == null) {
                        string3 = H8.getString("error_message");
                    }
                    if (string3 == null) {
                        string3 = H8.getString("error_description");
                    }
                    String string4 = H8.getString("error_code");
                    if (string4 != null) {
                        try {
                            parseInt = Integer.parseInt(string4);
                        } catch (NumberFormatException unused2) {
                        }
                        if (!N.C(string2) && N.C(string3) && parseInt == -1) {
                            if (H8.containsKey("access_token")) {
                                q(oVar, H8, null);
                            } else {
                                q2.s.c().execute(new B2.j(this, oVar, H8, 5));
                            }
                        } else if (string2 == null && (string2.equals("access_denied") || string2.equals("OAuthAccessDeniedException"))) {
                            q(oVar, null, new q2.o());
                        } else if (parseInt != 4201) {
                            q(oVar, null, new q2.o());
                        } else {
                            q(oVar, null, new q2.u(new q2.p(string2, parseInt, string3), string3));
                        }
                    }
                    parseInt = -1;
                    if (!N.C(string2)) {
                    }
                    if (string2 == null) {
                    }
                    if (parseInt != 4201) {
                    }
                } else {
                    q(oVar, null, new q2.m("Invalid state parameter"));
                }
            }
            return true;
        }
        return false;
    }

    @Override // R2.y
    public final void j(JSONObject jSONObject) {
        jSONObject.put("7_challenge", this.f5726f);
    }

    @Override // R2.y
    public final int k(o request) {
        String str = this.f5727t;
        kotlin.jvm.internal.k.f(request, "request");
        q d4 = d();
        if (str.length() != 0) {
            Bundle m = m(request);
            m.putString("redirect_uri", str);
            int i9 = request.f5787y;
            boolean z8 = i9 == 2;
            String str2 = request.f5779d;
            if (z8) {
                m.putString("app_id", str2);
            } else {
                m.putString("client_id", str2);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.k.e(jSONObject2, "e2e.toString()");
            m.putString("e2e", jSONObject2);
            if (i9 == 2) {
                m.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
            } else {
                if (request.f5777b.contains("openid")) {
                    m.putString("nonce", request.f5772B);
                }
                m.putString("response_type", "id_token,token,signed_request,graph_domain");
            }
            m.putString("code_challenge", request.f5774D);
            int i10 = request.f5775E;
            m.putString("code_challenge_method", i10 != 0 ? B2.v.t(i10) : null);
            m.putString("return_scopes", "true");
            m.putString("auth_type", request.f5783u);
            m.putString("login_behavior", B2.v.v(request.f5776a));
            q2.s sVar = q2.s.f15565a;
            m.putString("sdk", "android-18.1.3");
            m.putString("sso", "chrome_custom_tab");
            m.putString("cct_prefetching", q2.s.l ? "1" : "0");
            if (request.f5788z) {
                m.putString("fx_app", B2.v.i(i9));
            }
            if (request.f5771A) {
                m.putString("skip_dedupe", "true");
            }
            String str3 = request.f5785w;
            if (str3 != null) {
                m.putString("messenger_page_id", str3);
                m.putString("reset_messenger_state", request.f5786x ? "1" : "0");
            }
            if (f5724w) {
                m.putString("cct_over_app_switch", "1");
            }
            if (q2.s.l) {
                if (i9 == 2) {
                    l5.g gVar = C0249c.f5730b;
                    AbstractC1032b.G(N.a(N.r(), "oauth/authorize", m));
                } else {
                    l5.g gVar2 = C0249c.f5730b;
                    AbstractC1032b.G(N.a(N.p(), q2.s.d() + "/dialog/oauth", m));
                }
            }
            AbstractActivityC0918A e9 = d4.e();
            if (e9 != null) {
                Intent intent = new Intent(e9, (Class<?>) CustomTabMainActivity.class);
                int i11 = CustomTabMainActivity.f9902c;
                intent.putExtra("CustomTabMainActivity.extra_action", "oauth");
                intent.putExtra("CustomTabMainActivity.extra_params", m);
                String str4 = this.f5725e;
                if (str4 == null) {
                    str4 = AbstractC0082i.c();
                    this.f5725e = str4;
                }
                intent.putExtra("CustomTabMainActivity.extra_chromePackage", str4);
                intent.putExtra("CustomTabMainActivity.extra_targetApp", B2.v.i(i9));
                r rVar = d4.f5799c;
                if (rVar != null) {
                    rVar.startActivityForResult(intent, 1);
                }
                return 1;
            }
        }
        return 0;
    }

    @Override // R2.B
    public final EnumC1160e n() {
        return this.f5729v;
    }

    @Override // R2.y, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        super.writeToParcel(dest, i9);
        dest.writeString(this.f5726f);
    }

    public C0248b(q qVar) {
        this.f5834b = qVar;
        this.f5728u = "custom_tab";
        this.f5729v = EnumC1160e.CHROME_CUSTOM_TAB;
        String bigInteger = new BigInteger(100, new Random()).toString(32);
        kotlin.jvm.internal.k.e(bigInteger, "BigInteger(length * 5, r).toString(32)");
        this.f5726f = bigInteger;
        f5724w = false;
        this.f5727t = AbstractC0082i.e(super.f());
    }
}
