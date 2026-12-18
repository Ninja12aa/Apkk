package com.dynatrace.android.internal.api;

import android.app.Application;
import android.content.Context;

/* loaded from: classes.dex */
public class ProcessAnalyzer {
    public static boolean isInternalProcess() {
        String processNameOrNull = getProcessNameOrNull();
        return processNameOrNull != null && processNameOrNull.contains(":dynatrace_replay_service");
    }

    public static boolean isMainProcess(Context context) {
        String processNameOrNull = getProcessNameOrNull();
        if (processNameOrNull == null) {
            return true;
        }
        return processNameOrNull.equals(context.getApplicationInfo().processName);
    }

    static String getProcessNameOrNull() {
        return Application.getProcessName();
    }
}
