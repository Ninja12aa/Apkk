package com.huawei.hms.support.api.location.common;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.List;

/* loaded from: classes5.dex */
public class PermissionUtil {
    private static final String TAG = "PermissionUtil";

    public static boolean canAccessMockLocation(String str, Context context) {
        String str2;
        try {
            Object systemService = context.getSystemService("appops");
            if (systemService instanceof AppOpsManager) {
                return ((AppOpsManager) systemService).noteOp("android:mock_location", Process.myUid(), str) == 0;
            }
            HMSLog.i(TAG, "canCallerAccessMockLocation ,no AppOpsManager ");
            return false;
        } catch (SecurityException unused) {
            str2 = "canCallerAccessMockLocation ,SecurityException ";
            HMSLog.i(TAG, str2);
            return false;
        } catch (Exception unused2) {
            str2 = "canCallerAccessMockLocation ,Exception ";
            HMSLog.i(TAG, str2);
            return false;
        }
    }

    private static boolean checkSelfPermission(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        }
        HMSLog.i(TAG, "permission is null");
        return false;
    }

    public static boolean isAppIsInBackground(Context context) {
        String str;
        if (context == null) {
            str = "context is null";
        } else {
            Object systemService = context.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    boolean z = true;
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (isImportanceForeground(runningAppProcessInfo.importance)) {
                            String[] strArr = runningAppProcessInfo.pkgList;
                            int length = strArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                if (strArr[i].equals(context.getPackageName())) {
                                    z = false;
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                    return z;
                }
                str = "runningProcesses is null";
            } else {
                str = "managerResult is not a instance of ActivityManager";
            }
        }
        HMSLog.e(TAG, str);
        return false;
    }

    public static boolean isGeofencePermissionAvailable(Context context) {
        if (!checkSelfPermission(context, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            return false;
        }
        if (Build.VERSION.SDK_INT <= 28) {
            return true;
        }
        return checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    private static boolean isImportanceForeground(int i) {
        return Build.VERSION.SDK_INT > 23 ? i <= 125 : i <= 100;
    }

    public static boolean isLocationPermissionAvailable(Context context) {
        String str;
        if (!checkSelfPermission(context, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) && !checkSelfPermission(context, LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING)) {
            str = "checkSelfPermission is false";
        } else {
            if (Build.VERSION.SDK_INT <= 28 || !isAppIsInBackground(context) || checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                return true;
            }
            str = "App is in background , but BackgroundPermission is false";
        }
        HMSLog.i(TAG, str);
        return false;
    }

    public static boolean isPermissionAvailable(Context context, String str) {
        return checkSelfPermission(context, str);
    }
}
