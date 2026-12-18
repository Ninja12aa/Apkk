package com.dynatrace.android.agent.metrics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.SdkVersionProvider;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class AppVersionTracker {
    private static final String LOGTAG = Global.LOG_PREFIX + "AppVersionTracker";
    private final Context context;
    private final SdkVersionProvider sdkVersionProvider;

    public AppVersionTracker(Context context, SdkVersionProvider sdkVersionProvider) {
        this.context = context;
        this.sdkVersionProvider = sdkVersionProvider;
    }

    public AppVersion determineAppVersion() {
        PackageInfo packageInfo;
        long j;
        PackageManager.PackageInfoFlags of;
        try {
            if (this.sdkVersionProvider.sdkVersion() >= 33) {
                PackageManager packageManager = this.context.getPackageManager();
                String packageName = this.context.getPackageName();
                of = PackageManager.PackageInfoFlags.of(0L);
                packageInfo = packageManager.getPackageInfo(packageName, of);
            } else {
                packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
            }
            if (packageInfo == null) {
                return null;
            }
            if (this.sdkVersionProvider.sdkVersion() >= 28) {
                j = packageInfo.getLongVersionCode();
            } else {
                j = packageInfo.versionCode;
            }
            return new AppVersion(j, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Failed to determine app version from PackageInfo", e);
            }
            return null;
        }
    }
}
