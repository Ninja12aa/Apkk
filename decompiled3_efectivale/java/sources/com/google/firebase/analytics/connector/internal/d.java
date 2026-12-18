package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements zza {

    /* renamed from: a, reason: collision with root package name */
    final Set f10282a;

    /* renamed from: b, reason: collision with root package name */
    private final AnalyticsConnector.AnalyticsConnectorListener f10283b;

    /* renamed from: c, reason: collision with root package name */
    private final AppMeasurementSdk f10284c;

    /* renamed from: d, reason: collision with root package name */
    private final c f10285d;

    public d(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f10283b = analyticsConnectorListener;
        this.f10284c = appMeasurementSdk;
        c cVar = new c(this);
        this.f10285d = cVar;
        appMeasurementSdk.b(cVar);
        this.f10282a = new HashSet();
    }
}
