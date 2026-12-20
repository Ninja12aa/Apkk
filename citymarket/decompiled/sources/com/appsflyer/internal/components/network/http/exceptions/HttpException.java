package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.AFc1rSDK;
import java.io.IOException;

/* loaded from: classes.dex */
public class HttpException extends IOException {
    private final AFc1rSDK AFInAppEventParameterName;

    public HttpException(Throwable th, AFc1rSDK aFc1rSDK) {
        super(th.getMessage(), th);
        this.AFInAppEventParameterName = aFc1rSDK;
    }

    public AFc1rSDK getMetrics() {
        return this.AFInAppEventParameterName;
    }
}
