package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class AFe1aSDK {
    public final List<AFe1dSDK> AFInAppEventType = new ArrayList();

    public final synchronized void AFInAppEventType(AFe1dSDK aFe1dSDK) {
        this.AFInAppEventType.add(aFe1dSDK);
    }

    public final synchronized AFe1dSDK[] valueOf() {
        return (AFe1dSDK[]) this.AFInAppEventType.toArray(new AFe1dSDK[0]);
    }
}
