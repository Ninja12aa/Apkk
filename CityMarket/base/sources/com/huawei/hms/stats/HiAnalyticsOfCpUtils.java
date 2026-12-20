package com.huawei.hms.stats;

import android.content.Context;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class HiAnalyticsOfCpUtils {
    public static void onEvent(Context context, int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        if (analyticsInstance != null) {
            analyticsInstance.onEvent(i10, str, linkedHashMap);
        }
    }

    public static void onEvent(Context context, String str, String str2) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        if (analyticsInstance != null) {
            analyticsInstance.onEvent(context, str, str2);
        }
    }

    public static void onReport(Context context, int i10) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        if (analyticsInstance != null) {
            analyticsInstance.onReport(i10);
        }
    }

    public static void onStreamEvent(Context context, int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        if (analyticsInstance != null) {
            analyticsInstance.onStreamEvent(i10, str, linkedHashMap);
        }
    }
}
