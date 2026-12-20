package com.huawei.hms.support.log;

import O8.a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.AndroidException;
import com.huawei.hms.base.log.b;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
public class HMSLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f22981a = new b();

    public static void d(String str, String str2) {
        f22981a.a(3, str, str2);
    }

    public static void e(String str, long j10, String str2) {
        f22981a.a(6, str, "[" + j10 + "] " + str2);
    }

    public static void e(String str, long j10, String str2, Throwable th) {
        f22981a.b(6, str, "[" + j10 + "] " + str2, th);
    }

    public static void e(String str, String str2) {
        f22981a.a(6, str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        f22981a.b(6, str, str2, th);
    }

    public static void i(String str, String str2) {
        f22981a.a(4, str, str2);
    }

    public static void init(Context context, int i10, String str) {
        b bVar = f22981a;
        bVar.a(context, i10, str);
        StringBuilder sb2 = new StringBuilder("============================================================================\n====== ");
        PackageManager packageManager = context.getPackageManager();
        String str2 = "HMS-[unknown-version]";
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), Http2.INITIAL_MAX_FRAME_SIZE);
                str2 = "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
            } catch (AndroidException | RuntimeException unused) {
            }
        }
        sb2.append(str2);
        sb2.append("\n============================================================================");
        bVar.a(str, sb2.toString());
    }

    public static boolean isErrorEnable() {
        return f22981a.a(6);
    }

    public static boolean isInfoEnable() {
        return f22981a.a(4);
    }

    public static boolean isWarnEnable() {
        return f22981a.a(5);
    }

    public static void setExtLogger(a aVar, boolean z10) {
        if (aVar == null) {
            throw new IllegalArgumentException("extLogger is not able to be null");
        }
        com.huawei.hms.base.log.a aVar2 = new com.huawei.hms.base.log.a(aVar);
        b bVar = f22981a;
        if (z10) {
            bVar.a(aVar2);
        } else {
            bVar.a().a(aVar2);
        }
    }

    public static void w(String str, String str2) {
        f22981a.a(5, str, str2);
    }
}
