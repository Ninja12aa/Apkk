package com.huawei.hms.utils;

import I8.C0633a;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsConfig;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.stats.HianalyticsExist;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class HMSBIInitializer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f23024d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HMSBIInitializer f23025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HiAnalyticsInstance f23026f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f23028b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23029c = HianalyticsExist.isHianalyticsExist();

    class a implements IQueryUrlCallBack {
        public a() {
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackFail(int i10) {
            HMSLog.e("HMSBIInitializer", "get grs failed, the errorcode is " + i10);
            HMSBIInitializer.this.f23028b.set(false);
            com.huawei.hms.stats.a.c().a();
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackSuccess(String str) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            HMSBIInitializer hMSBIInitializer = HMSBIInitializer.this;
            if (!zIsEmpty) {
                try {
                    if (hMSBIInitializer.f23029c) {
                        hMSBIInitializer.a(str);
                    } else {
                        C0633a.c(hMSBIInitializer.f23027a, str);
                    }
                    HMSLog.i("HMSBIInitializer", "BI URL acquired successfully");
                } catch (Throwable th) {
                    HMSLog.e("HMSBIInitializer", "HA Init error, message : " + th.getMessage());
                }
            }
            hMSBIInitializer.f23028b.set(false);
            com.huawei.hms.stats.a.c().b();
        }
    }

    public class b extends AsyncTask<String, Integer, Void> {
        private b() {
        }

        public /* synthetic */ b(HMSBIInitializer hMSBIInitializer, a aVar) {
            this();
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(String[] strArr) {
            String str = strArr[0];
            HMSBIInitializer hMSBIInitializer = HMSBIInitializer.this;
            hMSBIInitializer.getClass();
            HMSLog.i("HMSBIInitializer", "Start to query GRS");
            GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
            grsBaseInfo.setIssueCountry(str);
            new GrsClient(hMSBIInitializer.f23027a, grsBaseInfo).ayncGetGrsUrl("com.huawei.cloud.opensdkhianalytics", "ROOTV2", hMSBIInitializer.new a());
            return null;
        }
    }

    private HMSBIInitializer(Context context) {
        this.f23027a = context;
    }

    public static HMSBIInitializer getInstance(Context context) {
        synchronized (f23024d) {
            try {
                if (f23025e == null && context != null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        f23025e = new HMSBIInitializer(applicationContext);
                    } else {
                        f23025e = new HMSBIInitializer(context);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23025e;
    }

    public final void a(String str) {
        HiAnalyticsInstance instanceByTag = HiAnalyticsManager.getInstanceByTag(HiAnalyticsConstant.HA_SERVICE_TAG);
        f23026f = instanceByTag;
        if (instanceByTag != null) {
            instanceByTag.setAppid("com.huawei.hwid");
            return;
        }
        HiAnalyticsConfig hiAnalyticsConfigBuild = new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build();
        HiAnalyticsInstance hiAnalyticsInstanceCreate = new HiAnalyticsInstance.Builder(this.f23027a).setOperConf(hiAnalyticsConfigBuild).setMaintConf(new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build()).create(HiAnalyticsConstant.HA_SERVICE_TAG);
        f23026f = hiAnalyticsInstanceCreate;
        if (hiAnalyticsInstanceCreate != null) {
            hiAnalyticsInstanceCreate.setAppid("com.huawei.hwid");
        }
    }

    public final void b() {
        AtomicBoolean atomicBoolean = this.f23028b;
        if (atomicBoolean.compareAndSet(false, true)) {
            String issueCountryCode = GrsApp.getInstance().getIssueCountryCode(this.f23027a);
            if (!TextUtils.isEmpty(issueCountryCode)) {
                issueCountryCode = issueCountryCode.toUpperCase(Locale.ENGLISH);
            }
            if (!GrsBaseInfo.CountryCodeSource.UNKNOWN.equalsIgnoreCase(issueCountryCode) && !TextUtils.isEmpty(issueCountryCode)) {
                new b(this, null).execute(issueCountryCode);
            } else {
                HMSLog.e("HMSBIInitializer", "Failed to get device issue country");
                atomicBoolean.set(false);
            }
        }
    }

    public HiAnalyticsInstance getAnalyticsInstance() {
        return f23026f;
    }

    public void initBI() {
        boolean zB = !this.f23029c ? C0633a.b() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
        HMSLog.i("HMSBIInitializer", "Builder->biInitFlag :" + zB);
        if (zB || AnalyticsSwitchHolder.isAnalyticsDisabled(this.f23027a)) {
            return;
        }
        HMSLog.i("HMSBIInitializer", "Builder->biInitFlag : start initHaSDK");
        b();
    }

    public boolean isInit() {
        return !this.f23029c ? C0633a.b() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }
}
