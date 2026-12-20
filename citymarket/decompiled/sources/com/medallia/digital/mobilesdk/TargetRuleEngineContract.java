package com.medallia.digital.mobilesdk;

import com.google.android.gms.common.internal.ImagesContract;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class TargetRuleEngineContract extends d0 {
    private String url;
    private String version;

    protected TargetRuleEngineContract(String str, String str2) {
        this.url = str;
        this.version = str2;
    }

    protected String getUrl() {
        return this.url;
    }

    protected String getVersion() {
        return this.version;
    }

    protected String toJsonString() {
        try {
            return "{\"url\":" + j3.c(this.url) + ",\"version\":" + j3.c(this.version) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    protected TargetRuleEngineContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has(ImagesContract.URL) && !jSONObject.isNull(ImagesContract.URL)) {
                this.url = jSONObject.getString(ImagesContract.URL);
            }
            if (!jSONObject.has("version") || jSONObject.isNull("version")) {
                return;
            }
            this.version = jSONObject.getString("version");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
