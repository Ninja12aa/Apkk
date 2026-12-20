package com.huawei.hms.framework.common.hianalytics;

import com.huawei.hms.framework.common.Logger;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public class InitReport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f22908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArrayList f22909b = new CopyOnWriteArrayList();

    public static void access$000() {
        CopyOnWriteArrayList copyOnWriteArrayList = f22909b;
        try {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                HianalyticsHelper.getInstance().getReportExecutor().submit((Runnable) it.next());
            }
            copyOnWriteArrayList.clear();
        } catch (NullPointerException unused) {
            Logger.e("HaReport", "event is null occured");
        } catch (RejectedExecutionException unused2) {
            Logger.e("HaReport", "submit failed of rejected execution exception");
        } catch (Exception unused3) {
            Logger.e("HaReport", "submit failed because of some exception");
        }
    }

    public static void disableConnectNet() {
        f22908a = false;
    }

    public static void enableConnectNet() {
        if (f22908a) {
            Logger.v("HaReport", "has connect, not need to deal delay task");
            return;
        }
        Logger.v("HaReport", "deal delay task");
        f22908a = true;
        try {
            HianalyticsHelper.getInstance().getReportExecutor().submit(new Runnable() { // from class: com.huawei.hms.framework.common.hianalytics.InitReport.1
                @Override // java.lang.Runnable
                public void run() {
                    InitReport.access$000();
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e("HaReport", "the thread submit has rejectedExecutionException!");
        } catch (Throwable unused2) {
            Logger.e("HaReport", "the thread submit has fatal error!");
        }
    }

    public static void executeDelay(Runnable runnable) {
        if (!f22908a) {
            f22909b.add(runnable);
            return;
        }
        try {
            HianalyticsHelper.getInstance().getReportExecutor().execute(runnable);
        } catch (RejectedExecutionException unused) {
            Logger.e("HaReport", "the thread submit has rejectedExecutionException!");
        } catch (Throwable unused2) {
            Logger.e("HaReport", "the thread submit has fatal error!");
        }
    }

    public static boolean isHasConnectNet() {
        return f22908a;
    }

    public static void reportWhenInit(Runnable runnable) {
        if (f22908a) {
            try {
                HianalyticsHelper.getInstance().getReportExecutor().execute(runnable);
                return;
            } catch (RejectedExecutionException unused) {
                Logger.e("HaReport", "the thread submit has rejectedExecutionException!");
                return;
            } catch (Throwable unused2) {
                Logger.e("HaReport", "the thread submit has fatal error!");
                return;
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f22909b;
        if (copyOnWriteArrayList.size() > 10) {
            Logger.e("TAG", "the event to be report when init exceed the limit!");
        } else {
            copyOnWriteArrayList.add(runnable);
        }
    }
}
