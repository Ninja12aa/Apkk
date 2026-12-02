package U1;

import M1.T;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F implements Parcelable {

    /* renamed from: H, reason: collision with root package name */
    public HashMap f4312H;

    /* renamed from: L, reason: collision with root package name */
    public v f4313L;

    public F(Parcel parcel) {
        HashMap hashMap;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            for (int i6 = 0; i6 < readInt; i6++) {
                hashMap.put(parcel.readString(), parcel.readString());
            }
        }
        this.f4312H = hashMap != null ? t5.s.i(hashMap) : null;
    }

    public final void a(String str, String str2) {
        String str3;
        if (this.f4312H == null) {
            this.f4312H = new HashMap();
        }
        HashMap hashMap = this.f4312H;
        if (hashMap != null) {
            if (str2 != null) {
                str3 = str2.toString();
            } else {
                str3 = null;
            }
        }
    }

    public final String c(String str) {
        G5.i.f("authId", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", e());
            j(jSONObject);
        } catch (JSONException e5) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e5.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        G5.i.e("param.toString()", jSONObject2);
        return jSONObject2;
    }

    public final v d() {
        v vVar = this.f4313L;
        if (vVar != null) {
            return vVar;
        }
        G5.i.i("loginClient");
        throw null;
    }

    public abstract String e();

    public String f() {
        return "fb" + t1.s.b() + "://authorize/";
    }

    public final void g(String str) {
        String b6;
        s sVar = d().f4404Z;
        if (sVar == null || (b6 = sVar.f4376Q) == null) {
            b6 = t1.s.b();
        }
        C1776k c1776k = new C1776k(d().e(), b6);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", b6);
        t1.s sVar2 = t1.s.f12996a;
        if (t1.J.c()) {
            c1776k.g("fb_dialogs_web_login_dialog_complete", bundle);
        }
    }

    public boolean h(int i6, int i7, Intent intent) {
        return false;
    }

    public final void i(s sVar, Bundle bundle) {
        String string = bundle.getString("code");
        if (!T.y(string)) {
            if (string != null) {
                String f2 = f();
                String str = sVar.f4387i0;
                if (str == null) {
                    str = "";
                }
                G5.i.f("redirectUri", f2);
                Bundle bundle2 = new Bundle();
                bundle2.putString("code", string);
                bundle2.putString("client_id", t1.s.b());
                bundle2.putString("redirect_uri", f2);
                bundle2.putString("code_verifier", str);
                String str2 = C1693A.j;
                String str3 = null;
                C1693A v6 = C1501b.v(null, "oauth/access_token", null);
                v6.k(t1.E.GET);
                v6.f12879d = bundle2;
                t1.D c6 = v6.c();
                t1.r rVar = c6.f12895c;
                if (rVar == null) {
                    try {
                        JSONObject jSONObject = c6.f12894b;
                        if (jSONObject != null) {
                            str3 = jSONObject.getString("access_token");
                        }
                        if (jSONObject != null && !T.y(str3)) {
                            bundle.putString("access_token", str3);
                            if (jSONObject.has("id_token")) {
                                bundle.putString("id_token", jSONObject.getString("id_token"));
                                return;
                            }
                            return;
                        }
                        throw new t1.n("No access token found from result");
                    } catch (JSONException e5) {
                        throw new t1.n("Fail to process code exchange response: " + e5.getMessage());
                    }
                }
                throw new t1.u(rVar, rVar.a());
            }
            throw new t1.n("Failed to create code exchange request");
        }
        throw new t1.n("No code param found from the request");
    }

    public abstract int k(s sVar);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        HashMap hashMap = this.f4312H;
        if (hashMap == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public void b() {
    }

    public void j(JSONObject jSONObject) {
    }
}
