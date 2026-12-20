package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class h8 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f23597a;

    /* renamed from: b, reason: collision with root package name */
    private String f23598b;

    /* renamed from: c, reason: collision with root package name */
    private d f23599c;

    public h8(String str, String str2, d dVar) {
        this.f23597a = str;
        this.f23598b = str2;
        this.f23599c = dVar;
    }

    public String a() {
        d dVar = this.f23599c;
        if (dVar == null || dVar.a() == null) {
            return null;
        }
        return this.f23599c.a();
    }

    public String b() {
        return this.f23598b;
    }

    public String c() {
        return this.f23597a;
    }

    public String d() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"headline\":");
            sb2.append(j3.c(this.f23597a));
            sb2.append(",\"header\":");
            sb2.append(j3.c(this.f23598b));
            sb2.append(",\"action\":");
            d dVar = this.f23599c;
            sb2.append(dVar == null ? com.google.maps.android.BuildConfig.TRAVIS : dVar.c());
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public h8(JSONObject jSONObject) {
        try {
            if (jSONObject.has("headline") && !jSONObject.isNull("headline")) {
                this.f23597a = jSONObject.getString("headline");
            }
            if (jSONObject.has("header") && !jSONObject.isNull("header")) {
                this.f23598b = jSONObject.getString("header");
            }
            if (!jSONObject.has("action") || jSONObject.isNull("action")) {
                return;
            }
            this.f23599c = new d(jSONObject.getJSONObject("action"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
