package com.appsflyer.internal;

import com.appsflyer.deeplink.DeepLink;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1rSDK implements AFe1xSDK<AFa1pSDK> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.appsflyer.deeplink.DeepLink, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // com.appsflyer.internal.AFe1xSDK
    public final /* synthetic */ AFa1pSDK getCurrencyIso4217Code(String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        boolean z10 = false;
        DeepLink deepLink = 0;
        deepLink = 0;
        if (str == null || str.length() == 0) {
            return new AFa1pSDK(z10, deepLink, 3, deepLink);
        }
        JSONObject jSONObject = new JSONObject(str);
        boolean zOptBoolean = jSONObject.optBoolean("found", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("is_second_ping", true);
        if (zOptBoolean && (jSONObjectOptJSONObject = jSONObject.optJSONObject("click_event")) != null) {
            DeepLink deepLinkAFAdRevenueData = DeepLink.AFAdRevenueData(jSONObjectOptJSONObject);
            deepLinkAFAdRevenueData.getCurrencyIso4217Code.put("is_deferred", true);
            deepLink = deepLinkAFAdRevenueData;
        }
        return new AFa1pSDK(zOptBoolean2, deepLink);
    }
}
