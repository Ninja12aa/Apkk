package com.huawei.hms.activity;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundBusDelegate implements IBridgeActivityDelegate {
    public static final String HMS_FOREGROUND_REQ_BODY = "HMS_FOREGROUND_REQ_BODY";
    public static final String HMS_FOREGROUND_REQ_HEADER = "HMS_FOREGROUND_REQ_HEADER";
    public static final String HMS_FOREGROUND_REQ_INNER = "HMS_FOREGROUND_REQ_INNER";
    public static final String HMS_FOREGROUND_RESP_HEADER = "HMS_FOREGROUND_RESP_HEADER";
    public static final String INNER_PKG_NAME = "INNER_PACKAGE_NAME";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RequestHeader f22518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ForegroundInnerHeader f22520c = new ForegroundInnerHeader();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ResponseHeader f22521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<Activity> f22522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22523f;

    public class b implements AvailableAdapter.AvailableCallBack {
        private b() {
        }

        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
        public final void onComplete(int i10) {
            ForegroundBusDelegate foregroundBusDelegate = ForegroundBusDelegate.this;
            if (i10 == 0) {
                foregroundBusDelegate.g();
            } else {
                HMSLog.i("ForegroundBusDelegate", "version check failed");
                foregroundBusDelegate.c("apk version is invalid");
            }
        }
    }

    public final void a() {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f22518a);
        mapFromForegroundRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f22518a.getKitSdkVersion())));
        if (f() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(f().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED, mapFromForegroundRequestHeader);
        }
    }

    public final void b(int i10, Intent intent) {
        HMSLog.i("ForegroundBusDelegate", "succeedReturn");
        Activity activityF = f();
        if (activityF == null) {
            return;
        }
        activityF.setResult(i10, IntentUtil.modifyIntentBehaviorsSafe(intent));
        Activity activityF2 = f();
        if (activityF2 == null || activityF2.isFinishing()) {
            return;
        }
        activityF2.finish();
    }

    public final void c(String str) {
        BusResponseResult busResponseResultInnerError;
        HMSLog.e("ForegroundBusDelegate", str);
        Activity activityF = f();
        if (activityF == null) {
            return;
        }
        BusResponseCallback busResponseCallback = ForegroundBusResponseMgr.getInstance().get(this.f22520c.getResponseCallbackKey());
        if (busResponseCallback == null || (busResponseResultInnerError = busResponseCallback.innerError(this.f22522e.get(), 0, str)) == null) {
            activityF.setResult(0);
        } else {
            activityF.setResult(busResponseResultInnerError.getCode(), IntentUtil.modifyIntentBehaviorsSafe(busResponseResultInnerError.getIntent()));
        }
        Activity activityF2 = f();
        if (activityF2 == null || activityF2.isFinishing()) {
            return;
        }
        activityF2.finish();
    }

    public final void d(String str) {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f22518a);
        mapFromForegroundRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f22518a.getKitSdkVersion())));
        ResponseHeader responseHeader = this.f22521d;
        if (responseHeader != null) {
            mapFromForegroundRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(responseHeader.getStatusCode()));
            mapFromForegroundRequestHeader.put("result", String.valueOf(this.f22521d.getErrorCode()));
        }
        if (f() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(f().getApplicationContext(), str, mapFromForegroundRequestHeader);
        }
    }

    public final void e() {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f22518a);
        mapFromForegroundRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f22518a.getKitSdkVersion())));
        if (f() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(f().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY, mapFromForegroundRequestHeader);
        }
    }

    public final Activity f() {
        WeakReference<Activity> weakReference = this.f22522e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void g() {
        HMSLog.i("ForegroundBusDelegate", "startApkHubActivity");
        Activity activityF = f();
        if (activityF == null) {
            HMSLog.e("ForegroundBusDelegate", "startApkHubActivity but activity is null");
            return;
        }
        String packageName = this.f22523f ? activityF.getPackageName() : HMSPackageManager.getInstance(activityF.getApplicationContext()).getHMSPackageNameForMultiService();
        if (TextUtils.isEmpty(packageName)) {
            HMSLog.e("ForegroundBusDelegate", "hmsPackageName is null, Service is invalid.");
            c("hmsPackageName is null, Service is invalid.");
            return;
        }
        Intent intent = new Intent(this.f22520c.getAction());
        intent.putExtra(HMS_FOREGROUND_REQ_BODY, this.f22519b);
        try {
            intent.setPackage(packageName);
        } catch (IllegalArgumentException unused) {
            HMSLog.e("ForegroundBusDelegate", "IllegalArgumentException when startApkHubActivity intent.setPackage");
        }
        intent.putExtra(BridgeActivity.EXTRA_IS_FULLSCREEN, UIUtil.isActivityFullscreen(activityF));
        intent.setClassName(packageName, "com.huawei.hms.core.activity.UiJumpActivity");
        intent.putExtra(HMS_FOREGROUND_REQ_HEADER, this.f22518a.toJson());
        intent.putExtra("intent.extra.hms.core.DELEGATE_NAME", "com.huawei.hms.core.activity.ForegroundBus");
        try {
            e();
            activityF.startActivityForResult(intent, 431057);
        } catch (ActivityNotFoundException e10) {
            HMSLog.e("ForegroundBusDelegate", "Launch sign in Intent failed. hms is probably being updated：", e10);
            c("launch bus intent failed");
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 431057;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        if (activity == null) {
            HMSLog.e("ForegroundBusDelegate", "activity is null");
            c("activity is null");
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.e("ForegroundBusDelegate", "activity is finishing");
            c("activity is finishing");
            return;
        }
        this.f22522e = new WeakReference<>(activity);
        try {
            Intent intent = activity.getIntent();
            if (intent == null) {
                c("intent is invalid");
                return;
            }
            String stringExtra = intent.getStringExtra(HMS_FOREGROUND_REQ_HEADER);
            RequestHeader requestHeader = new RequestHeader();
            this.f22518a = requestHeader;
            if (!requestHeader.fromJson(stringExtra)) {
                c("header is invalid");
                return;
            }
            this.f22519b = intent.getStringExtra(HMS_FOREGROUND_REQ_BODY);
            ForegroundInnerHeader foregroundInnerHeader = this.f22520c;
            if (foregroundInnerHeader == null) {
                c("inner header is invalid");
                return;
            }
            foregroundInnerHeader.fromJson(intent.getStringExtra(HMS_FOREGROUND_REQ_INNER));
            if (TextUtils.isEmpty(this.f22518a.getApiName())) {
                c("action is invalid");
                return;
            }
            a();
            if (!TextUtils.isEmpty(intent.getStringExtra(INNER_PKG_NAME))) {
                HMSLog.i("ForegroundBusDelegate", "isUseInnerHms: true");
                this.f22523f = true;
            }
            if (f() == null) {
                HMSLog.e("ForegroundBusDelegate", "checkMinVersion failed, activity must not be null.");
                c("checkMinVersion failed, activity must not be null.");
                return;
            }
            if (this.f22523f) {
                g();
                return;
            }
            if (!Util.isAvailableLibExist(f().getApplicationContext())) {
                if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(f().getApplicationContext(), foregroundInnerHeader.getApkVersion()) == 0) {
                    g();
                    return;
                } else {
                    HMSLog.e("ForegroundBusDelegate", "checkMinVersion failed, and no available lib exists.");
                    c("apk version is invalid");
                    return;
                }
            }
            b bVar = new b();
            AvailableAdapter availableAdapter = new AvailableAdapter(foregroundInnerHeader.getApkVersion());
            int iIsHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(f());
            if (iIsHuaweiMobileServicesAvailable == 0) {
                bVar.onComplete(iIsHuaweiMobileServicesAvailable);
                return;
            }
            if (!availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
                bVar.onComplete(iIsHuaweiMobileServicesAvailable);
                return;
            }
            Activity activityF = f();
            if (activityF == null) {
                HMSLog.i("ForegroundBusDelegate", "null activity, could not start resolution intent");
            }
            availableAdapter.startResolution(activityF, bVar);
        } catch (Throwable th) {
            HMSLog.e("ForegroundBusDelegate", "ForegroundBusDelegate getStringExtra error:" + th.getMessage());
            c("ForegroundBusDelegate getStringExtra error:" + th.getMessage());
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        if (this.f22518a != null) {
            d(HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED);
        }
        this.f22522e = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i10, int i11, Intent intent) {
        String stringExtra;
        if (i10 != 431057) {
            return false;
        }
        if (intent != null && intent.hasExtra(HMS_FOREGROUND_RESP_HEADER)) {
            try {
                stringExtra = intent.getStringExtra(HMS_FOREGROUND_RESP_HEADER);
            } catch (Throwable unused) {
                HMSLog.w("ForegroundBusDelegate", "exception occur, HMS_FOREGROUND_RESP_HEADER get failed.");
                stringExtra = "";
            }
            ResponseHeader responseHeader = new ResponseHeader();
            this.f22521d = responseHeader;
            JsonUtil.jsonToEntity(stringExtra, responseHeader);
        }
        d(HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY);
        BusResponseCallback busResponseCallback = ForegroundBusResponseMgr.getInstance().get(this.f22520c.getResponseCallbackKey());
        if (busResponseCallback == null) {
            b(i11, intent);
            return true;
        }
        BusResponseResult busResponseResultSucceedReturn = busResponseCallback.succeedReturn(this.f22522e.get(), i11, intent);
        if (busResponseResultSucceedReturn == null) {
            b(i11, intent);
            return true;
        }
        b(busResponseResultSucceedReturn.getCode(), busResponseResultSucceedReturn.getIntent());
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i10, KeyEvent keyEvent) {
    }
}
