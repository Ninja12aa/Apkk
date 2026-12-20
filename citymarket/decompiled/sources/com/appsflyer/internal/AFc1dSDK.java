package com.appsflyer.internal;

import java.util.TimerTask;

/* loaded from: classes.dex */
public final class AFc1dSDK extends TimerTask {
    private final Thread AFInAppEventParameterName;

    public AFc1dSDK(Thread thread) {
        this.AFInAppEventParameterName = thread;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.AFInAppEventParameterName.interrupt();
    }
}
