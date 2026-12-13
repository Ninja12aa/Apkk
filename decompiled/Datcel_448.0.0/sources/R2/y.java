package R2;

import J2.N;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.I;
import r2.C1196j;

/* loaded from: classes.dex */
public abstract class y implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f5833a;

    /* renamed from: b, reason: collision with root package name */
    public q f5834b;

    public y(Parcel parcel) {
        HashMap hashMap;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            for (int i9 = 0; i9 < readInt; i9++) {
                hashMap.put(parcel.readString(), parcel.readString());
            }
        }
        this.f5833a = hashMap != null ? y7.s.J(hashMap) : null;
    }

    public final void a(String str, String str2) {
        if (this.f5833a == null) {
            this.f5833a = new HashMap();
        }
        HashMap hashMap = this.f5833a;
        if (hashMap != null) {
        }
    }

    public final String c(String authId) {
        kotlin.jvm.internal.k.f(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", e());
            j(jSONObject);
        } catch (JSONException e9) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e9.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "param.toString()");
        return jSONObject2;
    }

    public final q d() {
        q qVar = this.f5834b;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.k.k("loginClient");
        throw null;
    }

    public abstract String e();

    public String f() {
        return "fb" + q2.s.b() + "://authorize/";
    }

    public final void g(String str) {
        String b9;
        o oVar = d().f5803t;
        if (oVar == null || (b9 = oVar.f5779d) == null) {
            b9 = q2.s.b();
        }
        C1196j c1196j = new C1196j(d().e(), b9);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", b9);
        q2.s sVar = q2.s.f15565a;
        if (I.c()) {
            c1196j.g("fb_dialogs_web_login_dialog_complete", bundle);
        }
    }

    public boolean h(int i9, int i10, Intent intent) {
        return false;
    }

    public final void i(o oVar, Bundle bundle) {
        String string = bundle.getString("code");
        if (N.C(string)) {
            throw new q2.m("No code param found from the request");
        }
        if (string == null) {
            throw new q2.m("Failed to create code exchange request");
        }
        String redirectUri = f();
        String str = oVar.f5773C;
        if (str == null) {
            str = StringUtils.EMPTY;
        }
        q2.D d4 = q2.D.f15447a;
        kotlin.jvm.internal.k.f(redirectUri, "redirectUri");
        Bundle bundle2 = new Bundle();
        bundle2.putString("code", string);
        bundle2.putString("client_id", q2.s.b());
        bundle2.putString("redirect_uri", redirectUri);
        bundle2.putString("code_verifier", str);
        String str2 = q2.z.f15587j;
        q2.z u6 = C1073K.u(null, "oauth/access_token", null);
        u6.f15596h = d4;
        u6.f15592d = bundle2;
        q2.C c3 = u6.c();
        q2.p pVar = c3.f15445c;
        if (pVar != null) {
            throw new q2.u(pVar, pVar.a());
        }
        try {
            JSONObject jSONObject = c3.f15444b;
            String string2 = jSONObject != null ? jSONObject.getString("access_token") : null;
            if (jSONObject == null || N.C(string2)) {
                throw new q2.m("No access token found from result");
            }
            bundle.putString("access_token", string2);
            if (jSONObject.has("id_token")) {
                bundle.putString("id_token", jSONObject.getString("id_token"));
            }
        } catch (JSONException e9) {
            throw new q2.m("Fail to process code exchange response: " + e9.getMessage());
        }
    }

    public abstract int k(o oVar);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        HashMap hashMap = this.f5833a;
        if (hashMap == null) {
            dest.writeInt(-1);
            return;
        }
        dest.writeInt(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            dest.writeString(str);
            dest.writeString(str2);
        }
    }

    public void b() {
    }

    public void j(JSONObject jSONObject) {
    }
}
