package com.usdk.android;

import android.app.ActivityManager;
import android.content.Context;
import com.google.gson.Gson;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26127a = UsdkThreeDS2ServiceImpl.class.getCanonicalName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Gson f26128b = new Gson();

    public static boolean a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }
}
