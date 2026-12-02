package com.huawei.location.support;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.location.entity.activity.ActivityRecognitionResult;
import com.huawei.hms.location.entity.activity.DetectedActivity;
import com.huawei.location.base.activity.ISoftARManager;
import com.huawei.location.base.activity.callback.ARCallback;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.android.receiver.ScreenStatusBroadcastReceiver;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.PermissionUtil;
import com.huawei.location.router.LocationNaming;
import com.huawei.location.router.RouterTaskHandler;
import com.huawei.location.router.entity.IRouterResponse;
import com.huawei.location.router.entity.RouterRequest;
import com.huawei.location.sdm.Config;
import com.huawei.location.tiles.store.dC;
import java.util.UUID;

/* loaded from: classes5.dex */
public class yn {
    private Vw[] E5;
    private boolean FB;
    private Config G3;
    private Vw[] LW;
    private dC Ot;
    private Vw[] d2;
    private Vw[] dC;
    private FB oc;
    private com.huawei.location.ephemeris.yn ut;
    private ISoftARManager zp;
    private int yn = -1;
    private long Vw = 0;
    private ARCallback Yx = new C0119yn();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class FB extends Handler {
        FB(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 11) {
                yn.this.yn();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class Vw {
        int FB;
        boolean Vw = true;
        boolean yn;

        Vw() {
        }
    }

    /* renamed from: com.huawei.location.support.yn$yn, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0119yn implements ARCallback {
        C0119yn() {
        }

        @Override // com.huawei.location.base.activity.callback.ARCallback
        public void onActivityRecognition(ActivityRecognitionResult activityRecognitionResult) {
            LogLocation.i("SDMSupportManager", "onActivityRecognition");
            if (activityRecognitionResult == null || activityRecognitionResult.getProbableActivities() == null || activityRecognitionResult.getProbableActivities().size() <= 0) {
                return;
            }
            DetectedActivity detectedActivity = activityRecognitionResult.getProbableActivities().get(0);
            if (detectedActivity != null) {
                yn.this.yn = detectedActivity.getType();
            }
            if (yn.this.yn != 2 || activityRecognitionResult.getProbableActivities().size() <= 1) {
                return;
            }
            DetectedActivity detectedActivity2 = activityRecognitionResult.getProbableActivities().get(1);
            if (detectedActivity != null) {
                yn.this.yn = detectedActivity2.getType();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yn() {
        IRouterResponse execute = RouterTaskHandler.getInstance().execute(new RouterRequest(LocationNaming.REQUEST_ADAPTER_SDM, "", UUID.randomUUID().toString(), null));
        if (execute instanceof ISoftARManager) {
            this.zp = (ISoftARManager) execute;
        }
        ISoftARManager iSoftARManager = this.zp;
        if (iSoftARManager != null) {
            iSoftARManager.requestActivityUpdates(1000L, this.Yx);
        }
        this.LW = new Vw[2];
        this.dC = new Vw[2];
        this.E5 = new Vw[2];
        this.d2 = new Vw[2];
        this.Ot = new dC(25, 30);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r8 != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean yn(Vw[] vwArr, boolean z) {
        Vw vw;
        int i;
        int i2;
        if (vwArr == null || vwArr.length < 2) {
            yn();
            return false;
        }
        Vw vw2 = vwArr[0];
        if (vw2 == null) {
            LogLocation.i("SDMSupportManager", "sdm record status[0] first time");
            Vw vw3 = new Vw();
            vwArr[0] = vw3;
            vw3.yn = z;
            vwArr[0].FB++;
            vw = vwArr[0];
        } else {
            if (vw2.yn != z) {
                Vw vw4 = vwArr[1];
                if (vw4 == null) {
                    LogLocation.i("SDMSupportManager", "sdm record status[1] first time");
                    Vw vw5 = new Vw();
                    vwArr[1] = vw5;
                    vw5.yn = z;
                    vwArr[1].FB++;
                } else {
                    vw4.FB++;
                    Config config = this.G3;
                    if (config != null) {
                        boolean z2 = z | vwArr[0].Vw;
                        i2 = config.yn();
                        i = this.G3.Vw();
                    } else if (z || vwArr[0].Vw) {
                        i2 = 3;
                        i = i2;
                        if (vwArr[1].FB >= i) {
                            LogLocation.i("SDMSupportManager", "sdm status changed");
                            Vw vw6 = vwArr[1];
                            vwArr[0] = vw6;
                            vw6.Vw = false;
                            vwArr[1] = null;
                        }
                    } else {
                        i = 10;
                        if (vwArr[1].FB >= i) {
                        }
                    }
                }
            } else {
                vwArr[0].FB++;
                if (vwArr[1] != null) {
                    LogLocation.i("SDMSupportManager", "sdm destroy status[1]");
                    vwArr[1] = null;
                }
            }
            vw = vwArr[0];
        }
        return vw.yn;
    }

    public void Vw() {
        ISoftARManager iSoftARManager = this.zp;
        if (iSoftARManager != null) {
            iSoftARManager.removeActivityUpdates(this.Yx);
            this.yn = -1;
        }
        this.oc = null;
    }

    public void yn(Looper looper, com.huawei.location.ephemeris.yn ynVar, Config config) {
        this.G3 = config;
        this.ut = ynVar;
        if (this.oc == null) {
            this.oc = new FB(looper);
        }
        if (this.oc.hasMessages(11)) {
            LogLocation.i("SDMSupportManager", "init failed,caz has msg");
        } else {
            this.oc.sendEmptyMessage(11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r13 >= r5.dC()) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean yn(double d, double d2, float f) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.Vw > 1000) {
            this.Vw = currentTimeMillis;
            boolean yn = yn(this.LW, ScreenStatusBroadcastReceiver.isScreenOn());
            boolean yn2 = yn(this.dC, !PermissionUtil.isAppIsInBackground(ContextUtil.getContext().getPackageName()));
            Vw[] vwArr = this.E5;
            LogLocation.i("SDMSupportManager", "currentARType: " + this.yn);
            int i = this.yn;
            if (i == 3 || i == 7) {
                if (this.G3 != null) {
                }
                z = true;
            } else {
                if (this.G3 != null && f < r5.dC()) {
                    LogLocation.i("SDMSupportManager", "speed: " + f);
                    z = true;
                }
                z = false;
            }
            boolean yn3 = yn(vwArr, z);
            Vw[] vwArr2 = this.d2;
            dC dCVar = this.Ot;
            boolean yn4 = yn(vwArr2, dCVar != null ? dCVar.yn(d, d2) : false);
            boolean z2 = yn && yn2 && yn3 && yn4;
            this.FB = z2;
            if (z2) {
                com.huawei.location.ephemeris.yn ynVar = this.ut;
                if (ynVar == null) {
                    return false;
                }
                boolean yn5 = ynVar.yn();
                this.FB = yn5;
                LogLocation.i("SDMSupportManager", yn5 ? "sdm is ok" : "sdm is bad caz EphModule not available");
                return this.FB;
            }
            LogLocation.i("SDMSupportManager", "sdm is bad caz after smooth:   screen[" + yn + "]; isForeground[" + yn2 + "]; ar[" + yn3 + "]; tile[" + yn4 + "]");
            return this.FB;
        }
        LogLocation.i("SDMSupportManager", "sdm check time support: " + this.FB);
        return this.FB;
    }
}
