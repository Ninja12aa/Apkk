package com.google.firebase.remoteconfig;

import R4.l;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import f5.C1327c;
import f5.InterfaceC1329e;

/* loaded from: classes.dex */
public final class RemoteConfigKt {
    public static final CustomSignals customSignals(l builder) {
        kotlin.jvm.internal.l.f(builder, "builder");
        CustomSignals.Builder builder2 = new CustomSignals.Builder();
        builder.invoke(builder2);
        CustomSignals build = builder2.build();
        kotlin.jvm.internal.l.e(build, "build(...)");
        return build;
    }

    public static final FirebaseRemoteConfigValue get(FirebaseRemoteConfig firebaseRemoteConfig, String key) {
        kotlin.jvm.internal.l.f(firebaseRemoteConfig, "<this>");
        kotlin.jvm.internal.l.f(key, "key");
        FirebaseRemoteConfigValue value = firebaseRemoteConfig.getValue(key);
        kotlin.jvm.internal.l.e(value, "getValue(...)");
        return value;
    }

    public static final InterfaceC1329e getConfigUpdates(FirebaseRemoteConfig firebaseRemoteConfig) {
        kotlin.jvm.internal.l.f(firebaseRemoteConfig, "<this>");
        return new C1327c(new RemoteConfigKt$configUpdates$1(firebaseRemoteConfig, null), I4.l.f2130S, -2, e5.a.f8747S);
    }

    public static final FirebaseRemoteConfig getRemoteConfig(Firebase firebase) {
        kotlin.jvm.internal.l.f(firebase, "<this>");
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        kotlin.jvm.internal.l.e(firebaseRemoteConfig, "getInstance(...)");
        return firebaseRemoteConfig;
    }

    public static final FirebaseRemoteConfig remoteConfig(Firebase firebase, FirebaseApp app) {
        kotlin.jvm.internal.l.f(firebase, "<this>");
        kotlin.jvm.internal.l.f(app, "app");
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance(app);
        kotlin.jvm.internal.l.e(firebaseRemoteConfig, "getInstance(...)");
        return firebaseRemoteConfig;
    }

    public static final FirebaseRemoteConfigSettings remoteConfigSettings(l init) {
        kotlin.jvm.internal.l.f(init, "init");
        FirebaseRemoteConfigSettings.Builder builder = new FirebaseRemoteConfigSettings.Builder();
        init.invoke(builder);
        FirebaseRemoteConfigSettings build = builder.build();
        kotlin.jvm.internal.l.e(build, "build(...)");
        return build;
    }
}
