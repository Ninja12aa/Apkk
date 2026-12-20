package com.appsflyer;

import com.appsflyer.internal.AFb1qSDK;
import com.appsflyer.internal.AFc1eSDK;
import com.appsflyer.internal.AFc1gSDK;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;
import com.appsflyer.internal.AFc1hSDK;
import com.appsflyer.internal.AFc1lSDK;
import com.appsflyer.internal.AFc1vSDK;
import com.appsflyer.internal.AFc1ySDK;
import com.appsflyer.internal.AFd1eSDK;
import com.appsflyer.internal.AFd1fSDK;
import com.appsflyer.internal.AFd1gSDK;
import com.appsflyer.internal.AFd1iSDK;
import com.appsflyer.internal.AFd1jSDK;
import com.appsflyer.internal.AFd1kSDK;
import com.appsflyer.internal.AFd1mSDK;

@Deprecated
/* loaded from: classes.dex */
public final class CreateOneLinkHttpTask implements AFc1hSDK {
    private final AFd1eSDK AFInAppEventParameterName;
    private final AFd1iSDK AFInAppEventType;
    private final AFd1fSDK AFKeystoreWrapper;
    private final AFd1gSDK AFLogger;
    private final AFc1gSDK afDebugLog;
    private AFb1qSDK afErrorLog;
    private final AFc1vSDK afRDLog;
    private final AFc1ySDK valueOf;
    private final Object values;

    @Deprecated
    public interface ResponseListener {
        void onResponse(String str);

        void onResponseError(String str);
    }

    public CreateOneLinkHttpTask() {
    }

    public CreateOneLinkHttpTask(AFd1iSDK aFd1iSDK, AFc1ySDK aFc1ySDK, AFd1fSDK aFd1fSDK, AFd1eSDK aFd1eSDK, AFc1vSDK aFc1vSDK, AFd1gSDK aFd1gSDK, AFc1gSDK aFc1gSDK) {
        this.values = new Object();
        this.AFInAppEventType = aFd1iSDK;
        this.valueOf = aFc1ySDK;
        this.AFKeystoreWrapper = aFd1fSDK;
        this.AFInAppEventParameterName = aFd1eSDK;
        this.afRDLog = aFc1vSDK;
        this.AFLogger = aFd1gSDK;
        this.afDebugLog = aFc1gSDK;
        aFc1gSDK.AFInAppEventType.add(this);
    }

    @Override // com.appsflyer.internal.AFc1hSDK
    public final void AFInAppEventParameterName(AFc1eSDK<?> aFc1eSDK) {
        if (aFc1eSDK instanceof AFd1kSDK) {
            synchronized (this.values) {
                this.afErrorLog = null;
            }
            AFd1jSDK aFd1jSDK = AFd1jSDK.SUCCESS;
            synchronized (this.values) {
            }
        }
    }

    public final AFb1qSDK AFInAppEventType() {
        AFb1qSDK aFb1qSDK;
        synchronized (this.values) {
            aFb1qSDK = this.afErrorLog;
            this.afErrorLog = null;
        }
        return aFb1qSDK;
    }

    @Override // com.appsflyer.internal.AFc1hSDK
    public final void values(AFc1eSDK<?> aFc1eSDK) {
    }

    public final void AFInAppEventParameterName(AFd1mSDK aFd1mSDK) {
        AFd1kSDK aFd1kSDK = new AFd1kSDK(this.AFInAppEventType, this.valueOf, this.AFKeystoreWrapper, this.AFInAppEventParameterName, this.afRDLog, this.AFLogger, "v1", aFd1mSDK);
        AFc1gSDK aFc1gSDK = this.afDebugLog;
        aFc1gSDK.valueOf.execute(aFc1gSDK.new AnonymousClass1(aFd1kSDK));
    }

    @Override // com.appsflyer.internal.AFc1hSDK
    public final void AFInAppEventType(AFc1eSDK<?> aFc1eSDK, AFc1lSDK aFc1lSDK) {
        if (aFc1eSDK instanceof AFd1kSDK) {
            AFd1kSDK aFd1kSDK = (AFd1kSDK) aFc1eSDK;
            AFd1jSDK aFd1jSDK = aFd1kSDK.afDebugLog;
            if (aFd1jSDK == null) {
                AFLogger.afWarnLog("CFG: update RC returned null result, something went wrong!");
                aFd1jSDK = AFd1jSDK.FAILURE;
            }
            if (aFd1jSDK != AFd1jSDK.USE_CACHED) {
                AFb1qSDK aFb1qSDK = aFd1kSDK.afErrorLog;
                synchronized (this.values) {
                    this.afErrorLog = aFb1qSDK;
                }
            }
            synchronized (this.values) {
            }
        }
    }
}
