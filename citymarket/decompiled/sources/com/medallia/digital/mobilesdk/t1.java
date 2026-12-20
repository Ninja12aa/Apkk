package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* loaded from: classes3.dex */
class t1<T> implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private String f24422a;

    /* renamed from: b, reason: collision with root package name */
    private MDEngagementType f24423b;

    /* renamed from: c, reason: collision with root package name */
    private d8<T> f24424c;

    /* renamed from: d, reason: collision with root package name */
    private d8<Boolean> f24425d;

    public t1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("engagementId") && !jSONObject.isNull("engagementId")) {
                this.f24422a = jSONObject.getString("engagementId");
            }
            if (jSONObject.has("type") && !jSONObject.isNull("type")) {
                this.f24423b = MDEngagementType.fromString(jSONObject.getString("type"));
            }
            if (jSONObject.has("criteria") && !jSONObject.isNull("criteria")) {
                this.f24424c = ModelFactory.getInstance().getTriggerChildContract(jSONObject.getJSONObject("criteria"));
            }
            if (!jSONObject.has("shouldEvaluate") || jSONObject.isNull("shouldEvaluate")) {
                return;
            }
            this.f24425d = ModelFactory.getInstance().getTriggerChildContract(jSONObject.getJSONObject("shouldEvaluate"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected String a() {
        return this.f24422a;
    }

    protected d8<T> b() {
        return this.f24424c;
    }

    protected MDEngagementType c() {
        return this.f24423b;
    }

    protected d8<Boolean> d() {
        return this.f24425d;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"engagementId\":");
            sb2.append(j3.c(this.f24422a));
            sb2.append(",\"type\":");
            MDEngagementType mDEngagementType = this.f24423b;
            sb2.append(j3.c(mDEngagementType != null ? mDEngagementType.toString() : null));
            sb2.append(",\"criteria\":");
            d8<T> d8Var = this.f24424c;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(d8Var != null ? d8Var.toJsonString() : com.google.maps.android.BuildConfig.TRAVIS);
            sb2.append(",\"shouldEvaluate\":");
            d8<Boolean> d8Var2 = this.f24425d;
            if (d8Var2 != null) {
                str = d8Var2.toJsonString();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
