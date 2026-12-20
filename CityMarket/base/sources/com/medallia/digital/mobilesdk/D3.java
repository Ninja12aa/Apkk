package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class D3 extends J<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final G0 f23444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f23445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23447j;

    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            D3 d10 = D3.this;
            if (d10.f23446i) {
                return;
            }
            d10.a(d10.f23444g, d10.f23447j);
            D3.this.b(c2502b3);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0044  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            Object string;
            J1.e("Submit Feedback - success " + c2514d3.b());
            D3.this.e();
            if (c2514d3.b() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(c2514d3.b());
                    if (!jSONObject.has("uuid") || jSONObject.isNull("uuid")) {
                        string = "";
                    } else {
                        string = jSONObject.getString("uuid");
                    }
                } catch (JSONException e10) {
                    J1.c(e10.getMessage());
                }
            } else {
                string = "";
            }
            if (!D3.this.f23446i) {
                AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(D3.this.f23444g, System.currentTimeMillis(), AnalyticsBridge.b.success, string);
            }
            InterfaceC2532g3<T> interfaceC2532g3 = D3.this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.onSuccess((T) string);
            }
        }
    }

    public D3(C2538h3 c2538h3, K k10, G0 g10, InterfaceC2532g3<String> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f23444g = g10;
    }

    public D3(C2538h3 c2538h3, K k10, G0 g10, Boolean bool, String str, InterfaceC2532g3<String> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f23444g = g10;
        this.f23446i = bool.booleanValue();
        this.f23445h = str;
        if (bool.booleanValue()) {
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(G0 g10, boolean z10) {
        if (z10) {
            AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(g10, 0L, AnalyticsBridge.b.pending, null);
        } else {
            AnalyticsBridge.getInstance().reportSubmitFeedbackEvent(g10, 0L, AnalyticsBridge.b.failure, null);
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0;
        if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
            c2620w0 = new C2620w0(R1.a.f24253f);
        } else {
            c2620w0 = C2502b3.a.TIMEOUT.equals(c2502b3.a()) ? new C2620w0(R1.a.f24220D) : new C2620w0(R1.a.f24219C);
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        JSONObject jSONObject;
        R1 r1D = d();
        if (r1D != null) {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.a(r1D);
                return;
            }
            return;
        }
        if (!this.f23446i) {
            this.f23447j = f();
        }
        try {
            jSONObject = new JSONObject(this.f23444g.a());
            try {
                if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                    jSONObject.put("clientCorrelationId", jSONObject.get("uuid"));
                }
            } catch (JSONException e10) {
                e = e10;
                J1.c(e.getMessage());
            }
        } catch (JSONException e11) {
            e = e11;
            jSONObject = null;
        }
        this.f23862a.b(this.f23863b.e(), null, this.f23446i ? a(this.f23445h) : a(C2555k2.c.ACCESS_TOKEN), jSONObject, C2555k2.f().i().e().a().intValue(), new a());
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (C2518e1.c().a() == null) {
            R1.a aVar = R1.a.f24264q;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (TextUtils.isEmpty(this.f23863b.e())) {
            R1.a aVar2 = R1.a.f24222F;
            J1.c(aVar2.toString());
            return new C2620w0(aVar2);
        }
        G0 g10 = this.f23444g;
        if (g10 != null && !TextUtils.isEmpty(g10.a())) {
            return null;
        }
        R1.a aVar3 = R1.a.f24223G;
        J1.c(aVar3.toString());
        return new C2620w0(aVar3);
    }

    public void e() {
        if (this.f23444g == null) {
            return;
        }
        C2541i0.a().a(this.f23444g);
        J1.b("Feedback deleted");
    }

    public boolean f() {
        if (this.f23444g == null) {
            return false;
        }
        return C2541i0.a().c(this.f23444g);
    }
}
