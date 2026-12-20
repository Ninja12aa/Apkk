package com.huawei.hms.activity;

import B.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.support.api.entity.core.CoreNaming;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundIntentBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f22525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestHeader f22526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ForegroundInnerHeader f22528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f22530f;

    public ForegroundIntentBuilder(Activity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("listener must not be null.");
        }
        this.f22525a = activity;
        RequestHeader requestHeader = new RequestHeader();
        this.f22526b = requestHeader;
        requestHeader.setSdkVersion(61300303);
        this.f22527c = "";
        ForegroundInnerHeader foregroundInnerHeader = new ForegroundInnerHeader();
        this.f22528d = foregroundInnerHeader;
        foregroundInnerHeader.setApkVersion(30000000);
    }

    public static void registerResponseCallback(String str, BusResponseCallback busResponseCallback) {
        ForegroundBusResponseMgr.getInstance().registerObserver(str, busResponseCallback);
    }

    public static void unregisterResponseCallback(String str) {
        ForegroundBusResponseMgr.getInstance().unRegisterObserver(str);
    }

    public Intent build() {
        String appId;
        String packageName;
        String name = ForegroundBusDelegate.class.getName();
        Activity activity = this.f22525a;
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, name);
        Context context = this.f22530f;
        if (context != null) {
            packageName = context.getPackageName();
            appId = Util.getAppId(this.f22530f);
        } else {
            String packageName2 = activity.getPackageName();
            appId = Util.getAppId(activity);
            packageName = packageName2;
        }
        RequestHeader requestHeader = this.f22526b;
        if (requestHeader.getAppID() == null) {
            requestHeader.setAppID(appId + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        } else {
            StringBuilder sbL = l.l(appId, HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sbL.append(requestHeader.getAppID());
            requestHeader.setAppID(sbL.toString());
        }
        if (TextUtils.isEmpty(requestHeader.getTransactionId())) {
            requestHeader.setTransactionId(TransactionIdCreater.getId(requestHeader.getAppID(), CoreNaming.HUBREQUEST));
        }
        requestHeader.setPkgName(packageName);
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_HEADER, requestHeader.toJson());
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_BODY, this.f22527c);
        intentStartBridgeActivity.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_INNER, this.f22528d.toJson());
        if (!TextUtils.isEmpty(this.f22529e)) {
            intentStartBridgeActivity.putExtra(ForegroundBusDelegate.INNER_PKG_NAME, this.f22529e);
        }
        return intentStartBridgeActivity;
    }

    public ForegroundIntentBuilder setAction(String str) {
        this.f22526b.setApiName(str);
        return this;
    }

    public ForegroundIntentBuilder setApiLevel(int i10) {
        this.f22526b.setApiLevel(i10);
        return this;
    }

    public ForegroundIntentBuilder setApplicationContext(Context context) {
        this.f22530f = context;
        return this;
    }

    public ForegroundIntentBuilder setInnerHms() {
        this.f22529e = this.f22525a.getPackageName();
        return this;
    }

    public ForegroundIntentBuilder setKitSdkVersion(int i10) {
        this.f22526b.setKitSdkVersion(i10);
        return this;
    }

    public ForegroundIntentBuilder setMinApkVersion(int i10) {
        this.f22528d.setApkVersion(i10);
        return this;
    }

    public ForegroundIntentBuilder setRequestBody(String str) {
        this.f22527c = str;
        return this;
    }

    public ForegroundIntentBuilder setResponseCallback(String str) {
        this.f22528d.setResponseCallbackKey(str);
        return this;
    }

    public ForegroundIntentBuilder setResponseCallback(String str, BusResponseCallback busResponseCallback) {
        this.f22528d.setResponseCallbackKey(str);
        ForegroundBusResponseMgr.getInstance().registerObserver(str, busResponseCallback);
        return this;
    }

    public ForegroundIntentBuilder setServiceName(String str) {
        this.f22526b.setSrvName(str);
        return this;
    }

    public ForegroundIntentBuilder setSubAppId(String str) {
        this.f22526b.setAppID(str);
        return this;
    }

    public ForegroundIntentBuilder setTransactionId(String str) {
        this.f22526b.setTransactionId(str);
        return this;
    }
}
