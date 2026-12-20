package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23484a;

    public E0(String str) {
        this.f23484a = str;
    }

    public E0(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("feedback") || jSONObject.isNull("feedback")) {
                return;
            }
            this.f23484a = jSONObject.getString("feedback");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23484a;
    }

    public void a(String str) {
        this.f23484a = str;
    }
}
