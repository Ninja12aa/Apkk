package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private w1 f23497a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f23498b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f23499c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f23500d;

    h(JSONObject jSONObject) {
        try {
            if (jSONObject.has("extraData") && !jSONObject.isNull("extraData")) {
                this.f23498b = jSONObject.getJSONObject("extraData");
            }
            if (jSONObject.has("eventDynamicStructure") && !jSONObject.isNull("eventDynamicStructure")) {
                this.f23499c = jSONObject.getJSONObject("eventDynamicStructure");
            }
            if (jSONObject.has("events") && !jSONObject.isNull("events")) {
                this.f23497a = new w1(jSONObject.getJSONObject("events"));
            }
            if (!jSONObject.has("externalData") || jSONObject.isNull("externalData")) {
                return;
            }
            this.f23500d = jSONObject.getJSONObject("externalData");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    JSONObject a() {
        return this.f23499c;
    }

    w1 b() {
        return this.f23497a;
    }

    JSONObject c() {
        return this.f23500d;
    }

    JSONObject d() {
        return this.f23498b;
    }

    String e() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"events\":");
            w1 w1Var = this.f23497a;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(w1Var == null ? com.google.maps.android.BuildConfig.TRAVIS : w1Var.m0());
            sb2.append(",\"extraData\":");
            JSONObject jSONObject = this.f23498b;
            sb2.append(jSONObject == null ? com.google.maps.android.BuildConfig.TRAVIS : jSONObject.toString());
            sb2.append(",\"externalData\":");
            JSONObject jSONObject2 = this.f23500d;
            sb2.append(jSONObject2 == null ? com.google.maps.android.BuildConfig.TRAVIS : jSONObject2.toString());
            sb2.append(",\"eventDynamicStructure\":");
            JSONObject jSONObject3 = this.f23499c;
            if (jSONObject3 != null) {
                str = jSONObject3.toString();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
