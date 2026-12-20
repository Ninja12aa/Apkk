package com.appsflyer.internal;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1fSDK extends AFg1gSDK {

    @NotNull
    private final AFd1zSDK AFAdRevenueData;

    public AFg1fSDK(@NotNull AFd1zSDK aFd1zSDK) {
        Intrinsics.checkNotNullParameter(aFd1zSDK, "");
        this.AFAdRevenueData = aFd1zSDK;
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void e(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, @NotNull Throwable th, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (z12) {
            if (StringsKt.G(str)) {
                str = "missing label";
            }
            this.AFAdRevenueData.afLogForce().AFAdRevenueData(th, withTag$SDK_prodRelease(str, aFg1cSDK));
        }
    }
}
