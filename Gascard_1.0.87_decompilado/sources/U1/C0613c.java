package U1;

import B0.RunnableC0042e;
import M1.AbstractC0138j;
import M1.T;
import O2.F5;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.CustomTabMainActivity;
import io.sentry.SentryBaseEvent;
import java.math.BigInteger;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;
import t1.EnumC1700f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0613c extends K {
    public static final Parcelable.Creator<C0613c> CREATOR = new C0612b(0);

    /* renamed from: c0, reason: collision with root package name */
    public static boolean f4328c0;

    /* renamed from: X, reason: collision with root package name */
    public String f4329X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f4330Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f4331Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f4332a0;

    /* renamed from: b0, reason: collision with root package name */
    public final EnumC1700f f4333b0;

    public C0613c(Parcel parcel) {
        super(parcel, 1);
        this.f4332a0 = "custom_tab";
        this.f4333b0 = EnumC1700f.CHROME_CUSTOM_TAB;
        this.f4330Y = parcel.readString();
        this.f4331Z = AbstractC0138j.g(super.f());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4332a0;
    }

    @Override // U1.F
    public final String f() {
        return this.f4331Z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r9.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    @Override // U1.K, U1.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i6, int i7, Intent intent) {
        s sVar;
        String str;
        int parseInt;
        boolean z3 = false;
        if (intent != null) {
            int i8 = CustomTabMainActivity.f6472M;
        }
        if (i6 == 1 && (sVar = d().f4404Z) != null) {
            if (i7 == -1) {
                if (intent != null) {
                    int i9 = CustomTabMainActivity.f6472M;
                    str = intent.getStringExtra("CustomTabMainActivity.extra_url");
                } else {
                    str = null;
                }
                if (str != null && (O5.p.g(str, "fbconnect://cct.") || O5.p.g(str, super.f()))) {
                    Uri parse = Uri.parse(str);
                    Bundle E6 = T.E(parse.getQuery());
                    E6.putAll(T.E(parse.getFragment()));
                    try {
                        String string = E6.getString("state");
                        if (string != null) {
                            z3 = G5.i.a(new JSONObject(string).getString("7_challenge"), this.f4330Y);
                        }
                    } catch (JSONException unused) {
                    }
                    if (!z3) {
                        q(sVar, null, new t1.n("Invalid state parameter"));
                    } else {
                        String string2 = E6.getString("error");
                        if (string2 == null) {
                            string2 = E6.getString("error_type");
                        }
                        String string3 = E6.getString("error_msg");
                        if (string3 == null) {
                            string3 = E6.getString("error_message");
                        }
                        if (string3 == null) {
                            string3 = E6.getString("error_description");
                        }
                        String string4 = E6.getString("error_code");
                        if (string4 != null) {
                            try {
                                parseInt = Integer.parseInt(string4);
                            } catch (NumberFormatException unused2) {
                            }
                            if (!T.y(string2) && T.y(string3) && parseInt == -1) {
                                if (E6.containsKey("access_token")) {
                                    q(sVar, E6, null);
                                } else {
                                    t1.s.c().execute(new RunnableC0042e(this, sVar, E6, 12));
                                }
                            } else if (string2 == null && (string2.equals("access_denied") || string2.equals("OAuthAccessDeniedException"))) {
                                q(sVar, null, new t1.p());
                            } else if (parseInt != 4201) {
                                q(sVar, null, new t1.p());
                            } else {
                                q(sVar, null, new t1.u(new t1.r(string2, parseInt, string3), string3));
                            }
                        }
                        parseInt = -1;
                        if (!T.y(string2)) {
                        }
                        if (string2 == null) {
                        }
                        if (parseInt != 4201) {
                        }
                    }
                }
                return true;
            }
            q(sVar, null, new t1.p());
            return false;
        }
        return false;
    }

    @Override // U1.F
    public final void j(JSONObject jSONObject) {
        jSONObject.put("7_challenge", this.f4330Y);
    }

    @Override // U1.F
    public final int k(s sVar) {
        String str;
        String str2;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        J j = sVar.f4384e0;
        v d6 = d();
        String str3 = this.f4331Z;
        if (str3.length() != 0) {
            Bundle m6 = m(sVar);
            String str4 = sVar.f4376Q;
            m6.putString("redirect_uri", str3);
            if (j == J.INSTAGRAM) {
                m6.putString("app_id", str4);
            } else {
                m6.putString("client_id", str4);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            G5.i.e("e2e.toString()", jSONObject2);
            m6.putString("e2e", jSONObject2);
            J j6 = J.INSTAGRAM;
            if (j == j6) {
                m6.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
            } else {
                if (sVar.f4374L.contains("openid")) {
                    m6.putString("nonce", sVar.h0);
                }
                m6.putString("response_type", "id_token,token,signed_request,graph_domain");
            }
            m6.putString("code_challenge", sVar.f4388j0);
            EnumC0611a enumC0611a = sVar.f4389k0;
            if (enumC0611a != null) {
                str = enumC0611a.name();
            } else {
                str = null;
            }
            m6.putString("code_challenge_method", str);
            m6.putString("return_scopes", "true");
            m6.putString("auth_type", sVar.f4380a0);
            m6.putString("login_behavior", sVar.f4373H.name());
            t1.s sVar2 = t1.s.f12996a;
            m6.putString(SentryBaseEvent.JsonKeys.SDK, "android-18.1.3");
            m6.putString("sso", "chrome_custom_tab");
            String str5 = "0";
            if (t1.s.f13006l) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            m6.putString("cct_prefetching", str2);
            if (sVar.f4385f0) {
                m6.putString("fx_app", j.toString());
            }
            if (sVar.f4386g0) {
                m6.putString("skip_dedupe", "true");
            }
            String str6 = sVar.f4382c0;
            if (str6 != null) {
                m6.putString("messenger_page_id", str6);
                if (sVar.f4383d0) {
                    str5 = "1";
                }
                m6.putString("reset_messenger_state", str5);
            }
            if (f4328c0) {
                m6.putString("cct_over_app_switch", "1");
            }
            if (t1.s.f13006l) {
                if (j == j6) {
                    io.sentry.util.q qVar = C0614d.f4334b;
                    F5.a(T.a(AbstractC0138j.e(), "oauth/authorize", m6));
                } else {
                    io.sentry.util.q qVar2 = C0614d.f4334b;
                    F5.a(T.a(AbstractC0138j.d(), t1.s.d() + "/dialog/oauth", m6));
                }
            }
            B0.H e5 = d6.e();
            if (e5 != null) {
                Intent intent = new Intent(e5, (Class<?>) CustomTabMainActivity.class);
                int i6 = CustomTabMainActivity.f6472M;
                intent.putExtra("CustomTabMainActivity.extra_action", "oauth");
                intent.putExtra("CustomTabMainActivity.extra_params", m6);
                String str7 = this.f4329X;
                if (str7 == null) {
                    str7 = AbstractC0138j.b();
                    this.f4329X = str7;
                }
                intent.putExtra("CustomTabMainActivity.extra_chromePackage", str7);
                intent.putExtra("CustomTabMainActivity.extra_targetApp", j.toString());
                x xVar = d6.f4400M;
                if (xVar != null) {
                    xVar.startActivityForResult(intent, 1);
                }
                return 1;
            }
            return 0;
        }
        return 0;
    }

    @Override // U1.K
    public final EnumC1700f n() {
        return this.f4333b0;
    }

    @Override // U1.F, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.f4330Y);
    }

    public C0613c(v vVar) {
        this.f4313L = vVar;
        this.f4332a0 = "custom_tab";
        this.f4333b0 = EnumC1700f.CHROME_CUSTOM_TAB;
        String bigInteger = new BigInteger(100, new Random()).toString(32);
        G5.i.e("BigInteger(length * 5, r).toString(32)", bigInteger);
        this.f4330Y = bigInteger;
        f4328c0 = false;
        this.f4331Z = AbstractC0138j.g(super.f());
    }
}
