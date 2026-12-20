package com.huawei.hms.common;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.adapter.AvailableUtil;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.Api.ApiOptions;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.common.internal.ClientSettings;
import com.huawei.hms.common.internal.HmsClient;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.common.internal.ResolveClientBean;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.hianalytics.b;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HuaweiApi<TOption extends Api.ApiOptions> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TOption f22694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f22695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractClientBuilder<?, TOption> f22696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SubAppInfo f22699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakReference<Activity> f22700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22702j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22703k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f22704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RequestManager f22706n;

    public static class RequestHandler<OptionsT extends Api.ApiOptions> implements BaseHmsClient.ConnectionCallbacks, BaseHmsClient.OnConnectionFailedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnyClient f22711b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HuaweiApi<OptionsT> f22713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ResolveClientBean f22714e;
        public final Queue<TaskApiCallbackWrapper> callbackWaitQueue = new LinkedList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedList f22710a = new LinkedList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ConnectionResult f22712c = null;

        public RequestHandler(HuaweiApi<OptionsT> huaweiApi) {
            this.f22713d = huaweiApi;
            this.f22711b = huaweiApi.getClient(RequestManager.getHandler().getLooper(), this);
        }

        public final void a(TaskApiCallbackWrapper taskApiCallbackWrapper) {
            TaskApiCallWrapper taskApiCallWrapper = taskApiCallbackWrapper.f22726a;
            ResponseHeader responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, "Connection Suspended");
            responseHeader.setTransactionId(taskApiCallWrapper.getTaskApiCall().getTransactionId());
            taskApiCallWrapper.getTaskApiCall().onResponse(this.f22711b, responseHeader, null, taskApiCallWrapper.getTaskCompletionSource());
        }

        public final void b(final TaskApiCallWrapper taskApiCallWrapper) {
            HMSLog.i("HuaweiApi", "sendRequest");
            TaskApiCallbackWrapper taskApiCallbackWrapper = new TaskApiCallbackWrapper(taskApiCallWrapper, new AnyClient.CallBack() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final AtomicBoolean f22715a = new AtomicBoolean(true);

                @Override // com.huawei.hms.common.internal.AnyClient.CallBack
                public void onCallback(f fVar, String str) {
                    if (!(fVar instanceof ResponseHeader)) {
                        HMSLog.e("HuaweiApi", "header is not instance of ResponseHeader");
                        return;
                    }
                    ResponseHeader responseHeader = (ResponseHeader) fVar;
                    int errorCode = responseHeader.getErrorCode();
                    RequestHandler requestHandler = RequestHandler.this;
                    if (errorCode == 11) {
                        requestHandler.f22711b.disconnect();
                        HMSLog.i("HuaweiApi", "unbind service");
                    }
                    if (!TextUtils.isEmpty(responseHeader.getResolution())) {
                        HMSLog.e("HuaweiApi", "Response has resolution: " + responseHeader.getResolution());
                    }
                    if (this.f22715a.compareAndSet(true, false)) {
                        b.b(requestHandler.f22713d.getContext(), responseHeader, String.valueOf(requestHandler.f22713d.getKitSdkVersion()));
                    }
                    TaskApiCallWrapper taskApiCallWrapper2 = taskApiCallWrapper;
                    taskApiCallWrapper2.getTaskApiCall().onResponse(requestHandler.f22711b, responseHeader, str, taskApiCallWrapper2.getTaskCompletionSource());
                }
            });
            if (HMSPackageManager.getInstance(this.f22713d.getContext()).isUpdateHmsForThirdPartyDevice()) {
                this.f22711b.disconnect();
            }
            int hmsVersionCode = HMSPackageManager.getInstance(this.f22713d.f22693a).getHmsVersionCode();
            if (hmsVersionCode < 40000000 && hmsVersionCode > 0 && this.f22711b.isConnected() && !this.f22713d.f22705m && ((BaseHmsClient) this.f22711b).getAdapter().getServiceAction().equals("com.huawei.hms.core.aidlservice")) {
                int requestHmsVersionCode = this.f22711b.getRequestHmsVersionCode();
                if (requestHmsVersionCode <= taskApiCallWrapper.getTaskApiCall().getMinApkVersion()) {
                    requestHmsVersionCode = taskApiCallWrapper.getTaskApiCall().getMinApkVersion();
                }
                if (requestHmsVersionCode > hmsVersionCode) {
                    this.f22711b.disconnect();
                }
            }
            if (this.f22711b.isConnected()) {
                HMSLog.i("HuaweiApi", "isConnected:true.");
                BinderAdapter adapter = ((BaseHmsClient) this.f22711b).getAdapter();
                adapter.updateDelayTask();
                ((HmsClient) this.f22711b).setService(e.a.l(adapter.getServiceBinder()));
                postMessage(taskApiCallbackWrapper);
                return;
            }
            HMSLog.i("HuaweiApi", "isConnected:false.");
            this.callbackWaitQueue.add(taskApiCallbackWrapper);
            ConnectionResult connectionResult = this.f22712c;
            if (connectionResult != null && connectionResult.getErrorCode() != 0) {
                HMSLog.i("HuaweiApi", "onConnectionFailed, ErrorCode:" + this.f22712c.getErrorCode());
                onConnectionFailed(this.f22712c);
                return;
            }
            RequestManager.addRequestToQueue(this);
            Object obj = this.f22711b;
            if (obj instanceof BaseHmsClient) {
                ((BaseHmsClient) obj).setInternalRequest(this);
            }
            int minApkVersion = taskApiCallWrapper.getTaskApiCall().getMinApkVersion();
            synchronized (this) {
                if (this.f22711b.isConnected()) {
                    HMSLog.d("HuaweiApi", "client is connected");
                    return;
                }
                if (this.f22711b.isConnecting()) {
                    HMSLog.d("HuaweiApi", "client is isConnecting");
                    return;
                }
                if (this.f22713d.getActivity() != null) {
                    if (this.f22714e == null) {
                        this.f22714e = new ResolveClientBean(this.f22711b, minApkVersion);
                    }
                    if (BindResolveClients.getInstance().isClientRegistered(this.f22714e)) {
                        HMSLog.i("HuaweiApi", "mResolveClientBean has already register, return!");
                        return;
                    }
                    BindResolveClients.getInstance().register(this.f22714e);
                }
                this.f22711b.connect(minApkVersion);
            }
        }

        public AnyClient getClient() {
            return this.f22711b;
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnected() {
            HMSLog.i("HuaweiApi", "onConnected");
            BindResolveClients.getInstance().unRegister(this.f22714e);
            this.f22714e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.4
                @Override // java.lang.Runnable
                public void run() {
                    RequestHandler requestHandler = RequestHandler.this;
                    requestHandler.f22712c = null;
                    requestHandler.f22710a.clear();
                    Iterator<TaskApiCallbackWrapper> it = requestHandler.callbackWaitQueue.iterator();
                    while (it.hasNext()) {
                        requestHandler.postMessage(it.next());
                    }
                    requestHandler.callbackWaitQueue.clear();
                }
            });
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.OnConnectionFailedListener
        public void onConnectionFailed(final ConnectionResult connectionResult) {
            HMSLog.i("HuaweiApi", "onConnectionFailed");
            BindResolveClients.getInstance().unRegister(this.f22714e);
            this.f22714e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.3
                /* JADX WARN: Code duplicated, block: B:19:0x0059  */
                /* JADX WARN: Code duplicated, block: B:25:0x006b  */
                /* JADX WARN: Code duplicated, block: B:26:0x006d  */
                @Override // java.lang.Runnable
                public void run() {
                    RequestHandler requestHandler = RequestHandler.this;
                    ConnectionResult connectionResult2 = connectionResult;
                    requestHandler.f22712c = connectionResult2;
                    Iterator<TaskApiCallbackWrapper> it = requestHandler.callbackWaitQueue.iterator();
                    boolean z10 = true;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        AnyClient anyClient = requestHandler.f22711b;
                        if (!zHasNext) {
                            requestHandler.callbackWaitQueue.clear();
                            requestHandler.f22710a.clear();
                            requestHandler.f22712c = null;
                            anyClient.disconnect();
                            return;
                        }
                        TaskApiCallWrapper taskApiCallWrapper = it.next().f22726a;
                        StringBuilder sb2 = new StringBuilder("Connection Failed:");
                        HuaweiApi<OptionsT> huaweiApi = requestHandler.f22713d;
                        String str = "get update result, but has other error codes";
                        if (Util.isAvailableLibExist(huaweiApi.getContext())) {
                            int errorCode = connectionResult2.getErrorCode();
                            if (errorCode != -1) {
                                if (errorCode == 3) {
                                    str = "HuaWei Mobile Service is disabled";
                                } else if (errorCode == 8) {
                                    str = "internal error";
                                } else if (errorCode == 10) {
                                    str = "application configuration error, please developer check configuration";
                                } else if (errorCode == 13) {
                                    str = "update cancelled";
                                } else if (errorCode != 21) {
                                    switch (errorCode) {
                                        case 25:
                                            str = "failed to get update result";
                                            break;
                                        case 26:
                                            str = "update failed, because no activity incoming, can't pop update page";
                                            break;
                                        case 27:
                                            str = "there is already an update popup at the front desk, but it hasn't been clicked or it is not effective for a while";
                                            break;
                                        default:
                                            str = "unknown errorReason";
                                            break;
                                    }
                                } else {
                                    str = "device is too old to be support";
                                }
                            }
                        } else {
                            int errorCode2 = connectionResult2.getErrorCode();
                            if (errorCode2 != -1) {
                                if (errorCode2 == 8) {
                                    str = "internal error";
                                } else if (errorCode2 != 10) {
                                    str = "unknown errorReason";
                                } else {
                                    str = "application configuration error, please developer check configuration";
                                }
                            }
                        }
                        sb2.append(str);
                        sb2.append("(");
                        sb2.append(connectionResult2.getErrorCode());
                        sb2.append(")");
                        ResponseHeader responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, sb2.toString());
                        responseHeader.setTransactionId(taskApiCallWrapper.getTaskApiCall().getTransactionId());
                        b.b(huaweiApi.getContext(), responseHeader, String.valueOf(huaweiApi.getKitSdkVersion()));
                        if (requestHandler.f22712c.getResolution() != null && z10) {
                            responseHeader.setParcelable(requestHandler.f22712c.getResolution());
                            if (Util.isAvailableLibExist(huaweiApi.getContext()) && requestHandler.f22712c.getErrorCode() == 26) {
                                responseHeader.setResolution(CommonCode.Resolution.HAS_RESOLUTION);
                            }
                            z10 = false;
                        }
                        int errorCode3 = requestHandler.f22712c.getErrorCode();
                        if (errorCode3 == 30 || errorCode3 == 31) {
                            responseHeader.setErrorCode(errorCode3);
                        }
                        taskApiCallWrapper.getTaskApiCall().onResponse(anyClient, responseHeader, null, taskApiCallWrapper.getTaskCompletionSource());
                    }
                }
            });
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnectionSuspended(int i10) {
            HMSLog.i("HuaweiApi", "onConnectionSuspended");
            BindResolveClients.getInstance().unRegister(this.f22714e);
            this.f22714e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.5
                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb2 = new StringBuilder("wait queue size = ");
                    RequestHandler requestHandler = RequestHandler.this;
                    sb2.append(requestHandler.callbackWaitQueue.size());
                    HMSLog.i("HuaweiApi", sb2.toString());
                    StringBuilder sb3 = new StringBuilder("run queue size = ");
                    LinkedList linkedList = requestHandler.f22710a;
                    sb3.append(linkedList.size());
                    HMSLog.i("HuaweiApi", sb3.toString());
                    Iterator<TaskApiCallbackWrapper> it = requestHandler.callbackWaitQueue.iterator();
                    while (it.hasNext()) {
                        requestHandler.a(it.next());
                    }
                    Iterator it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        requestHandler.a((TaskApiCallbackWrapper) it2.next());
                    }
                    requestHandler.callbackWaitQueue.clear();
                    linkedList.clear();
                    requestHandler.f22712c = null;
                    requestHandler.f22711b.disconnect();
                }
            });
        }

        public void postMessage(final TaskApiCallbackWrapper taskApiCallbackWrapper) {
            RequestManager.addToConnectedReqMap(taskApiCallbackWrapper.f22726a.getTaskApiCall().getTransactionId(), this);
            this.f22710a.add(taskApiCallbackWrapper);
            TaskApiCallWrapper taskApiCallWrapper = taskApiCallbackWrapper.f22726a;
            String uri = taskApiCallWrapper.getTaskApiCall().getUri();
            HuaweiApi<OptionsT> huaweiApi = this.f22713d;
            Context context = huaweiApi.f22695c;
            if (context == null) {
                context = huaweiApi.getContext();
            }
            String packageName = context.getPackageName();
            Context context2 = huaweiApi.f22695c;
            if (context2 != null) {
                String appId = Util.getAppId(context2);
                huaweiApi.f22697e = appId;
                huaweiApi.f22698f = appId;
            }
            final RequestHeader requestHeader = new RequestHeader();
            requestHeader.setSrvName(uri.split("\\.")[0]);
            requestHeader.setApiName(uri);
            requestHeader.setAppID(huaweiApi.getAppID() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + huaweiApi.getSubAppID());
            requestHeader.setPkgName(packageName);
            AnyClient anyClient = this.f22711b;
            requestHeader.setSessionId(anyClient.getSessionId());
            TaskApiCall taskApiCall = taskApiCallWrapper.getTaskApiCall();
            String transactionId = taskApiCall.getTransactionId();
            if (TextUtils.isEmpty(transactionId)) {
                transactionId = TransactionIdCreater.getId(huaweiApi.getAppID(), uri);
            }
            requestHeader.setTransactionId(transactionId);
            requestHeader.setParcelable(taskApiCall.getParcelable());
            requestHeader.setKitSdkVersion(huaweiApi.getKitSdkVersion());
            requestHeader.setApiLevel(Math.max(huaweiApi.getApiLevel(), taskApiCall.getApiLevel()));
            anyClient.post(requestHeader, taskApiCall.getRequestJson(), new AnyClient.CallBack() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.2
                @Override // com.huawei.hms.common.internal.AnyClient.CallBack
                public void onCallback(f fVar, String str) {
                    AnyClient.CallBack callBack = taskApiCallbackWrapper.f22727b;
                    if (callBack != null) {
                        callBack.onCallback(fVar, str);
                    }
                    RequestManager.removeReqByTransId(requestHeader.getTransactionId());
                    RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            RequestHandler.this.f22710a.remove(taskApiCallbackWrapper);
                        }
                    });
                }
            });
        }
    }

    public static class TaskApiCallbackWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TaskApiCallWrapper f22726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnyClient.CallBack f22727b;

        public TaskApiCallbackWrapper(TaskApiCallWrapper taskApiCallWrapper, AnyClient.CallBack callBack) {
            this.f22726a = taskApiCallWrapper;
            this.f22727b = callBack;
        }
    }

    public static class a<OptionsT extends Api.ApiOptions> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HuaweiApi<OptionsT> f22728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TaskApiCallWrapper f22729b;

        public a(HuaweiApi<OptionsT> huaweiApi, TaskApiCallWrapper taskApiCallWrapper) {
            this.f22728a = huaweiApi;
            this.f22729b = taskApiCallWrapper;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0061 A[ADDED_TO_REGION] */
        @Override // java.lang.Runnable
        public void run() {
            AnyClient client;
            String string;
            ResponseHeader responseHeader;
            p214n8.e taskCompletionSource;
            TaskApiCallWrapper taskApiCallWrapper = this.f22729b;
            RequestHandler requestHandler = new RequestHandler(this.f22728a);
            try {
                requestHandler.b(taskApiCallWrapper);
            } catch (Throwable th) {
                HMSLog.e("HuaweiApi", "sendRequest has exception", th);
                TaskApiCall taskApiCall = null;
                try {
                    client = requestHandler.getClient();
                    try {
                        responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.INTERNAL_ERROR, th.getMessage());
                        try {
                            string = new JSONObject().toString();
                            try {
                                taskCompletionSource = taskApiCallWrapper.getTaskCompletionSource();
                                try {
                                    taskApiCall = taskApiCallWrapper.getTaskApiCall();
                                } catch (Throwable th2) {
                                    th = th2;
                                    HMSLog.e("HuaweiApi", "<notifyCpException> " + th.getMessage());
                                    if (client != null) {
                                    }
                                    HMSLog.e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                taskCompletionSource = null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            string = null;
                            taskCompletionSource = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        string = null;
                        responseHeader = null;
                        taskCompletionSource = null;
                        HMSLog.e("HuaweiApi", "<notifyCpException> " + th.getMessage());
                        if (client != null || responseHeader == null || string == null || taskCompletionSource == null || taskApiCall == null) {
                            HMSLog.e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
                        } else {
                            taskApiCall.onResponse(client, responseHeader, string, taskCompletionSource);
                            return;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    client = null;
                }
                if (client != null) {
                }
                HMSLog.e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
            }
        }
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f22700h = new WeakReference<>(activity);
        a(activity, toption, abstractClientBuilder, 0, null);
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i10) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f22700h = new WeakReference<>(activity);
        a(activity, toption, abstractClientBuilder, i10, null);
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i10, String str) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f22700h = new WeakReference<>(activity);
        a(activity, toption, abstractClientBuilder, i10, str);
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        a(context, toption, abstractClientBuilder, 0, null);
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i10) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        a(context, toption, abstractClientBuilder, i10, null);
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i10, String str) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        a(context, toption, abstractClientBuilder, i10, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Context context, Api.ApiOptions apiOptions, AbstractClientBuilder abstractClientBuilder, int i10, String str) {
        this.f22693a = context.getApplicationContext();
        this.f22694b = apiOptions;
        this.f22696d = abstractClientBuilder;
        String appId = Util.getAppId(context);
        this.f22697e = appId;
        this.f22698f = appId;
        this.f22699g = new SubAppInfo("");
        this.f22701i = i10;
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(this.f22697e)) {
                HMSLog.e("HuaweiApi", "subAppId is host appid");
            } else {
                HMSLog.i("HuaweiApi", "subAppId is ".concat(str));
                this.f22699g = new SubAppInfo(str);
            }
        }
        HMSBIInitializer.getInstance(context).initBI();
        if (Util.isAvailableLibExist(context)) {
            AvailableUtil.asyncCheckHmsUpdateInfo(context);
        }
    }

    @Deprecated
    public Task<Boolean> disconnectService() {
        final p214n8.e eVar = new p214n8.e();
        RequestManager.getInstance();
        RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.1
            @Override // java.lang.Runnable
            public void run() {
                HuaweiApi huaweiApi = this;
                p214n8.e eVar2 = eVar;
                HuaweiApi.this.getClass();
                HMSLog.i("HuaweiApi", "innerDisconnect.");
                try {
                    huaweiApi.getClient(RequestManager.getHandler().getLooper(), null).disconnect();
                    eVar2.b(Boolean.TRUE);
                } catch (Exception e10) {
                    HMSLog.w("HuaweiApi", "disconnect the binder failed for:" + e10.getMessage());
                }
            }
        });
        return eVar.f33671a;
    }

    public <TResult, TClient extends AnyClient> Task<TResult> doWrite(TaskApiCall<TClient, TResult> taskApiCall) {
        this.f22703k = true;
        if (taskApiCall == null) {
            HMSLog.e("HuaweiApi", "in doWrite:taskApiCall is null");
            p214n8.e eVar = new p214n8.e();
            eVar.a(new ApiException(Status.FAILURE));
            return eVar.f33671a;
        }
        String subAppID = TextUtils.isEmpty(this.f22699g.getSubAppID()) ? this.f22698f : this.f22699g.getSubAppID();
        Context context = this.f22693a;
        String uri = taskApiCall.getUri();
        String transactionId = taskApiCall.getTransactionId();
        String strValueOf = String.valueOf(getKitSdkVersion());
        HashMap mapA = com.huawei.hms.support.hianalytics.a.a(context, uri);
        mapA.put("appid", subAppID);
        if (TextUtils.isEmpty(transactionId)) {
            transactionId = TransactionIdCreater.getId(subAppID, uri);
        }
        mapA.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, transactionId);
        mapA.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        if (!TextUtils.isEmpty(strValueOf)) {
            mapA.put("version", HiAnalyticsUtil.versionCodeToName(strValueOf));
        }
        mapA.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_API_CALLED, mapA);
        if (this.f22706n == null) {
            this.f22706n = RequestManager.getInstance();
        }
        p214n8.e eVar2 = taskApiCall.getToken() == null ? new p214n8.e() : new p214n8.e(taskApiCall.getToken());
        RequestManager.getHandler().post(new a(this, new TaskApiCallWrapper(taskApiCall, eVar2)));
        return eVar2.f33671a;
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.f22700h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getApiLevel() {
        return this.f22702j;
    }

    public String getAppID() {
        return this.f22698f;
    }

    public AnyClient getClient(Looper looper, RequestHandler requestHandler) {
        AbstractClientBuilder<?, TOption> abstractClientBuilder = this.f22696d;
        Context context = this.f22693a;
        ClientSettings clientSettings = new ClientSettings(context.getPackageName(), this.f22693a.getClass().getName(), Collections.emptyList(), this.f22697e, null, this.f22699g);
        if (!this.f22705m) {
            String hMSPackageNameForMultiService = HMSPackageManager.getInstance(this.f22693a).getHMSPackageNameForMultiService();
            if (TextUtils.isEmpty(hMSPackageNameForMultiService)) {
                hMSPackageNameForMultiService = "com.huawei.hwid";
            }
            this.f22704l = hMSPackageNameForMultiService;
            HMSLog.i("HuaweiApi", "No setInnerHms, hms pkg name is " + this.f22704l);
        }
        clientSettings.setInnerHmsPkg(this.f22704l);
        clientSettings.setUseInnerHms(this.f22705m);
        WeakReference<Activity> weakReference = this.f22700h;
        if (weakReference != null) {
            clientSettings.setCpActivity(weakReference.get());
        }
        return abstractClientBuilder.buildClient(context, clientSettings, requestHandler, requestHandler);
    }

    public Context getContext() {
        return this.f22693a;
    }

    public int getKitSdkVersion() {
        return this.f22701i;
    }

    public TOption getOption() {
        return this.f22694b;
    }

    public String getSubAppID() {
        return this.f22699g.getSubAppID();
    }

    public void setApiLevel(int i10) {
        this.f22702j = i10;
    }

    public void setHostContext(Context context) {
        this.f22695c = context;
    }

    public void setInnerHms() {
        this.f22704l = this.f22693a.getPackageName();
        this.f22705m = true;
        HMSLog.i("HuaweiApi", "<setInnerHms> init inner hms pkg info:" + this.f22704l);
    }

    public void setKitSdkVersion(int i10) {
        this.f22701i = i10;
    }

    public void setSubAppId(String str) throws ApiException {
        if (!setSubAppInfo(new SubAppInfo(str))) {
            throw new ApiException(Status.FAILURE);
        }
    }

    @Deprecated
    public boolean setSubAppInfo(SubAppInfo subAppInfo) {
        HMSLog.i("HuaweiApi", "Enter setSubAppInfo");
        SubAppInfo subAppInfo2 = this.f22699g;
        if (subAppInfo2 != null && !TextUtils.isEmpty(subAppInfo2.getSubAppID())) {
            HMSLog.e("HuaweiApi", "subAppInfo is already set");
            return false;
        }
        if (subAppInfo == null) {
            HMSLog.e("HuaweiApi", "subAppInfo is null");
            return false;
        }
        String subAppID = subAppInfo.getSubAppID();
        if (TextUtils.isEmpty(subAppID)) {
            HMSLog.e("HuaweiApi", "subAppId is empty");
            return false;
        }
        if (subAppID.equals(this.f22697e)) {
            HMSLog.e("HuaweiApi", "subAppId is host appid");
            return false;
        }
        if (this.f22703k) {
            HMSLog.e("HuaweiApi", "Client has sent request to Huawei Mobile Services, setting subAppId is not allowed");
            return false;
        }
        this.f22699g = new SubAppInfo(subAppInfo);
        return true;
    }
}
