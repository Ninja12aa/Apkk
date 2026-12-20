package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private P2 f24203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P2 f24204b;

    public Q3(P2 p10, P2 p11) {
        this.f24203a = p10;
        this.f24204b = p11;
    }

    public Q3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("light") && !jSONObject.isNull("light")) {
                this.f24203a = new P2(jSONObject.getJSONObject("light"));
            }
            if (!jSONObject.has("dark") || jSONObject.isNull("dark")) {
                return;
            }
            this.f24204b = new P2(jSONObject.getJSONObject("dark"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public P2 a() {
        return this.f24204b;
    }

    public P2 b() {
        return this.f24203a;
    }

    public String c() {
        try {
            String strB = "null";
            StringBuilder sb2 = new StringBuilder("{\"light\":");
            P2 p10 = this.f24203a;
            sb2.append(p10 == null ? "null" : p10.b());
            sb2.append(",\"dark\":");
            P2 p11 = this.f24204b;
            if (p11 != null) {
                strB = p11.b();
            }
            sb2.append(strB);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
