package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public final class AFf1wSDK {
    private static int AFInAppEventParameterName(int i10, int[][] iArr) {
        return ((iArr[0][i10 >>> 24] + iArr[1][(i10 >>> 16) & j3.f23711c]) ^ iArr[2][(i10 >>> 8) & j3.f23711c]) + iArr[3][i10 & j3.f23711c];
    }

    public static void AFInAppEventType(int i10, int i11, boolean z10, int i12, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z10) {
            valueOf(iArr);
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i10 ^ iArr[i13];
            int AFInAppEventParameterName = i11 ^ AFInAppEventParameterName(i14, iArr2);
            i13++;
            i11 = i14;
            i10 = AFInAppEventParameterName;
        }
        int i15 = i10 ^ iArr[iArr.length - 2];
        int i16 = i11 ^ iArr[iArr.length - 1];
        if (!z10) {
            valueOf(iArr);
        }
        iArr3[0] = i16;
        iArr3[1] = i15;
    }

    private static void valueOf(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }
}
