package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public class RequestManager implements Handler.Callback {
    public static final int NOTIFY_CONNECT_FAILED = 10012;
    public static final int NOTIFY_CONNECT_SUCCESS = 10011;
    public static final int NOTIFY_CONNECT_SUSPENDED = 10013;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile RequestManager f22807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Handler f22808c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f22806a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f22809d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashMap f22810e = new LinkedHashMap();

    private RequestManager(Looper looper) {
        f22808c = new Handler(looper, this);
    }

    public static void addRequestToQueue(HuaweiApi.RequestHandler requestHandler) {
        f22809d.add(requestHandler);
    }

    public static void addToConnectedReqMap(final String str, final HuaweiApi.RequestHandler requestHandler) {
        if (f22808c == null) {
            return;
        }
        HMSLog.i("RequestManager", "addToConnectedReqMap");
        f22808c.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.1
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.f22810e.put(str, requestHandler);
            }
        });
    }

    public static Handler getHandler() {
        return f22808c;
    }

    public static RequestManager getInstance() {
        synchronized (f22806a) {
            try {
                if (f22807b == null) {
                    HandlerThread handlerThread = new HandlerThread("RequestManager");
                    handlerThread.start();
                    f22807b = new RequestManager(handlerThread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f22807b;
    }

    public static void removeReqByTransId(final String str) {
        if (f22808c == null) {
            return;
        }
        HMSLog.i("RequestManager", "removeReqByTransId");
        f22808c.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.2
            @Override // java.lang.Runnable
            public void run() {
                RequestManager.f22810e.remove(str);
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null) {
            return false;
        }
        HMSLog.i("RequestManager", "RequestManager handleMessage.");
        int i10 = message.what;
        ConcurrentLinkedQueue concurrentLinkedQueue = f22809d;
        switch (i10) {
            case NOTIFY_CONNECT_SUCCESS /* 10011 */:
                break;
            case NOTIFY_CONNECT_FAILED /* 10012 */:
                HMSLog.i("RequestManager", "NOTIFY_CONNECT_FAILED.");
                try {
                    BaseHmsClient.ConnectionResultWrapper connectionResultWrapper = (BaseHmsClient.ConnectionResultWrapper) message.obj;
                    HuaweiApi.RequestHandler request = connectionResultWrapper.getRequest();
                    concurrentLinkedQueue.remove(request);
                    request.onConnectionFailed(connectionResultWrapper.getConnectionResult());
                    break;
                } catch (RuntimeException e10) {
                    HMSLog.e("RequestManager", "<handleConnectFailed> handle Failed" + e10.getMessage());
                }
                return true;
            case NOTIFY_CONNECT_SUSPENDED /* 10013 */:
                HMSLog.i("RequestManager", "NOTIFY_CONNECT_SUSPENDED.");
                while (!concurrentLinkedQueue.isEmpty()) {
                    ((HuaweiApi.RequestHandler) concurrentLinkedQueue.poll()).onConnectionSuspended(1);
                }
                StringBuilder sb2 = new StringBuilder("notifyRunningRequestConnectSuspend, connectedReqMap.size(): ");
                LinkedHashMap linkedHashMap = f22810e;
                sb2.append(linkedHashMap.size());
                HMSLog.i("RequestManager", sb2.toString());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        ((HuaweiApi.RequestHandler) ((Map.Entry) it.next()).getValue()).onConnectionSuspended(1);
                    } catch (RuntimeException e11) {
                        HMSLog.e("RequestManager", "NOTIFY_CONNECT_SUSPENDED Exception: " + e11.getMessage());
                    }
                    it.remove();
                }
                return true;
            default:
                HMSLog.i("RequestManager", "handleMessage unknown msg:" + message.what);
                return false;
        }
        while (!concurrentLinkedQueue.isEmpty()) {
            HuaweiApi.RequestHandler requestHandler = (HuaweiApi.RequestHandler) concurrentLinkedQueue.poll();
            if (requestHandler != null) {
                Object client = requestHandler.getClient();
                if (client instanceof BaseHmsClient) {
                    BaseHmsClient baseHmsClient = (BaseHmsClient) client;
                    baseHmsClient.setService(e.a.l(baseHmsClient.getAdapter().getServiceBinder()));
                    requestHandler.onConnected();
                }
            }
        }
        return true;
    }
}
