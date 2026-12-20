package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class d implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f23194a;

    /* renamed from: b, reason: collision with root package name */
    private String f23195b;

    public d(String str, String str2) {
        this.f23194a = str;
        this.f23195b = str2;
    }

    public String a() {
        return this.f23194a;
    }

    public String b() {
        return this.f23195b;
    }

    public String c() {
        try {
            return "{\"primary\":" + j3.c(this.f23194a) + ",\"auxiliary\":" + j3.c(this.f23195b) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public d(JSONObject jSONObject) {
        try {
            if (jSONObject.has("primary") && !jSONObject.isNull("primary")) {
                this.f23194a = jSONObject.getString("primary");
            }
            if (!jSONObject.has("auxiliary") || jSONObject.isNull("auxiliary")) {
                return;
            }
            this.f23195b = jSONObject.getString("auxiliary");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
