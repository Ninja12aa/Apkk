package com.google.firebase.sessions;

import C0.InterfaceC0053j;
import I4.k;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.Provider;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
/* loaded from: classes.dex */
public final class SharedSessionRepositoryImpl_Factory implements Factory<SharedSessionRepositoryImpl> {
    private final Provider<k> backgroundDispatcherProvider;
    private final Provider<ProcessDataManager> processDataManagerProvider;
    private final Provider<InterfaceC0053j> sessionDataStoreProvider;
    private final Provider<SessionFirelogPublisher> sessionFirelogPublisherProvider;
    private final Provider<SessionGenerator> sessionGeneratorProvider;
    private final Provider<SessionsSettings> sessionsSettingsProvider;
    private final Provider<TimeProvider> timeProvider;

    private SharedSessionRepositoryImpl_Factory(Provider<SessionsSettings> provider, Provider<SessionGenerator> provider2, Provider<SessionFirelogPublisher> provider3, Provider<TimeProvider> provider4, Provider<InterfaceC0053j> provider5, Provider<ProcessDataManager> provider6, Provider<k> provider7) {
        this.sessionsSettingsProvider = provider;
        this.sessionGeneratorProvider = provider2;
        this.sessionFirelogPublisherProvider = provider3;
        this.timeProvider = provider4;
        this.sessionDataStoreProvider = provider5;
        this.processDataManagerProvider = provider6;
        this.backgroundDispatcherProvider = provider7;
    }

    public static SharedSessionRepositoryImpl_Factory create(Provider<SessionsSettings> provider, Provider<SessionGenerator> provider2, Provider<SessionFirelogPublisher> provider3, Provider<TimeProvider> provider4, Provider<InterfaceC0053j> provider5, Provider<ProcessDataManager> provider6, Provider<k> provider7) {
        return new SharedSessionRepositoryImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SharedSessionRepositoryImpl newInstance(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, InterfaceC0053j interfaceC0053j, ProcessDataManager processDataManager, k kVar) {
        return new SharedSessionRepositoryImpl(sessionsSettings, sessionGenerator, sessionFirelogPublisher, timeProvider, interfaceC0053j, processDataManager, kVar);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, E4.a
    public SharedSessionRepositoryImpl get() {
        return newInstance((SessionsSettings) this.sessionsSettingsProvider.get(), (SessionGenerator) this.sessionGeneratorProvider.get(), (SessionFirelogPublisher) this.sessionFirelogPublisherProvider.get(), (TimeProvider) this.timeProvider.get(), (InterfaceC0053j) this.sessionDataStoreProvider.get(), (ProcessDataManager) this.processDataManagerProvider.get(), (k) this.backgroundDispatcherProvider.get());
    }
}
