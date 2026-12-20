package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class y1 {

    /* renamed from: a, reason: collision with root package name */
    private String f24797a;

    protected y1(String str) {
        this.f24797a = str;
    }

    protected String a() {
        return this.f24797a;
    }

    protected y1(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("feedback") || jSONObject.isNull("feedback")) {
                return;
            }
            this.f24797a = jSONObject.getString("feedback");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(String str) {
        this.f24797a = str;
    }
}
