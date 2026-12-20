package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.h6;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class f7 extends k0<Void> {

    /* renamed from: g, reason: collision with root package name */
    private final a2 f23431g;

    /* renamed from: h, reason: collision with root package name */
    private String f23432h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f23433i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f23434j;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            if (f7.this.f23433i) {
                return;
            }
            f7 f7Var = f7.this;
            f7Var.a(f7Var.f23431g, f7.this.f23434j);
            f7.this.b(h6Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
        @Override // com.medallia.digital.mobilesdk.n6.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(j6 j6Var) {
            JSONObject jSONObject;
            String string;
            m6<T> m6Var;
            z3.e("Submit Feedback - success " + j6Var.b());
            f7.this.e();
            if (j6Var.b() != null) {
                try {
                    jSONObject = new JSONObject(j6Var.b());
                } catch (JSONException e10) {
                    z3.c(e10.getMessage());
                }
                if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                    string = jSONObject.getString("uuid");
                    String str = string;
                    if (!f7.this.f23433i) {
                        AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(f7.this.f23431g, System.currentTimeMillis(), AnalyticsBridge.c.success, str);
                    }
                    m6Var = f7.this.f23754d;
                    if (m6Var == 0) {
                        m6Var.a((m6<T>) null);
                        return;
                    }
                    return;
                }
            }
            string = "";
            String str2 = string;
            if (!f7.this.f23433i) {
            }
            m6Var = f7.this.f23754d;
            if (m6Var == 0) {
            }
        }
    }

    f7(n6 n6Var, l0 l0Var, a2 a2Var, m6<Void> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f23431g = a2Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        q1 q1Var = h6.a.NO_CONNECTION.equals(h6Var.a()) ? new q1(f4.a.f23390i) : h6.a.TIMEOUT.equals(h6Var.a()) ? new q1(f4.a.G) : new q1(f4.a.F);
        z3.c(q1Var.getMessage());
        return q1Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (u2.c().a() == null) {
            f4.a aVar = f4.a.f23401t;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (TextUtils.isEmpty(this.f23752b.e())) {
            f4.a aVar2 = f4.a.I;
            z3.c(aVar2.toString());
            return new q1(aVar2);
        }
        a2 a2Var = this.f23431g;
        if (a2Var != null && !TextUtils.isEmpty(a2Var.a())) {
            return null;
        }
        f4.a aVar3 = f4.a.J;
        z3.c(aVar3.toString());
        return new q1(aVar3);
    }

    protected void e() {
        if (this.f23431g == null) {
            return;
        }
        e1.a().a(this.f23431g);
        z3.b("Feedback deleted");
    }

    protected boolean f() {
        if (this.f23431g == null) {
            return false;
        }
        return e1.a().c(this.f23431g);
    }

    f7(n6 n6Var, l0 l0Var, a2 a2Var, Boolean bool, String str, m6<Void> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f23431g = a2Var;
        this.f23433i = bool.booleanValue();
        this.f23432h = str;
        if (bool.booleanValue()) {
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a2 a2Var, boolean z10) {
        if (z10) {
            AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(a2Var, 0L, AnalyticsBridge.c.pending, null);
        } else {
            AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(a2Var, 0L, AnalyticsBridge.c.failure, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    @Override // com.medallia.digital.mobilesdk.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void b() {
        JSONObject jSONObject;
        f4 d10 = d();
        if (d10 != null) {
            m6<T> m6Var = this.f23754d;
            if (m6Var != 0) {
                m6Var.a(d10);
                return;
            }
            return;
        }
        if (!this.f23433i) {
            this.f23434j = f();
        }
        try {
            jSONObject = new JSONObject(this.f23431g.a());
            try {
                if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                    jSONObject.put("clientCorrelationId", jSONObject.get("uuid"));
                }
            } catch (JSONException e10) {
                e = e10;
                z3.c(e.getMessage());
                this.f23751a.b(this.f23752b.e(), null, !this.f23433i ? a(this.f23432h) : a(q4.c.ACCESS_TOKEN), jSONObject, q4.h().k().d().a().intValue(), new a());
            }
        } catch (JSONException e11) {
            e = e11;
            jSONObject = null;
        }
        this.f23751a.b(this.f23752b.e(), null, !this.f23433i ? a(this.f23432h) : a(q4.c.ACCESS_TOKEN), jSONObject, q4.h().k().d().a().intValue(), new a());
    }
}
