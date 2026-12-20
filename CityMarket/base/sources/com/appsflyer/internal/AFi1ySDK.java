package com.appsflyer.internal;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1ySDK {

    @NonNull
    public final String AFAdRevenueData;
    public final String areAllFieldsValid;
    public final Throwable component1;
    public final AFi1uSDK component3;
    public final int getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final long getMonetizationNetwork;
    public final String getRevenue;

    public AFi1ySDK(String str, @NonNull String str2, long j10, long j11, int i10, AFi1uSDK aFi1uSDK, String str3, Throwable th) {
        this.getRevenue = str;
        this.AFAdRevenueData = str2;
        this.getMonetizationNetwork = j10;
        this.getMediationNetwork = j11;
        this.getCurrencyIso4217Code = i10;
        this.component3 = aFi1uSDK;
        this.areAllFieldsValid = str3;
        this.component1 = th;
    }
}
