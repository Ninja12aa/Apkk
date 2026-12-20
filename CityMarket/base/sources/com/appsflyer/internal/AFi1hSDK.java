package com.appsflyer.internal;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1hSDK {
    public static final boolean getMediationNetwork(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFf1jSDK aFf1jSDK) {
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFf1jSDK, "");
        return aFc1pSDK.AFAdRevenueData.getMonetizationNetwork("appsFlyerCount", 0) == 0 && !aFf1jSDK.getMediationNetwork();
    }

    public static final boolean getMonetizationNetwork(@Nullable Context context) {
        return AFj1gSDK.AFAdRevenueData(context) && AFj1gSDK.getMonetizationNetwork(context);
    }

    public static final boolean getRevenue(@Nullable Context context) {
        return AFj1gSDK.getMonetizationNetwork(context);
    }
}
