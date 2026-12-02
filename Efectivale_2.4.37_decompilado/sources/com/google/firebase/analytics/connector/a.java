package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.internal.d;
import com.google.firebase.analytics.connector.internal.f;
import com.google.firebase.analytics.connector.internal.zza;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements AnalyticsConnector {

    /* renamed from: c, reason: collision with root package name */
    private static volatile AnalyticsConnector f10268c;

    /* renamed from: a, reason: collision with root package name */
    final AppMeasurementSdk f10269a;

    /* renamed from: b, reason: collision with root package name */
    final Map f10270b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.firebase.analytics.connector.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0098a implements AnalyticsConnector.AnalyticsConnectorHandle {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10271a;

        C0098a(String str) {
            this.f10271a = str;
        }
    }

    a(AppMeasurementSdk appMeasurementSdk) {
        e.m(appMeasurementSdk);
        this.f10269a = appMeasurementSdk;
        this.f10270b = new ConcurrentHashMap();
    }

    public static AnalyticsConnector d(FirebaseApp firebaseApp, Context context, Subscriber subscriber) {
        e.m(firebaseApp);
        e.m(context);
        e.m(subscriber);
        e.m(context.getApplicationContext());
        if (f10268c == null) {
            synchronized (a.class) {
                try {
                    if (f10268c == null) {
                        Bundle bundle = new Bundle(1);
                        if (firebaseApp.t()) {
                            subscriber.b(k3.a.class, new Executor() { // from class: l3.a
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new EventHandler() { // from class: com.google.firebase.analytics.connector.b
                                @Override // com.google.firebase.events.EventHandler
                                public final void a(a4.a aVar) {
                                    a.e(aVar);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", firebaseApp.s());
                        }
                        f10268c = new a(zzee.zzg(context, null, null, null, bundle).zzd());
                    }
                } finally {
                }
            }
        }
        return f10268c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void e(a4.a aVar) {
        throw null;
    }

    private final boolean f(String str) {
        if (!str.isEmpty() && this.f10270b.containsKey(str) && this.f10270b.get(str) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || !com.google.firebase.analytics.connector.internal.b.d(str2, bundle) || !com.google.firebase.analytics.connector.internal.b.c(str, str2, bundle)) {
            return;
        }
        com.google.firebase.analytics.connector.internal.b.b(str, str2, bundle);
        this.f10269a.a(str, str2, bundle);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void b(String str, String str2, Object obj) {
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || !com.google.firebase.analytics.connector.internal.b.g(str, str2)) {
            return;
        }
        this.f10269a.c(str, str2, obj);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public AnalyticsConnector.AnalyticsConnectorHandle c(String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        zza fVar;
        e.m(analyticsConnectorListener);
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || f(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f10269a;
        if ("fiam".equals(str)) {
            fVar = new d(appMeasurementSdk, analyticsConnectorListener);
        } else if (!"crash".equals(str) && !"clx".equals(str)) {
            fVar = null;
        } else {
            fVar = new f(appMeasurementSdk, analyticsConnectorListener);
        }
        if (fVar == null) {
            return null;
        }
        this.f10270b.put(str, fVar);
        return new C0098a(str);
    }
}
