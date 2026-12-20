package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2635z0<T> implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MDEngagementType f25524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Y3<T> f25525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Y3<Boolean> f25526d;

    public C2635z0(JSONObject jSONObject) {
        try {
            if (jSONObject.has("engagementId") && !jSONObject.isNull("engagementId")) {
                this.f25523a = jSONObject.getString("engagementId");
            }
            if (jSONObject.has(S0.f24292a) && !jSONObject.isNull(S0.f24292a)) {
                this.f25524b = MDEngagementType.fromString(jSONObject.getString(S0.f24292a));
            }
            if (jSONObject.has("criteria") && !jSONObject.isNull("criteria")) {
                this.f25525c = ModelFactory.getInstance().getTriggerChildContract(jSONObject.getJSONObject("criteria"));
            }
            if (!jSONObject.has("shouldEvaluate") || jSONObject.isNull("shouldEvaluate")) {
                return;
            }
            this.f25526d = ModelFactory.getInstance().getTriggerChildContract(jSONObject.getJSONObject("shouldEvaluate"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f25523a;
    }

    public Y3<T> b() {
        return this.f25525c;
    }

    public MDEngagementType c() {
        return this.f25524b;
    }

    public Y3<Boolean> d() {
        return this.f25526d;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"engagementId\":");
            sb2.append(C2606t1.c(this.f25523a));
            sb2.append(",\"type\":");
            MDEngagementType mDEngagementType = this.f25524b;
            sb2.append(C2606t1.c(mDEngagementType != null ? mDEngagementType.toString() : null));
            sb2.append(",\"criteria\":");
            Y3<T> y10 = this.f25525c;
            sb2.append(y10 != null ? y10.toJsonString() : "null");
            sb2.append(",\"shouldEvaluate\":");
            Y3<Boolean> y11 = this.f25526d;
            sb2.append(y11 != null ? y11.toJsonString() : "null");
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
