package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class e5 {

    /* renamed from: a, reason: collision with root package name */
    private String f23348a;

    /* renamed from: b, reason: collision with root package name */
    private String f23349b;

    /* renamed from: c, reason: collision with root package name */
    private String f23350c;

    /* renamed from: d, reason: collision with root package name */
    private String f23351d;

    /* renamed from: e, reason: collision with root package name */
    private int f23352e;

    e5(JSONObject jSONObject) {
        try {
            if (jSONObject.has("componentId") && !jSONObject.isNull("componentId")) {
                this.f23348a = jSONObject.getString("componentId");
            }
            if (jSONObject.has("mediaType") && !jSONObject.isNull("mediaType")) {
                this.f23349b = jSONObject.getString("mediaType");
            }
            if (jSONObject.has("action") && !jSONObject.isNull("action")) {
                this.f23350c = jSONObject.getString("action");
            }
            if (jSONObject.has("ecId") && !jSONObject.isNull("ecId")) {
                this.f23351d = jSONObject.getString("ecId");
            }
            if (!jSONObject.has("maxMediaLength") || jSONObject.isNull("maxMediaLength")) {
                return;
            }
            this.f23352e = jSONObject.getInt("maxMediaLength");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23350c;
    }

    public String b() {
        return this.f23348a;
    }

    public String c() {
        return this.f23351d;
    }

    public String d() {
        String str = this.f23349b;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public int e() {
        return this.f23352e;
    }
}
