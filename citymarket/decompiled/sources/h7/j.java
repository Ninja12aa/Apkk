package h7;

import com.onesignal.x3;
import com.onesignal.z3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class j extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(x3 x3Var) {
        super(x3Var);
        aa.k.f(x3Var, "client");
    }

    @Override // h7.l
    public void a(JSONObject jSONObject, z3 z3Var) {
        aa.k.f(jSONObject, "jsonObject");
        aa.k.f(z3Var, "responseHandler");
        b().a("outcomes/measure_sources", jSONObject, z3Var);
    }
}
