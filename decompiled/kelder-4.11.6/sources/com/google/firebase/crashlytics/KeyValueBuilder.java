package com.google.firebase.crashlytics;

import com.google.firebase.crashlytics.CustomKeysAndValues;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class KeyValueBuilder {
    private final CustomKeysAndValues.Builder builder;

    private KeyValueBuilder(CustomKeysAndValues.Builder builder) {
        this.builder = builder;
    }

    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues build = this.builder.build();
        l.e(build, "build(...)");
        return build;
    }

    public final void key(String key, boolean z2) {
        l.f(key, "key");
        this.builder.putBoolean(key, z2);
    }

    public final void key(String key, double d4) {
        l.f(key, "key");
        this.builder.putDouble(key, d4);
    }

    public KeyValueBuilder() {
        this(new CustomKeysAndValues.Builder());
    }

    public final void key(String key, float f6) {
        l.f(key, "key");
        this.builder.putFloat(key, f6);
    }

    public final void key(String key, int i5) {
        l.f(key, "key");
        this.builder.putInt(key, i5);
    }

    public final void key(String key, long j) {
        l.f(key, "key");
        this.builder.putLong(key, j);
    }

    public final void key(String key, String value) {
        l.f(key, "key");
        l.f(value, "value");
        this.builder.putString(key, value);
    }
}
