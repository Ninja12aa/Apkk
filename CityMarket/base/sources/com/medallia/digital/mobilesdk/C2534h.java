package com.medallia.digital.mobilesdk;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2534h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f24789c;

    public C2534h(JSONObject jSONObject) {
        try {
            if (jSONObject.has("url") && !jSONObject.isNull("url")) {
                this.f24787a = jSONObject.getString("url");
            }
            if (jSONObject.has("requestType") && !jSONObject.isNull("requestType")) {
                this.f24788b = jSONObject.getString("requestType");
            }
            if (!jSONObject.has("headers") || jSONObject.isNull("headers")) {
                return;
            }
            this.f24789c = ModelFactory.getInstance().getStringMap(jSONObject.getJSONObject("headers"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public HashMap<String, String> a() {
        return this.f24789c;
    }

    public String b() {
        return this.f24788b;
    }

    public String c() {
        return this.f24787a;
    }

    public String d() {
        try {
            return "{\"url\":" + C2606t1.c(this.f24787a) + ",\"requestType\":" + C2606t1.c(this.f24788b) + ",\"headers\":" + ModelFactory.getInstance().getStringMapAsJsonString(this.f24789c) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
