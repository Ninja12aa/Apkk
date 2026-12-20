package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class O2 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2493a0 f24133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2516e f24134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2509c4 f24135c;

    public O2(C2493a0 c2493a0, C2516e c2516e, C2509c4 c2509c4) {
        this.f24133a = c2493a0;
        this.f24134b = c2516e;
        this.f24135c = c2509c4;
    }

    public O2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("core") && !jSONObject.isNull("core")) {
                this.f24133a = new C2493a0(jSONObject.getJSONObject("core"));
            }
            if (jSONObject.has("action") && !jSONObject.isNull("action")) {
                this.f24134b = new C2516e(jSONObject.getJSONObject("action"));
            }
            if (!jSONObject.has("typography") || jSONObject.isNull("typography")) {
                return;
            }
            this.f24135c = new C2509c4(jSONObject.getJSONObject("typography"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public C2516e a() {
        return this.f24134b;
    }

    public C2493a0 b() {
        return this.f24133a;
    }

    public C2509c4 c() {
        return this.f24135c;
    }

    public String d() {
        try {
            String strD = "null";
            StringBuilder sb2 = new StringBuilder("{\"core\":");
            C2493a0 c2493a0 = this.f24133a;
            sb2.append(c2493a0 == null ? "null" : c2493a0.c());
            sb2.append(",\"action\":");
            C2516e c2516e = this.f24134b;
            sb2.append(c2516e == null ? "null" : c2516e.c());
            sb2.append(",\"typography\":");
            C2509c4 c2509c4 = this.f24135c;
            if (c2509c4 != null) {
                strD = c2509c4.d();
            }
            sb2.append(strD);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
