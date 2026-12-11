package com.google.firebase.perf.v1;

import com.google.protobuf.AbstractC1236k;
import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;
import java.util.List;

/* loaded from: classes.dex */
public interface GaugeMetricOrBuilder extends InterfaceC1247p0 {
    AndroidMemoryReading getAndroidMemoryReadings(int i5);

    int getAndroidMemoryReadingsCount();

    List<AndroidMemoryReading> getAndroidMemoryReadingsList();

    CpuMetricReading getCpuMetricReadings(int i5);

    int getCpuMetricReadingsCount();

    List<CpuMetricReading> getCpuMetricReadingsList();

    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    GaugeMetadata getGaugeMetadata();

    String getSessionId();

    AbstractC1236k getSessionIdBytes();

    boolean hasGaugeMetadata();

    boolean hasSessionId();

    /* synthetic */ boolean isInitialized();
}
