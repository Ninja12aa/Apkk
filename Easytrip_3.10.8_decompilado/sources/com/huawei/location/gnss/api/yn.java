package com.huawei.location.gnss.api;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.support.api.entity.location.updates.RequestLocationUpdatesRequest;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.PermissionUtil;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class yn {
    private static volatile yn Vw;
    private static final byte[] yn = new byte[0];
    private com.huawei.location.gnss.sdm.Vw E5;
    private LocationManager FB;
    private List<LocationListener> LW = null;
    private HandlerThread dC;

    private yn() {
        HandlerThread handlerThread = new HandlerThread("Loc-GNSS");
        this.dC = handlerThread;
        handlerThread.start();
        Object systemService = ContextUtil.getContext().getSystemService("location");
        if (systemService instanceof LocationManager) {
            this.FB = (LocationManager) systemService;
        }
    }

    public static yn yn() {
        if (Vw == null) {
            synchronized (yn) {
                if (Vw == null) {
                    Vw = new yn();
                }
            }
        }
        return Vw;
    }

    public synchronized Location yn(String str) {
        Location location;
        try {
            location = this.FB.getLastKnownLocation(str);
        } catch (SecurityException unused) {
            LogLocation.e("GnssClient", "getLastKnownLocation, security exception");
            location = null;
        }
        return location;
    }

    public synchronized void yn(LocationListener locationListener) {
        LogLocation.i("GnssClient", "removeLocationUpdates");
        if (!PermissionUtil.checkSelfPermission(ContextUtil.getContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            LogLocation.e("GnssClient", "checkSelfPermission fail");
            return;
        }
        List<LocationListener> list = this.LW;
        if (list == null || !list.remove(locationListener)) {
            this.FB.removeUpdates(locationListener);
        } else {
            this.E5.Vw(locationListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x0116, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000f, B:10:0x0018, B:14:0x002a, B:24:0x0074, B:26:0x007b, B:29:0x0084, B:31:0x008c, B:35:0x00a2, B:37:0x00a6, B:38:0x00ad, B:40:0x00b1, B:41:0x00b8, B:43:0x00c8, B:46:0x0094, B:47:0x00d4, B:49:0x00d8, B:51:0x00e4, B:56:0x00fd, B:61:0x010d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084 A[Catch: all -> 0x0116, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000f, B:10:0x0018, B:14:0x002a, B:24:0x0074, B:26:0x007b, B:29:0x0084, B:31:0x008c, B:35:0x00a2, B:37:0x00a6, B:38:0x00ad, B:40:0x00b1, B:41:0x00b8, B:43:0x00c8, B:46:0x0094, B:47:0x00d4, B:49:0x00d8, B:51:0x00e4, B:56:0x00fd, B:61:0x010d), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void yn(RequestLocationUpdatesRequest requestLocationUpdatesRequest, LocationListener locationListener) {
        String str;
        String str2;
        String str3;
        String str4;
        if (!PermissionUtil.checkSelfPermission(ContextUtil.getContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            LogLocation.e("GnssClient", "checkSelfPermission fail");
            return;
        }
        LocationRequest locationRequest = requestLocationUpdatesRequest.getLocationRequest();
        if (!TextUtils.isEmpty(requestLocationUpdatesRequest.getTid()) && locationRequest != null) {
            LogLocation.i("GnssClient", "requestLocationUpdates, priority is " + locationRequest.getPriority() + ", interval is " + locationRequest.getInterval() + ", smallestDisplacement is " + locationRequest.getSmallestDisplacement());
            int priority = locationRequest.getPriority();
            if (priority != 100 && priority != 200 && priority != 400) {
                str = priority == 105 ? "passive" : "";
                str2 = str;
                if (!TextUtils.isEmpty(str2)) {
                    LogLocation.e("GnssClient", "priority is invalid");
                    return;
                }
                if (str2.equals("gps")) {
                    Map<String, String> extras = locationRequest.getExtras();
                    if (extras == null ? false : "1".equals(extras.get("SuperGnssEnable"))) {
                        if (this.LW == null) {
                            this.LW = new ArrayList();
                        }
                        if (this.E5 == null) {
                            this.E5 = new com.huawei.location.gnss.sdm.Vw();
                        }
                        if (this.E5.yn(locationRequest.getInterval(), locationRequest.getSmallestDisplacement(), locationListener)) {
                            this.LW.remove(locationListener);
                            this.LW.add(locationListener);
                            return;
                        }
                    }
                }
                if (this.dC == null) {
                    HandlerThread handlerThread = new HandlerThread("Loc-GNSS");
                    this.dC = handlerThread;
                    handlerThread.start();
                }
                try {
                    this.FB.requestLocationUpdates(str2, locationRequest.getInterval(), locationRequest.getSmallestDisplacement(), locationListener, this.dC.getLooper());
                } catch (IllegalArgumentException unused) {
                    str3 = "GnssClient";
                    str4 = "LocationManager requestLocationUpdates throw IllegalArgumentException";
                    LogLocation.e(str3, str4);
                    return;
                } catch (SecurityException unused2) {
                    str3 = "GnssClient";
                    str4 = "LocationManager requestLocationUpdates throw SecurityException";
                    LogLocation.e(str3, str4);
                    return;
                } catch (Exception unused3) {
                    str3 = "GnssClient";
                    str4 = "LocationManager requestLocationUpdates throw other exception";
                    LogLocation.e(str3, str4);
                    return;
                }
                return;
            }
            str = "gps";
            str2 = str;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        LogLocation.e("GnssClient", "requestLocationUpdatesRequest is invalid");
    }
}
