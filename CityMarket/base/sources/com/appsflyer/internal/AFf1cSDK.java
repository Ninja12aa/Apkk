package com.appsflyer.internal;

import E.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1cSDK {

    @NotNull
    final String AFAdRevenueData;
    final int getCurrencyIso4217Code;
    final int getMediationNetwork;
    final int getMonetizationNetwork;
    final int getRevenue;

    public AFf1cSDK(int i10, int i11, int i12, int i13, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.getRevenue = i10;
        this.getMediationNetwork = i11;
        this.getCurrencyIso4217Code = i12;
        this.getMonetizationNetwork = i13;
        this.AFAdRevenueData = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFf1cSDK)) {
            return false;
        }
        AFf1cSDK aFf1cSDK = (AFf1cSDK) obj;
        return this.getRevenue == aFf1cSDK.getRevenue && this.getMediationNetwork == aFf1cSDK.getMediationNetwork && this.getCurrencyIso4217Code == aFf1cSDK.getCurrencyIso4217Code && this.getMonetizationNetwork == aFf1cSDK.getMonetizationNetwork && Intrinsics.a(this.AFAdRevenueData, aFf1cSDK.AFAdRevenueData);
    }

    public final int hashCode() {
        return this.AFAdRevenueData.hashCode() + p183l7.h.e(this.getMonetizationNetwork, p183l7.h.e(this.getCurrencyIso4217Code, p183l7.h.e(this.getMediationNetwork, Integer.hashCode(this.getRevenue) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        int i10 = this.getRevenue;
        int i11 = this.getMediationNetwork;
        int i12 = this.getCurrencyIso4217Code;
        int i13 = this.getMonetizationNetwork;
        String str = this.AFAdRevenueData;
        StringBuilder sbL = z.l("CmpTcfData(policyVersion=", i10, ", gdprApplies=", ", cmpSdkId=", i11);
        sbL.append(i12);
        sbL.append(", cmpSdkVersion=");
        sbL.append(i13);
        sbL.append(", tcString=");
        return p246p8.a.h(str, ")", sbL);
    }
}
