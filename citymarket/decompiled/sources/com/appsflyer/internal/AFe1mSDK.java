package com.appsflyer.internal;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class AFe1mSDK extends AFe1sSDK {
    AFe1mSDK() {
        this(null, null, null);
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afRDLog() {
        return false;
    }

    AFe1mSDK(String str, Boolean bool, Context context) {
        super(str, null, Boolean.FALSE, null, bool, context);
    }
}
