package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes3.dex */
public class HianalyticsExist {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f22923a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22924b;

    public static boolean isHianalyticsExist() {
        synchronized (f22923a) {
            if (!f22924b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f22924b = true;
                HMSLog.i("HianalyticsExist", "hianalytics exist: false");
            }
        }
        return false;
    }
}
