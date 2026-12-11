package com.google.firebase.perf.v1;

import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;

/* loaded from: classes.dex */
public interface PerfMetricOrBuilder extends InterfaceC1247p0 {
    ApplicationInfo getApplicationInfo();

    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    GaugeMetric getGaugeMetric();

    NetworkRequestMetric getNetworkRequestMetric();

    TraceMetric getTraceMetric();

    TransportInfo getTransportInfo();

    boolean hasApplicationInfo();

    boolean hasGaugeMetric();

    boolean hasNetworkRequestMetric();

    boolean hasTraceMetric();

    boolean hasTransportInfo();

    /* synthetic */ boolean isInitialized();
}
