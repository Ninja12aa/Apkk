package io.sentry.android.core;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SentryDeviceInfoCache");
        thread.setDaemon(true);
        return thread;
    }
}
