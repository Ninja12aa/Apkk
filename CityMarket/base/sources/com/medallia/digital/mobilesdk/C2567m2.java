package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2567m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f25112a;

    public C2567m2(int i10) {
        this.f25112a = Integer.valueOf(i10);
    }

    public C2567m2(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("retriesAttempts") || jSONObject.isNull("retriesAttempts")) {
                return;
            }
            this.f25112a = Integer.valueOf(jSONObject.getInt("retriesAttempts"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public Integer a() {
        return this.f25112a;
    }

    public String b() {
        try {
            return "{\"retryAttempts\":" + this.f25112a + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
