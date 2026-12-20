package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.sql.Timestamp;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ResolutionFlagUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ResolutionFlagUtil f23067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f23068b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f23069c = new Object();

    private ResolutionFlagUtil() {
    }

    public static void a() {
        long time = new Timestamp(System.currentTimeMillis()).getTime() - 10800000;
        ConcurrentHashMap concurrentHashMap = f23068b;
        for (String str : concurrentHashMap.keySet()) {
            Long l9 = (Long) concurrentHashMap.get(str);
            if (l9 == null || l9.longValue() == 0) {
                concurrentHashMap.remove(str);
                HMSLog.i("ResolutionFlagUtil", "remove resolution flag because the data in this pair was abnormal: " + str);
            } else if (time >= l9.longValue()) {
                concurrentHashMap.remove(str);
                HMSLog.i("ResolutionFlagUtil", "remove resolution flag because aging time: " + str);
            }
        }
    }

    public static ResolutionFlagUtil getInstance() {
        if (f23067a != null) {
            return f23067a;
        }
        synchronized (f23069c) {
            try {
                if (f23067a == null) {
                    f23067a = new ResolutionFlagUtil();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23067a;
    }

    public long getResolutionFlag(String str) {
        if (str == null) {
            HMSLog.e("ResolutionFlagUtil", "transactionId is null");
            return 0L;
        }
        ConcurrentHashMap concurrentHashMap = f23068b;
        if (concurrentHashMap.get(str) != null) {
            return ((Long) concurrentHashMap.get(str)).longValue();
        }
        return 0L;
    }

    public void removeResolutionFlag(String str) {
        if (str == null) {
            HMSLog.e("ResolutionFlagUtil", "transactionId is null");
        } else {
            f23068b.remove(str);
            HMSLog.i("ResolutionFlagUtil", "remove resolution flag");
        }
    }

    public void saveResolutionFlag(String str, long j10) {
        if (TextUtils.isEmpty(str) || j10 == 0) {
            HMSLog.e("ResolutionFlagUtil", "saveResolutionFlag error, transactionId: " + str + ", timestamp: " + j10);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f23068b;
        synchronized (concurrentHashMap) {
            a();
            concurrentHashMap.put(str, Long.valueOf(j10));
            HMSLog.i("ResolutionFlagUtil", "save resolution flag");
        }
    }
}
