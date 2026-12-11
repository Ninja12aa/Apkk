package com.google.firebase.sessions;

import C0.C0042c;
import C0.C0048f;
import C0.InterfaceC0044d;
import C0.InterfaceC0053j;
import C0.O;
import C0.T;
import C0.W;
import C0.Y;
import C0.u0;
import F.r;
import G4.s;
import I4.k;
import Z4.i;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import c5.AbstractC0767v;
import c5.InterfaceC0765t;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.dagger.Binds;
import com.google.firebase.sessions.dagger.BindsInstance;
import com.google.firebase.sessions.dagger.Component;
import com.google.firebase.sessions.dagger.Module;
import com.google.firebase.sessions.dagger.Provides;
import com.google.firebase.sessions.settings.CrashlyticsSettingsFetcher;
import com.google.firebase.sessions.settings.LocalOverrideSettings;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.firebase.sessions.settings.RemoteSettingsFetcher;
import com.google.firebase.sessions.settings.SessionConfigs;
import com.google.firebase.sessions.settings.SessionConfigsSerializer;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.google.firebase.sessions.settings.SettingsCache;
import com.google.firebase.sessions.settings.SettingsCacheImpl;
import com.google.firebase.sessions.settings.SettingsProvider;
import j2.InterfaceC1471g;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import kotlin.jvm.internal.l;

@Component(modules = {MainModule.class})
/* loaded from: classes.dex */
public interface FirebaseSessionsComponent {

    @Component.Builder
    public interface Builder {
        @BindsInstance
        Builder appContext(Context context);

        @BindsInstance
        Builder backgroundDispatcher(@Background k kVar);

        @BindsInstance
        Builder blockingDispatcher(@Blocking k kVar);

        FirebaseSessionsComponent build();

        @BindsInstance
        Builder firebaseApp(FirebaseApp firebaseApp);

        @BindsInstance
        Builder firebaseInstallationsApi(FirebaseInstallationsApi firebaseInstallationsApi);

        @BindsInstance
        Builder transportFactoryProvider(Provider<InterfaceC1471g> provider);
    }

    @Module
    public interface MainModule {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            private final <T> InterfaceC0053j createDataStore(u0 serializer, D0.a aVar, List<? extends E0.d> migrations, InterfaceC0765t scope, R4.a produceFile) {
                if (!loadDataStoreSharedCounter()) {
                    l.f(serializer, "serializer");
                    l.f(migrations, "migrations");
                    l.f(scope, "scope");
                    l.f(produceFile, "produceFile");
                    Y y6 = new Y(serializer, W.f590S, produceFile);
                    InterfaceC0044d interfaceC0044d = aVar;
                    if (aVar == null) {
                        interfaceC0044d = new L3.a(2);
                    }
                    return new T(y6, G4.l.e(new C0048f(migrations, null)), interfaceC0044d, scope);
                }
                l.f(serializer, "serializer");
                l.f(migrations, "migrations");
                l.f(scope, "scope");
                l.f(produceFile, "produceFile");
                Y y7 = new Y(serializer, new O(1, scope), produceFile);
                List e6 = G4.l.e(new C0048f(migrations, null));
                InterfaceC0044d interfaceC0044d2 = aVar;
                if (aVar == null) {
                    interfaceC0044d2 = new L3.a(2);
                }
                return new T(y7, e6, interfaceC0044d2, scope);
            }

            public static /* synthetic */ InterfaceC0053j createDataStore$default(Companion companion, u0 u0Var, D0.a aVar, List list, InterfaceC0765t interfaceC0765t, R4.a aVar2, int i5, Object obj) {
                if ((i5 & 4) != 0) {
                    list = s.f1729S;
                }
                return companion.createDataStore(u0Var, aVar, list, interfaceC0765t, aVar2);
            }

