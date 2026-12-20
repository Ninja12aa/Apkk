package com.huawei.hms.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.api.ConnectionPostProcessor;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.core.aidl.i;
import com.huawei.hms.core.aidl.j;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.core.ConnectService;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CheckConnectInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.entity.core.ConnectInfo;
import com.huawei.hms.support.api.entity.core.ConnectResp;
import com.huawei.hms.support.api.entity.core.DisconnectInfo;
import com.huawei.hms.support.api.entity.core.DisconnectResp;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HuaweiApiClientImpl extends HuaweiApiClient implements InnerApiClient, ServiceConnection {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Object f22620A = new Object();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Object f22621B = new Object();
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f22623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile com.huawei.hms.core.aidl.e f22627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f22628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<Activity> f22629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference<Activity> f22630i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Scope> f22633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<PermissionInfo> f22634m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Map<Api<?>, Api.ApiOptions> f22635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SubAppInfo f22636o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ReentrantLock f22640s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Condition f22641t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConnectionResult f22642u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private HuaweiApiClient.ConnectionCallbacks f22643v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HuaweiApiClient.OnConnectionFailedListener f22644w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Handler f22645x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f22646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CheckUpdatelistener f22647z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22622a = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22631j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AtomicInteger f22632k = new AtomicInteger(1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f22637p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22638q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f22639r = new Object();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message == null || message.what != 2) {
                return false;
            }
            HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service time out");
            HuaweiApiClientImpl huaweiApiClientImpl = HuaweiApiClientImpl.this;
            if (huaweiApiClientImpl.f22632k.get() == 5) {
                huaweiApiClientImpl.c(1);
                huaweiApiClientImpl.b();
            }
            return true;
        }
    }

    public class b implements Handler.Callback {
        public b() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message == null || message.what != 3) {
                return false;
            }
            HMSLog.e("HuaweiApiClientImpl", "In connect, process time out");
            HuaweiApiClientImpl huaweiApiClientImpl = HuaweiApiClientImpl.this;
            if (huaweiApiClientImpl.f22632k.get() == 2) {
                huaweiApiClientImpl.c(1);
                huaweiApiClientImpl.b();
            }
            return true;
        }
    }

    public class c extends com.huawei.hms.core.aidl.d.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ResultCallback f22650e;

        public c(HuaweiApiClientImpl huaweiApiClientImpl, ResultCallback resultCallback) {
            this.f22650e = resultCallback;
        }

        @Override // com.huawei.hms.core.aidl.d
        public final void call(com.huawei.hms.core.aidl.c cVar) {
            ResultCallback resultCallback = this.f22650e;
            if (cVar == null) {
                HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult -1");
                resultCallback.onResult(new BundleResult(-1, null));
                return;
            }
            com.huawei.hms.core.aidl.g gVarA = com.huawei.hms.core.aidl.b.a(cVar.f22847c);
            j jVar = new j();
            gVarA.b(cVar.f22846b, jVar);
            BundleResult bundleResult = new BundleResult(jVar.f22852a, cVar.f22848d);
            HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult");
            resultCallback.onResult(bundleResult);
        }
    }

    public static class d extends PendingResultImpl<Status, com.huawei.hms.core.aidl.f> {
        public d(ApiClient apiClient, String str, com.huawei.hms.core.aidl.f fVar) {
            super(apiClient, str, fVar);
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public final Result onComplete(com.huawei.hms.core.aidl.f fVar) {
            return new Status(0);
        }
    }

    public class e implements ResultCallback<ResolveResult<ConnectResp>> {
        private e() {
        }

        public /* synthetic */ e(HuaweiApiClientImpl huaweiApiClientImpl, a aVar) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public final void onResult(ResolveResult<ConnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new com.huawei.hms.api.b(this, resolveResult));
        }
    }

    public class f implements ResultCallback<ResolveResult<DisconnectResp>> {
        private f() {
        }

        public /* synthetic */ f(HuaweiApiClientImpl huaweiApiClientImpl, a aVar) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public final void onResult(ResolveResult<DisconnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new com.huawei.hms.api.c(this, resolveResult));
        }
    }

    public class g implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
        private g() {
        }

        public /* synthetic */ g(HuaweiApiClientImpl huaweiApiClientImpl, a aVar) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public final void onResult(ResolveResult<JosGetNoticeResp> resolveResult) {
            JosGetNoticeResp value;
            Intent noticeIntent;
            ResolveResult<JosGetNoticeResp> resolveResult2 = resolveResult;
            if (resolveResult2 == null || !resolveResult2.getStatus().isSuccess() || (noticeIntent = (value = resolveResult2.getValue()).getNoticeIntent()) == null || value.getStatusCode() != 0) {
                return;
            }
            HMSLog.i("HuaweiApiClientImpl", "get notice has intent.");
            HuaweiApiClientImpl huaweiApiClientImpl = HuaweiApiClientImpl.this;
            Activity validActivity = Util.getValidActivity((Activity) huaweiApiClientImpl.f22629h.get(), huaweiApiClientImpl.getTopActivity());
            if (validActivity == null) {
                HMSLog.e("HuaweiApiClientImpl", "showNotice no valid activity!");
            } else {
                huaweiApiClientImpl.f22631j = true;
                validActivity.startActivity(noticeIntent);
            }
        }
    }

    public HuaweiApiClientImpl(Context context) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f22640s = reentrantLock;
        this.f22641t = reentrantLock.newCondition();
        this.f22645x = null;
        this.f22646y = null;
        this.f22647z = null;
        this.f22623b = context;
        String appId = Util.getAppId(context);
        this.f22624c = appId;
        this.f22625d = appId;
        this.f22626e = Util.getCpId(context);
    }

    private void a() {
        Intent intent = new Intent(HMSPackageManager.getInstance(this.f22623b).getServiceAction());
        HMSPackageManager.getInstance(this.f22623b).refreshForMultiService();
        try {
            String hMSPackageNameForMultiService = HMSPackageManager.getInstance(this.f22623b).getHMSPackageNameForMultiService();
            if (TextUtils.isEmpty(hMSPackageNameForMultiService)) {
                HMSLog.e("HuaweiApiClientImpl", "servicePackageName is empty, Service is invalid, bind core service fail.");
                c(1);
                b();
                return;
            }
            intent.setPackage(hMSPackageNameForMultiService);
            synchronized (f22620A) {
                try {
                    if (this.f22623b.bindService(intent, this, 1)) {
                        h();
                        return;
                    }
                    c(1);
                    HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service fail");
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalArgumentException unused) {
            HMSLog.e("HuaweiApiClientImpl", "IllegalArgumentException when bindCoreService intent.setPackage");
            c(1);
            HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service fail");
            b();
        }
    }

    private void a(int i10) {
        if (i10 == 2) {
            synchronized (f22620A) {
                try {
                    Handler handler = this.f22645x;
                    if (handler != null) {
                        handler.removeMessages(i10);
                        this.f22645x = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i10 == 3) {
            synchronized (f22621B) {
                try {
                    Handler handler2 = this.f22646y;
                    if (handler2 != null) {
                        handler2.removeMessages(i10);
                        this.f22646y = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (f22620A) {
            try {
                Handler handler3 = this.f22645x;
                if (handler3 != null) {
                    handler3.removeMessages(2);
                    this.f22645x = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ResolveResult<ConnectResp> resolveResult) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult");
        if (this.f22627f == null || this.f22632k.get() != 2) {
            HMSLog.e("HuaweiApiClientImpl", "Invalid onConnectionResult");
            return;
        }
        a(3);
        ConnectResp value = resolveResult.getValue();
        if (value != null) {
            this.f22628g = value.sessionId;
        }
        SubAppInfo subAppInfo = this.f22636o;
        PendingIntent resolveErrorPendingIntent = null;
        String subAppID = subAppInfo == null ? null : subAppInfo.getSubAppID();
        if (!TextUtils.isEmpty(subAppID)) {
            this.f22625d = subAppID;
        }
        int statusCode = resolveResult.getStatus().getStatusCode();
        androidx.camera.camera2.pipe.internal.j.r(statusCode, "Enter onConnectionResult, connect to server result: ", "HuaweiApiClientImpl");
        if (Status.SUCCESS.equals(resolveResult.getStatus())) {
            c(resolveResult);
            return;
        }
        if (resolveResult.getStatus() != null && resolveResult.getStatus().getStatusCode() == 1001) {
            n();
            c(1);
            HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f22643v;
            if (connectionCallbacks != null) {
                connectionCallbacks.onConnectionSuspended(3);
                return;
            }
            return;
        }
        n();
        c(1);
        if (this.f22644w != null) {
            WeakReference<Activity> weakReference = this.f22629h;
            if (weakReference != null && weakReference.get() != null) {
                resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f22629h.get(), statusCode);
            }
            ConnectionResult connectionResult = new ConnectionResult(statusCode, resolveErrorPendingIntent);
            this.f22644w.onConnectionFailed(connectionResult);
            this.f22642u = connectionResult;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        n();
        if (this.f22644w != null) {
            int i10 = UIUtil.isBackground(this.f22623b) ? 7 : 6;
            WeakReference<Activity> weakReference = this.f22629h;
            ConnectionResult connectionResult = new ConnectionResult(i10, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f22629h.get(), i10));
            this.f22644w.onConnectionFailed(connectionResult);
            this.f22642u = connectionResult;
        }
    }

    private void b(int i10) {
        PendingIntent resolveErrorPendingIntent;
        WeakReference<Activity> weakReference = this.f22629h;
        if (weakReference == null || weakReference.get() == null) {
            resolveErrorPendingIntent = null;
        } else {
            resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f22629h.get(), i10);
            androidx.camera.camera2.pipe.internal.j.r(i10, "connect 2.0 fail: ", "HuaweiApiClientImpl");
        }
        ConnectionResult connectionResult = new ConnectionResult(i10, resolveErrorPendingIntent);
        this.f22644w.onConnectionFailed(connectionResult);
        this.f22642u = connectionResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ResolveResult<DisconnectResp> resolveResult) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onDisconnectionResult, disconnect from server result: " + resolveResult.getStatus().getStatusCode());
        n();
        c(1);
    }

    private ConnectInfo c() {
        String packageSignature = new PackageManagerHelper(this.f22623b).getPackageSignature(this.f22623b.getPackageName());
        if (packageSignature == null) {
            packageSignature = "";
        }
        SubAppInfo subAppInfo = this.f22636o;
        return new ConnectInfo(getApiNameList(), this.f22633l, packageSignature, subAppInfo == null ? null : subAppInfo.getSubAppID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i10) {
        this.f22632k.set(i10);
        if (i10 == 1 || i10 == 3 || i10 == 2) {
            this.f22640s.lock();
            try {
                this.f22641t.signalAll();
            } finally {
                this.f22640s.unlock();
            }
        }
    }

    private void c(ResolveResult<ConnectResp> resolveResult) {
        if (resolveResult.getValue() != null) {
            ProtocolNegotiate.getInstance().negotiate(resolveResult.getValue().protocolVersion);
        }
        c(3);
        this.f22642u = null;
        HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f22643v;
        if (connectionCallbacks != null) {
            connectionCallbacks.onConnected();
        }
        if (this.f22629h != null) {
            m();
        }
        for (Map.Entry<Api<?>, Api.ApiOptions> entry : getApiMap().entrySet()) {
            if (entry.getKey().getmConnetctPostList() != null && !entry.getKey().getmConnetctPostList().isEmpty()) {
                HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult, get the ConnetctPostList ");
                for (ConnectionPostProcessor connectionPostProcessor : entry.getKey().getmConnetctPostList()) {
                    HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult, processor.run");
                    connectionPostProcessor.run(this, this.f22629h);
                }
            }
        }
    }

    private DisconnectInfo d() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f22635n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return new DisconnectInfo(this.f22633l, arrayList);
    }

    private int e() {
        int hmsVersion = Util.getHmsVersion(this.f22623b);
        if (hmsVersion != 0 && hmsVersion >= 20503000) {
            return hmsVersion;
        }
        int iF = f();
        if (g()) {
            if (iF < 20503000) {
                return 20503000;
            }
            return iF;
        }
        if (iF < 20600000) {
            return 20600000;
        }
        return iF;
    }

    private int f() {
        Integer num;
        int iIntValue;
        Map<Api<?>, Api.ApiOptions> apiMap = getApiMap();
        int i10 = 0;
        if (apiMap == null) {
            return 0;
        }
        Iterator<Api<?>> it = apiMap.keySet().iterator();
        while (it.hasNext()) {
            String apiName = it.next().getApiName();
            if (!TextUtils.isEmpty(apiName) && (num = HuaweiApiAvailability.getApiMap().get(apiName)) != null && (iIntValue = num.intValue()) > i10) {
                i10 = iIntValue;
            }
        }
        return i10;
    }

    private boolean g() {
        Map<Api<?>, Api.ApiOptions> map = this.f22635n;
        if (map == null) {
            return false;
        }
        Iterator<Api<?>> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(it.next().getApiName())) {
                return true;
            }
        }
        return false;
    }

    private void h() {
        Handler handler = this.f22645x;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f22645x = new Handler(Looper.getMainLooper(), new a());
        }
        this.f22645x.sendEmptyMessageDelayed(2, 5000L);
    }

    private void i() {
        synchronized (f22621B) {
            try {
                Handler handler = this.f22646y;
                if (handler != null) {
                    handler.removeMessages(3);
                } else {
                    this.f22646y = new Handler(Looper.getMainLooper(), new b());
                }
                HMSLog.d("HuaweiApiClientImpl", "sendEmptyMessageDelayed for onConnectionResult 3 seconds. the result is : " + this.f22646y.sendEmptyMessageDelayed(3, 3000L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j() {
        HMSLog.i("HuaweiApiClientImpl", "Enter sendConnectApiServceRequest.");
        ConnectService.connect(this, c()).setResultCallback(new e(this, null));
    }

    private void k() {
        ConnectService.disconnect(this, d()).setResultCallback(new f(this, null));
    }

    private void l() {
        HMSLog.i("HuaweiApiClientImpl", "Enter sendForceConnectApiServceRequest.");
        ConnectService.forceConnect(this, c()).setResultCallback(new e(this, null));
    }

    private void m() {
        if (this.f22631j) {
            HMSLog.i("HuaweiApiClientImpl", "Connect notice has been shown.");
        } else if (HuaweiApiAvailability.getInstance().isHuaweiMobileNoticeAvailable(this.f22623b) == 0) {
            ConnectService.getNotice(this, 0, "6.13.0.303").setResultCallback(new g(this, null));
        }
    }

    private void n() {
        Util.unBindServiceCatchException(this.f22623b, this);
        this.f22627f = null;
    }

    public int asyncRequest(Bundle bundle, String str, int i10, ResultCallback<BundleResult> resultCallback) {
        HMSLog.i("HuaweiApiClientImpl", "Enter asyncRequest.");
        if (resultCallback == null || str == null || bundle == null) {
            HMSLog.e("HuaweiApiClientImpl", "arguments is invalid.");
            return CommonCode.ErrorCode.ARGUMENTS_INVALID;
        }
        if (!innerIsConnected()) {
            HMSLog.e("HuaweiApiClientImpl", "client is unConnect.");
            return CommonCode.ErrorCode.CLIENT_API_INVALID;
        }
        com.huawei.hms.core.aidl.c cVar = new com.huawei.hms.core.aidl.c(str, i10);
        com.huawei.hms.core.aidl.g gVarA = com.huawei.hms.core.aidl.b.a(cVar.f22847c);
        cVar.f22848d = bundle;
        i iVar = new i(getAppID(), getPackageName(), 61300303, getSessionId());
        iVar.f22851a = getApiNameList();
        Bundle bundle2 = new Bundle();
        gVarA.c(bundle2, iVar);
        cVar.f22846b = bundle2;
        try {
            getService().F3(cVar, new c(this, resultCallback));
            return 0;
        } catch (RemoteException e10) {
            HMSLog.e("HuaweiApiClientImpl", "remote exception:" + e10.getMessage());
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void checkUpdate(Activity activity, CheckUpdatelistener checkUpdatelistener) {
        if (checkUpdatelistener == null) {
            HMSLog.e("HuaweiApiClientImpl", "listener is null!");
            return;
        }
        if (activity == null || activity.isFinishing()) {
            HMSLog.e("HuaweiApiClientImpl", "checkUpdate, activity is illegal: " + activity);
            checkUpdatelistener.onResult(-1);
            return;
        }
        this.f22647z = checkUpdatelistener;
        try {
            Class<?> cls = Class.forName("com.huawei.hms.update.manager.CheckUpdateLegacy");
            cls.getMethod("initCheckUpdateCallBack", Object.class, Activity.class).invoke(cls.getDeclaredConstructor(null).newInstance(null), this, activity);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            HMSLog.e("HuaweiApiClientImpl", "invoke CheckUpdateLegacy.initCheckUpdateCallBack fail. " + e10.getMessage());
            checkUpdatelistener.onResult(-1);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(int i10) {
        connect((Activity) null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(Activity activity) {
        HMSLog.i("HuaweiApiClientImpl", "====== HMSSDK version: 61300303 ======");
        int i10 = this.f22632k.get();
        androidx.camera.camera2.pipe.internal.j.r(i10, "Enter connect, Connection Status: ", "HuaweiApiClientImpl");
        if (i10 == 3 || i10 == 5 || i10 == 2 || i10 == 4) {
            return;
        }
        if (activity != null) {
            this.f22629h = new WeakReference<>(activity);
            this.f22630i = new WeakReference<>(activity);
        }
        this.f22625d = TextUtils.isEmpty(this.f22624c) ? Util.getAppId(this.f22623b) : this.f22624c;
        int iE = e();
        HMSLog.i("HuaweiApiClientImpl", "connect minVersion:" + iE);
        HuaweiApiAvailability.setServicesVersionCode(iE);
        int iIsHuaweiMobileServicesAvailable = HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(this.f22623b, iE);
        androidx.camera.camera2.pipe.internal.j.r(iIsHuaweiMobileServicesAvailable, "In connect, isHuaweiMobileServicesAvailable result: ", "HuaweiApiClientImpl");
        this.f22638q = HMSPackageManager.getInstance(this.f22623b).getHmsMultiServiceVersion();
        if (iIsHuaweiMobileServicesAvailable != 0) {
            if (this.f22644w != null) {
                b(iIsHuaweiMobileServicesAvailable);
                return;
            }
            return;
        }
        c(5);
        if (this.f22627f == null) {
            a();
            return;
        }
        c(2);
        j();
        i();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connectForeground() {
        HMSLog.i("HuaweiApiClientImpl", "====== HMSSDK version: 61300303 ======");
        int i10 = this.f22632k.get();
        androidx.camera.camera2.pipe.internal.j.r(i10, "Enter forceConnect, Connection Status: ", "HuaweiApiClientImpl");
        if (i10 == 3 || i10 == 5 || i10 == 2 || i10 == 4) {
            return;
        }
        this.f22625d = TextUtils.isEmpty(this.f22624c) ? Util.getAppId(this.f22623b) : this.f22624c;
        l();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disableLifeCycleManagement(Activity activity) {
        if (this.f22622a < 0) {
            throw new IllegalStateException("disableLifeCycleManagement failed");
        }
        AutoLifecycleFragment.getInstance(activity).stopAutoManage(this.f22622a);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public PendingResult<Status> discardAndReconnect() {
        return new d(this, null, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disconnect() {
        int i10 = this.f22632k.get();
        androidx.camera.camera2.pipe.internal.j.r(i10, "Enter disconnect, Connection Status: ", "HuaweiApiClientImpl");
        if (i10 == 2) {
            c(4);
            return;
        }
        if (i10 == 3) {
            c(4);
            k();
        } else {
            if (i10 != 5) {
                return;
            }
            a(2);
            c(4);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Map<Api<?>, Api.ApiOptions> getApiMap() {
        return this.f22635n;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f22635n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f22625d;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult getConnectionResult(Api<?> api) {
        if (isConnected()) {
            this.f22642u = null;
            return new ConnectionResult(0, (PendingIntent) null);
        }
        ConnectionResult connectionResult = this.f22642u;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f22623b;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f22626e;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f22623b.getPackageName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<PermissionInfo> getPermissionInfos() {
        return this.f22634m;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<Scope> getScopes() {
        return this.f22633l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public com.huawei.hms.core.aidl.e getService() {
        return this.f22627f;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.f22628g;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public final SubAppInfo getSubAppInfo() {
        return this.f22636o;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.f22630i;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectedApi(Api<?> api) {
        return isConnected();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f22639r) {
            try {
                return this.f22644w == onConnectionFailedListener;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f22639r) {
            try {
                return this.f22643v == connectionCallbacks;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("blockingConnect must not be called on the UI thread");
        }
        this.f22640s.lock();
        try {
            connect((Activity) null);
            while (isConnecting()) {
                try {
                    this.f22641t.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    ConnectionResult connectionResult = new ConnectionResult(15, (PendingIntent) null);
                    this.f22640s.unlock();
                    return connectionResult;
                }
            }
            if (isConnected()) {
                this.f22642u = null;
                ConnectionResult connectionResult2 = new ConnectionResult(0, (PendingIntent) null);
                this.f22640s.unlock();
                return connectionResult2;
            }
            ConnectionResult connectionResult3 = this.f22642u;
            if (connectionResult3 != null) {
                this.f22640s.unlock();
                return connectionResult3;
            }
            ConnectionResult connectionResult4 = new ConnectionResult(13, (PendingIntent) null);
            this.f22640s.unlock();
            return connectionResult4;
        } catch (Throwable th) {
            this.f22640s.unlock();
            throw th;
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect(long j10, TimeUnit timeUnit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("blockingConnect must not be called on the UI thread");
        }
        this.f22640s.lock();
        try {
            connect((Activity) null);
            long nanos = timeUnit.toNanos(j10);
            while (isConnecting()) {
                if (nanos <= 0) {
                    disconnect();
                    ConnectionResult connectionResult = new ConnectionResult(14, (PendingIntent) null);
                    this.f22640s.unlock();
                    return connectionResult;
                }
                try {
                    nanos = this.f22641t.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    ConnectionResult connectionResult2 = new ConnectionResult(15, (PendingIntent) null);
                    this.f22640s.unlock();
                    return connectionResult2;
                }
            }
            if (isConnected()) {
                this.f22642u = null;
                ConnectionResult connectionResult3 = new ConnectionResult(0, (PendingIntent) null);
                this.f22640s.unlock();
                return connectionResult3;
            }
            ConnectionResult connectionResult4 = this.f22642u;
            if (connectionResult4 != null) {
                this.f22640s.unlock();
                return connectionResult4;
            }
            ConnectionResult connectionResult5 = new ConnectionResult(13, (PendingIntent) null);
            this.f22640s.unlock();
            return connectionResult5;
        } catch (Throwable th) {
            this.f22640s.unlock();
            throw th;
        }
    }

    @Override // com.huawei.hms.support.api.client.InnerApiClient
    public boolean innerIsConnected() {
        return this.f22632k.get() == 3 || this.f22632k.get() == 4;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient, com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.f22638q == 0) {
            this.f22638q = HMSPackageManager.getInstance(this.f22623b).getHmsMultiServiceVersion();
        }
        if (this.f22638q >= 20504000) {
            return innerIsConnected();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f22637p;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300000) {
            return innerIsConnected();
        }
        if (!innerIsConnected()) {
            return false;
        }
        Status status = ((ResolveResult) ConnectService.checkconnect(this, new CheckConnectInfo()).awaitOnAnyThread(2000L, TimeUnit.MILLISECONDS)).getStatus();
        if (status.isSuccess()) {
            this.f22637p = System.currentTimeMillis();
            return true;
        }
        int statusCode = status.getStatusCode();
        androidx.camera.camera2.pipe.internal.j.r(statusCode, "isConnected is false, statuscode:", "HuaweiApiClientImpl");
        if (statusCode == 907135004) {
            return false;
        }
        n();
        c(1);
        this.f22637p = System.currentTimeMillis();
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean isConnecting() {
        int i10 = this.f22632k.get();
        return i10 == 2 || i10 == 5;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onPause(Activity activity) {
        HMSLog.i("HuaweiApiClientImpl", "onPause");
    }

    public void onResult(int i10) {
        this.f22647z.onResult(i10);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onResume(Activity activity) {
        if (activity != null) {
            HMSLog.i("HuaweiApiClientImpl", "onResume");
            this.f22630i = new WeakReference<>(activity);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("HuaweiApiClientImpl", "HuaweiApiClientImpl Enter onServiceConnected.");
        a(2);
        this.f22627f = com.huawei.hms.core.aidl.e.a.l(iBinder);
        if (this.f22627f != null) {
            if (this.f22632k.get() == 5) {
                c(2);
                j();
                i();
                return;
            } else {
                if (this.f22632k.get() != 3) {
                    n();
                    return;
                }
                return;
            }
        }
        HMSLog.e("HuaweiApiClientImpl", "In onServiceConnected, mCoreService must not be null.");
        n();
        c(1);
        if (this.f22644w != null) {
            WeakReference<Activity> weakReference = this.f22629h;
            ConnectionResult connectionResult = new ConnectionResult(10, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f22629h.get(), 10));
            this.f22644w.onConnectionFailed(connectionResult);
            this.f22642u = connectionResult;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onServiceDisconnected.");
        this.f22627f = null;
        c(1);
        HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f22643v;
        if (connectionCallbacks != null) {
            connectionCallbacks.onConnectionSuspended(1);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void print(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void reconnect() {
        disconnect();
        connect((Activity) null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f22639r) {
            try {
                if (this.f22644w != onConnectionFailedListener) {
                    HMSLog.w("HuaweiApiClientImpl", "unregisterConnectionFailedListener: this onConnectionFailedListener has not been registered");
                } else {
                    this.f22644w = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f22639r) {
            try {
                if (this.f22643v != connectionCallbacks) {
                    HMSLog.w("HuaweiApiClientImpl", "unregisterConnectionCallback: this connectionCallbacksListener has not been registered");
                } else {
                    this.f22643v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void resetListener() {
        this.f22647z = null;
    }

    public void setApiMap(Map<Api<?>, Api.ApiOptions> map) {
        this.f22635n = map;
    }

    public void setAutoLifecycleClientId(int i10) {
        this.f22622a = i10;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionCallbacks(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        this.f22643v = connectionCallbacks;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionFailedListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f22644w = onConnectionFailedListener;
    }

    public void setHasShowNotice(boolean z10) {
        this.f22631j = z10;
    }

    public void setPermissionInfos(List<PermissionInfo> list) {
        this.f22634m = list;
    }

    public void setScopes(List<Scope> list) {
        this.f22633l = list;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean setSubAppInfo(SubAppInfo subAppInfo) {
        HMSLog.i("HuaweiApiClientImpl", "Enter setSubAppInfo");
        if (subAppInfo == null) {
            HMSLog.e("HuaweiApiClientImpl", "subAppInfo is null");
            return false;
        }
        String subAppID = subAppInfo.getSubAppID();
        if (TextUtils.isEmpty(subAppID)) {
            HMSLog.e("HuaweiApiClientImpl", "subAppId is empty");
            return false;
        }
        if (subAppID.equals(TextUtils.isEmpty(this.f22624c) ? Util.getAppId(this.f22623b) : this.f22624c)) {
            HMSLog.e("HuaweiApiClientImpl", "subAppId is host appid");
            return false;
        }
        this.f22636o = new SubAppInfo(subAppInfo);
        return true;
    }
}
