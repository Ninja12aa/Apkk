package com.google.firebase.sessions.settings;

import C0.InterfaceC0053j;
import I4.k;
import com.google.firebase.sessions.TimeProvider;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.Provider;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
/* loaded from: classes.dex */
public final class SettingsCacheImpl_Factory implements Factory<SettingsCacheImpl> {
    private final Provider<k> backgroundDispatcherProvider;
    private final Provider<InterfaceC0053j> sessionConfigsDataStoreProvider;
    private final Provider<TimeProvider> timeProvider;

    private SettingsCacheImpl_Factory(Provider<k> provider, Provider<TimeProvider> provider2, Provider<InterfaceC0053j> provider3) {
        this.backgroundDispatcherProvider = provider;
        this.timeProvider = provider2;
        this.sessionConfigsDataStoreProvider = provider3;
    }

    public static SettingsCacheImpl_Factory create(Provider<k> provider, Provider<TimeProvider> provider2, Provider<InterfaceC0053j> provider3) {
        return new SettingsCacheImpl_Factory(provider, provider2, provider3);
    }

    public static SettingsCacheImpl newInstance(k kVar, TimeProvider timeProvider, InterfaceC0053j interfaceC0053j) {
        return new SettingsCacheImpl(kVar, timeProvider, interfaceC0053j);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, E4.a
    public SettingsCacheImpl get() {
        return newInstance((k) this.backgroundDispatcherProvider.get(), (TimeProvider) this.timeProvider.get(), (InterfaceC0053j) this.sessionConfigsDataStoreProvider.get());
    }
}
