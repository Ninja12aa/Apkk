package com.appsflyer.internal;

import com.appsflyer.deeplink.DeepLinkResult;

/* loaded from: classes.dex */
public final class AFd1tSDK extends AFc1eSDK<DeepLinkResult> {
    private final AFb1mSDK AFLogger;
    private DeepLinkResult afErrorLog;

    /* renamed from: com.appsflyer.internal.AFd1tSDK$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFKeystoreWrapper;

        static {
            int[] iArr = new int[DeepLinkResult.Status.values().length];
            AFKeystoreWrapper = iArr;
            try {
                iArr[DeepLinkResult.Status.FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFKeystoreWrapper[DeepLinkResult.Status.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                AFKeystoreWrapper[DeepLinkResult.Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AFd1tSDK(AFb1mSDK aFb1mSDK) {
        super(AFc1fSDK.DLSDK, new AFc1fSDK[]{AFc1fSDK.RC_CDN}, "DdlSdk");
        this.AFLogger = aFb1mSDK;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final long AFInAppEventParameterName() {
        return 90000L;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final AFc1lSDK AFKeystoreWrapper() {
        DeepLinkResult afErrorLog = this.AFLogger.afErrorLog();
        this.afErrorLog = afErrorLog;
        return AnonymousClass2.AFKeystoreWrapper[afErrorLog.getStatus().ordinal()] != 1 ? this.afErrorLog.getError() == DeepLinkResult.Error.TIMEOUT ? AFc1lSDK.TIMEOUT : AFc1lSDK.FAILURE : AFc1lSDK.SUCCESS;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final boolean valueOf() {
        return false;
    }
}
