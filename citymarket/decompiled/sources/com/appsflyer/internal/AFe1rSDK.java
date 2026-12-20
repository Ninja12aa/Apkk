package com.appsflyer.internal;

/* loaded from: classes.dex */
public final class AFe1rSDK extends AFa1qSDK {
    public final AFc1fSDK AFLogger$LogLevel;

    @Deprecated
    public AFe1rSDK() {
        this.AFLogger$LogLevel = null;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFc1fSDK AFKeystoreWrapper() {
        AFc1fSDK aFc1fSDK = this.AFLogger$LogLevel;
        return aFc1fSDK != null ? aFc1fSDK : AFc1fSDK.CACHED_EVENT;
    }

    public AFe1rSDK(String str, byte[] bArr, String str2, AFc1fSDK aFc1fSDK) {
        super(null, str, Boolean.FALSE, null);
        this.afErrorLog = str2;
        AFKeystoreWrapper(bArr);
        this.AFLogger$LogLevel = aFc1fSDK;
    }
}