            private final boolean loadDataStoreSharedCounter() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            private final void prepDataStoreFile(File file) {
                Path path;
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (parentFile.exists() && !parentFile.isDirectory() && l.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                    throw new IOException("Failed to delete conflicting file: " + parentFile);
                }
                if (parentFile.isDirectory()) {
                    return;
                }
                if (Build.VERSION.SDK_INT < 26) {
                    if (parentFile.mkdirs() || parentFile.isDirectory()) {
                        return;
                    }
                    throw new IOException("Failed to create directory: " + parentFile);
                }
                try {
                    path = parentFile.toPath();
                    Files.createDirectories(path, new FileAttribute[0]);
                } catch (Exception e6) {
                    throw new IOException("Failed to create directory: " + parentFile, e6);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SessionConfigs sessionConfigsDataStore$lambda$0(C0042c ex) {
                l.f(ex, "ex");
                Log.w(FirebaseSessions.TAG, "CorruptionException in session configs DataStore", ex);
                return SessionConfigsSerializer.INSTANCE.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File sessionConfigsDataStore$lambda$2(Context context) {
                File a3 = r.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                $$INSTANCE.prepDataStoreFile(a3);
                return a3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SessionData sessionDataStore$lambda$3(SessionDataSerializer sessionDataSerializer, C0042c ex) {
                l.f(ex, "ex");
                Log.w(FirebaseSessions.TAG, "CorruptionException in session data DataStore", ex);
                return sessionDataSerializer.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File sessionDataStore$lambda$5(Context context) {
                File a3 = r.a(context, "firebaseSessions/sessionDataStore.data");
                $$INSTANCE.prepDataStoreFile(a3);
                return a3;
            }

            @Provides
            public final ApplicationInfo applicationInfo(FirebaseApp firebaseApp) {
                l.f(firebaseApp, "firebaseApp");
                return SessionEvents.INSTANCE.getApplicationInfo(firebaseApp);
            }

            @Provides
            public final InterfaceC0053j sessionConfigsDataStore(Context appContext, @Blocking k blockingDispatcher) {
                l.f(appContext, "appContext");
                l.f(blockingDispatcher, "blockingDispatcher");
                return createDataStore$default(this, SessionConfigsSerializer.INSTANCE, new D0.a(new i(2)), null, AbstractC0767v.a(blockingDispatcher), new c(0, appContext), 4, null);
            }

            @Provides
            public final InterfaceC0053j sessionDataStore(Context appContext, @Blocking k blockingDispatcher, final SessionDataSerializer sessionDataSerializer) {
                l.f(appContext, "appContext");
                l.f(blockingDispatcher, "blockingDispatcher");
                l.f(sessionDataSerializer, "sessionDataSerializer");
                return createDataStore$default(this, sessionDataSerializer, new D0.a(new R4.l() { // from class: com.google.firebase.sessions.d
                    @Override // R4.l
                    public final Object invoke(Object obj) {
                        SessionData sessionDataStore$lambda$3;
                        sessionDataStore$lambda$3 = FirebaseSessionsComponent.MainModule.Companion.sessionDataStore$lambda$3(SessionDataSerializer.this, (C0042c) obj);
                        return sessionDataStore$lambda$3;
                    }
                }), null, AbstractC0767v.a(blockingDispatcher), new c(1, appContext), 4, null);
            }

            @Provides
            public final TimeProvider timeProvider() {
                return TimeProviderImpl.INSTANCE;
            }

            @Provides
            public final UuidGenerator uuidGenerator() {
                return UuidGeneratorImpl.INSTANCE;
            }
        }

        @Binds
        CrashlyticsSettingsFetcher crashlyticsSettingsFetcher(RemoteSettingsFetcher remoteSettingsFetcher);

        @Binds
        EventGDTLoggerInterface eventGDTLoggerInterface(EventGDTLogger eventGDTLogger);

        @Binds
        @LocalOverrideSettingsProvider
        SettingsProvider localOverrideSettings(LocalOverrideSettings localOverrideSettings);

        @Binds
        ProcessDataManager processDataManager(ProcessDataManagerImpl processDataManagerImpl);

        @RemoteSettingsProvider
        @Binds
        SettingsProvider remoteSettings(RemoteSettings remoteSettings);

        @Binds
        SessionFirelogPublisher sessionFirelogPublisher(SessionFirelogPublisherImpl sessionFirelogPublisherImpl);

        @Binds
        SettingsCache settingsCache(SettingsCacheImpl settingsCacheImpl);

        @Binds
        SharedSessionRepository sharedSessionRepository(SharedSessionRepositoryImpl sharedSessionRepositoryImpl);
    }

    FirebaseSessions getFirebaseSessions();

    SessionFirelogPublisher getSessionFirelogPublisher();

    SessionGenerator getSessionGenerator();

    SessionsSettings getSessionsSettings();

    SharedSessionRepository getSharedSessionRepository();
}
