package com.appsflyer.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1vSDK {

    @NotNull
    public final String AFAdRevenueData;
    private final boolean getMediationNetwork;

    @Nullable
    public final String getMonetizationNetwork;

    @Nullable
    public final String getRevenue;

    public AFi1vSDK(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        this.AFAdRevenueData = str;
        this.getMonetizationNetwork = str2;
        this.getRevenue = str3;
        this.getMediationNetwork = z10;
    }

    public final boolean getMediationNetwork() {
        return this.getMediationNetwork;
    }
}
