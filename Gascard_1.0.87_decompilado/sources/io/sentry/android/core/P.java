package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f.C0927a;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a */
    public static final C0927a f8961a = new C0927a(new f3.p(22));

    /* renamed from: b */
    public static final C0927a f8962b = new C0927a(new f3.p(23));

    /* renamed from: c */
    public static final C0927a f8963c = new C0927a(new f3.p(24));

    /* renamed from: d */
    public static final C0927a f8964d = new C0927a(new f3.p(25));

    /* renamed from: e */
    public static final C0927a f8965e = new C0927a(new f3.p(26));

    public static /* synthetic */ ApplicationInfo a(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ PackageInfo b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.E(SentryLevel.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    public static ActivityManager.MemoryInfo d(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.r(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.E(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    public static PackageInfo e(Context context, ILogger iLogger, Q q6) {
        try {
            q6.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(RecognitionOptions.AZTEC));
            }
            return context.getPackageManager().getPackageInfo(context.getPackageName(), RecognitionOptions.AZTEC);
        } catch (Throwable th) {
            iLogger.E(SentryLevel.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    public static PackageInfo f(Context context, Q q6) {
        q6.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            return (PackageInfo) f8961a.a(context);
        }
        return (PackageInfo) f8962b.a(context);
    }

    public static String g(PackageInfo packageInfo, Q q6) {
        q6.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            return Long.toString(packageInfo.getLongVersionCode());
        }
        return Integer.toString(packageInfo.versionCode);
    }

    public static boolean h() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance != 100) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent i(Context context, Q q6, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        q6.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            return context.registerReceiver(broadcastReceiver, intentFilter, null, handler, 4);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, null, handler);
    }

    public static void j(PackageInfo packageInfo, Q q6, V v6, io.sentry.protocol.a aVar) {
        String str;
        aVar.f10049H = packageInfo.packageName;
        aVar.f10054Y = packageInfo.versionName;
        aVar.f10055Z = g(packageInfo, q6);
        HashMap hashMap = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i6 = 0; i6 < strArr.length; i6++) {
                String str2 = strArr[i6];
                String substring = str2.substring(str2.lastIndexOf(46) + 1);
                if ((iArr[i6] & 2) == 2) {
                    str = "granted";
                } else {
                    str = "not_granted";
                }
                hashMap.put(substring, str);
            }
        }
        aVar.f10056a0 = hashMap;
        if (v6 != null) {
            try {
                R4.s sVar = v6.f9020f;
                if (sVar != null) {
                    aVar.f10060e0 = Boolean.valueOf(sVar.f3989a);
                    String[] strArr2 = (String[]) sVar.f3990b;
                    if (strArr2 != null) {
                        aVar.f10061f0 = Arrays.asList(strArr2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
