package com.appsflyer.internal;

import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public interface AFb1aSDK {
    ExecutorService AFKeystoreWrapper();

    AFe1vSDK AFLogger();

    AFd1fSDK AFLogger$LogLevel();

    AFe1aSDK AFVersionDeclaration();

    AFc1gSDK afDebugLog();

    PurchaseHandler afErrorLog();

    AFa1mSDK afErrorLogForExcManagerOnly();

    AFd1mSDK afInfoLog();

    CreateOneLinkHttpTask afRDLog();

    AFc1xSDK afWarnLog();

    AFb1nSDK getLevel();

    AFc1tSDK init();

    AFc1vSDK valueOf();

    AFc1ySDK values();
}
