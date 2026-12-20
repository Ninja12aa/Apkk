package com.appsflyer;

import com.appsflyer.internal.AFb1aSDK;
import com.appsflyer.internal.AFb1vSDK;
import com.appsflyer.internal.AFc1gSDK;
import com.appsflyer.internal.AFc1ySDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

/* loaded from: classes.dex */
public final class PurchaseHandler {
    public final AFc1gSDK AFInAppEventType;
    private final AFc1ySDK valueOf;
    public final AFb1aSDK values;

    public interface PurchaseValidationCallback {
        void onFailure(Throwable th);

        void onResponse(ResponseNetwork<String> responseNetwork);
    }

    public PurchaseHandler(AFb1aSDK aFb1aSDK) {
        this.values = aFb1aSDK;
        this.valueOf = aFb1aSDK.values();
        this.AFInAppEventType = aFb1aSDK.afDebugLog();
    }

    public final boolean AFKeystoreWrapper(Map<String, Object> map, PurchaseValidationCallback purchaseValidationCallback, String... strArr) {
        boolean AFInAppEventParameterName = AFb1vSDK.AFInAppEventParameterName(map, strArr, this.valueOf);
        if (!AFInAppEventParameterName && purchaseValidationCallback != null) {
            purchaseValidationCallback.onFailure(new IllegalArgumentException("Invalid Request Data"));
        }
        return AFInAppEventParameterName;
    }
}
