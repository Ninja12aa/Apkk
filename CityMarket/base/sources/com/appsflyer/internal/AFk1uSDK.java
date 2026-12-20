package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1uSDK {
    private static void AFAdRevenueData(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }

    private static int getMediationNetwork(int i10, int[][] iArr) {
        return ((iArr[0][i10 >>> 24] + iArr[1][(i10 >>> 16) & C2606t1.f25309c]) ^ iArr[2][(i10 >>> 8) & C2606t1.f25309c]) + iArr[3][i10 & C2606t1.f25309c];
    }

    public static void getMediationNetwork(int i10, int i11, boolean z10, int i12, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z10) {
            AFAdRevenueData(iArr);
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i10 ^ iArr[i13];
            int mediationNetwork = i11 ^ getMediationNetwork(i14, iArr2);
            i13++;
            i11 = i14;
            i10 = mediationNetwork;
        }
        int i15 = i10 ^ iArr[iArr.length - 2];
        int i16 = i11 ^ iArr[iArr.length - 1];
        if (!z10) {
            AFAdRevenueData(iArr);
        }
        iArr3[0] = i16;
        iArr3[1] = i15;
    }
}
