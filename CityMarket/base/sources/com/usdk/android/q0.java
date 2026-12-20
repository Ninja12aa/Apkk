package com.usdk.android;

import android.os.Build;
import com.huawei.hms.android.SystemUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f26299a;

    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    static {
        boolean z10;
        String str = Build.PRODUCT;
        if (str.equals("sdk") || str.equals("google_sdk") || str.equals("sdk_x86") || str.equals("vbox86p")) {
            z10 = true;
        } else {
            String str2 = Build.MANUFACTURER;
            if (str2.equals(SystemUtils.UNKNOWN) || str2.equals("Genymotion")) {
                z10 = true;
            } else {
                String str3 = Build.BRAND;
                if (str3.equals("generic") || str3.equals("generic_x86")) {
                    z10 = true;
                } else {
                    String str4 = Build.DEVICE;
                    if (str4.equals("generic") || str4.equals("generic_x86") || str4.equals("vbox86p")) {
                        z10 = true;
                    } else {
                        String str5 = Build.MODEL;
                        if (str5.equals("sdk") || str5.equals("google_sdk") || str5.equals("Android SDK built for x86")) {
                            z10 = true;
                        } else {
                            String str6 = Build.HARDWARE;
                            if (str6.equals("goldfish") || str6.equals("vbox86")) {
                                z10 = true;
                            } else {
                                String str7 = Build.FINGERPRINT;
                                if (str7.contains("generic/sdk/generic") || str7.contains("generic_x86/sdk_x86/generic_x86") || str7.contains("generic/google_sdk/generic") || str7.contains("generic/vbox86p/vbox86p") || str7.contains("vsemu")) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                    }
                }
            }
        }
        f26299a = z10;
    }
}
