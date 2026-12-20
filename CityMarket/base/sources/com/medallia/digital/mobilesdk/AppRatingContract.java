package com.medallia.digital.mobilesdk;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class AppRatingContract extends EngagementContract {
    private String appRatingId;
    private String appRatingLanguage;
    private String appRatingUrl;
    private String customParams;
    private boolean isAppRatingDirectApi;
    private boolean isDarkModeEnabled;

    public AppRatingContract(String str, InviteData inviteData, JSONObject jSONObject, String str2, String str3, String str4, String str5, boolean z10, boolean z11) {
        super(str, inviteData, jSONObject);
        this.appRatingId = str2;
        this.appRatingUrl = str3;
        this.customParams = str4;
        this.appRatingLanguage = str5;
        this.isDarkModeEnabled = z10;
        this.isAppRatingDirectApi = z11;
    }

    public AppRatingContract(JSONObject jSONObject) {
        super(jSONObject);
        try {
            if (jSONObject.has("appRatingId") && !jSONObject.isNull("appRatingId")) {
                this.appRatingId = jSONObject.getString("appRatingId");
            }
            if (jSONObject.has("appRatingUrl") && !jSONObject.isNull("appRatingUrl")) {
                this.appRatingUrl = jSONObject.getString("appRatingUrl");
            }
            if (jSONObject.has("customParams")) {
                if (jSONObject.get("customParams") instanceof JSONArray) {
                    this.customParams = jSONObject.getJSONArray("customParams").toString();
                } else if (jSONObject.get("customParams") instanceof JSONObject) {
                    this.customParams = jSONObject.getJSONObject("customParams").toString();
                } else if (jSONObject.get("customParams") instanceof String) {
                    this.customParams = C2606t1.b(jSONObject.getString("customParams"));
                }
            }
            if (jSONObject.has("appRatingLanguage") && !jSONObject.isNull("appRatingLanguage")) {
                this.appRatingLanguage = jSONObject.getString("appRatingLanguage");
            }
            if (jSONObject.has("isDarkModeEnabled") && !jSONObject.isNull("isDarkModeEnabled")) {
                this.isDarkModeEnabled = jSONObject.getBoolean("isDarkModeEnabled");
            }
            if (!jSONObject.has("isAppRatingDirectApi") || jSONObject.isNull("isAppRatingDirectApi")) {
                return;
            }
            this.isAppRatingDirectApi = jSONObject.getBoolean("isAppRatingDirectApi");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String getAppRatingId() {
        return this.appRatingId;
    }

    public String getAppRatingLanguage() {
        return this.appRatingLanguage;
    }

    public String getAppRatingUrl() {
        return this.appRatingUrl;
    }

    public boolean isAppRatingDirectApi() {
        return this.isAppRatingDirectApi;
    }

    public boolean isDarkModeEnabled() {
        return this.isDarkModeEnabled;
    }

    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"appRatingId\":");
            sb2.append(C2606t1.c(this.appRatingId));
            sb2.append(",\"inviteData\":");
            sb2.append(getInviteData() != null ? getInviteData().toJsonString() : "null");
            sb2.append(",\"triggerData\":");
            sb2.append(getTriggerData() != null ? getTriggerData().toString() : "null");
            sb2.append(",\"appRatingUrl\":");
            sb2.append(C2606t1.c(this.appRatingUrl));
            sb2.append(",\"customParams\":");
            sb2.append(C2606t1.c(this.customParams));
            sb2.append(",\"appRatingLanguage\":");
            sb2.append(C2606t1.c(this.appRatingLanguage));
            sb2.append(",\"isDarkModeEnabled\":");
            sb2.append(this.isDarkModeEnabled);
            sb2.append(",\"isAppRatingDirectApi\":");
            sb2.append(this.isAppRatingDirectApi);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
