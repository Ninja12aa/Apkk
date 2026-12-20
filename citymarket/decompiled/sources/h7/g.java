package h7;

import com.google.firebase.messaging.Constants;
import com.onesignal.e2;
import com.onesignal.r2;
import com.onesignal.z3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class g extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e2 e2Var, b bVar, l lVar) {
        super(e2Var, bVar, lVar);
        aa.k.f(e2Var, "logger");
        aa.k.f(bVar, "outcomeEventsCache");
        aa.k.f(lVar, "outcomeEventsService");
    }

    private final void l(String str, int i10, r2 r2Var, z3 z3Var) {
        try {
            JSONObject put = r2Var.c().put("app_id", str).put("device_type", i10).put("direct", true);
            l k10 = k();
            aa.k.e(put, "jsonObject");
            k10.a(put, z3Var);
        } catch (JSONException e10) {
            j().a("Generating direct outcome:JSON Failed.", e10);
        }
    }

    private final void m(String str, int i10, r2 r2Var, z3 z3Var) {
        try {
            JSONObject put = r2Var.c().put("app_id", str).put("device_type", i10).put("direct", false);
            l k10 = k();
            aa.k.e(put, "jsonObject");
            k10.a(put, z3Var);
        } catch (JSONException e10) {
            j().a("Generating indirect outcome:JSON Failed.", e10);
        }
    }

    private final void n(String str, int i10, r2 r2Var, z3 z3Var) {
        try {
            JSONObject put = r2Var.c().put("app_id", str).put("device_type", i10);
            l k10 = k();
            aa.k.e(put, "jsonObject");
            k10.a(put, z3Var);
        } catch (JSONException e10) {
            j().a("Generating unattributed outcome:JSON Failed.", e10);
        }
    }

    @Override // i7.c
    public void f(String str, int i10, i7.b bVar, z3 z3Var) {
        aa.k.f(str, "appId");
        aa.k.f(bVar, "eventParams");
        aa.k.f(z3Var, "responseHandler");
        r2 a10 = r2.a(bVar);
        aa.k.e(a10, Constants.FirelogAnalytics.PARAM_EVENT);
        f7.c b10 = a10.b();
        if (b10 == null) {
            return;
        }
        int i11 = f.f28720a[b10.ordinal()];
        if (i11 == 1) {
            l(str, i10, a10, z3Var);
        } else if (i11 == 2) {
            m(str, i10, a10, z3Var);
        } else {
            if (i11 != 3) {
                return;
            }
            n(str, i10, a10, z3Var);
        }
    }
}
