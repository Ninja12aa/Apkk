package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.view.Display;
import android.view.WindowManager;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes3.dex */
class o0 {
    o0() {
    }

    protected ApplicationInfo a() {
        return g4.c().b().getApplicationInfo();
    }

    protected Calendar b() {
        return Calendar.getInstance();
    }

    protected ConnectivityManager c() {
        return (ConnectivityManager) g4.c().b().getSystemService("connectivity");
    }

    protected StatFs d() {
        return new StatFs(Environment.getDataDirectory().getPath());
    }

    protected Point e() {
        Display defaultDisplay;
        Point point = new Point();
        WindowManager windowManager = (WindowManager) g4.c().b().getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getSize(point);
        }
        return point;
    }

    protected Locale f() {
        return Locale.getDefault();
    }

    protected ActivityManager.MemoryInfo g() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) g4.c().b().getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        return memoryInfo;
    }

    protected PackageManager h() {
        return g4.c().b().getPackageManager();
    }

    protected c7 i() {
        return c7.b();
    }

    protected TelephonyManager j() {
        return (TelephonyManager) g4.c().b().getSystemService("phone");
    }
}
