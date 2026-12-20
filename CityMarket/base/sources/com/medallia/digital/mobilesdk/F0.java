package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DynamicData f23533b;

    public F0(JSONObject jSONObject) {
        try {
            if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                this.f23532a = jSONObject.getString("uuid");
            }
            if (!jSONObject.has("dynamicData") || jSONObject.isNull("dynamicData")) {
                return;
            }
            this.f23533b = new DynamicData(jSONObject.getJSONObject("dynamicData"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public DynamicData a() {
        return this.f23533b;
    }

    public void a(String str) {
        this.f23532a = str;
    }

    public String b() {
        return this.f23532a;
    }
}
