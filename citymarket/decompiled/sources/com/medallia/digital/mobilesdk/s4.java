package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class s4 {

    /* renamed from: a, reason: collision with root package name */
    private Integer f24391a;

    s4(int i10) {
        this.f24391a = Integer.valueOf(i10);
    }

    protected Integer a() {
        return this.f24391a;
    }

    protected String b() {
        try {
            return "{\"retryAttempts\":" + this.f24391a + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    s4(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("retriesAttempts") || jSONObject.isNull("retriesAttempts")) {
                return;
            }
            this.f24391a = Integer.valueOf(jSONObject.getInt("retriesAttempts"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
