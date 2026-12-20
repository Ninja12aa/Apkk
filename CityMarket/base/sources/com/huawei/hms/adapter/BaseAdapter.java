package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemNotifier;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.adapter.ui.BaseResolutionAdapter;
import com.huawei.hms.adapter.ui.UpdateAdapter;
import com.huawei.hms.availableupdate.UpdateAdapterMgr;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.ResponseWrap;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResolutionFlagUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ApiClient> f22547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Activity> f22548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseCallBack f22549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Parcelable f22552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BaseCallBack f22553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f22555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RequestHeader f22556j = new RequestHeader();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ResponseHeader f22557k = new ResponseHeader();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SystemObserver f22558l;

    public interface BaseCallBack {
        void onComplete(String str, String str2, Parcelable parcelable);

        void onError(String str);
    }

    public class BaseRequestResultCallback implements ResultCallback<ResolveResult<CoreBaseResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f22562a = new AtomicBoolean(true);

        public BaseRequestResultCallback() {
        }

        /* JADX WARN: Code duplicated, block: B:67:0x01f9 A[Catch: RuntimeException -> 0x020f, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x020f, blocks: (B:61:0x01cc, B:63:0x01d2, B:66:0x01db, B:67:0x01f9), top: B:73:0x01cc }] */
        @Override // com.huawei.hms.support.api.client.ResultCallback
        public void onResult(ResolveResult<CoreBaseResponse> resolveResult) {
            HMSLog.i("BaseAdapter", "BaseRequestResultCallback onResult");
            BaseAdapter baseAdapter = BaseAdapter.this;
            final BaseCallBack baseCallBackA = BaseAdapter.a(baseAdapter);
            if (baseCallBackA == null) {
                HMSLog.e("BaseAdapter", "onResult baseCallBack null");
                return;
            }
            if (resolveResult == null) {
                HMSLog.e("BaseAdapter", "result null");
                baseCallBackA.onError(baseAdapter.h(-1));
                return;
            }
            CoreBaseResponse value = resolveResult.getValue();
            if (value == null) {
                HMSLog.e("BaseAdapter", "response null");
                baseCallBackA.onError(baseAdapter.h(-1));
                return;
            }
            if (TextUtils.isEmpty(value.getJsonHeader())) {
                HMSLog.e("BaseAdapter", "jsonHeader null");
                baseCallBackA.onError(baseAdapter.h(-1));
                return;
            }
            JsonUtil.jsonToEntity(value.getJsonHeader(), baseAdapter.f22557k);
            if (this.f22562a.compareAndSet(true, false)) {
                Context context = baseAdapter.f22555i;
                ResponseHeader responseHeader = baseAdapter.f22557k;
                HiAnalyticsUtil.getInstance();
                Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
                mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
                mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(baseAdapter.f22556j.getKitSdkVersion())));
                mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
                HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
            }
            String resolution = baseAdapter.f22557k.getResolution();
            int statusCode = baseAdapter.f22557k.getStatusCode();
            HMSLog.i("BaseAdapter", "api is: " + baseAdapter.f22557k.getApiName() + ", resolution: " + resolution + ", status_code: " + statusCode);
            if (CommonCode.Resolution.HAS_RESOLUTION_FROM_APK.equals(resolution)) {
                Activity activityJ = BaseAdapter.j(baseAdapter);
                HMSLog.i("BaseAdapter", "activity is: " + activityJ);
                if (activityJ == null || activityJ.isFinishing()) {
                    HMSLog.e("BaseAdapter", "activity null");
                    BaseAdapter.g(baseAdapter, baseCallBackA, value);
                    return;
                }
                PendingIntent pendingIntent = value.getPendingIntent();
                Context context2 = baseAdapter.f22555i;
                if (pendingIntent != null) {
                    if (Util.isAvailableLibExist(context2)) {
                        BaseAdapter.e(baseAdapter, activityJ, pendingIntent, value);
                        return;
                    } else {
                        baseCallBackA.onError(baseAdapter.h(-9));
                        return;
                    }
                }
                Intent intent = value.getIntent();
                if (intent != null) {
                    if (Util.isAvailableLibExist(context2)) {
                        BaseAdapter.e(baseAdapter, activityJ, intent, value);
                        return;
                    } else {
                        baseCallBackA.onError(baseAdapter.h(-9));
                        return;
                    }
                }
                if (statusCode == 2) {
                    baseCallBackA.onError(baseAdapter.h(baseAdapter.f22557k.getErrorCode()));
                    return;
                } else {
                    HMSLog.e("BaseAdapter", "hasResolution is true but NO_SOLUTION");
                    baseCallBackA.onError(baseAdapter.h(-4));
                    return;
                }
            }
            if (!"installHMS".equals(resolution)) {
                BaseAdapter.g(baseAdapter, baseCallBackA, value);
                return;
            }
            HMSLog.i("BaseAdapter", "has resolutin: installHMS");
            Context context3 = baseAdapter.f22555i;
            if (new PackageManagerHelper(context3).getPackageStates(HMSPackageManager.getInstance(context3).getHMSPackageName()) == PackageManagerHelper.PackageStates.ENABLED) {
                HMSLog.i("BaseAdapter", "HMS Core exists, need to refresh bind info");
                BaseAdapter.f(baseAdapter, baseCallBackA);
                return;
            }
            Context context4 = baseAdapter.f22555i;
            if (!Util.isAvailableLibExist(context4)) {
                HMSLog.i("BaseAdapter", "handleSolutionForHms: no Available lib exist");
                baseCallBackA.onError(baseAdapter.h(-9));
                return;
            }
            Activity activityJ2 = BaseAdapter.j(baseAdapter);
            if (activityJ2 != null && !activityJ2.isFinishing()) {
                HMSLog.i("BaseAdapter", "start handleSolutionForHMS");
                AvailableAdapter availableAdapter = new AvailableAdapter(ExceptionCode.CRASH_EXCEPTION);
                availableAdapter.setCalledBySolutionInstallHms(true);
                availableAdapter.startResolution(activityJ2, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.adapter.BaseAdapter.BaseRequestResultCallback.1
                    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                    public void onComplete(int i10) {
                        j.r(i10, "complete handleSolutionForHMS, result: ", "BaseAdapter");
                        BaseCallBack baseCallBack = baseCallBackA;
                        BaseRequestResultCallback baseRequestResultCallback = BaseRequestResultCallback.this;
                        if (i10 == 0) {
                            BaseAdapter.f(BaseAdapter.this, baseCallBack);
                            return;
                        }
                        BaseAdapter baseAdapter2 = BaseAdapter.this;
                        baseAdapter2.getClass();
                        baseCallBack.onError(baseAdapter2.b(i10, BaseAdapter.c(i10)).toJson());
                    }
                });
                return;
            }
            HMSLog.e("BaseAdapter", "activity is null");
            if (context4 != null) {
                try {
                    if (!AvailableUtil.isInstallerLibExist(context4)) {
                        HMSLog.i("BaseAdapter", "pass ACTIVITY_NULL error");
                        baseCallBackA.onError(baseAdapter.b(-3, BaseAdapter.c(-3)).toJson());
                    } else if (UpdateAdapterMgr.INST.needStartUpdateActivity()) {
                        HMSLog.i("BaseAdapter", "pass installHMS intent");
                        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(context4, UpdateAdapter.class.getName());
                        intentStartBridgeActivity.putExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.UPDATE_VERSION, ExceptionCode.CRASH_EXCEPTION);
                        intentStartBridgeActivity.putExtra("installHMS", "installHMS");
                        value.setIntent(intentStartBridgeActivity);
                        BaseAdapter.g(baseAdapter, baseCallBackA, value);
                    }
                } catch (RuntimeException unused) {
                    HMSLog.e("BaseAdapter", "handleSolutionForHms pass result failed");
                }
            } else {
                HMSLog.i("BaseAdapter", "pass ACTIVITY_NULL error");
                baseCallBackA.onError(baseAdapter.b(-3, BaseAdapter.c(-3)).toJson());
            }
        }
    }

    public static class a extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
        public a(ApiClient apiClient, String str, f fVar) {
            super(apiClient, str, fVar);
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResolveResult<CoreBaseResponse> onComplete(CoreBaseResponse coreBaseResponse) {
            ResolveResult<CoreBaseResponse> resolveResult = new ResolveResult<>(coreBaseResponse);
            resolveResult.setStatus(Status.SUCCESS);
            return resolveResult;
        }
    }

    public BaseAdapter(ApiClient apiClient) {
        WeakReference<ApiClient> weakReference = new WeakReference<>(apiClient);
        this.f22547a = weakReference;
        if (apiClient == null) {
            HMSLog.w("BaseAdapter", "BaseAdapter constructor client is null");
            return;
        }
        this.f22555i = apiClient.getContext().getApplicationContext();
        HMSLog.i("BaseAdapter", "In constructor, WeakReference is " + weakReference);
    }

    public BaseAdapter(ApiClient apiClient, Activity activity) {
        this.f22547a = new WeakReference<>(apiClient);
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.f22548b = weakReference;
        if (activity == null) {
            HMSLog.w("BaseAdapter", "BaseAdapter constructor activity is null");
            return;
        }
        this.f22555i = activity.getApplicationContext();
        HMSLog.i("BaseAdapter", "In constructor, activityWeakReference is " + weakReference + ", activity is " + weakReference.get());
    }

    public static BaseCallBack a(BaseAdapter baseAdapter) {
        BaseCallBack baseCallBack = baseAdapter.f22549c;
        if (baseCallBack != null) {
            return baseCallBack;
        }
        HMSLog.e("BaseAdapter", "callback null");
        return null;
    }

    public static String c(int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", i10);
        } catch (JSONException e10) {
            HMSLog.e("BaseAdapter", "buildBodyStr failed: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public static void e(BaseAdapter baseAdapter, Activity activity, Parcelable parcelable, final CoreBaseResponse coreBaseResponse) {
        baseAdapter.getClass();
        HMSLog.i("BaseAdapter", "startResolution");
        RequestHeader requestHeader = baseAdapter.f22556j;
        if (requestHeader != null) {
            Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
            mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
            mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
            mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
            HiAnalyticsUtil.getInstance().onNewEvent(baseAdapter.f22555i, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
        }
        if (baseAdapter.f22558l == null) {
            baseAdapter.f22558l = new SystemObserver() { // from class: com.huawei.hms.adapter.BaseAdapter.2
                @Override // com.huawei.hms.adapter.sysobs.SystemObserver
                public boolean onNoticeResult(int i10) {
                    return false;
                }

                @Override // com.huawei.hms.adapter.sysobs.SystemObserver
                public boolean onSolutionResult(Intent intent, String str) {
                    boolean zIsEmpty = TextUtils.isEmpty(str);
                    BaseAdapter baseAdapter2 = BaseAdapter.this;
                    if (zIsEmpty) {
                        HMSLog.e("BaseAdapter", "onSolutionResult but id is null");
                        BaseCallBack baseCallBackA = BaseAdapter.a(baseAdapter2);
                        if (baseCallBackA == null) {
                            HMSLog.e("BaseAdapter", "onSolutionResult baseCallBack null");
                            return true;
                        }
                        baseCallBackA.onError(baseAdapter2.h(-6));
                        return true;
                    }
                    if (!str.equals(baseAdapter2.f22554h)) {
                        return false;
                    }
                    HMSLog.i("BaseAdapter", "onSolutionResult + id is :".concat(str));
                    BaseCallBack baseCallBackA2 = BaseAdapter.a(baseAdapter2);
                    if (baseCallBackA2 == null) {
                        HMSLog.e("BaseAdapter", "onResult baseCallBack null");
                        return true;
                    }
                    long jLongValue = 0;
                    if (intent == null) {
                        HMSLog.e("BaseAdapter", "onSolutionResult but data is null");
                        String strH = baseAdapter2.h(-7);
                        baseAdapter2.d(baseAdapter2.f22555i, baseAdapter2.f22557k, 0L);
                        baseCallBackA2.onError(strH);
                        return true;
                    }
                    if (intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT)) {
                        int intExtra = intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
                        j.r(intExtra, "kit_update_result is ", "BaseAdapter");
                        if (intExtra == 1) {
                            HMSLog.e("BaseAdapter", "kit update success,replay request");
                            baseAdapter2.k();
                        } else {
                            HMSLog.e("BaseAdapter", "kit update failed");
                            baseCallBackA2.onError(baseAdapter2.b(-10, BaseAdapter.c(intExtra)).toJson());
                        }
                        return true;
                    }
                    if (intent.hasExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
                        int intExtra2 = intent.getIntExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, 1001);
                        if (intExtra2 == 1001) {
                            HMSLog.i("BaseAdapter", "privacy_statement_confirm_result agreed: " + intExtra2 + ", replay request");
                            baseAdapter2.k();
                        } else {
                            HMSLog.i("BaseAdapter", "privacy_statement_confirm_result rejected: " + intExtra2);
                            baseCallBackA2.onError(baseAdapter2.b(com.huawei.hms.adapter.internal.CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE, BaseAdapter.c(com.huawei.hms.adapter.internal.CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE)).toJson());
                        }
                        return true;
                    }
                    HMSLog.e("BaseAdapter", "onComplete for on activity result");
                    String stringExtra = intent.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.JSON_HEADER);
                    String stringExtra2 = intent.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.JSON_BODY);
                    Object infoFromJsonobject = JsonUtil.getInfoFromJsonobject(stringExtra, "status_code");
                    Object infoFromJsonobject2 = JsonUtil.getInfoFromJsonobject(stringExtra, "error_code");
                    if (intent.hasExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.HMS_FOREGROUND_RES_UI)) {
                        Object infoFromJsonobject3 = JsonUtil.getInfoFromJsonobject(intent.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.HMS_FOREGROUND_RES_UI), "uiDuration");
                        if (infoFromJsonobject3 instanceof Long) {
                            jLongValue = ((Long) infoFromJsonobject3).longValue();
                        }
                    }
                    boolean z10 = infoFromJsonobject instanceof Integer;
                    Context context = baseAdapter2.f22555i;
                    if (z10 && (infoFromJsonobject2 instanceof Integer)) {
                        int iIntValue = ((Integer) infoFromJsonobject).intValue();
                        baseAdapter2.h(((Integer) infoFromJsonobject2).intValue());
                        baseAdapter2.f22557k.setStatusCode(iIntValue);
                        baseAdapter2.d(context, baseAdapter2.f22557k, jLongValue);
                    } else {
                        baseAdapter2.h(-8);
                        baseAdapter2.d(context, baseAdapter2.f22557k, jLongValue);
                    }
                    baseCallBackA2.onComplete(stringExtra, stringExtra2, null);
                    return true;
                }

                @Override // com.huawei.hms.adapter.sysobs.SystemObserver
                public boolean onUpdateResult(int i10) {
                    return false;
                }
            };
        }
        SystemManager.getSystemNotifier().registerObserver(baseAdapter.f22558l);
        if (Build.VERSION.SDK_INT >= 29) {
            HMSLog.i("BaseAdapter", "postResolutionTimeoutHandle");
            ApkResolutionFailedManager.getInstance().postTask(baseAdapter.f22554h, new Runnable() { // from class: com.huawei.hms.adapter.BaseAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    HMSLog.i("BaseAdapter", "postResolutionTimeoutHandle handle");
                    SystemNotifier systemNotifier = SystemManager.getSystemNotifier();
                    BaseAdapter baseAdapter2 = BaseAdapter.this;
                    systemNotifier.unRegisterObserver(baseAdapter2.f22558l);
                    ApkResolutionFailedManager.getInstance().removeValueOnly(baseAdapter2.f22554h);
                    BaseCallBack baseCallBackA = BaseAdapter.a(baseAdapter2);
                    if (baseCallBackA == null) {
                        HMSLog.e("BaseAdapter", "timeoutRunnable callBack is null");
                    } else {
                        BaseAdapter.g(baseAdapter2, baseCallBackA, coreBaseResponse);
                    }
                }
            });
        }
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, BaseResolutionAdapter.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable(com.huawei.hms.adapter.internal.CommonCode.MapKey.HAS_RESOLUTION, parcelable);
        intentStartBridgeActivity.putExtras(bundle);
        intentStartBridgeActivity.putExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.TRANSACTION_ID, baseAdapter.f22554h);
        long time = new Timestamp(System.currentTimeMillis()).getTime();
        intentStartBridgeActivity.putExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.RESOLUTION_FLAG, time);
        ResolutionFlagUtil.getInstance().saveResolutionFlag(baseAdapter.f22554h, time);
        activity.startActivity(intentStartBridgeActivity);
    }

    public static void f(BaseAdapter baseAdapter, BaseCallBack baseCallBack) {
        Context context = baseAdapter.f22555i;
        HMSPackageManager.getInstance(context).resetMultiServiceState();
        baseCallBack.onError(baseAdapter.b(11, c(11)).toJson());
        if (context == null) {
            HMSLog.e("BaseAdapter", "sendBroadcastAfterResolutionHms, context is null");
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.action.SESSION_INVALID");
        try {
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        } catch (IllegalArgumentException unused) {
            HMSLog.e("BaseAdapter", "IllegalArgumentException when sendBroadcastAfterResolutionHms intent.setPackage");
        }
    }

    public static void g(BaseAdapter baseAdapter, BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse) {
        baseAdapter.getClass();
        HMSLog.i("BaseAdapter", "baseCallBack.onComplete");
        PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
        if (pendingIntent != null) {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), pendingIntent);
            return;
        }
        Intent intentModifyIntentBehaviorsSafe = IntentUtil.modifyIntentBehaviorsSafe(coreBaseResponse.getIntent());
        if (intentModifyIntentBehaviorsSafe != null) {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), intentModifyIntentBehaviorsSafe);
        } else {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), null);
        }
    }

    public static Activity j(BaseAdapter baseAdapter) {
        WeakReference<Activity> weakReference = baseAdapter.f22548b;
        if (weakReference == null) {
            HMSLog.i("BaseAdapter", "activityWeakReference is " + weakReference);
            return null;
        }
        ApiClient apiClient = baseAdapter.f22547a.get();
        if (apiClient == null) {
            HMSLog.i("BaseAdapter", "tmpApi is null");
            return null;
        }
        HMSLog.i("BaseAdapter", "activityWeakReference has " + weakReference.get());
        return Util.getActiveActivity(weakReference.get(), apiClient.getContext());
    }

    public final ResponseWrap b(int i10, String str) {
        i(i10);
        ResponseWrap responseWrap = new ResponseWrap(this.f22557k);
        responseWrap.setBody(str);
        return responseWrap;
    }

    public void baseRequest(String str, String str2, Parcelable parcelable, BaseCallBack baseCallBack) {
        this.f22550d = str;
        this.f22551e = str2;
        this.f22552f = parcelable;
        this.f22553g = baseCallBack;
        WeakReference<ApiClient> weakReference = this.f22547a;
        if (weakReference == null) {
            HMSLog.e("BaseAdapter", "client is null");
            baseCallBack.onError(h(-2));
            return;
        }
        this.f22549c = baseCallBack;
        RequestHeader requestHeader = this.f22556j;
        JsonUtil.jsonToEntity(str, requestHeader);
        CoreBaseRequest coreBaseRequest = new CoreBaseRequest();
        coreBaseRequest.setJsonObject(str2);
        coreBaseRequest.setJsonHeader(str);
        coreBaseRequest.setParcelable(parcelable);
        String apiName = requestHeader.getApiName();
        if (TextUtils.isEmpty(apiName)) {
            HMSLog.e("BaseAdapter", "get uri null");
            baseCallBack.onError(h(-5));
            return;
        }
        String transactionId = requestHeader.getTransactionId();
        this.f22554h = transactionId;
        if (TextUtils.isEmpty(transactionId)) {
            HMSLog.e("BaseAdapter", "get transactionId null");
            baseCallBack.onError(h(-6));
            return;
        }
        StringBuilder sbQ = C1443e.q("in baseRequest + uri is :", apiName, ", transactionId is : ");
        sbQ.append(this.f22554h);
        HMSLog.i("BaseAdapter", sbQ.toString());
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(this.f22555i, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
        new a(weakReference.get(), apiName, coreBaseRequest).setResultCallback(new BaseRequestResultCallback());
    }

    public final void d(Context context, ResponseHeader responseHeader, long j10) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, String.valueOf(j10));
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f22556j.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
    }

    public final String h(int i10) {
        i(i10);
        return this.f22557k.toJson();
    }

    public final void i(int i10) {
        ResponseHeader responseHeader = this.f22557k;
        RequestHeader requestHeader = this.f22556j;
        responseHeader.setTransactionId(requestHeader.getTransactionId());
        this.f22557k.setAppID(requestHeader.getAppID());
        this.f22557k.setApiName(requestHeader.getApiName());
        this.f22557k.setSrvName(requestHeader.getSrvName());
        this.f22557k.setPkgName(requestHeader.getPkgName());
        this.f22557k.setStatusCode(1);
        this.f22557k.setErrorCode(i10);
        this.f22557k.setErrorReason("Core error");
    }

    public final void k() {
        if (this.f22550d == null || this.f22553g == null) {
            return;
        }
        this.f22557k = null;
        this.f22557k = new ResponseHeader();
        baseRequest(this.f22550d, this.f22551e, this.f22552f, this.f22553g);
    }
}
