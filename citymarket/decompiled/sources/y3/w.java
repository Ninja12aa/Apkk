package y3;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.google.firebase.messaging.Constants;
import java.util.List;

/* loaded from: classes.dex */
public final class w extends ContextWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context) {
        super(context);
        aa.k.f(context, "context");
    }

    public final ApplicationInfo a(String str, long j10) {
        ApplicationInfo applicationInfo;
        String str2;
        PackageManager.ApplicationInfoFlags of;
        aa.k.f(str, Constants.FirelogAnalytics.PARAM_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 33) {
            of = PackageManager.ApplicationInfoFlags.of(j10);
            aa.k.e(of, "of(flags)");
            applicationInfo = getPackageManager().getApplicationInfo(str, of);
            str2 = "{\n            val resolv…solveInfoFlags)\n        }";
        } else {
            applicationInfo = getPackageManager().getApplicationInfo(str, (int) j10);
            str2 = "{\n            packageMan… flags.toInt())\n        }";
        }
        aa.k.e(applicationInfo, str2);
        return applicationInfo;
    }

    public final List b(long j10) {
        List<PackageInfo> installedPackages;
        String str;
        PackageManager.PackageInfoFlags of;
        if (Build.VERSION.SDK_INT >= 33) {
            of = PackageManager.PackageInfoFlags.of(j10);
            aa.k.e(of, "of(flags)");
            installedPackages = getPackageManager().getInstalledPackages(of);
            str = "{\n            val resolv…solveInfoFlags)\n        }";
        } else {
            installedPackages = getPackageManager().getInstalledPackages((int) j10);
            str = "{\n            packageMan…(flags.toInt())\n        }";
        }
        aa.k.e(installedPackages, str);
        return installedPackages;
    }

    public final PackageInfo c(String str, long j10) {
        PackageManager.PackageInfoFlags of;
        PackageInfo packageInfo;
        aa.k.f(str, Constants.FirelogAnalytics.PARAM_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 33) {
            return getPackageManager().getPackageInfo(str, (int) j10);
        }
        of = PackageManager.PackageInfoFlags.of(j10);
        aa.k.e(of, "of(flags)");
        packageInfo = getPackageManager().getPackageInfo(str, of);
        return packageInfo;
    }

    public final List d(Intent intent, long j10) {
        List<ResolveInfo> queryIntentActivities;
        String str;
        PackageManager.ResolveInfoFlags of;
        aa.k.f(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            of = PackageManager.ResolveInfoFlags.of(j10);
            aa.k.e(of, "of(flags)");
            queryIntentActivities = getPackageManager().queryIntentActivities(intent, of);
            str = "{\n            val resolv…solveInfoFlags)\n        }";
        } else {
            queryIntentActivities = getPackageManager().queryIntentActivities(intent, (int) j10);
            str = "{\n            packageMan… flags.toInt())\n        }";
        }
        aa.k.e(queryIntentActivities, str);
        return queryIntentActivities;
    }

    public final ResolveInfo e(Intent intent, long j10) {
        PackageManager.ResolveInfoFlags of;
        ResolveInfo resolveActivity;
        aa.k.f(intent, "intent");
        if (Build.VERSION.SDK_INT < 33) {
            return getPackageManager().resolveActivity(intent, (int) j10);
        }
        of = PackageManager.ResolveInfoFlags.of(j10);
        aa.k.e(of, "of(flags)");
        resolveActivity = getPackageManager().resolveActivity(intent, of);
        return resolveActivity;
    }
}
