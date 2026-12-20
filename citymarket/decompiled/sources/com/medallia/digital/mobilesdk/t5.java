package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class t5 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private y0 f24436a;

    /* renamed from: b, reason: collision with root package name */
    private d f24437b;

    /* renamed from: c, reason: collision with root package name */
    private h8 f24438c;

    public t5(y0 y0Var, d dVar, h8 h8Var) {
        this.f24436a = y0Var;
        this.f24437b = dVar;
        this.f24438c = h8Var;
    }

    public d a() {
        return this.f24437b;
    }

    public y0 b() {
        return this.f24436a;
    }

    public h8 c() {
        return this.f24438c;
    }

    protected String d() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"core\":");
            y0 y0Var = this.f24436a;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(y0Var == null ? com.google.maps.android.BuildConfig.TRAVIS : y0Var.c());
            sb2.append(",\"action\":");
            d dVar = this.f24437b;
            sb2.append(dVar == null ? com.google.maps.android.BuildConfig.TRAVIS : dVar.c());
            sb2.append(",\"typography\":");
            h8 h8Var = this.f24438c;
            if (h8Var != null) {
                str = h8Var.d();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public t5(JSONObject jSONObject) {
        try {
            if (jSONObject.has("core") && !jSONObject.isNull("core")) {
                this.f24436a = new y0(jSONObject.getJSONObject("core"));
            }
            if (jSONObject.has("action") && !jSONObject.isNull("action")) {
                this.f24437b = new d(jSONObject.getJSONObject("action"));
            }
            if (!jSONObject.has("typography") || jSONObject.isNull("typography")) {
                return;
            }
            this.f24438c = new h8(jSONObject.getJSONObject("typography"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
