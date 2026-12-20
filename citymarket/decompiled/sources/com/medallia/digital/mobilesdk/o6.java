package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s1;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class o6 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private s1.g f24008a;

    /* renamed from: b, reason: collision with root package name */
    private String f24009b;

    protected o6(JSONObject jSONObject) {
        try {
            if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                this.f24009b = jSONObject.getString("value");
            }
            if (!jSONObject.has("ruleConversion") || jSONObject.isNull("ruleConversion")) {
                return;
            }
            this.f24008a = s1.g.a(jSONObject.getString("ruleConversion"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected s1.g a() {
        return this.f24008a;
    }

    protected String b() {
        return this.f24009b;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"value\":");
            sb2.append(j3.c(this.f24009b));
            sb2.append(",\"ruleConversion\":");
            s1.g gVar = this.f24008a;
            sb2.append(j3.c(gVar != null ? gVar.toString() : null));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
