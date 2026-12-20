package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class y0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f24795a;

    /* renamed from: b, reason: collision with root package name */
    private String f24796b;

    public y0(String str, String str2) {
        this.f24795a = str;
        this.f24796b = str2;
    }

    public String a() {
        return this.f24795a;
    }

    public String b() {
        return this.f24796b;
    }

    public String c() {
        try {
            return "{\"canvas\":" + j3.c(this.f24795a) + ",\"header\":" + j3.c(this.f24796b) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public y0(JSONObject jSONObject) {
        try {
            if (jSONObject.has("canvas") && !jSONObject.isNull("canvas")) {
                this.f24795a = jSONObject.getString("canvas");
            }
            if (!jSONObject.has("header") || jSONObject.isNull("header")) {
                return;
            }
            this.f24796b = jSONObject.getString("header");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
