package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements zza {

    /* renamed from: a, reason: collision with root package name */
    private final AnalyticsConnector.AnalyticsConnectorListener f10287a;

    /* renamed from: b, reason: collision with root package name */
    private final AppMeasurementSdk f10288b;

    /* renamed from: c, reason: collision with root package name */
    private final e f10289c;

    public f(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f10287a = analyticsConnectorListener;
        this.f10288b = appMeasurementSdk;
        e eVar = new e(this);
        this.f10289c = eVar;
        appMeasurementSdk.b(eVar);
    }
}
