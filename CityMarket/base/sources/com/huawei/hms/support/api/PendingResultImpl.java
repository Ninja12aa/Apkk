package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerPendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.gentyref.GenericTypeReflector;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PendingResultImpl<R extends Result, T extends f> extends InnerPendingResult<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CountDownLatch f22934a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference<ApiClient> f22936c;
    protected DatagramTransport transport = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private R f22935b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22937d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22938e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22939f = true;

    public class a implements DatagramTransport.a {
        public a() {
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public final void a(int i10, f fVar) {
            PendingResultImpl pendingResultImpl = PendingResultImpl.this;
            pendingResultImpl.a(i10, fVar);
            pendingResultImpl.f22934a.countDown();
        }
    }

    public class b implements DatagramTransport.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f22941a;

        public b(AtomicBoolean atomicBoolean) {
            this.f22941a = atomicBoolean;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public final void a(int i10, f fVar) {
            boolean z10 = this.f22941a.get();
            PendingResultImpl pendingResultImpl = PendingResultImpl.this;
            if (!z10) {
                pendingResultImpl.a(i10, fVar);
            }
            pendingResultImpl.f22934a.countDown();
        }
    }

    public class c implements DatagramTransport.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f22943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ResultCallback f22944b;

        public c(d dVar, ResultCallback resultCallback) {
            this.f22943a = dVar;
            this.f22944b = resultCallback;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public final void a(int i10, f fVar) {
            PendingResultImpl pendingResultImpl = PendingResultImpl.this;
            pendingResultImpl.a(i10, fVar);
            Result result = pendingResultImpl.f22935b;
            d dVar = this.f22943a;
            dVar.getClass();
            dVar.sendMessage(dVar.obtainMessage(1, new Pair(this.f22944b, result)));
        }
    }

    public static class d<R extends Result> extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            Pair pair = (Pair) message.obj;
            ((ResultCallback) pair.first).onResult((Result) pair.second);
        }
    }

    public PendingResultImpl(ApiClient apiClient, String str, f fVar) {
        a(apiClient, str, fVar, getResponseType(), 0);
    }

    public PendingResultImpl(ApiClient apiClient, String str, f fVar, int i10) {
        a(apiClient, str, fVar, getResponseType(), i10);
    }

    public PendingResultImpl(ApiClient apiClient, String str, f fVar, Class<T> cls) {
        a(apiClient, str, fVar, cls, 0);
    }

    private void a(int i10, int i11) {
        SubAppInfo subAppInfo;
        HMSLog.i("PendingResultImpl", "biReportEvent ====== ");
        ApiClient apiClient = this.f22936c.get();
        if (apiClient == null || this.f22937d == null || HiAnalyticsUtil.getInstance().hasError(apiClient.getContext())) {
            HMSLog.e("PendingResultImpl", "<biReportEvent> has some error.");
            return;
        }
        HashMap map = new HashMap();
        map.put("package", apiClient.getPackageName());
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.13.0.303");
        if (i11 == 1) {
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        } else {
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
            map.put("result", String.valueOf(i10));
            R r10 = this.f22935b;
            if (r10 != null && r10.getStatus() != null) {
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(this.f22935b.getStatus().getStatusCode()));
            }
        }
        map.put("version", "0");
        String appId = Util.getAppId(apiClient.getContext());
        if (TextUtils.isEmpty(appId) && (subAppInfo = apiClient.getSubAppInfo()) != null) {
            appId = subAppInfo.getSubAppID();
        }
        map.put("appid", appId);
        if (TextUtils.isEmpty(this.f22938e)) {
            String id2 = TransactionIdCreater.getId(appId, this.f22937d);
            this.f22938e = id2;
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, id2);
        } else {
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, this.f22938e);
            this.f22938e = null;
        }
        String[] strArrSplit = this.f22937d.split("\\.");
        if (strArrSplit.length >= 2) {
            map.put("service", strArrSplit[0]);
            map.put("apiName", strArrSplit[1]);
        }
        map.put("callTime", String.valueOf(System.currentTimeMillis()));
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onEvent(apiClient.getContext(), HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, f fVar) {
        Status status;
        j.r(i10, "setResult:", "PendingResultImpl");
        Status commonStatus = fVar instanceof com.huawei.hms.core.aidl.a ? ((com.huawei.hms.core.aidl.a) fVar).getCommonStatus() : null;
        if (i10 == 0) {
            this.f22935b = (R) onComplete(fVar);
        } else {
            this.f22935b = (R) onError(i10);
        }
        if (this.f22939f) {
            a(i10, 2);
        }
        R r10 = this.f22935b;
        if (r10 == null || (status = r10.getStatus()) == null || commonStatus == null) {
            return;
        }
        int statusCode = status.getStatusCode();
        String statusMessage = status.getStatusMessage();
        int statusCode2 = commonStatus.getStatusCode();
        String statusMessage2 = commonStatus.getStatusMessage();
        if (statusCode == statusCode2) {
            if (!TextUtils.isEmpty(statusMessage) || TextUtils.isEmpty(statusMessage2)) {
                return;
            }
            HMSLog.i("PendingResultImpl", j.n("rstStatus msg (", statusMessage, ") is not equal commonStatus msg (", statusMessage2, ")"));
            this.f22935b.setStatus(new Status(statusCode, statusMessage2, status.getResolution()));
            return;
        }
        HMSLog.e("PendingResultImpl", "rstStatus code (" + statusCode + ") is not equal commonStatus code (" + statusCode2 + ")");
        HMSLog.e("PendingResultImpl", "rstStatus msg (" + statusMessage + ") is not equal commonStatus msg (" + statusMessage2 + ")");
    }

    private void a(ApiClient apiClient, String str, f fVar, Class<T> cls, int i10) {
        HMSLog.i("PendingResultImpl", "init uri:" + str);
        this.f22937d = str;
        if (apiClient == null) {
            HMSLog.e("PendingResultImpl", "client is null");
            return;
        }
        this.f22936c = new WeakReference<>(apiClient);
        this.f22934a = new CountDownLatch(1);
        try {
            this.transport = (DatagramTransport) Class.forName(apiClient.getTransportName()).getConstructor(String.class, f.class, Class.class, Integer.TYPE).newInstance(str, fVar, cls, Integer.valueOf(i10));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            HMSLog.e("PendingResultImpl", "gen transport error:" + e10.getMessage());
            throw new IllegalStateException(android.support.v4.media.session.c.i(e10, new StringBuilder("Instancing transport exception, ")), e10);
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final R await() {
        HMSLog.i("PendingResultImpl", "await");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return (R) awaitOnAnyThread();
        }
        HMSLog.e("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public R await(long j10, TimeUnit timeUnit) {
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "await timeout:", " unit:");
        sbM.append(timeUnit.toString());
        HMSLog.i("PendingResultImpl", sbM.toString());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return (R) awaitOnAnyThread(j10, timeUnit);
        }
        HMSLog.i("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread() {
        HMSLog.i("PendingResultImpl", "awaitOnAnyThread");
        WeakReference<ApiClient> weakReference = this.f22936c;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            return this.f22935b;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.e("PendingResultImpl", "client invalid");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            return this.f22935b;
        }
        if (this.f22939f) {
            a(0, 1);
        }
        this.transport.send(apiClient, new a());
        try {
            this.f22934a.await();
        } catch (InterruptedException unused) {
            HMSLog.e("PendingResultImpl", "await in anythread InterruptedException");
            a(CommonCode.ErrorCode.INTERNAL_ERROR, (f) null);
        }
        return this.f22935b;
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread(long j10, TimeUnit timeUnit) {
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "awaitOnAnyThread timeout:", " unit:");
        sbM.append(timeUnit.toString());
        HMSLog.i("PendingResultImpl", sbM.toString());
        WeakReference<ApiClient> weakReference = this.f22936c;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            return this.f22935b;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.e("PendingResultImpl", "client invalid");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            return this.f22935b;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        if (this.f22939f) {
            a(0, 1);
        }
        this.transport.post(apiClient, new b(atomicBoolean));
        try {
            if (!this.f22934a.await(j10, timeUnit)) {
                atomicBoolean.set(true);
                a(CommonCode.ErrorCode.EXECUTE_TIMEOUT, (f) null);
            }
        } catch (InterruptedException unused) {
            HMSLog.e("PendingResultImpl", "awaitOnAnyThread InterruptedException");
            a(CommonCode.ErrorCode.INTERNAL_ERROR, (f) null);
        }
        return this.f22935b;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void cancel() {
    }

    public boolean checkApiClient(ApiClient apiClient) {
        return true;
    }

    public Class<T> getResponseType() {
        Type type;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[1]) == null) {
            return null;
        }
        return (Class) type;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public boolean isCanceled() {
        return false;
    }

    public abstract R onComplete(T t10);

    public R onError(int i10) {
        Type genericSuperclass = getClass().getGenericSuperclass();
        Type type = genericSuperclass != null ? ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0] : null;
        Class<?> type2 = type != null ? GenericTypeReflector.getType(type) : null;
        if (type2 != null) {
            try {
                R r10 = (R) type2.newInstance();
                this.f22935b = r10;
                r10.setStatus(new Status(i10));
            } catch (Exception e10) {
                p246p8.a.k(e10, new StringBuilder("on Error:"), "PendingResultImpl");
                return null;
            }
        }
        return this.f22935b;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(Looper looper, ResultCallback<R> resultCallback) {
        HMSLog.i("PendingResultImpl", "setResultCallback");
        if (looper == null) {
            looper = Looper.myLooper();
        }
        d dVar = new d(looper);
        WeakReference<ApiClient> weakReference = this.f22936c;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            return;
        }
        ApiClient apiClient = weakReference.get();
        if (checkApiClient(apiClient)) {
            if (this.f22939f) {
                a(0, 1);
            }
            this.transport.post(apiClient, new c(dVar, resultCallback));
        } else {
            HMSLog.e("PendingResultImpl", "client is invalid");
            a(CommonCode.ErrorCode.CLIENT_API_INVALID, (f) null);
            dVar.sendMessage(dVar.obtainMessage(1, new Pair(resultCallback, this.f22935b)));
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback<R> resultCallback) {
        this.f22939f = !(resultCallback instanceof BaseAdapter.BaseRequestResultCallback);
        setResultCallback(Looper.getMainLooper(), resultCallback);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void setResultCallback(ResultCallback<R> resultCallback, long j10, TimeUnit timeUnit) {
        setResultCallback(resultCallback);
    }
}
