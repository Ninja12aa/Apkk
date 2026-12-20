package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1jSDK {
    public int getCurrencyIso4217Code;
    public int getMediationNetwork;
    public int getRevenue;

    public static void getCurrencyIso4217Code(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }

    public static int getRevenue(int i10) {
        AFk1rSDK aFk1rSDK = AFk1rSDK.getRevenue;
        int i11 = (i10 >>> 24) & C2606t1.f25309c;
        int i12 = (i10 >>> 16) & C2606t1.f25309c;
        int i13 = (i10 >>> 8) & C2606t1.f25309c;
        int i14 = i10 & C2606t1.f25309c;
        int[][] iArr = aFk1rSDK.getCurrencyIso4217Code;
        return ((iArr[0][i11] + iArr[1][i12]) ^ iArr[2][i13]) + iArr[3][i14];
    }
}
