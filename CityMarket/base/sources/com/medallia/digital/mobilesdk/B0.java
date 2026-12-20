package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f23186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23187d;

    public B0(JSONObject jSONObject) {
        try {
            if (jSONObject.has(Constants.EVENT_NAME) && !jSONObject.isNull(Constants.EVENT_NAME)) {
                this.f23184a = jSONObject.getString(Constants.EVENT_NAME);
            }
            if (jSONObject.has("analyticsEnabled") && !jSONObject.isNull("analyticsEnabled")) {
                this.f23185b = jSONObject.getBoolean("analyticsEnabled");
            }
            if (jSONObject.has("extraData") && !jSONObject.isNull("extraData") && (jSONObject.get("extraData") instanceof JSONArray)) {
                this.f23186c = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("extraData"));
            }
            if (!jSONObject.has("isSampling") || jSONObject.isNull("isSampling")) {
                return;
            }
            this.f23187d = jSONObject.getBoolean("isSampling");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23184a;
    }

    public ArrayList<String> b() {
        return this.f23186c;
    }

    public boolean c() {
        return this.f23185b;
    }

    public boolean d() {
        return this.f23187d;
    }

    public String e() {
        try {
            return "{\"eventName\":" + C2606t1.c(this.f23184a) + ",\"analyticsEnabled\":" + this.f23185b + ",\"extraData\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f23186c) + ",\"isSampling\":" + this.f23187d + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
