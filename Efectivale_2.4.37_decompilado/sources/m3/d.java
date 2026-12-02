package m3;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final Deferred f13684a;

    /* renamed from: b, reason: collision with root package name */
    private volatile AnalyticsEventLogger f13685b;

    /* renamed from: c, reason: collision with root package name */
    private volatile BreadcrumbSource f13686c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13687d;

    public d(Deferred deferred) {
        this(deferred, new p3.a(), new o3.d());
    }

    public static /* synthetic */ void a(d dVar, Provider provider) {
        dVar.getClass();
        n3.e.f().b("AnalyticsConnector now available.");
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) provider.get();
        o3.c cVar = new o3.c(analyticsConnector);
        e eVar = new e();
        if (g(analyticsConnector, eVar) != null) {
            n3.e.f().b("Registered Firebase Analytics listener.");
            o3.b bVar = new o3.b();
            o3.a aVar = new o3.a(cVar, 500, TimeUnit.MILLISECONDS);
            synchronized (dVar) {
                try {
                    Iterator it = dVar.f13687d.iterator();
                    while (it.hasNext()) {
                        bVar.a((BreadcrumbHandler) it.next());
                    }
                    eVar.d(bVar);
                    eVar.e(aVar);
                    dVar.f13686c = bVar;
                    dVar.f13685b = aVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        n3.e.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
    }

    public static /* synthetic */ void c(d dVar, BreadcrumbHandler breadcrumbHandler) {
        synchronized (dVar) {
            try {
                if (dVar.f13686c instanceof p3.a) {
                    dVar.f13687d.add(breadcrumbHandler);
                }
                dVar.f13686c.a(breadcrumbHandler);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f13684a.a(new Deferred.DeferredHandler() { // from class: m3.c
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            public final void a(Provider provider) {
                d.a(d.this, provider);
            }
        });
    }

    private static AnalyticsConnector.AnalyticsConnectorHandle g(AnalyticsConnector analyticsConnector, e eVar) {
        AnalyticsConnector.AnalyticsConnectorHandle c7 = analyticsConnector.c("clx", eVar);
        if (c7 == null) {
            n3.e.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            AnalyticsConnector.AnalyticsConnectorHandle c8 = analyticsConnector.c("crash", eVar);
            if (c8 != null) {
                n3.e.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
            return c8;
        }
        return c7;
    }

    public AnalyticsEventLogger d() {
        return new AnalyticsEventLogger() { // from class: m3.b
            @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
            public final void a(String str, Bundle bundle) {
                d.this.f13685b.a(str, bundle);
            }
        };
    }

    public BreadcrumbSource e() {
        return new BreadcrumbSource() { // from class: m3.a
            @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
            public final void a(BreadcrumbHandler breadcrumbHandler) {
                d.c(d.this, breadcrumbHandler);
            }
        };
    }

    public d(Deferred deferred, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger) {
        this.f13684a = deferred;
        this.f13686c = breadcrumbSource;
        this.f13687d = new ArrayList();
        this.f13685b = analyticsEventLogger;
        f();
    }
}
