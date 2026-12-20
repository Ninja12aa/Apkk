package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.RegionUtils;
import com.huawei.hms.utils.ResolutionFlagUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Activity> f22595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22596b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22597c = 0;

    public final void a() {
        SystemManager.getInstance().notifyResolutionResult(null, this.f22596b);
        WeakReference<Activity> weakReference = this.f22595a;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        Bundle extras;
        if (activity == null) {
            HMSLog.e("BaseResolutionAdapter", "activity is null");
            a();
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.e("BaseResolutionAdapter", "activity is finishing");
            return;
        }
        this.f22595a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            a();
            return;
        }
        try {
            extras = intent.getExtras();
            try {
                this.f22596b = intent.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);
                this.f22597c = intent.getLongExtra(CommonCode.MapKey.RESOLUTION_FLAG, 0L);
            } catch (Throwable th) {
                th = th;
                HMSLog.e("BaseResolutionAdapter", "get transaction_id or resolution_flag exception:".concat(th.getClass().getSimpleName()));
            }
        } catch (Throwable th2) {
            th = th2;
            extras = null;
        }
        long resolutionFlag = ResolutionFlagUtil.getInstance().getResolutionFlag(this.f22596b);
        ResolutionFlagUtil.getInstance().removeResolutionFlag(this.f22596b);
        if (resolutionFlag == 0 || resolutionFlag != this.f22597c) {
            WeakReference<Activity> weakReference = this.f22595a;
            if (RegionUtils.isChinaROM(weakReference == null ? null : weakReference.get())) {
                WeakReference<Activity> weakReference2 = this.f22595a;
                Activity activity2 = weakReference2 != null ? weakReference2.get() : null;
                if (activity2 != null && !activity2.isFinishing()) {
                    HashMap map = new HashMap();
                    map.put("package", activity2.getPackageName());
                    map.put(CommonCode.MapKey.RESOLUTION_FLAG, this.f22597c + "-" + resolutionFlag);
                    HiAnalyticsUtils.getInstance().onEvent(activity2, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, map);
                    HMSLog.e("BaseResolutionAdapter", "check resolution flag failed, transactionId: " + this.f22596b + ", carriedTimeStamp: " + this.f22597c + ", savedTimeStamp: " + resolutionFlag);
                }
            } else {
                HMSLog.i("BaseResolutionAdapter", "not ChinaROM");
            }
            a();
            return;
        }
        if (this.f22596b != null && Build.VERSION.SDK_INT >= 29) {
            HMSLog.i("BaseResolutionAdapter", "remove apk resolution failed task.");
            ApkResolutionFailedManager.getInstance().removeTask(this.f22596b);
        }
        if (extras == null) {
            a();
            return;
        }
        Parcelable parcelable = extras.getParcelable(CommonCode.MapKey.HAS_RESOLUTION);
        if (parcelable == null) {
            a();
            return;
        }
        if (parcelable instanceof Intent) {
            try {
                activity.startActivityForResult(IntentUtil.modifyIntentBehaviorsSafe((Intent) parcelable), 1001);
                return;
            } catch (Throwable unused) {
                a();
                HMSLog.e("BaseResolutionAdapter", "ActivityNotFoundException:exception");
                return;
            }
        }
        if (parcelable instanceof PendingIntent) {
            try {
                activity.startIntentSenderForResult(((PendingIntent) parcelable).getIntentSender(), 1001, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException unused2) {
                a();
                HMSLog.e("BaseResolutionAdapter", "SendIntentException:exception");
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.f22595a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i10, int i11, Intent intent) {
        if (i10 != getRequestCode()) {
            return false;
        }
        j.r(i11, "onBridgeActivityResult, resultCode: ", "BaseResolutionAdapter");
        if (i11 == 1001 || i11 == 1002) {
            if (intent == null) {
                intent = new Intent();
            }
            intent.putExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, i11);
        }
        if (i11 == -1 || intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT) || intent.hasExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
            SystemManager.getInstance().notifyResolutionResult(intent, this.f22596b);
        } else {
            SystemManager.getInstance().notifyResolutionResult(null, this.f22596b);
        }
        WeakReference<Activity> weakReference = this.f22595a;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null || activity.isFinishing()) {
            return true;
        }
        activity.finish();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i10, KeyEvent keyEvent) {
        HMSLog.i("BaseResolutionAdapter", "On key up when resolve conn error");
    }
}
