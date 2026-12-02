package com.huawei.location.lite.common.report;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.location.lite.common.agc.AGCManager;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.grs.LocationNlpGrsHelper;
import com.huawei.location.lite.common.grs.LocationNlpGrsServiceEnum;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public class Tracker {
    private static final int CACHE_SIZE = 100;
    private static final long DELAY_TIME = 3600000;
    private static final String LOCATION_KIT = "Location-Full-";
    private static final int MESSAGE_DEFAULT = 1;
    private static final int MESSAGE_INIT = 2;
    private static final byte[] SYNC_LOCK = new byte[0];
    private static final String TAG = "LocationTracker";
    private static volatile Tracker instance;
    private LocationReportHandler reportHandler;
    private AtomicBoolean isInitialized = new AtomicBoolean(false);
    private final Map<String, LinkedHashMap> maintenanceCacheEventId = new HashMap(16, 0.85f);
    private final Map<String, LinkedHashMap> operatjionCacheEventId = new HashMap(16, 0.85f);
    private volatile boolean reportTask = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class LocationReportHandler extends Handler {
        LocationReportHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                Tracker.this.initHiAnalytics();
            } else {
                LogLocation.d(Tracker.TAG, "handleMessage case 1, begin to report");
                Tracker.this.onReport();
                Tracker.this.reportTask = false;
            }
        }
    }

    private Tracker() {
        HandlerThread handlerThread = new HandlerThread("Location-Full-LocationTracker");
        handlerThread.start();
        this.reportHandler = new LocationReportHandler(handlerThread.getLooper());
        LogLocation.i(TAG, "LocationTracker init");
    }

    private boolean checkUninitializedAnalytics(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (this.isInitialized.get()) {
            return false;
        }
        LogLocation.d(TAG, "checkUninitializedAnalytics not initialized");
        if (i == 0) {
            synchronized (this.operatjionCacheEventId) {
                if (this.operatjionCacheEventId.size() > 100) {
                    this.operatjionCacheEventId.clear();
                    LogLocation.d(TAG, "out of size clear cache");
                }
                this.operatjionCacheEventId.put(encodeKey(str, i), linkedHashMap);
            }
        } else if (1 == i) {
            synchronized (this.maintenanceCacheEventId) {
                if (this.maintenanceCacheEventId.size() > 100) {
                    this.maintenanceCacheEventId.clear();
                    LogLocation.d(TAG, "out of size clear cache");
                }
                this.maintenanceCacheEventId.put(encodeKey(str, i), linkedHashMap);
            }
        } else {
            LogLocation.d(TAG, "onEvent type =" + i);
        }
        init();
        return true;
    }

    private String decodeKeyForEventId(String str) {
        return TextUtils.isEmpty(str) ? str : str.split("\\|")[0];
    }

    private String decodeKeyForType(String str) {
        return TextUtils.isEmpty(str) ? str : str.split("\\|")[1];
    }

    private void doReport() {
        LocationReportHandler locationReportHandler;
        if (this.reportTask || (locationReportHandler = this.reportHandler) == null) {
            return;
        }
        locationReportHandler.sendEmptyMessageDelayed(1, 3600000L);
        this.reportTask = true;
    }

    private String encodeKey(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + "|" + i + "|" + UUID.randomUUID().toString();
    }

    public static Tracker getInstance() {
        if (instance == null) {
            synchronized (SYNC_LOCK) {
                if (instance == null) {
                    instance = new Tracker();
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initHiAnalytics() {
        if (this.isInitialized.get()) {
            return;
        }
        String grsHostAddress = LocationNlpGrsHelper.getGrsHostAddress(GrsApp.getInstance().getIssueCountryCode(ContextUtil.getContext()), LocationNlpGrsServiceEnum.HIANALYTICS);
        LogLocation.d(TAG, "hiAnalyticsUrl:" + grsHostAddress);
        if (TextUtils.isEmpty(grsHostAddress)) {
            LogLocation.i(TAG, "initHiAnalytics  hiAnalyticsUrl is empty.");
            this.isInitialized.set(false);
            return;
        }
        LogLocation.i(TAG, "initHiAnalytics begin.");
        HmsHiAnalyticsUtils.init(ContextUtil.getContext(), false, false, false, grsHostAddress, AGCManager.getInstance().getAppId());
        if (HmsHiAnalyticsUtils.getInitFlag()) {
            this.isInitialized.set(true);
        }
        processUnreportedData();
    }

    private void processUnreportedData() {
        processUnreportedDataUtil(this.operatjionCacheEventId);
        processUnreportedDataUtil(this.maintenanceCacheEventId);
    }

    private void processUnreportedDataUtil(Map<String, LinkedHashMap> map) {
        synchronized (map) {
            if (!map.isEmpty()) {
                for (Map.Entry<String, LinkedHashMap> entry : map.entrySet()) {
                    if (TextUtils.isEmpty(entry.getKey())) {
                        LogLocation.e(TAG, "mapEntry.getKey() == null");
                    } else {
                        onEvent(Integer.parseInt(decodeKeyForType(entry.getKey())), decodeKeyForEventId(entry.getKey()), entry.getValue());
                    }
                }
                map.clear();
            }
        }
    }

    public void init() {
        if (this.isInitialized.get()) {
            return;
        }
        this.reportHandler.sendEmptyMessage(2);
    }

    public synchronized void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (checkUninitializedAnalytics(i, str, linkedHashMap)) {
            return;
        }
        if (!HmsHiAnalyticsUtils.getInitFlag()) {
            LogLocation.d(TAG, "onEvent HA init is false");
        } else {
            LogLocation.d(TAG, "analyticsInstance.onEvent");
            HmsHiAnalyticsUtils.onEvent(i, str, linkedHashMap);
        }
    }

    public void onMaintEvent(ReportBuilder reportBuilder) {
        LogLocation.i(TAG, "onMaintEvent:" + reportBuilder.build().toString());
        onEvent(1, reportBuilder.getEventId(), reportBuilder.build());
        doReport();
    }

    public void onOperationEvent(ReportBuilder reportBuilder) {
        onEvent(0, reportBuilder.getEventId(), reportBuilder.build());
    }

    public void onReport() {
        if (HmsHiAnalyticsUtils.getInitFlag()) {
            LogLocation.d(TAG, "analyticsInstance.onReport");
            HmsHiAnalyticsUtils.onReport();
        }
    }
}
