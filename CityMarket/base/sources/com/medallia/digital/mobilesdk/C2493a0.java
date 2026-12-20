package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2493a0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24513b;

    public C2493a0(String str, String str2) {
        this.f24512a = str;
        this.f24513b = str2;
    }

    public C2493a0(JSONObject jSONObject) {
        try {
            if (jSONObject.has("canvas") && !jSONObject.isNull("canvas")) {
                this.f24512a = jSONObject.getString("canvas");
            }
            if (!jSONObject.has("header") || jSONObject.isNull("header")) {
                return;
            }
            this.f24513b = jSONObject.getString("header");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24512a;
    }

    public String b() {
        return this.f24513b;
    }

    public String c() {
        try {
            return "{\"canvas\":" + C2606t1.c(this.f24512a) + ",\"header\":" + C2606t1.c(this.f24513b) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
