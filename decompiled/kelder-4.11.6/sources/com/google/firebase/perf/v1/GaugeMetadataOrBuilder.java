package com.google.firebase.perf.v1;

import com.google.protobuf.AbstractC1236k;
import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;

/* loaded from: classes.dex */
public interface GaugeMetadataOrBuilder extends InterfaceC1247p0 {
    int getCpuClockRateKhz();

    int getCpuProcessorCount();

    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    int getDeviceRamSizeKb();

    int getMaxAppJavaHeapMemoryKb();

    int getMaxEncouragedAppJavaHeapMemoryKb();

    @Deprecated
    String getProcessName();

    @Deprecated
    AbstractC1236k getProcessNameBytes();

    boolean hasCpuClockRateKhz();

    boolean hasCpuProcessorCount();

    boolean hasDeviceRamSizeKb();

    boolean hasMaxAppJavaHeapMemoryKb();

    boolean hasMaxEncouragedAppJavaHeapMemoryKb();

    @Deprecated
    boolean hasProcessName();

    /* synthetic */ boolean isInitialized();
}
