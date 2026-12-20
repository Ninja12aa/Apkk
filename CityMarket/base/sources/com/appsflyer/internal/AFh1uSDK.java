package com.appsflyer.internal;

import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public interface AFh1uSDK {
    void AFAdRevenueData();

    void AFAdRevenueData(@NotNull AFf1uSDK aFf1uSDK, @NotNull Function0<Unit> function0);

    void getCurrencyIso4217Code(@NotNull AFh1qSDK aFh1qSDK);

    boolean getCurrencyIso4217Code();

    void getMonetizationNetwork(@NotNull AFh1qSDK aFh1qSDK);

    void getRevenue(@NotNull AFh1qSDK aFh1qSDK);

    boolean getRevenue();

    void u_(@NotNull Intent intent, @NotNull AFa1mSDK aFa1mSDK);
}
