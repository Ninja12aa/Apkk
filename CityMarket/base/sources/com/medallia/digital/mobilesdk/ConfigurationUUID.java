package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ConfigurationUUID {
    private String ocqUuid;
    private String url;
    private String uuid;

    public ConfigurationUUID(JSONObject jSONObject) {
        try {
            if (jSONObject.has("url")) {
                this.url = jSONObject.getString("url");
            }
            if (jSONObject.has("uuid")) {
                this.uuid = jSONObject.getString("uuid");
            }
            if (jSONObject.has("ocqUUID")) {
                this.ocqUuid = jSONObject.getString("ocqUUID");
            }
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String getOcqUuid() {
        return this.ocqUuid;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String toJsonString() {
        try {
            return "{\"url\":" + C2606t1.c(this.url) + ",\"uuid\":" + C2606t1.c(this.uuid) + ",\"ocqUUID\":" + C2606t1.c(this.ocqUuid) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
