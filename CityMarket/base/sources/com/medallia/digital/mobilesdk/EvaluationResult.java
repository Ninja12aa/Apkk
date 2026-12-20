package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class EvaluationResult implements Z {
    private String engagementId;
    private MDEngagementType engagementType;
    private Long nextEvaluationTime;

    public EvaluationResult(String str, Long l9, MDEngagementType mDEngagementType) {
        this.engagementId = str;
        this.nextEvaluationTime = l9;
        this.engagementType = mDEngagementType;
    }

    public EvaluationResult(JSONObject jSONObject) {
        try {
            if (jSONObject.has("engagementId") && !jSONObject.isNull("engagementId")) {
                this.engagementId = jSONObject.getString("engagementId");
            }
            if (jSONObject.has("nextEvaluationTime") && !jSONObject.isNull("nextEvaluationTime")) {
                this.nextEvaluationTime = Long.valueOf(jSONObject.getLong("nextEvaluationTime"));
            }
            if (!jSONObject.has("engagementType") || jSONObject.isNull("engagementType")) {
                return;
            }
            this.engagementType = MDEngagementType.fromString(jSONObject.getString("engagementType"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String getEngagementId() {
        return this.engagementId;
    }

    public MDEngagementType getEngagementType() {
        return this.engagementType;
    }

    public Long getNextEvaluationTime() {
        return this.nextEvaluationTime;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"engagementId\":");
            sb2.append(C2606t1.c(this.engagementId));
            sb2.append(",\"nextEvaluationTime\":");
            sb2.append(this.nextEvaluationTime);
            sb2.append(",\"engagementType\":");
            MDEngagementType mDEngagementType = this.engagementType;
            sb2.append(C2606t1.c(mDEngagementType != null ? mDEngagementType.toString() : null));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
