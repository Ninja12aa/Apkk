package com.medallia.digital.mobilesdk;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private String f23440a;

    /* renamed from: b, reason: collision with root package name */
    private String f23441b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f23442c;

    g(JSONObject jSONObject) {
        try {
            if (jSONObject.has(ImagesContract.URL) && !jSONObject.isNull(ImagesContract.URL)) {
                this.f23440a = jSONObject.getString(ImagesContract.URL);
            }
            if (jSONObject.has("requestType") && !jSONObject.isNull("requestType")) {
                this.f23441b = jSONObject.getString("requestType");
            }
            if (!jSONObject.has("headers") || jSONObject.isNull("headers")) {
                return;
            }
            this.f23442c = ModelFactory.getInstance().getStringMap(jSONObject.getJSONObject("headers"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    HashMap<String, String> a() {
        return this.f23442c;
    }

    String b() {
        return this.f23441b;
    }

    String c() {
        return this.f23440a;
    }

    String d() {
        try {
            return "{\"url\":" + j3.c(this.f23440a) + ",\"requestType\":" + j3.c(this.f23441b) + ",\"headers\":" + ModelFactory.getInstance().getStringMapAsJsonString(this.f23442c) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
