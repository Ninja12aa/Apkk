package com.google.firebase.perf.v1;

import com.google.protobuf.AbstractC1236k;
import com.google.protobuf.InterfaceC1245o0;
import com.google.protobuf.InterfaceC1247p0;

/* loaded from: classes.dex */
public interface AndroidApplicationInfoOrBuilder extends InterfaceC1247p0 {
    @Override // com.google.protobuf.InterfaceC1247p0
    /* synthetic */ InterfaceC1245o0 getDefaultInstanceForType();

    String getPackageName();

    AbstractC1236k getPackageNameBytes();

    String getSdkVersion();

    AbstractC1236k getSdkVersionBytes();

    String getVersionName();

    AbstractC1236k getVersionNameBytes();

    boolean hasPackageName();

    boolean hasSdkVersion();

    boolean hasVersionName();

    /* synthetic */ boolean isInitialized();
}
