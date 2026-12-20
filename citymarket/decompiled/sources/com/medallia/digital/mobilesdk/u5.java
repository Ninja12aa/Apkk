package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class u5 {

    /* renamed from: a, reason: collision with root package name */
    private t5 f24469a;

    public u5(t5 t5Var) {
        this.f24469a = t5Var;
    }

    public t5 a() {
        return this.f24469a;
    }

    public String b() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"palette\":");
            t5 t5Var = this.f24469a;
            sb2.append(t5Var == null ? com.google.maps.android.BuildConfig.TRAVIS : t5Var.d());
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public u5(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("palette") || jSONObject.isNull("palette")) {
                return;
            }
            this.f24469a = new t5(jSONObject.getJSONObject("palette"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
