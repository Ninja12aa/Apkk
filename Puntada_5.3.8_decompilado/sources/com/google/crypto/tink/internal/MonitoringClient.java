package com.google.crypto.tink.internal;

/* loaded from: classes2.dex */
public interface MonitoringClient {

    /* loaded from: classes2.dex */
    public interface Logger {
        void log(int i, long j);

        void logFailure();
    }

    Logger createLogger(MonitoringKeysetInfo monitoringKeysetInfo, String str, String str2);
}
