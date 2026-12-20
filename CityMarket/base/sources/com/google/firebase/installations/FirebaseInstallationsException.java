package com.google.firebase.installations;

import androidx.annotation.NonNull;
import p183l7.j;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsException extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Status f22152a;

    public enum Status {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(@NonNull Status status) {
        this.f22152a = status;
    }

    public FirebaseInstallationsException(@NonNull String str, @NonNull Status status) {
        super(str);
        this.f22152a = status;
    }

    public FirebaseInstallationsException(@NonNull String str, @NonNull Status status, @NonNull Throwable th) {
        super(str, th);
        this.f22152a = status;
    }
}
