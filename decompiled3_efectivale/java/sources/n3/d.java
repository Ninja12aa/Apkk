package n3;

import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import q3.f;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements CrashlyticsNativeComponent {

    /* renamed from: c, reason: collision with root package name */
    private static final NativeSessionFileProvider f13928c = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Deferred f13929a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f13930b = new AtomicReference(null);

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class b implements NativeSessionFileProvider {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File d() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File e() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        public File f() {
            return null;
        }
    }

    public d(Deferred deferred) {
        this.f13929a = deferred;
        deferred.a(new Deferred.DeferredHandler() { // from class: n3.a
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            public final void a(Provider provider) {
                d.g(d.this, provider);
            }
        });
    }

    public static /* synthetic */ void g(d dVar, Provider provider) {
        dVar.getClass();
        e.f().b("Crashlytics native component now available.");
        dVar.f13930b.set((CrashlyticsNativeComponent) provider.get());
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void a(final String str) {
        this.f13929a.a(new Deferred.DeferredHandler() { // from class: n3.b
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            public final void a(Provider provider) {
                ((CrashlyticsNativeComponent) provider.get()).a(str);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void b(final String str, final String str2, final long j6, final f fVar) {
        e.f().i("Deferring native open session: " + str);
        this.f13929a.a(new Deferred.DeferredHandler() { // from class: n3.c
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            public final void a(Provider provider) {
                ((CrashlyticsNativeComponent) provider.get()).b(str, str2, j6, fVar);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public NativeSessionFileProvider c(String str) {
        CrashlyticsNativeComponent crashlyticsNativeComponent = (CrashlyticsNativeComponent) this.f13930b.get();
        if (crashlyticsNativeComponent == null) {
            return f13928c;
        }
        return crashlyticsNativeComponent.c(str);
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean d(String str) {
        CrashlyticsNativeComponent crashlyticsNativeComponent = (CrashlyticsNativeComponent) this.f13930b.get();
        if (crashlyticsNativeComponent != null && crashlyticsNativeComponent.d(str)) {
            return true;
        }
        return false;
    }
}
