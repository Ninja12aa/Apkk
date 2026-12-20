package h7;

import com.google.firebase.messaging.Constants;
import com.onesignal.e2;
import com.onesignal.z3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e2 e2Var, b bVar, l lVar) {
        super(e2Var, bVar, lVar);
        aa.k.f(e2Var, "logger");
        aa.k.f(bVar, "outcomeEventsCache");
        aa.k.f(lVar, "outcomeEventsService");
    }

    @Override // i7.c
    public void f(String str, int i10, i7.b bVar, z3 z3Var) {
        aa.k.f(str, "appId");
        aa.k.f(bVar, Constants.FirelogAnalytics.PARAM_EVENT);
        aa.k.f(z3Var, "responseHandler");
        try {
            JSONObject put = bVar.g().put("app_id", str).put("device_type", i10);
            l k10 = k();
            aa.k.e(put, "jsonObject");
            k10.a(put, z3Var);
        } catch (JSONException e10) {
            j().a("Generating indirect outcome:JSON Failed.", e10);
        }
    }
}
