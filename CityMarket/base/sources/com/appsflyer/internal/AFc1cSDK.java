package com.appsflyer.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AFc1cSDK {
    void AFAdRevenueData(int i10, int i11);

    boolean AFAdRevenueData();

    @NotNull
    List<AFc1bSDK> getMediationNetwork();

    boolean getMediationNetwork(@NotNull String... strArr);

    int getMonetizationNetwork();

    @Nullable
    String getRevenue(@NotNull Throwable th, @NotNull String str);
}
