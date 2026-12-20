package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2540i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0 f24819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f24820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f24821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f24822d;

    public C2540i(JSONObject jSONObject) {
        try {
            if (jSONObject.has("extraData") && !jSONObject.isNull("extraData")) {
                this.f24820b = jSONObject.getJSONObject("extraData");
            }
            if (jSONObject.has("eventDynamicStructure") && !jSONObject.isNull("eventDynamicStructure")) {
                this.f24821c = jSONObject.getJSONObject("eventDynamicStructure");
            }
            if (jSONObject.has("events") && !jSONObject.isNull("events")) {
                this.f24819a = new C0(jSONObject.getJSONObject("events"));
            }
            if (!jSONObject.has("externalData") || jSONObject.isNull("externalData")) {
                return;
            }
            this.f24822d = jSONObject.getJSONObject("externalData");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public JSONObject a() {
        return this.f24821c;
    }

    public C0 b() {
        return this.f24819a;
    }

    public JSONObject c() {
        return this.f24822d;
    }

    public JSONObject d() {
        return this.f24820b;
    }

    public String e() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"events\":");
            C0 c10 = this.f24819a;
            String string = "null";
            sb2.append(c10 == null ? "null" : c10.B0());
            sb2.append(",\"extraData\":");
            JSONObject jSONObject = this.f24820b;
            sb2.append(jSONObject == null ? "null" : jSONObject.toString());
            sb2.append(",\"externalData\":");
            JSONObject jSONObject2 = this.f24822d;
            sb2.append(jSONObject2 == null ? "null" : jSONObject2.toString());
            sb2.append(",\"eventDynamicStructure\":");
            JSONObject jSONObject3 = this.f24821c;
            if (jSONObject3 != null) {
                string = jSONObject3.toString();
            }
            sb2.append(string);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
