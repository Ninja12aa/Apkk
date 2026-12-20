package com.huawei.hms.framework.common.hianalytics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import androidx.annotation.NonNull;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.common.CommonActivityUtil;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.utils.HMSBIInitializer;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class HianalyticsHelper {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile HianalyticsHelper f22894l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22896b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ReportCallBack f22901g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f22905k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22897c = "hms_hwid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HiAnalyticsInstance f22898d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22899e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f22900f = ExecutorsUtils.newSingleThreadExecutor("report");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22902h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22903i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22904j = new SecureRandom().nextInt(1000);

    public static class HianalyticsRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HianalyticsBaseData f22906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22907b;

        public HianalyticsRunnable(HianalyticsBaseData hianalyticsBaseData, String str) {
            this.f22906a = hianalyticsBaseData;
            this.f22907b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            HianalyticsHelper.getInstance().onEvent(this.f22906a.get(), this.f22907b);
        }
    }

    public interface ReportCallBack {
        void onReport(int i10, String str, LinkedHashMap<String, String> linkedHashMap);
    }

    private HianalyticsHelper() {
        boolean z10 = true;
        try {
            HiAnalyticsManager.getInitFlag("_default_config_tag");
            this.f22895a = true;
        } catch (Throwable unused) {
            Logger.i("HianalyticsHelper", "Hianalytics sdk not found");
            this.f22895a = false;
        }
        if (!this.f22895a) {
            Context appContext = ContextHolder.getAppContext();
            if (appContext == null) {
                Logger.i("HianalyticsHelper", "the appContext hasn't init");
            } else {
                try {
                    HMSBIInitializer.getInstance(appContext).initBI();
                    this.f22896b = true;
                } catch (NoClassDefFoundError unused2) {
                    Logger.w("HianalyticsHelper", "maybe you need add base sdk!");
                } catch (Throwable unused3) {
                    Logger.w("HianalyticsHelper", "the hms base has other error!");
                }
            }
        }
        try {
            if (ContextHolder.getAppContext().getPackageManager().getPackageInfo("com.huawei.works", 0) == null) {
                z10 = false;
            }
            this.f22905k = z10;
        } catch (Exception unused4) {
            this.f22905k = false;
        }
        Logger.v("HianalyticsHelper", "this time the ha %s, mini %s", Boolean.valueOf(this.f22895a), Boolean.valueOf(this.f22896b));
    }

    public static HianalyticsHelper getInstance() {
        if (f22894l == null) {
            synchronized (HianalyticsHelper.class) {
                try {
                    if (f22894l == null) {
                        f22894l = new HianalyticsHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22894l;
    }

    public final boolean a(boolean z10, boolean z11, @NonNull Context context) {
        if (this.f22901g != null) {
            return true;
        }
        if (z10 && ((z11 && !this.f22903i) || (!z11 && !this.f22902h))) {
            return false;
        }
        if (this.f22896b) {
            return true;
        }
        if (!this.f22895a) {
            return false;
        }
        if (this.f22899e) {
            return b();
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "user_experience_involved", -1) == 1) {
                return b();
            }
        } catch (IllegalStateException unused) {
            Logger.w("HianalyticsHelper", "the setting has illegalStateException");
        } catch (Throwable unused2) {
            Logger.w("HianalyticsHelper", "the setting has other error");
        }
        Logger.i("HianalyticsHelper", "user experience involved needs to be opened");
        return false;
    }

    public final boolean b() {
        if (this.f22898d != null) {
            return true;
        }
        if (HiAnalyticsManager.getInitFlag("_default_config_tag")) {
            this.f22898d = HiAnalyticsManager.getInstanceByTag("_default_config_tag");
        } else {
            this.f22898d = HiAnalyticsManager.getInstanceByTag(this.f22897c);
        }
        return this.f22898d != null;
    }

    public void enablePrivacyPolicy(boolean z10) {
        this.f22899e = z10;
    }

    public void executeReportHa(HianalyticsBaseData hianalyticsBaseData, String str) {
        getReportExecutor().execute(new HianalyticsRunnable(hianalyticsBaseData, str));
    }

    public ExecutorService getReportExecutor() {
        return this.f22900f;
    }

    public boolean inRate() {
        return this.f22902h;
    }

    public boolean isEnableReport(Context context) {
        return a(true, false, context);
    }

    public boolean isEnableReportNoSeed(Context context) {
        return a(false, false, context);
    }

    public boolean isQuicEnableReport(Context context) {
        return a(true, true, context);
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap) {
        onEvent(linkedHashMap, HianalyticsBaseData.EVENT_ID);
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap, String str) {
        onEvent(linkedHashMap, str, 1);
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap, String str, int i10) {
        if (linkedHashMap == null) {
            return;
        }
        linkedHashMap.put("in_user", "" + (this.f22905k ? 1 : 0));
        if (CommonActivityUtil.getInstance().isRegistered()) {
            linkedHashMap.put("foreground", "" + (CommonActivityUtil.getInstance().isForeground() ? 1 : 0));
        }
        Logger.v("HianalyticsHelper", "data = %s", linkedHashMap);
        ReportCallBack reportCallBack = this.f22901g;
        if (reportCallBack != null) {
            reportCallBack.onReport(i10, str, linkedHashMap);
            return;
        }
        if (this.f22896b) {
            Context appContext = ContextHolder.getAppContext();
            if (appContext != null) {
                Logger.v("HianalyticsHelper", "data = %s", linkedHashMap);
                try {
                    HiAnalyticsUtils.getInstance().onNewEvent(appContext, str, linkedHashMap, i10);
                } catch (NoSuchMethodError unused) {
                    Logger.w("HianalyticsHelper", "may be you need upgrade stats sdk");
                } catch (Throwable unused2) {
                    Logger.i("HianalyticsHelper", "the stats has other error,pls check it");
                }
            }
        } else if (i10 == 0) {
            Logger.v("HianalyticsHelper", "the base sdk isn't exsit, and reportType is %s", Integer.valueOf(i10));
            return;
        }
        if (this.f22895a) {
            HiAnalyticsInstance hiAnalyticsInstance = this.f22898d;
            if (hiAnalyticsInstance != null) {
                hiAnalyticsInstance.onEvent(1, str, linkedHashMap);
            } else {
                Logger.e("HianalyticsHelper", "the ha has error,has init but is null!");
            }
        }
    }

    public void reportData(Context context, LinkedHashMap<String, String> linkedHashMap, String str, int i10) {
        if (isEnableReportNoSeed(context)) {
            onEvent(linkedHashMap, str, i10);
        }
    }

    public void reportException(final Throwable th, final String str) {
        if (getInstance().isEnableReportNoSeed(ContextHolder.getAppContext())) {
            final String name = Thread.currentThread().getName();
            InitReport.reportWhenInit(new Runnable() { // from class: com.huawei.hms.framework.common.hianalytics.HianalyticsHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    CrashHianalyticsData crashHianalyticsData = new CrashHianalyticsData();
                    crashHianalyticsData.put(HianalyticsBaseData.SDK_VERSION, "8.0.1.304");
                    crashHianalyticsData.put(CrashHianalyticsData.CRASH_TYPE, Constants.EXCEPTION);
                    crashHianalyticsData.put(CrashHianalyticsData.THREAD_NAME, name);
                    crashHianalyticsData.put(CrashHianalyticsData.EXCEPTION_NAME, th.getClass().getName());
                    crashHianalyticsData.put("message", StringUtils.anonymizeMessage(th.getMessage()));
                    crashHianalyticsData.put(CrashHianalyticsData.STACK_TRACE, StringUtils.getTraceInfo(th));
                    HianalyticsHelper.getInstance().onEvent(crashHianalyticsData.get(), str);
                }
            });
        }
    }

    public void setHaTag(String str) {
        this.f22897c = str;
    }

    public void setQuicRate(int i10) {
        boolean z10 = true;
        if (i10 < 0 || i10 >= 1000) {
            this.f22903i = true;
            return;
        }
        if (this.f22904j >= i10 && !this.f22905k) {
            z10 = false;
        }
        this.f22903i = z10;
    }

    public void setRate(int i10) {
        boolean z10 = true;
        if (i10 < 0 || i10 >= 1000) {
            this.f22902h = true;
            return;
        }
        int i11 = this.f22904j;
        boolean z11 = this.f22905k;
        if (i11 >= i10 && !z11) {
            z10 = false;
        }
        this.f22902h = z10;
        Logger.i("HianalyticsHelper", "bReportable = " + this.f22902h + ", inuser = " + z11 + ", rate = " + i10);
    }

    public void setReportCallback(ReportCallBack reportCallBack) {
        this.f22901g = reportCallBack;
    }
}
