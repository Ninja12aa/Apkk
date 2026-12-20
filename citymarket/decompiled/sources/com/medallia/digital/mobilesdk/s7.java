package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class s7 {

    /* renamed from: a, reason: collision with root package name */
    private t7 f24395a;

    public s7(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("themeData") || jSONObject.isNull("themeData")) {
                return;
            }
            this.f24395a = new t7(jSONObject.getJSONObject("themeData"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    public t7 a() {
        return this.f24395a;
    }

    protected String b() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"themeData\":");
            t7 t7Var = this.f24395a;
            sb2.append(t7Var == null ? com.google.maps.android.BuildConfig.TRAVIS : t7Var.c());
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
