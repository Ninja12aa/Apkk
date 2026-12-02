package com.huawei.location.logic;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.location.HwLocationResult;
import com.huawei.hms.location.LocationProviderCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.support.api.entity.location.updates.RequestLocationUpdatesRequest;
import com.huawei.hms.support.api.location.common.exception.LocationStatusCode;
import com.huawei.location.callback.Ot;
import com.huawei.location.callback.oc;
import com.huawei.location.callback.ut;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.exception.LocationServiceException;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.LocationUtil;
import com.huawei.location.lite.common.util.NetworkUtil;
import com.huawei.location.lite.common.util.PermissionUtil;
import com.huawei.location.lite.common.util.ROMUtil;
import com.huawei.location.logic.d2;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes5.dex */
public class LW {
    private static volatile LW FB;
    private com.huawei.location.provider.yn E5 = new com.huawei.location.provider.yn();
    private dC LW;
    private Handler dC;
    private static final boolean yn = ROMUtil.isGmsRom();
    private static final byte[] Vw = new byte[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class Vw implements Runnable {
        final /* synthetic */ com.huawei.location.callback.d2 yn;

        Vw(LW lw, com.huawei.location.callback.d2 d2Var) {
            this.yn = d2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.yn.yn(LocationUtil.isLocationEnabled(ContextUtil.getContext()), NetworkUtil.isNetworkAvailable(ContextUtil.getContext()));
        }
    }

    /* loaded from: classes5.dex */
    class yn implements LocationProviderCallback {
        yn() {
        }

        @Override // com.huawei.hms.location.LocationProviderCallback
        public void onLocationChanged(HwLocationResult hwLocationResult) {
            if (PermissionUtil.checkSelfPermission(ContextUtil.getContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) || PermissionUtil.checkSelfPermission(ContextUtil.getContext(), LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING)) {
                LW.yn(LW.this, hwLocationResult);
            } else {
                LogLocation.i("HwLocationManager", "dispatchCallback fail, location permission is denied");
            }
        }
    }

    private LW() {
        com.huawei.location.nlp.api.yn.yn().yn(new yn());
        com.huawei.location.crowdsourcing.Vw.yn(ContextUtil.getContext());
    }

    private void Vw(com.huawei.location.cache.Vw vw) {
        if (vw.dC() == null) {
            return;
        }
        if (yn) {
            this.E5.yn(vw);
        } else {
            com.huawei.location.nlp.api.yn.yn().yn(vw.dC());
        }
    }

    private com.huawei.location.callback.d2 yn(com.huawei.location.cache.Vw vw, oc ocVar) {
        if (yn) {
            Ot ot = new Ot(vw.dC(), ocVar);
            ot.Vw(yn(vw, ot));
            vw.yn(ot);
            com.huawei.location.cache.yn.Vw().yn(vw);
            this.E5.Vw(vw);
            return ot;
        }
        com.huawei.location.callback.zp zpVar = new com.huawei.location.callback.zp(vw.dC(), ocVar);
        zpVar.Vw(yn(vw, zpVar));
        vw.yn(zpVar);
        com.huawei.location.cache.yn.Vw().yn(vw);
        com.huawei.location.nlp.api.yn.yn().Vw(vw.dC());
        return zpVar;
    }

    public static LW yn() {
        if (FB == null) {
            synchronized (Vw) {
                if (FB == null) {
                    FB = new LW();
                }
            }
        }
        return FB;
    }

    private void yn(com.huawei.location.callback.d2 d2Var) {
        if (this.dC == null) {
            HandlerThread handlerThread = new HandlerThread("FullSDK-hwLocationManager-HwLocationManager");
            handlerThread.start();
            this.dC = new Handler(handlerThread.getLooper());
        }
        this.dC.postDelayed(new Vw(this, d2Var), 100L);
    }

    static void yn(LW lw, HwLocationResult hwLocationResult) {
        lw.getClass();
        Iterator<Map.Entry<String, com.huawei.location.cache.Vw>> it = com.huawei.location.cache.yn.Vw().yn().entrySet().iterator();
        while (it.hasNext()) {
            com.huawei.location.cache.Vw value = it.next().getValue();
            if (value == null) {
                LogLocation.i("HwLocationManager", "dispatchCallback fail, wrapLocationRequest is null");
            } else if (value.yn() == null || TextUtils.isEmpty(value.d2()) || !com.huawei.location.activity.model.Vw.yn(value.dC())) {
                LogLocation.i("HwLocationManager", "dispatchCallback fail, request is invalid");
                it.remove();
                lw.yn(value);
            } else {
                int FB2 = value.FB();
                if (FB2 == 102 || FB2 == 104 || FB2 == 300 || FB2 == 400 || FB2 == 100) {
                    value.yn().LW(hwLocationResult);
                }
            }
        }
    }

    private boolean yn(int i) {
        return i == 300 || i == 102 || i == 104;
    }

    public synchronized void FB(com.huawei.location.cache.Vw vw, oc ocVar) {
        com.huawei.location.callback.d2 d2Var;
        if (com.huawei.location.cache.yn.Vw().yn(vw.d2())) {
            try {
                yn(vw.d2());
            } catch (LocationServiceException unused) {
                LogLocation.e("HwLocationManager", "requestLocationUpdatesEx throw locationServiceException");
            }
        }
        int FB2 = vw.FB();
        RequestLocationUpdatesRequest dC = vw.dC();
        LogLocation.i("HwLocationManager", "requestLocationUpdatesEx priority = " + FB2);
        if (FB2 == 300) {
            d2Var = yn(vw, ocVar);
        } else {
            if (FB2 != 200) {
                Vw(vw, ocVar);
                return;
            }
            com.huawei.location.callback.E5 e5 = new com.huawei.location.callback.E5(dC, ocVar);
            e5.Vw(yn(vw, e5));
            vw.yn(e5);
            com.huawei.location.cache.yn.Vw().yn(vw);
            com.huawei.location.gnss.api.yn.yn().yn(dC, e5);
            d2Var = e5;
        }
        d2Var.yn.yn();
        yn(d2Var);
        int FB3 = vw.FB();
        if (this.LW == null) {
            this.LW = new dC();
        }
        if (yn(FB3)) {
            this.LW.registerNetworkObserve();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if ((r4 - r6) > 60000000000L) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Location Vw() {
        if (!LocationUtil.isLocationEnabled(ContextUtil.getContext())) {
            LogLocation.i("HwLocationManager", "location unable");
            return null;
        }
        Location yn2 = com.huawei.location.gnss.api.yn.yn().yn("gps");
        Location yn3 = com.huawei.location.gnss.api.yn.yn().yn("network");
        Location FB2 = com.huawei.location.cache.yn.Vw().FB();
        if (yn3 != null) {
            if (FB2 == null) {
                LogLocation.i("HwLocationManager", "cacheLocation loacation is null,use native network");
            } else {
                long elapsedRealtimeNanos = yn3.getElapsedRealtimeNanos();
                long elapsedRealtimeNanos2 = FB2.getElapsedRealtimeNanos();
                LogLocation.i("HwLocationManager", "nativeLocTime:" + elapsedRealtimeNanos + ",cacheLocTime:" + elapsedRealtimeNanos2);
            }
            if (yn2 != null) {
                LogLocation.i("HwLocationManager", "return netBestLoc");
                return yn3;
            }
            if (yn3 == null) {
                LogLocation.i("HwLocationManager", "return nativeGPSLoc");
                return yn2;
            }
            long elapsedRealtimeNanos3 = yn2.getElapsedRealtimeNanos();
            long elapsedRealtimeNanos4 = yn3.getElapsedRealtimeNanos();
            if (Math.abs(elapsedRealtimeNanos3 - elapsedRealtimeNanos4) < 11000000000L) {
                if (yn2.getAccuracy() < yn3.getAccuracy()) {
                    LogLocation.i("HwLocationManager", "return nativeGPSLoc");
                    return yn2;
                }
                LogLocation.i("HwLocationManager", "return netBestLoc");
                return yn3;
            }
            if (elapsedRealtimeNanos3 > elapsedRealtimeNanos4) {
                LogLocation.i("HwLocationManager", "return nativeGPSLoc");
                return yn2;
            }
            LogLocation.i("HwLocationManager", "return netBestLoc");
            return yn3;
        }
        LogLocation.i("HwLocationManager", "native network is null,use cache network");
        yn3 = FB2;
        if (yn2 != null) {
        }
    }

    public void yn(String str) throws LocationServiceException {
        com.huawei.location.cache.Vw Vw2 = com.huawei.location.cache.yn.Vw().Vw(str);
        if (Vw2 == null || TextUtils.isEmpty(Vw2.LW())) {
            throw new LocationServiceException(LocationStatusCode.NO_MATCHED_CALLBACK, LocationStatusCode.getStatusCodeString(LocationStatusCode.NO_MATCHED_CALLBACK));
        }
        yn(Vw2);
    }

    private boolean yn(com.huawei.location.cache.Vw vw, com.huawei.location.callback.d2 d2Var) {
        LocationRequest Vw2 = vw.Vw();
        if (Vw2 == null) {
            return false;
        }
        long maxWaitTime = Vw2.getMaxWaitTime();
        if (maxWaitTime <= 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() + maxWaitTime < 0) {
            throw new LocationServiceException(10101, com.huawei.location.constant.yn.yn(10101));
        }
        if (maxWaitTime / 2 < Vw2.getInterval()) {
            return false;
        }
        LogLocation.i("HwLocationManager", "maxWaitTime is enable , add to MaxWaitTimeQueue");
        d2.Vw.yn.yn(d2Var, vw.E5(), Vw2.getMaxWaitTime(), Vw2);
        return true;
    }

    public synchronized void Vw(com.huawei.location.cache.Vw vw, oc ocVar) {
        com.huawei.location.callback.d2 d2Var;
        if (com.huawei.location.cache.yn.Vw().yn(vw.d2())) {
            try {
                yn(vw.d2());
            } catch (LocationServiceException unused) {
                LogLocation.e("HwLocationManager", "requestLocationUpdates throw locationServiceException");
            }
        }
        RequestLocationUpdatesRequest dC = vw.dC();
        if (TextUtils.equals(vw.LW(), "network")) {
            d2Var = yn(vw, ocVar);
        } else if (TextUtils.equals(vw.LW(), "fused")) {
            if (yn) {
                d2Var = new com.huawei.location.callback.dC(vw.dC(), ocVar);
                d2Var.Vw(yn(vw, d2Var));
                vw.yn(d2Var);
                com.huawei.location.cache.yn.Vw().yn(vw);
                this.E5.Vw(vw);
            } else {
                d2Var = new ut(vw.dC(), ocVar);
                d2Var.Vw(yn(vw, d2Var));
                vw.yn(d2Var);
                com.huawei.location.cache.yn.Vw().yn(vw);
                com.huawei.location.nlp.api.yn.yn().Vw(vw.dC());
            }
            com.huawei.location.gnss.api.yn.yn().yn(vw.dC(), d2Var);
        } else {
            if (!TextUtils.equals(vw.LW(), "passive")) {
                LogLocation.i("HwLocationManager", "end");
                return;
            }
            com.huawei.location.callback.zp zpVar = new com.huawei.location.callback.zp(dC, ocVar);
            zpVar.Vw(yn(vw, zpVar));
            vw.yn(zpVar);
            com.huawei.location.cache.yn.Vw().yn(vw);
            com.huawei.location.gnss.api.yn.yn().yn(dC, zpVar);
            d2Var = zpVar;
        }
        ocVar.yn();
        yn(d2Var);
        int FB2 = vw.FB();
        if (this.LW == null) {
            this.LW = new dC();
        }
        if (yn(FB2)) {
            this.LW.registerNetworkObserve();
        }
    }

    private void yn(com.huawei.location.cache.Vw vw) {
        dC dCVar;
        RequestLocationUpdatesRequest dC = vw.dC();
        d2.Vw.yn.yn(vw, dC.getTid());
        String LW = vw.LW();
        LogLocation.i("HwLocationManager", "handlerRemoveRequest, uuid is " + dC.getUuid() + ", provider is " + LW);
        if (!TextUtils.equals(LW, "network")) {
            if (!TextUtils.equals(LW, "fused")) {
                if (!TextUtils.equals(LW, "passive") && !TextUtils.equals(LW, "gps")) {
                    LogLocation.i("HwLocationManager", "handlerRemoveRequest fail");
                    return;
                }
                com.huawei.location.gnss.api.yn.yn().yn(vw.yn());
                int FB2 = vw.FB();
                if (this.LW != null && yn(FB2)) {
                    this.LW.unRegisterNetworkObserve();
                }
                if (com.huawei.location.cache.yn.Vw().yn().isEmpty() || (dCVar = this.LW) == null) {
                }
                dCVar.unRegisterAllObserve();
                this.LW = null;
                return;
            }
            com.huawei.location.gnss.api.yn.yn().yn(vw.yn());
        }
        Vw(vw);
        int FB22 = vw.FB();
        if (this.LW != null) {
            this.LW.unRegisterNetworkObserve();
        }
        if (com.huawei.location.cache.yn.Vw().yn().isEmpty()) {
        }
    }
}
