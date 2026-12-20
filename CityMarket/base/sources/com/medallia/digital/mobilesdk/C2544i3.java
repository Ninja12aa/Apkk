package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2544i3 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2630y0.g f24867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24868b;

    public C2544i3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                this.f24868b = jSONObject.getString("value");
            }
            if (!jSONObject.has("ruleConversion") || jSONObject.isNull("ruleConversion")) {
                return;
            }
            this.f24867a = C2630y0.g.a(jSONObject.getString("ruleConversion"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public C2630y0.g a() {
        return this.f24867a;
    }

    public String b() {
        return this.f24868b;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"value\":");
            sb2.append(C2606t1.c(this.f24868b));
            sb2.append(",\"ruleConversion\":");
            C2630y0.g gVar = this.f24867a;
            sb2.append(C2606t1.c(gVar != null ? gVar.toString() : null));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
