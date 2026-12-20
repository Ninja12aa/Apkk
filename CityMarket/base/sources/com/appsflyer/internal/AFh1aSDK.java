package com.appsflyer.internal;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFh1aSDK {
    public final int AFAdRevenueData;
    public final long getMediationNetwork;
    public final int getMonetizationNetwork;
    public final String getRevenue;

    public AFh1aSDK(String str, int i10, int i11, long j10) {
        this.getRevenue = str;
        this.getMonetizationNetwork = i10;
        this.AFAdRevenueData = i11;
        this.getMediationNetwork = j10;
    }

    public final String AFAdRevenueData() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(HiAnalyticsConstant.BI_KEY_SDK_VER, this.getRevenue);
            jSONObject.put("min", this.getMonetizationNetwork);
            jSONObject.put("expire", this.AFAdRevenueData);
            jSONObject.put("ttl", this.getMediationNetwork);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFh1aSDK.class == obj.getClass()) {
            AFh1aSDK aFh1aSDK = (AFh1aSDK) obj;
            if (this.getMonetizationNetwork == aFh1aSDK.getMonetizationNetwork && this.AFAdRevenueData == aFh1aSDK.AFAdRevenueData && this.getMediationNetwork == aFh1aSDK.getMediationNetwork && (str = this.getRevenue) != null && str.equals(aFh1aSDK.getRevenue)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.getRevenue;
        return ((((((str != null ? str.hashCode() : 0) * 31) + this.getMonetizationNetwork) * 31) + this.AFAdRevenueData) * 31) + ((int) this.getMediationNetwork);
    }
}
