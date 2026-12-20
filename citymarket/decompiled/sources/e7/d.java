package e7;

import aa.k;
import com.onesignal.e2;
import com.onesignal.j3;
import n9.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, e2 e2Var, j3 j3Var) {
        super(cVar, e2Var, j3Var);
        k.f(cVar, "dataRepository");
        k.f(e2Var, "logger");
        k.f(j3Var, "timeProvider");
    }

    @Override // e7.a
    public void a(JSONObject jSONObject, f7.a aVar) {
        k.f(jSONObject, "jsonObject");
        k.f(aVar, "influence");
        if (aVar.d().a()) {
            try {
                jSONObject.put("direct", aVar.d().b());
                jSONObject.put("notification_ids", aVar.b());
            } catch (JSONException e10) {
                o().a("Generating notification tracker addSessionData JSONObject ", e10);
            }
        }
    }

    @Override // e7.a
    public void b() {
        c f10 = f();
        f7.c k10 = k();
        if (k10 == null) {
            k10 = f7.c.UNATTRIBUTED;
        }
        f10.b(k10);
        f().c(g());
    }

    @Override // e7.a
    public int c() {
        return f().l();
    }

    @Override // e7.a
    public f7.b d() {
        return f7.b.NOTIFICATION;
    }

    @Override // e7.a
    public String h() {
        return "notification_id";
    }

    @Override // e7.a
    public int i() {
        return f().k();
    }

    @Override // e7.a
    public JSONArray l() {
        return f().i();
    }

    @Override // e7.a
    public JSONArray m(String str) {
        try {
            return l();
        } catch (JSONException e10) {
            o().a("Generating Notification tracker getLastChannelObjects JSONObject ", e10);
            return new JSONArray();
        }
    }

    @Override // e7.a
    public void p() {
        f7.c j10 = f().j();
        if (j10.d()) {
            x(n());
        } else if (j10.b()) {
            w(f().d());
        }
        u uVar = u.f31761a;
        y(j10);
        o().b("OneSignal NotificationTracker initInfluencedTypeFromCache: " + this);
    }

    @Override // e7.a
    public void u(JSONArray jSONArray) {
        k.f(jSONArray, "channelObjects");
        f().r(jSONArray);
    }
}
