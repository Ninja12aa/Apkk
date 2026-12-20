package com.google.firebase.crashlytics.ktx;

import aa.k;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* loaded from: classes2.dex */
public final class KeyValueBuilder {
    private final FirebaseCrashlytics crashlytics;

    public KeyValueBuilder(FirebaseCrashlytics firebaseCrashlytics) {
        k.g(firebaseCrashlytics, "crashlytics");
        this.crashlytics = firebaseCrashlytics;
    }

    public final void key(String str, double d10) {
        k.g(str, "key");
        this.crashlytics.setCustomKey(str, d10);
    }

    public final void key(String str, float f10) {
        k.g(str, "key");
        this.crashlytics.setCustomKey(str, f10);
    }

    public final void key(String str, int i10) {
        k.g(str, "key");
        this.crashlytics.setCustomKey(str, i10);
    }

    public final void key(String str, long j10) {
        k.g(str, "key");
        this.crashlytics.setCustomKey(str, j10);
    }

    public final void key(String str, String str2) {
        k.g(str, "key");
        k.g(str2, "value");
        this.crashlytics.setCustomKey(str, str2);
    }

    public final void key(String str, boolean z10) {
        k.g(str, "key");
        this.crashlytics.setCustomKey(str, z10);
    }
}
