package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
abstract class EngagementContract extends D {
    private InviteData inviteData;
    private String name;
    private JSONObject triggerData;

    public EngagementContract() {
    }

    public EngagementContract(String str, InviteData inviteData, JSONObject jSONObject) {
        this.name = str;
        this.inviteData = inviteData;
        this.triggerData = jSONObject;
    }

    public EngagementContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has(Constants.NAME) && !jSONObject.isNull(Constants.NAME)) {
                this.name = jSONObject.getString(Constants.NAME);
            }
            if (jSONObject.has("inviteData") && !jSONObject.isNull("inviteData")) {
                this.inviteData = new InviteData(jSONObject.getJSONObject("inviteData"));
            }
            if (!jSONObject.has("triggerData") || jSONObject.isNull("triggerData")) {
                return;
            }
            this.triggerData = jSONObject.getJSONObject("triggerData");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public InviteData getInviteData() {
        return this.inviteData;
    }

    public String getName() {
        return this.name;
    }

    public JSONObject getTriggerData() {
        return this.triggerData;
    }
}
