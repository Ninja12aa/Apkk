package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class z1 {

    /* renamed from: a, reason: collision with root package name */
    private String f24814a;

    /* renamed from: b, reason: collision with root package name */
    private DynamicData f24815b;

    protected z1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("uuid") && !jSONObject.isNull("uuid")) {
                this.f24814a = jSONObject.getString("uuid");
            }
            if (!jSONObject.has("dynamicData") || jSONObject.isNull("dynamicData")) {
                return;
            }
            this.f24815b = new DynamicData(jSONObject.getJSONObject("dynamicData"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected DynamicData a() {
        return this.f24815b;
    }

    protected String b() {
        return this.f24814a;
    }

    protected void a(String str) {
        this.f24814a = str;
    }
}
