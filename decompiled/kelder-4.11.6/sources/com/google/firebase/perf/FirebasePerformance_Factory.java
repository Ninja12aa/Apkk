package com.google.firebase.perf;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import j2.InterfaceC1471g;
import p4.InterfaceC1684b;

/* loaded from: classes.dex */
public final class FirebasePerformance_Factory implements InterfaceC1684b {
    private final InterfaceC1684b configResolverProvider;
    private final InterfaceC1684b firebaseAppProvider;
    private final InterfaceC1684b firebaseInstallationsApiProvider;
    private final InterfaceC1684b firebaseRemoteConfigProvider;
    private final InterfaceC1684b remoteConfigManagerProvider;
    private final InterfaceC1684b sessionManagerProvider;
    private final InterfaceC1684b transportFactoryProvider;

    private FirebasePerformance_Factory(InterfaceC1684b interfaceC1684b, InterfaceC1684b interfaceC1684b2, InterfaceC1684b interfaceC1684b3, InterfaceC1684b interfaceC1684b4, InterfaceC1684b interfaceC1684b5, InterfaceC1684b interfaceC1684b6, InterfaceC1684b interfaceC1684b7) {
        this.firebaseAppProvider = interfaceC1684b;
        this.firebaseRemoteConfigProvider = interfaceC1684b2;
        this.firebaseInstallationsApiProvider = interfaceC1684b3;
        this.transportFactoryProvider = interfaceC1684b4;
        this.remoteConfigManagerProvider = interfaceC1684b5;
        this.configResolverProvider = interfaceC1684b6;
        this.sessionManagerProvider = interfaceC1684b7;
    }

    public static FirebasePerformance_Factory create(InterfaceC1684b interfaceC1684b, InterfaceC1684b interfaceC1684b2, InterfaceC1684b interfaceC1684b3, InterfaceC1684b interfaceC1684b4, InterfaceC1684b interfaceC1684b5, InterfaceC1684b interfaceC1684b6, InterfaceC1684b interfaceC1684b7) {
        return new FirebasePerformance_Factory(interfaceC1684b, interfaceC1684b2, interfaceC1684b3, interfaceC1684b4, interfaceC1684b5, interfaceC1684b6, interfaceC1684b7);
    }

    public static FirebasePerformance newInstance(FirebaseApp firebaseApp, Provider<RemoteConfigComponent> provider, FirebaseInstallationsApi firebaseInstallationsApi, Provider<InterfaceC1471g> provider2, RemoteConfigManager remoteConfigManager, ConfigResolver configResolver, SessionManager sessionManager) {
        return new FirebasePerformance(firebaseApp, provider, firebaseInstallationsApi, provider2, remoteConfigManager, configResolver, sessionManager);
    }

    @Override // E4.a
    public FirebasePerformance get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get(), (Provider) this.firebaseRemoteConfigProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsApiProvider.get(), (Provider) this.transportFactoryProvider.get(), (RemoteConfigManager) this.remoteConfigManagerProvider.get(), (ConfigResolver) this.configResolverProvider.get(), (SessionManager) this.sessionManagerProvider.get());
    }
}
