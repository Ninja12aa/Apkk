package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFd1xSDK extends AFc1cSDK {
    private final AFc1ySDK afDebugLog;

    public AFd1xSDK(Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback, AFb1aSDK aFb1aSDK) {
        super(AFc1fSDK.PURCHASE_VALIDATE, new AFc1fSDK[]{AFc1fSDK.RC_CDN}, aFb1aSDK, null, map, purchaseValidationCallback);
        this.afDebugLog = aFb1aSDK.values();
        this.AFInAppEventType.add(AFc1fSDK.CONVERSION);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AFc1uSDK<String> AFKeystoreWrapper(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("https://%sviap.%s/api/v1/android/validate_purchase?app_id=", AppsFlyerLib.getInstance().getHostPrefix(), AFb1zSDK.AFInAppEventType().getHostName()));
        sb2.append(this.afDebugLog.AFInAppEventParameterName.valueOf.getPackageName());
        String obj = sb2.toString();
        String jSONObject = new JSONObject(AFVersionDeclaration()).toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this);
        sb3.append(": preparing data: ");
        sb3.append(jSONObject);
        AFb1rSDK.AFInAppEventType(sb3.toString());
        this.afInfoLog.AFInAppEventType(obj, jSONObject);
        return ((AFd1vSDK) this).afErrorLog.AFInAppEventParameterName(AFVersionDeclaration(), str);
    }

    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    public final boolean valueOf() {
        ResponseNetwork responseNetwork = ((AFd1vSDK) this).AFLogger;
        if (responseNetwork == null || responseNetwork.getStatusCode() != 503) {
            return super.valueOf();
        }
        return true;
    }
}
