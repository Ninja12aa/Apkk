package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.view.Display;
import android.view.WindowManager;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class N {
    public ApplicationInfo a() {
        return S1.c().b().getApplicationInfo();
    }

    public Calendar b() {
        return Calendar.getInstance();
    }

    public ConnectivityManager c() {
        return (ConnectivityManager) S1.c().b().getSystemService("connectivity");
    }

    public StatFs d() {
        return new StatFs(Environment.getDataDirectory().getPath());
    }

    public Point e() {
        Point point = new Point();
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowManager windowManager = (WindowManager) S1.c().d().getSystemService("window");
                if (windowManager != null) {
                    Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                    return new Point(bounds.width(), bounds.height());
                }
            } else {
                Display displayF = f();
                if (displayF != null) {
                    displayF.getSize(point);
                }
            }
            return point;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return point;
        }
    }

    public Display f() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                if (S1.c().b().getSystemService("window") != null) {
                    return ((WindowManager) S1.c().b().getSystemService("window")).getDefaultDisplay();
                }
                return null;
            }
            if (S1.c() == null || S1.c().d() == null || S1.c().d().getDisplay() == null) {
                return null;
            }
            return S1.c().d().getDisplay();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public Locale g() {
        return Locale.getDefault();
    }

    public ActivityManager.MemoryInfo h() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) S1.c().b().getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        return memoryInfo;
    }

    public PackageManager i() {
        return S1.c().b().getPackageManager();
    }

    public C2638z3 j() {
        return C2638z3.b();
    }

    public TelephonyManager k() {
        return (TelephonyManager) S1.c().b().getSystemService("phone");
    }
}
