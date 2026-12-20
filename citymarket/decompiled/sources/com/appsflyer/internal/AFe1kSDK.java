package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFInAppEventType;

/* loaded from: classes.dex */
public final class AFe1kSDK extends AFe1mSDK {
    public AFe1kSDK(Context context) {
        super(AFInAppEventType.PURCHASE, Boolean.TRUE, context);
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFa1qSDK AFInAppEventType(String str) {
        return super.AFInAppEventType(valueOf(str));
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFc1fSDK AFKeystoreWrapper() {
        return AFc1fSDK.PURCHASE_VALIDATE;
    }
}
