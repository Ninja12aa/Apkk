package com.appsflyer.internal;

import com.appsflyer.PurchaseHandler;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFd1ySDK extends AFc1cSDK {
    public AFd1ySDK(Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback, AFb1aSDK aFb1aSDK) {
        super(AFc1fSDK.ARS_VALIDATE, new AFc1fSDK[]{AFc1fSDK.RC_CDN}, aFb1aSDK, null, map, purchaseValidationCallback);
        this.AFInAppEventType.add(AFc1fSDK.CONVERSION);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AFc1uSDK<String> AFKeystoreWrapper(String str) {
        return ((AFd1vSDK) this).afErrorLog.valueOf(AFVersionDeclaration(), str);
    }
}
