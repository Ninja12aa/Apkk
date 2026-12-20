package com.appsflyer.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1oSDK {

    @Nullable
    public final String AFAdRevenueData;
    public final long getCurrencyIso4217Code;

    @Nullable
    public final String getMonetizationNetwork;
    public final long getRevenue;

    public AFi1oSDK(long j10, long j11, @Nullable String str, @Nullable String str2) {
        this.getRevenue = j10;
        this.getCurrencyIso4217Code = j11;
        this.AFAdRevenueData = str;
        this.getMonetizationNetwork = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFi1oSDK)) {
            return false;
        }
        AFi1oSDK aFi1oSDK = (AFi1oSDK) obj;
        return this.getRevenue == aFi1oSDK.getRevenue && this.getCurrencyIso4217Code == aFi1oSDK.getCurrencyIso4217Code && Intrinsics.a(this.AFAdRevenueData, aFi1oSDK.AFAdRevenueData) && Intrinsics.a(this.getMonetizationNetwork, aFi1oSDK.getMonetizationNetwork);
    }

    public final int hashCode() {
        int iH = B.l.h(this.getCurrencyIso4217Code, Long.hashCode(this.getRevenue) * 31, 31);
        String str = this.AFAdRevenueData;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.getMonetizationNetwork;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        long j10 = this.getRevenue;
        long j11 = this.getCurrencyIso4217Code;
        String str = this.AFAdRevenueData;
        String str2 = this.getMonetizationNetwork;
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "PlayIntegrityApiData(piaTimestamp=", ", ttrMillis=");
        sbM.append(j11);
        sbM.append(", piaToken=");
        sbM.append(str);
        return Dc.a.m(sbM, ", errorCode=", str2, ")");
    }
}
