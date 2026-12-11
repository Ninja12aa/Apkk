package com.google.firebase.perf.injection.modules;

import Y2.AbstractC0429h0;
import com.google.firebase.inject.Provider;
import j2.InterfaceC1471g;
import p4.InterfaceC1684b;

/* loaded from: classes.dex */
public final class FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory implements InterfaceC1684b {
    private final FirebasePerformanceModule module;

    private FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.module = firebasePerformanceModule;
    }

    public static FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory create(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory(firebasePerformanceModule);
    }

    public static Provider<InterfaceC1471g> providesTransportFactoryProvider(FirebasePerformanceModule firebasePerformanceModule) {
        Provider<InterfaceC1471g> providesTransportFactoryProvider = firebasePerformanceModule.providesTransportFactoryProvider();
        AbstractC0429h0.a(providesTransportFactoryProvider);
        return providesTransportFactoryProvider;
    }

    @Override // E4.a
    public Provider<InterfaceC1471g> get() {
        return providesTransportFactoryProvider(this.module);
    }
}
