package V1;

import H1.F;
import H1.I;
import H1.J;
import H1.y;
import N1.K;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.appevents.InternalAppEventsLogger;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class t implements Parcelable {

    /* renamed from: S, reason: collision with root package name */
    public HashMap f3515S;

    /* renamed from: T, reason: collision with root package name */
    public p f3516T;

    public t(Parcel parcel) {
        HashMap hashMap;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            for (int i5 = 0; i5 < readInt; i5++) {
                hashMap.put(parcel.readString(), parcel.readString());
            }
        }
        this.f3515S = hashMap != null ? G4.v.i(hashMap) : null;
    }

    public final void a(String str, String str2) {
        if (this.f3515S == null) {
            this.f3515S = new HashMap();
        }
        HashMap hashMap = this.f3515S;
        if (hashMap != null) {
        }
    }

    public final String c(String authId) {
        kotlin.jvm.internal.l.f(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", e());
            j(jSONObject);
        } catch (JSONException e6) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e6.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.e(jSONObject2, "param.toString()");
        return jSONObject2;
    }

    public final p d() {
        p pVar = this.f3516T;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.l.k("loginClient");
        throw null;
    }

    public abstract String e();

    public String f() {
        return "fb" + H1.w.b() + "://authorize/";
    }

    public final void g(String str) {
        String b2;
        n nVar = d().f3500Y;
        if (nVar == null || (b2 = nVar.f3468V) == null) {
            b2 = H1.w.b();
        }
        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(d().e(), b2);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", b2);
        internalAppEventsLogger.logEventImplicitly("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    public boolean h(int i5, int i6, Intent intent) {
        return false;
    }

    public final void i(n nVar, Bundle bundle) {
        String string = bundle.getString("code");
        if (K.y(string)) {
            throw new H1.q("No code param found from the request");
        }
        if (string == null) {
            throw new H1.q("Failed to create code exchange request");
        }
        String redirectUri = f();
        String str = nVar.f3484l0;
        if (str == null) {
            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        J j = J.f1858S;
        kotlin.jvm.internal.l.f(redirectUri, "redirectUri");
        Bundle bundle2 = new Bundle();
        bundle2.putString("code", string);
        bundle2.putString("client_id", H1.w.b());
        bundle2.putString("redirect_uri", redirectUri);
        bundle2.putString("code_verifier", str);
        String str2 = F.j;
        F p6 = W2.u.p(null, "oauth/access_token", null);
        p6.f1844h = j;
        p6.f1840d = bundle2;
        I c6 = p6.c();
        H1.t tVar = c6.f1856c;
        if (tVar != null) {
            throw new y(tVar, tVar.a());
        }
        try {
            JSONObject jSONObject = c6.f1855b;
            String string2 = jSONObject != null ? jSONObject.getString("access_token") : null;
            if (jSONObject == null || K.y(string2)) {
                throw new H1.q("No access token found from result");
            }
            bundle.putString("access_token", string2);
            if (jSONObject.has("id_token")) {
                bundle.putString("id_token", jSONObject.getString("id_token"));
            }
        } catch (JSONException e6) {
            throw new H1.q("Fail to process code exchange response: " + e6.getMessage());
        }
    }

    public abstract int k(n nVar);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        HashMap hashMap = this.f3515S;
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
