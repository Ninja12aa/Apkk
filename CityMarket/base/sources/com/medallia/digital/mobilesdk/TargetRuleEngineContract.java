package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class TargetRuleEngineContract extends D {
    private String url;
    private String version;

    public TargetRuleEngineContract(String str, String str2) {
        this.url = str;
        this.version = str2;
    }

    public TargetRuleEngineContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("url") && !jSONObject.isNull("url")) {
                this.url = jSONObject.getString("url");
            }
            if (!jSONObject.has("version") || jSONObject.isNull("version")) {
                return;
            }
            this.version = jSONObject.getString("version");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String getUrl() {
        return this.url;
    }

    public String getVersion() {
        return this.version;
    }

    public String toJsonString() {
        try {
            return "{\"url\":" + C2606t1.c(this.url) + ",\"version\":" + C2606t1.c(this.version) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
