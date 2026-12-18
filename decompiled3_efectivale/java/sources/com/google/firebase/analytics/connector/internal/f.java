package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
