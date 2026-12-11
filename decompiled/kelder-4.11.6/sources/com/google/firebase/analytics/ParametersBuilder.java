package com.google.firebase.analytics;

import android.os.Bundle;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(String key, double d4) {
        l.f(key, "key");
        this.zza.putDouble(key, d4);
    }

    public final void param(String key, long j) {
        l.f(key, "key");
        this.zza.putLong(key, j);
    }

    public final void param(String key, Bundle value) {
        l.f(key, "key");
        l.f(value, "value");
        this.zza.putBundle(key, value);
    }

    public final void param(String key, String value) {
        l.f(key, "key");
        l.f(value, "value");
        this.zza.putString(key, value);
    }

    public final void param(String key, Bundle[] value) {
        l.f(key, "key");
        l.f(value, "value");
        this.zza.putParcelableArray(key, value);
    }
}
