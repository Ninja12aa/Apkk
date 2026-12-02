package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
