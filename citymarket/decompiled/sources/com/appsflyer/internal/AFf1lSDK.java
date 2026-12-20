package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public final class AFf1lSDK {
    public static final Object AFInAppEventParameterName = new Object();
    public static int AFInAppEventType;
    public static int AFKeystoreWrapper;
    public static int values;

    public static int AFInAppEventParameterName(int i10) {
        AFf1vSDK aFf1vSDK = AFf1vSDK.AFInAppEventParameterName;
        int i11 = i10 >>> 24;
        int i12 = (i10 >>> 16) & j3.f23711c;
        int i13 = (i10 >>> 8) & j3.f23711c;
        int i14 = i10 & j3.f23711c;
        int[][] iArr = aFf1vSDK.valueOf;
        return ((iArr[0][i11] + iArr[1][i12]) ^ iArr[2][i13]) + iArr[3][i14];
    }

    public static void values(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }
}
