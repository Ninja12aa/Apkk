package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10465a;

    /* renamed from: b, reason: collision with root package name */
    private final FirebaseApp f10466b;

    /* renamed from: c, reason: collision with root package name */
    private final p f10467c;

    /* renamed from: d, reason: collision with root package name */
    private final long f10468d = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    private m f10469e;

    /* renamed from: f, reason: collision with root package name */
    private m f10470f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10471g;

    /* renamed from: h, reason: collision with root package name */
    private j f10472h;

    /* renamed from: i, reason: collision with root package name */
    private final t f10473i;

    /* renamed from: j, reason: collision with root package name */
    public final BreadcrumbSource f10474j;

    /* renamed from: k, reason: collision with root package name */
    private final AnalyticsEventLogger f10475k;

    /* renamed from: l, reason: collision with root package name */
    private final ExecutorService f10476l;

    /* renamed from: m, reason: collision with root package name */
    private final h f10477m;

    /* renamed from: n, reason: collision with root package name */
    private final CrashlyticsNativeComponent f10478n;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ SettingsDataProvider f10479b;

        a(SettingsDataProvider settingsDataProvider) {
            this.f10479b = settingsDataProvider;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.c call() {
            return l.this.f(this.f10479b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ SettingsDataProvider f10481b;

        b(SettingsDataProvider settingsDataProvider) {
            this.f10481b = settingsDataProvider;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f(this.f10481b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Callable {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            try {
                boolean d6 = l.this.f10469e.d();
                if (!d6) {
                    n3.e.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(d6);
            } catch (Exception e6) {
                n3.e.f().e("Problem encountered deleting Crashlytics initialization marker.", e6);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements Callable {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(l.this.f10472h.r());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class e implements LogFileManager.DirectoryProvider {

        /* renamed from: a, reason: collision with root package name */
        private final FileStore f10485a;

        public e(FileStore fileStore) {
            this.f10485a = fileStore;
        }

        @Override // com.google.firebase.crashlytics.internal.log.LogFileManager.DirectoryProvider
        public File a() {
            File file = new File(this.f10485a.b(), "log-files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    public l(FirebaseApp firebaseApp, t tVar, CrashlyticsNativeComponent crashlyticsNativeComponent, p pVar, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger, ExecutorService executorService) {
        this.f10466b = firebaseApp;
        this.f10467c = pVar;
        this.f10465a = firebaseApp.j();
        this.f10473i = tVar;
        this.f10478n = crashlyticsNativeComponent;
        this.f10474j = breadcrumbSource;
        this.f10475k = analyticsEventLogger;
        this.f10476l = executorService;
        this.f10477m = new h(executorService);
    }

    private void d() {
        try {
            this.f10471g = Boolean.TRUE.equals((Boolean) e0.b(this.f10477m.g(new d())));
        } catch (Exception unused) {
            this.f10471g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.c f(SettingsDataProvider settingsDataProvider) {
        m();
        try {
            this.f10474j.a(new BreadcrumbHandler() { // from class: com.google.firebase.crashlytics.internal.common.k
                @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler
                public final void a(String str) {
                    l.this.k(str);
                }
            });
            if (!settingsDataProvider.b().a().f15269a) {
                n3.e.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return com.google.android.gms.tasks.f.d(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.f10472h.z(settingsDataProvider)) {
                n3.e.f().k("Previous sessions could not be finalized.");
            }
            return this.f10472h.Q(settingsDataProvider.a());
        } catch (Exception e6) {
            n3.e.f().e("Crashlytics encountered a problem during asynchronous initialization.", e6);
            return com.google.android.gms.tasks.f.d(e6);
        } finally {
            l();
        }
    }

    private void h(SettingsDataProvider settingsDataProvider) {
        Future<?> submit = this.f10476l.submit(new b(settingsDataProvider));
        n3.e.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e6) {
            n3.e.f().e("Crashlytics was interrupted during initialization.", e6);
        } catch (ExecutionException e7) {
            n3.e.f().e("Crashlytics encountered a problem during initialization.", e7);
        } catch (TimeoutException e8) {
            n3.e.f().e("Crashlytics timed out during initialization.", e8);
        }
    }

    public static String i() {
        return "18.2.1";
    }

    static boolean j(String str, boolean z6) {
        if (!z6) {
            n3.e.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    boolean e() {
        return this.f10469e.c();
    }

    public com.google.android.gms.tasks.c g(SettingsDataProvider settingsDataProvider) {
        return e0.c(this.f10476l, new a(settingsDataProvider));
    }

    public void k(String str) {
        this.f10472h.T(System.currentTimeMillis() - this.f10468d, str);
    }

    void l() {
        this.f10477m.g(new c());
    }

    void m() {
        this.f10477m.b();
        this.f10469e.a();
        n3.e.f().i("Initialization marker file was created.");
    }

    public boolean n(com.google.firebase.crashlytics.internal.common.a aVar, SettingsDataProvider settingsDataProvider) {
        if (j(aVar.f10372b, g.k(this.f10465a, "com.crashlytics.RequireBuildId", true))) {
            try {
                s3.h hVar = new s3.h(this.f10465a);
                this.f10470f = new m("crash_marker", hVar);
                this.f10469e = new m("initialization_marker", hVar);
                c0 c0Var = new c0();
                e eVar = new e(hVar);
                LogFileManager logFileManager = new LogFileManager(this.f10465a, eVar);
                this.f10472h = new j(this.f10465a, this.f10477m, this.f10473i, this.f10467c, hVar, this.f10470f, aVar, c0Var, logFileManager, eVar, a0.g(this.f10465a, this.f10473i, hVar, aVar, logFileManager, c0Var, new w3.a(1024, new w3.c(10)), settingsDataProvider), this.f10478n, this.f10475k);
                boolean e6 = e();
                d();
                this.f10472h.w(Thread.getDefaultUncaughtExceptionHandler(), settingsDataProvider);
                if (e6 && g.c(this.f10465a)) {
                    n3.e.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
                    h(settingsDataProvider);
                    return false;
                }
                n3.e.f().b("Successfully configured exception handler.");
                return true;
            } catch (Exception e7) {
                n3.e.f().e("Crashlytics was not started due to an exception during initialization", e7);
                this.f10472h = null;
                return false;
            }
        }
        throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
    }
}
