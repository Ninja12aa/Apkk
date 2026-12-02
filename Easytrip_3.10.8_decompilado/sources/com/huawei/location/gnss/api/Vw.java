package com.huawei.location.gnss.api;

import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.support.api.entity.location.updates.RequestLocationUpdatesRequest;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class Vw {
    private LocationManager yn;

    public Vw() {
        Object systemService = ContextUtil.getContext().getSystemService("location");
        if (systemService instanceof LocationManager) {
            this.yn = (LocationManager) systemService;
        }
    }

    private void yn(LocationListener locationListener, LocationRequest locationRequest, String str, long j, float f) throws ClassNotFoundException, IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        LogLocation.i("NativeNetworkProvider", "requestLocationByNative begin: " + locationRequest.toString());
        Class<?> cls = Class.forName("android.location.LocationRequest");
        Object newInstance = cls.newInstance();
        Class<?> cls2 = Long.TYPE;
        Method method = cls.getMethod("createFromDeprecatedProvider", String.class, cls2, Float.TYPE, Boolean.TYPE);
        Method method2 = cls.getMethod("setFastestInterval", cls2);
        Method method3 = cls.getMethod("setExpireAt", cls2);
        Class<?> cls3 = Integer.TYPE;
        LocationManager.class.getMethod("requestLocationUpdates", cls, LocationListener.class, Looper.class).invoke(this.yn, cls.getMethod("setQuality", cls3).invoke(cls.getMethod("setProvider", String.class).invoke(method2.invoke(cls.getMethod("setNumUpdates", cls3).invoke(method3.invoke(method.invoke(newInstance, str, Long.valueOf(j), Float.valueOf(f), Boolean.FALSE), Long.valueOf(locationRequest.getExpirationTime())), Integer.valueOf(locationRequest.getNumUpdates())), Long.valueOf(locationRequest.getFastestInterval())), str), Integer.valueOf(locationRequest.getPriority())), locationListener, Looper.getMainLooper());
    }

    private void yn(String str, long j, float f, LocationListener locationListener) {
        String str2;
        LogLocation.i("NativeNetworkProvider", "requestLocationByAPI: provider: " + str + ", minTime: " + j + ", minDistance: " + f);
        try {
            this.yn.requestLocationUpdates(str, j, f, locationListener, Looper.getMainLooper());
        } catch (IllegalArgumentException unused) {
            str2 = "deratedRequest IllegalArgumentException";
            LogLocation.e("LocationManagerAdapter", str2);
        } catch (SecurityException unused2) {
            str2 = "deratedRequest SecurityException";
            LogLocation.e("LocationManagerAdapter", str2);
        } catch (Exception unused3) {
            str2 = "deratedRequest other exception";
            LogLocation.e("LocationManagerAdapter", str2);
        }
    }

    public synchronized void yn(LocationListener locationListener) {
        String str;
        String str2;
        try {
            this.yn.removeUpdates(locationListener);
        } catch (IllegalArgumentException unused) {
            str = "NativeNetworkProvider";
            str2 = "removeUpdates, IllegalArgumentException";
            LogLocation.e(str, str2);
        } catch (SecurityException unused2) {
            str = "NativeNetworkProvider";
            str2 = "removeUpdates, SecurityException";
            LogLocation.e(str, str2);
        } catch (Exception unused3) {
            str = "NativeNetworkProvider";
            str2 = "removeUpdates, other exception";
            LogLocation.e(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038 A[Catch: all -> 0x00a1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0007, B:7:0x000d, B:11:0x0016, B:21:0x0030, B:25:0x0038, B:28:0x0055, B:38:0x005d, B:32:0x0066, B:33:0x006d, B:35:0x0076, B:39:0x007e, B:36:0x0086, B:34:0x008e, B:42:0x0098), top: B:2:0x0001, inners: #3, #4, #6, #7, #8, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void yn(RequestLocationUpdatesRequest requestLocationUpdatesRequest, LocationListener locationListener) {
        String str;
        String str2;
        String str3;
        if (requestLocationUpdatesRequest == null || locationListener == null) {
            LogLocation.e("NativeNetworkProvider", "requestLocationFromNative, illegal argument");
            return;
        }
        LocationRequest locationRequest = requestLocationUpdatesRequest.getLocationRequest();
        if (locationRequest == null) {
            LogLocation.e("NativeNetworkProvider", "requestLocationFromNative, illegal argument");
            return;
        }
        int priority = locationRequest.getPriority();
        if (priority != 100 && priority != 102 && priority != 104 && priority != 300) {
            str = "";
            if (TextUtils.isEmpty(str)) {
                long min = Math.min(locationRequest.getInterval(), Long.MAX_VALUE);
                float min2 = Math.min(locationRequest.getSmallestDisplacement(), Float.MAX_VALUE);
                try {
                    try {
                        try {
                            try {
                                try {
                                    yn(locationListener, locationRequest, str, min, min2);
                                } catch (InvocationTargetException unused) {
                                    LogLocation.e("NativeNetworkProvider", "requestLocationByNative InvocationTargetException");
                                    yn(str, min, min2, locationListener);
                                    return;
                                }
                            } catch (ClassNotFoundException unused2) {
                                LogLocation.e("NativeNetworkProvider", "requestLocationByNative ClassNotFoundException");
                                yn(str, min, min2, locationListener);
                                return;
                            }
                        } catch (NoSuchMethodException unused3) {
                            LogLocation.e("NativeNetworkProvider", "requestLocationByNative NoSuchMethodException");
                            yn(str, min, min2, locationListener);
                            return;
                        }
                    } catch (IllegalAccessException unused4) {
                        LogLocation.e("NativeNetworkProvider", "requestLocationByNative IllegalAccessException");
                        yn(str, min, min2, locationListener);
                        return;
                    } catch (SecurityException unused5) {
                        str2 = "NativeNetworkProvider";
                        str3 = "requestLocationByNative SecurityException";
                        LogLocation.e(str2, str3);
                        return;
                    }
                } catch (InstantiationException unused6) {
                    LogLocation.e("NativeNetworkProvider", "requestLocationByNative InstantiationException");
                    yn(str, min, min2, locationListener);
                    return;
                } catch (Exception unused7) {
                    str2 = "NativeNetworkProvider";
                    str3 = "requestLocationByNative other exception";
                    LogLocation.e(str2, str3);
                    return;
                }
                return;
            }
            return;
        }
        str = "network";
        if (TextUtils.isEmpty(str)) {
        }
    }
}
