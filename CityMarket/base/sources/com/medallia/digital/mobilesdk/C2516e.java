package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2516e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24676b;

    public C2516e(String str, String str2) {
        this.f24675a = str;
        this.f24676b = str2;
    }

    public C2516e(JSONObject jSONObject) {
        try {
            if (jSONObject.has("primary") && !jSONObject.isNull("primary")) {
                this.f24675a = jSONObject.getString("primary");
            }
            if (!jSONObject.has("auxiliary") || jSONObject.isNull("auxiliary")) {
                return;
            }
            this.f24676b = jSONObject.getString("auxiliary");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24675a;
    }

    public String b() {
        return this.f24676b;
    }

    public String c() {
        try {
            return "{\"primary\":" + C2606t1.c(this.f24675a) + ",\"auxiliary\":" + C2606t1.c(this.f24676b) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
