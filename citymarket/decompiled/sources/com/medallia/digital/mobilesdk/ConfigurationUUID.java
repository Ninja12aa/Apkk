package com.medallia.digital.mobilesdk;

import com.google.android.gms.common.internal.ImagesContract;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class ConfigurationUUID {
    private String ocqUuid;
    private String url;
    private String uuid;

    ConfigurationUUID(JSONObject jSONObject) {
        try {
            if (jSONObject.has(ImagesContract.URL)) {
                this.url = jSONObject.getString(ImagesContract.URL);
            }
            if (jSONObject.has("uuid")) {
                this.uuid = jSONObject.getString("uuid");
            }
            if (jSONObject.has("ocqUUID")) {
                this.ocqUuid = jSONObject.getString("ocqUUID");
            }
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected String getOcqUuid() {
        return this.ocqUuid;
    }

    protected String getUrl() {
        return this.url;
    }

    protected String getUuid() {
        return this.uuid;
    }

    protected String toJsonString() {
        try {
            return "{\"url\":" + j3.c(this.url) + ",\"uuid\":" + j3.c(this.uuid) + ",\"ocqUUID\":" + j3.c(this.ocqUuid) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
