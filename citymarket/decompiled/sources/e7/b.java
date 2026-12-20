package e7;

import aa.k;
import com.onesignal.e2;
import com.onesignal.j3;
import n9.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, e2 e2Var, j3 j3Var) {
        super(cVar, e2Var, j3Var);
        k.f(cVar, "dataRepository");
        k.f(e2Var, "logger");
        k.f(j3Var, "timeProvider");
    }

    @Override // e7.a
    public void a(JSONObject jSONObject, f7.a aVar) {
        k.f(jSONObject, "jsonObject");
        k.f(aVar, "influence");
    }

    @Override // e7.a
    public void b() {
        f7.c k10 = k();
        if (k10 == null) {
            k10 = f7.c.UNATTRIBUTED;
        }
        c f10 = f();
        if (k10 == f7.c.DIRECT) {
            k10 = f7.c.INDIRECT;
        }
        f10.a(k10);
    }

    @Override // e7.a
    public int c() {
        return f().g();
    }

    @Override // e7.a
    public f7.b d() {
        return f7.b.IAM;
    }

    @Override // e7.a
    public String h() {
        return "iam_id";
    }

    @Override // e7.a
    public int i() {
        return f().f();
    }

    @Override // e7.a
    public JSONArray l() {
        return f().h();
    }

    @Override // e7.a
    public JSONArray m(String str) {
        try {
            JSONArray l10 = l();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = l10.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!k.a(str, l10.getJSONObject(i10).getString(h()))) {
                        jSONArray.put(l10.getJSONObject(i10));
                    }
                }
                return jSONArray;
            } catch (JSONException e10) {
                o().a("Generating tracker lastChannelObjectReceived get JSONObject ", e10);
                return l10;
            }
        } catch (JSONException e11) {
            o().a("Generating IAM tracker getLastChannelObjects JSONObject ", e11);
            return new JSONArray();
        }
    }

    @Override // e7.a
    public void p() {
        f7.c e10 = f().e();
        if (e10.d()) {
            x(n());
        }
        u uVar = u.f31761a;
        y(e10);
        o().b("OneSignal InAppMessageTracker initInfluencedTypeFromCache: " + this);
    }

    @Override // e7.a
    public void u(JSONArray jSONArray) {
        k.f(jSONArray, "channelObjects");
        f().p(jSONArray);
    }
}
