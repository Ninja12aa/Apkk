package com.huawei.hms.stats;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: AnalyticsCacheManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f22925f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22926a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22927b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f22928c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f22929d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f22930e = new RunnableC0282a();

    /* JADX INFO: renamed from: com.huawei.hms.stats.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsCacheManager.java */
    public class RunnableC0282a implements Runnable {
        public RunnableC0282a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("AnalyticsCacheManager", "Timeout execCacheBi.");
            boolean initFlag = HiAnalyticsUtils.getInstance().getInitFlag();
            a aVar = a.this;
            if (initFlag) {
                aVar.b();
            } else {
                aVar.a();
            }
        }
    }

    private a() {
    }

    public static a c() {
        return f22925f;
    }

    public void a() {
        synchronized (this.f22926a) {
            HMSLog.i("AnalyticsCacheManager", "clear AnalyticsCache.");
            this.f22928c.clear();
        }
    }

    public void a(Runnable runnable) {
        synchronized (this.f22926a) {
            try {
                if (runnable == null) {
                    return;
                }
                if (this.f22927b) {
                    return;
                }
                if (this.f22928c.size() >= 60) {
                    return;
                }
                this.f22928c.add(runnable);
                this.f22929d.removeCallbacks(this.f22930e);
                this.f22929d.postDelayed(this.f22930e, 10000L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.f22926a) {
            HMSLog.i("AnalyticsCacheManager", "execCacheBi: cache size: " + this.f22928c.size());
            this.f22927b = true;
            try {
                Iterator it = this.f22928c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                    it.remove();
                }
            } catch (Throwable th) {
                HMSLog.e("AnalyticsCacheManager", "<execCacheBi> failed. " + th.getMessage());
                a();
            }
            this.f22927b = false;
        }
    }
}
