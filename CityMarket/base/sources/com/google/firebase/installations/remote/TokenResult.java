package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class TokenResult {

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static abstract class a {
    }

    public abstract ResponseCode a();

    public abstract String b();

    @NonNull
    public abstract long c();
}
