package com.huawei.hms.common.internal;

import E.z;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.InnerBinderAdapter;
import com.huawei.hms.adapter.OuterBinderAdapter;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.api.IPCTransport;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseHmsClient implements AidlApiClient {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f22755i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicInteger f22756j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicInteger f22757k = new AtomicInteger(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static BinderAdapter f22758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static BinderAdapter f22759m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClientSettings f22762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile e f22763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConnectionCallbacks f22765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnConnectionFailedListener f22766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HuaweiApi.RequestHandler f22767h;

    public interface ConnectionCallbacks {
        public static final int CAUSE_API_CLIENT_EXPIRED = 3;
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected();

        void onConnectionSuspended(int i10);
    }

    public static final class ConnectionResultWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HuaweiApi.RequestHandler f22772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConnectionResult f22773b;

        public ConnectionResultWrapper(HuaweiApi.RequestHandler requestHandler, ConnectionResult connectionResult) {
            this.f22772a = requestHandler;
            this.f22773b = connectionResult;
        }

        public ConnectionResult getConnectionResult() {
            return this.f22773b;
        }

        public HuaweiApi.RequestHandler getRequest() {
            return this.f22772a;
        }
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public BaseHmsClient(Context context, ClientSettings clientSettings, OnConnectionFailedListener onConnectionFailedListener, ConnectionCallbacks connectionCallbacks) {
        this.f22760a = context;
        this.f22762c = clientSettings;
        if (clientSettings != null) {
            this.f22761b = clientSettings.getAppID();
        }
        this.f22766g = onConnectionFailedListener;
        this.f22765f = connectionCallbacks;
    }

    public final void a() {
        ClientSettings clientSettings = this.f22762c;
        String innerHmsPkg = clientSettings.getInnerHmsPkg();
        String serviceAction = getServiceAction();
        HMSLog.i("BaseHmsClient", "enter bindCoreService, packageName is " + innerHmsPkg + ", serviceAction is " + serviceAction);
        boolean zIsUseInnerHms = clientSettings.isUseInnerHms();
        Context context = this.f22760a;
        if (zIsUseInnerHms) {
            f22759m = InnerBinderAdapter.getInstance(context, serviceAction, innerHmsPkg);
            if (!isConnected()) {
                e(5);
                f22759m.binder(new BinderAdapter.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1
                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onBinderFailed(int i10) {
                        onBinderFailed(i10, null);
                    }

                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onBinderFailed(int i10, Intent intent) {
                        if (intent == null) {
                            HMSLog.i("BaseHmsClient", "onBinderFailed: intent is null!");
                            BaseHmsClient baseHmsClient = BaseHmsClient.this;
                            ConnectionResult connectionResult = new ConnectionResult(10, (PendingIntent) null);
                            Object obj = BaseHmsClient.f22755i;
                            baseHmsClient.d(connectionResult);
                            BaseHmsClient.this.f22763d = null;
                            return;
                        }
                        Activity activeActivity = Util.getActiveActivity(BaseHmsClient.this.f22762c.getCpActivity(), BaseHmsClient.this.getContext());
                        if (activeActivity == null) {
                            HMSLog.i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
                            BaseHmsClient.this.d(new ConnectionResult(10, PendingIntent.getActivity(BaseHmsClient.this.f22760a, 11, intent, 67108864)));
                            BaseHmsClient.this.f22763d = null;
                            return;
                        }
                        HMSLog.i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
                        long time = new Timestamp(System.currentTimeMillis()).getTime();
                        FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new FailedBinderCallBack.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1.1
                            @Override // com.huawei.hms.api.FailedBinderCallBack.BinderCallBack
                            public void binderCallBack(int i11) {
                                if (i11 != 0) {
                                    BaseHmsClient baseHmsClient2 = BaseHmsClient.this;
                                    ConnectionResult connectionResult2 = new ConnectionResult(10, (PendingIntent) null);
                                    Object obj2 = BaseHmsClient.f22755i;
                                    baseHmsClient2.d(connectionResult2);
                                    BaseHmsClient.this.f22763d = null;
                                }
                            }
                        });
                        intent.putExtra(FailedBinderCallBack.CALLER_ID, time);
                        activeActivity.startActivity(intent);
                    }

                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onNullBinding(ComponentName componentName) {
                        BaseHmsClient baseHmsClient = BaseHmsClient.this;
                        baseHmsClient.e(1);
                        baseHmsClient.b(10);
                    }

                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        HMSLog.i("BaseHmsClient", "Enter onServiceConnected.");
                        BaseHmsClient.this.connectedInternal(iBinder);
                    }

                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onServiceDisconnected(ComponentName componentName) {
                        HMSLog.i("BaseHmsClient", "Enter onServiceDisconnected.");
                        BaseHmsClient baseHmsClient = BaseHmsClient.this;
                        baseHmsClient.e(1);
                        RequestManager.getHandler().sendEmptyMessage(RequestManager.NOTIFY_CONNECT_SUSPENDED);
                        ConnectionCallbacks connectionCallbacks = baseHmsClient.f22765f;
                        if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
                            return;
                        }
                        connectionCallbacks.onConnectionSuspended(1);
                    }

                    @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                    public void onTimedDisconnected() {
                        BaseHmsClient baseHmsClient = BaseHmsClient.this;
                        baseHmsClient.e(6);
                        ConnectionCallbacks connectionCallbacks = baseHmsClient.f22765f;
                        if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
                            return;
                        }
                        connectionCallbacks.onConnectionSuspended(1);
                    }
                });
                return;
            } else {
                HMSLog.i("BaseHmsClient", "The binder is already connected.");
                getAdapter().updateDelayTask();
                connectedInternal(getAdapter().getServiceBinder());
                return;
            }
        }
        f22758l = OuterBinderAdapter.getInstance(context, serviceAction, innerHmsPkg);
        if (!isConnected()) {
            e(5);
            f22758l.binder(new BinderAdapter.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1
                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onBinderFailed(int i10) {
                    onBinderFailed(i10, null);
                }

                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onBinderFailed(int i10, Intent intent) {
                    if (intent == null) {
                        HMSLog.i("BaseHmsClient", "onBinderFailed: intent is null!");
                        BaseHmsClient baseHmsClient = BaseHmsClient.this;
                        ConnectionResult connectionResult = new ConnectionResult(10, (PendingIntent) null);
                        Object obj = BaseHmsClient.f22755i;
                        baseHmsClient.d(connectionResult);
                        BaseHmsClient.this.f22763d = null;
                        return;
                    }
                    Activity activeActivity = Util.getActiveActivity(BaseHmsClient.this.f22762c.getCpActivity(), BaseHmsClient.this.getContext());
                    if (activeActivity == null) {
                        HMSLog.i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
                        BaseHmsClient.this.d(new ConnectionResult(10, PendingIntent.getActivity(BaseHmsClient.this.f22760a, 11, intent, 67108864)));
                        BaseHmsClient.this.f22763d = null;
                        return;
                    }
                    HMSLog.i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
                    long time = new Timestamp(System.currentTimeMillis()).getTime();
                    FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new FailedBinderCallBack.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1.1
                        @Override // com.huawei.hms.api.FailedBinderCallBack.BinderCallBack
                        public void binderCallBack(int i11) {
                            if (i11 != 0) {
                                BaseHmsClient baseHmsClient2 = BaseHmsClient.this;
                                ConnectionResult connectionResult2 = new ConnectionResult(10, (PendingIntent) null);
                                Object obj2 = BaseHmsClient.f22755i;
                                baseHmsClient2.d(connectionResult2);
                                BaseHmsClient.this.f22763d = null;
                            }
                        }
                    });
                    intent.putExtra(FailedBinderCallBack.CALLER_ID, time);
                    activeActivity.startActivity(intent);
                }

                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onNullBinding(ComponentName componentName) {
                    BaseHmsClient baseHmsClient = BaseHmsClient.this;
                    baseHmsClient.e(1);
                    baseHmsClient.b(10);
                }

                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    HMSLog.i("BaseHmsClient", "Enter onServiceConnected.");
                    BaseHmsClient.this.connectedInternal(iBinder);
                }

                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onServiceDisconnected(ComponentName componentName) {
                    HMSLog.i("BaseHmsClient", "Enter onServiceDisconnected.");
                    BaseHmsClient baseHmsClient = BaseHmsClient.this;
                    baseHmsClient.e(1);
                    RequestManager.getHandler().sendEmptyMessage(RequestManager.NOTIFY_CONNECT_SUSPENDED);
                    ConnectionCallbacks connectionCallbacks = baseHmsClient.f22765f;
                    if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
                        return;
                    }
                    connectionCallbacks.onConnectionSuspended(1);
                }

                @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
                public void onTimedDisconnected() {
                    BaseHmsClient baseHmsClient = BaseHmsClient.this;
                    baseHmsClient.e(6);
                    ConnectionCallbacks connectionCallbacks = baseHmsClient.f22765f;
                    if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
                        return;
                    }
                    connectionCallbacks.onConnectionSuspended(1);
                }
            });
        } else {
            HMSLog.i("BaseHmsClient", "The binder is already connected.");
            getAdapter().updateDelayTask();
            connectedInternal(getAdapter().getServiceBinder());
        }
    }

    public final void b(int i10) {
        HMSLog.i("BaseHmsClient", "notifyFailed result: " + i10);
        Message message = new Message();
        message.what = RequestManager.NOTIFY_CONNECT_FAILED;
        message.obj = new ConnectionResultWrapper(this.f22767h, new ConnectionResult(i10));
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f22766g;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i10));
    }

    public final void c(int i10, boolean z10) {
        HMSLog.i("BaseHmsClient", "====== HMSSDK version: 61300303 ======");
        ClientSettings clientSettings = this.f22762c;
        int i11 = (clientSettings.isUseInnerHms() ? f22757k : f22756j).get();
        j.r(i11, "Enter connect, Connection Status: ", "BaseHmsClient");
        if (z10 || !(i11 == 3 || i11 == 5)) {
            if (getMinApkVersion() > i10) {
                i10 = getMinApkVersion();
            }
            StringBuilder sbK = z.k(i10, "connect minVersion:", " packageName:");
            sbK.append(clientSettings.getInnerHmsPkg());
            HMSLog.i("BaseHmsClient", sbK.toString());
            Context context = this.f22760a;
            if (context.getPackageName().equals(clientSettings.getInnerHmsPkg())) {
                HMSLog.i("BaseHmsClient", "service packageName is same, bind core service return");
                a();
                return;
            }
            if (!Util.isAvailableLibExist(context)) {
                int iIsHuaweiMobileServicesAvailable = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context, i10);
                j.r(iIsHuaweiMobileServicesAvailable, "HuaweiApiAvailability check available result: ", "BaseHmsClient");
                if (iIsHuaweiMobileServicesAvailable == 0) {
                    a();
                    return;
                } else {
                    b(iIsHuaweiMobileServicesAvailable);
                    return;
                }
            }
            AvailableAdapter availableAdapter = new AvailableAdapter(i10);
            int iIsHuaweiMobileServicesAvailable2 = availableAdapter.isHuaweiMobileServicesAvailable(context);
            j.r(iIsHuaweiMobileServicesAvailable2, "check available result: ", "BaseHmsClient");
            if (iIsHuaweiMobileServicesAvailable2 == 0) {
                a();
                return;
            }
            if (availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable2)) {
                HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start resolution now.");
                HMSLog.i("BaseHmsClient", "enter HmsCore resolution");
                if (!clientSettings.isHasActivity()) {
                    d(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(context, iIsHuaweiMobileServicesAvailable2, 0)));
                    return;
                }
                Activity activeActivity = Util.getActiveActivity(clientSettings.getCpActivity(), getContext());
                if (activeActivity != null) {
                    availableAdapter.startResolution(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.3
                        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                        public void onComplete(int i12) {
                            BaseHmsClient baseHmsClient = BaseHmsClient.this;
                            if (i12 == 0 && HMSPackageManager.getInstance(baseHmsClient.f22760a).getHMSPackageStatesForMultiService() == PackageManagerHelper.PackageStates.ENABLED) {
                                baseHmsClient.a();
                            } else {
                                Object obj = BaseHmsClient.f22755i;
                                baseHmsClient.b(i12);
                            }
                        }
                    });
                    return;
                } else {
                    b(26);
                    return;
                }
            }
            if (!availableAdapter.isUserNoticeError(iIsHuaweiMobileServicesAvailable2)) {
                HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail: " + iIsHuaweiMobileServicesAvailable2 + " is not resolvable.");
                b(iIsHuaweiMobileServicesAvailable2);
                return;
            }
            HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start notice now.");
            HMSLog.i("BaseHmsClient", "enter notice");
            if (!clientSettings.isHasActivity()) {
                if (iIsHuaweiMobileServicesAvailable2 == 29) {
                    iIsHuaweiMobileServicesAvailable2 = 9;
                }
                d(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(context, iIsHuaweiMobileServicesAvailable2, 0)));
            } else {
                Activity activeActivity2 = Util.getActiveActivity(clientSettings.getCpActivity(), getContext());
                if (activeActivity2 != null) {
                    availableAdapter.startNotice(activeActivity2, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.2
                        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                        public void onComplete(int i12) {
                            Object obj = BaseHmsClient.f22755i;
                            BaseHmsClient.this.b(i12);
                        }
                    });
                } else {
                    b(26);
                }
            }
        }
    }

    public void connect(int i10) {
        c(i10, false);
    }

    public void connect(int i10, boolean z10) {
        c(i10, z10);
    }

    public void connectedInternal(IBinder iBinder) {
        this.f22763d = e.a.l(iBinder);
        if (this.f22763d != null) {
            onConnecting();
            return;
        }
        HMSLog.e("BaseHmsClient", "mService is null, try to unBind.");
        HMSLog.w("BaseHmsClient", "Failed to get service as interface, trying to unbind.");
        if (this.f22762c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f22759m;
            if (binderAdapter == null) {
                HMSLog.w("BaseHmsClient", "mInnerBinderAdapter is null.");
                return;
            }
            binderAdapter.unBind();
        } else {
            BinderAdapter binderAdapter2 = f22758l;
            if (binderAdapter2 == null) {
                HMSLog.w("BaseHmsClient", "mOuterBinderAdapter is null.");
                return;
            }
            binderAdapter2.unBind();
        }
        e(1);
        b(10);
    }

    public final void d(ConnectionResult connectionResult) {
        HMSLog.i("BaseHmsClient", "notifyFailed result: " + connectionResult.getErrorCode());
        Message message = new Message();
        message.what = RequestManager.NOTIFY_CONNECT_FAILED;
        HuaweiApi.RequestHandler requestHandler = this.f22767h;
        this.f22767h = null;
        message.obj = new ConnectionResultWrapper(requestHandler, connectionResult);
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f22766g;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(connectionResult);
    }

    public void disconnect() {
        int i10 = (this.f22762c.isUseInnerHms() ? f22757k : f22756j).get();
        j.r(i10, "Enter disconnect, Connection Status: ", "BaseHmsClient");
        if (i10 != 3) {
            if (i10 != 5) {
                return;
            }
            synchronized (f22755i) {
            }
            e(1);
            return;
        }
        if (this.f22762c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f22759m;
            if (binderAdapter != null) {
                binderAdapter.unBind();
            }
        } else {
            BinderAdapter binderAdapter2 = f22758l;
            if (binderAdapter2 != null) {
                binderAdapter2.unBind();
            }
        }
        e(1);
    }

    public final void e(int i10) {
        if (this.f22762c.isUseInnerHms()) {
            f22757k.set(i10);
        } else {
            f22756j.set(i10);
        }
    }

    public BinderAdapter getAdapter() {
        StringBuilder sb2 = new StringBuilder("getAdapter:isInner:");
        ClientSettings clientSettings = this.f22762c;
        sb2.append(clientSettings.isUseInnerHms());
        sb2.append(", mInnerBinderAdapter:");
        sb2.append(f22759m);
        sb2.append(", mOuterBinderAdapter:");
        sb2.append(f22758l);
        HMSLog.i("BaseHmsClient", sb2.toString());
        return clientSettings.isUseInnerHms() ? f22759m : f22758l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        return this.f22762c.getApiName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f22761b;
    }

    public int getConnectionStatus() {
        return (this.f22762c.isUseInnerHms() ? f22757k : f22756j).get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f22760a;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f22762c.getCpID();
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f22762c.getClientPackageName();
    }

    public int getRequestHmsVersionCode() {
        return getMinApkVersion();
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public e getService() {
        return this.f22763d;
    }

    public String getServiceAction() {
        HMSPackageManager hMSPackageManager = HMSPackageManager.getInstance(this.f22760a);
        return this.f22762c.isUseInnerHms() ? hMSPackageManager.getInnerServiceAction() : hMSPackageManager.getServiceAction();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.f22764e;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public SubAppInfo getSubAppInfo() {
        return this.f22762c.getSubAppID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        return !this.f22762c.isUseInnerHms() ? f22756j.get() != 3 : f22757k.get() != 3;
    }

    public boolean isConnecting() {
        return (this.f22762c.isUseInnerHms() ? f22757k : f22756j).get() == 5;
    }

    public void onConnecting() {
        e(3);
        RequestManager.getHandler().sendEmptyMessage(RequestManager.NOTIFY_CONNECT_SUCCESS);
        ConnectionCallbacks connectionCallbacks = this.f22765f;
        if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        connectionCallbacks.onConnected();
    }

    public final void setInternalRequest(HuaweiApi.RequestHandler requestHandler) {
        this.f22767h = requestHandler;
    }

    public void setService(e eVar) {
        this.f22763d = eVar;
    }
}
