package com.google.firebase.perf.v1;

import com.google.firebase.perf.v1.NetworkConnectionInfo;
import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;

/* loaded from: classes.dex */
public interface NetworkConnectionInfoOrBuilder extends InterfaceC1247p0 {
    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    NetworkConnectionInfo.MobileSubtype getMobileSubtype();

    NetworkConnectionInfo.NetworkType getNetworkType();

    boolean hasMobileSubtype();

    boolean hasNetworkType();

    /* synthetic */ boolean isInitialized();
}
