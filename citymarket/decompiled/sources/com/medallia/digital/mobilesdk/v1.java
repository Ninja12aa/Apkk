package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class v1 {

    /* renamed from: a, reason: collision with root package name */
    private String f24482a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24483b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<String> f24484c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f24485d;

    v1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("eventName") && !jSONObject.isNull("eventName")) {
                this.f24482a = jSONObject.getString("eventName");
            }
            if (jSONObject.has("analyticsEnabled") && !jSONObject.isNull("analyticsEnabled")) {
                this.f24483b = jSONObject.getBoolean("analyticsEnabled");
            }
            if (jSONObject.has("extraData") && !jSONObject.isNull("extraData") && (jSONObject.get("extraData") instanceof JSONArray)) {
                this.f24484c = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("extraData"));
            }
            if (!jSONObject.has("isSampling") || jSONObject.isNull("isSampling")) {
                return;
            }
            this.f24485d = jSONObject.getBoolean("isSampling");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    String a() {
        return this.f24482a;
    }

    ArrayList<String> b() {
        return this.f24484c;
    }

    boolean c() {
        return this.f24483b;
    }

    boolean d() {
        return this.f24485d;
    }

    String e() {
        try {
            return "{\"eventName\":" + j3.c(this.f24482a) + ",\"analyticsEnabled\":" + this.f24483b + ",\"extraData\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f24484c) + ",\"isSampling\":" + this.f24485d + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
