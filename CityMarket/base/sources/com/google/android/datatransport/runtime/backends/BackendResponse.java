package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: classes.dex */
public abstract class BackendResponse {

    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public abstract long a();

    public abstract Status b();

    public abstract String c();
}
