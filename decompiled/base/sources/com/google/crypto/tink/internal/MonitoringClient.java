package com.google.crypto.tink.internal;

/* loaded from: classes.dex */
public interface MonitoringClient {

    /* loaded from: classes.dex */
    public interface Logger {
        default void log(int i, long j) {
        }

        default void logFailure() {
        }
    }

    Logger createLogger(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, String str, String str2);
}
