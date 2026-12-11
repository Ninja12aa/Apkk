package com.google.firebase.perf.injection.modules;

import Y2.AbstractC0429h0;
import com.google.firebase.perf.config.ConfigResolver;
import p4.InterfaceC1684b;

/* loaded from: classes.dex */
public final class FirebasePerformanceModule_ProvidesConfigResolverFactory implements InterfaceC1684b {
    private final FirebasePerformanceModule module;

    private FirebasePerformanceModule_ProvidesConfigResolverFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.module = firebasePerformanceModule;
    }

    public static FirebasePerformanceModule_ProvidesConfigResolverFactory create(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesConfigResolverFactory(firebasePerformanceModule);
    }

    public static ConfigResolver providesConfigResolver(FirebasePerformanceModule firebasePerformanceModule) {
        ConfigResolver providesConfigResolver = firebasePerformanceModule.providesConfigResolver();
        AbstractC0429h0.a(providesConfigResolver);
        return providesConfigResolver;
    }

    @Override // E4.a
    public ConfigResolver get() {
        return providesConfigResolver(this.module);
    }
}
