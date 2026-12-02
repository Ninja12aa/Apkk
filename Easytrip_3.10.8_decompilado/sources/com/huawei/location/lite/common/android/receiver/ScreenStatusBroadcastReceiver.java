package com.huawei.location.lite.common.android.receiver;

import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.PowerManager;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.secure.android.common.intent.SafeIntent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lib.android.paypal.com.magnessdk.g;

/* loaded from: classes5.dex */
public class ScreenStatusBroadcastReceiver extends SafeBroadcastReceiver {
    private static final long CONVERT_RATION_NS = 1000000000;
    private static final String LOCATION_BROADCAST_KIT = "Location_Lite_Broadcast";
    private static final int QUIT_THREAD_DELAY_TIME = 120000;
    private static final long REPORT_LATENCY_NS_SCREEN_OFF = 200000000000L;
    private static final long REPORT_LATENCY_NS_SCREEN_ON = 5000000000L;
    private static final int SCREEN_OFF_DELAY_MSG = 1005;
    private static final String TAG = "ScreenStatusBroadcastReceiver";
    private static List<ScreenStatusCallback> callbackList = new CopyOnWriteArrayList();
    private static long currentReportLatencyNs;
    private HandlerThread handlerThread;
    private Handler screenOffHandler = null;

    /* loaded from: classes5.dex */
    public interface ScreenStatusCallback {
        void onScreenOff();

        void onScreenOn();
    }

    public static long getCurrentReportLatencyNs() {
        long j = currentReportLatencyNs;
        return j == 0 ? isScreenOn() ? REPORT_LATENCY_NS_SCREEN_ON : REPORT_LATENCY_NS_SCREEN_OFF : j;
    }

    public static boolean isScreenOn() {
        Object systemService = ContextUtil.getContext().getSystemService("power");
        boolean isScreenOn = systemService instanceof PowerManager ? ((PowerManager) systemService).isScreenOn() : false;
        LogLocation.d(TAG, "isCurScreenOn:" + isScreenOn);
        return isScreenOn;
    }

    private void onScreenOff() {
        setCurrentReportLatencyNs(REPORT_LATENCY_NS_SCREEN_OFF);
        LogLocation.d(TAG, "onScreenOff,report latency is:" + (currentReportLatencyNs / CONVERT_RATION_NS) + g.q1);
        try {
            for (ScreenStatusCallback screenStatusCallback : callbackList) {
                if (screenStatusCallback != null) {
                    screenStatusCallback.onScreenOff();
                }
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "exec callback onScreenOff exception", true);
        }
    }

    private void onScreenOn() {
        setCurrentReportLatencyNs(REPORT_LATENCY_NS_SCREEN_ON);
        LogLocation.d(TAG, "onScreenOn,report latency is:" + (currentReportLatencyNs / CONVERT_RATION_NS) + g.q1);
        try {
            for (ScreenStatusCallback screenStatusCallback : callbackList) {
                if (screenStatusCallback != null) {
                    screenStatusCallback.onScreenOn();
                }
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "exec callback onScreenOn exception", true);
        }
    }

    private void postDelayMsg() {
        if (this.handlerThread == null || this.screenOffHandler == null) {
            LogLocation.d(TAG, "postDelayMsg new handlerThread");
            HandlerThread handlerThread = new HandlerThread(LOCATION_BROADCAST_KIT);
            this.handlerThread = handlerThread;
            handlerThread.start();
            this.screenOffHandler = new Handler(this.handlerThread.getLooper()) { // from class: com.huawei.location.lite.common.android.receiver.ScreenStatusBroadcastReceiver.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message == null || message.what != 1005) {
                        LogLocation.e(ScreenStatusBroadcastReceiver.TAG, "message error");
                        return;
                    }
                    LogLocation.d(ScreenStatusBroadcastReceiver.TAG, "isScreenOn : " + ScreenStatusBroadcastReceiver.isScreenOn());
                }
            };
        } else {
            LogLocation.d(TAG, "screen off remove Messages");
            this.screenOffHandler.removeMessages(1005);
        }
        LogLocation.d(TAG, "sendEmptyMessageDelayed 5 seconds for screenOff. the result is : " + this.screenOffHandler.sendEmptyMessageDelayed(1005, 5000L));
    }

    public static synchronized void registerCallback(ScreenStatusCallback screenStatusCallback) {
        synchronized (ScreenStatusBroadcastReceiver.class) {
            if (screenStatusCallback != null) {
                if (!callbackList.contains(screenStatusCallback)) {
                    callbackList.add(screenStatusCallback);
                }
            }
        }
    }

    private void setCurrentReportLatencyNs(long j) {
        currentReportLatencyNs = j;
    }

    public static synchronized void unRegisterCallback(ScreenStatusCallback screenStatusCallback) {
        synchronized (ScreenStatusBroadcastReceiver.class) {
            if (screenStatusCallback != null) {
                callbackList.remove(screenStatusCallback);
            }
        }
    }

    @Override // com.huawei.location.lite.common.android.receiver.SafeBroadcastReceiver
    public void onSafeReceive(Intent intent) {
        SafeIntent safeIntent = new SafeIntent(intent);
        LogLocation.d(TAG, "onReceive action : " + safeIntent.getAction());
        if ("android.intent.action.SCREEN_OFF".equals(safeIntent.getAction())) {
            onScreenOff();
            postDelayMsg();
        }
        if ("android.intent.action.SCREEN_ON".equals(safeIntent.getAction())) {
            onScreenOn();
            Handler handler = this.screenOffHandler;
            if (handler == null || !handler.hasMessages(1005)) {
                return;
            }
            LogLocation.d(TAG, "screen on remove Messages");
            this.screenOffHandler.removeMessages(1005);
        }
    }

    @Override // com.huawei.location.lite.common.android.receiver.SafeBroadcastReceiver
    public String receiveThreadName() {
        return "Loc-Screen-Receive";
    }

    @Override // com.huawei.location.lite.common.android.receiver.SafeBroadcastReceiver
    public int threadExitDelayTime() {
        return QUIT_THREAD_DELAY_TIME;
    }
}
