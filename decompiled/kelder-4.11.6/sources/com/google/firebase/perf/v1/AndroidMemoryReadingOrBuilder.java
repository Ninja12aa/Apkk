package com.google.firebase.perf.v1;

import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;

/* loaded from: classes.dex */
public interface AndroidMemoryReadingOrBuilder extends InterfaceC1247p0 {
    long getClientTimeUs();

    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    int getUsedAppJavaHeapMemoryKb();

    boolean hasClientTimeUs();

    boolean hasUsedAppJavaHeapMemoryKb();

    /* synthetic */ boolean isInitialized();
}
