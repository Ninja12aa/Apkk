package com.huawei.hms.maps.common.util;

import android.app.Application;
import android.content.Context;
import android.os.RemoteException;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.MapClientIdentify;
import com.huawei.hms.maps.internal.HmsUtil;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IDistanceCalculatorDelegate;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.RuntimeRemoteException;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.maps.utils.MapClientUtil;
import com.huawei.hms.maps.utils.MapsAdvUtil;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes5.dex */
public class mab {
    private static IDistanceCalculatorDelegate a;

    /* JADX INFO: Access modifiers changed from: protected */
    public static double a(LatLng latLng, LatLng latLng2) {
        if (latLng == null || latLng2 == null) {
            return 0.0d;
        }
        try {
            if (MapsAdvUtil.containsMapsBasic()) {
                LogM.d("MapUtil", "computeDistanceBetween from basic.");
                if (a == null) {
                    a = new com.huawei.hms.maps.provider.inhuawei.IDistanceCalculatorDelegate();
                }
                return a.computeDistanceBetween(latLng, latLng2);
            }
            if (a == null) {
                a();
            }
            IDistanceCalculatorDelegate iDistanceCalculatorDelegate = a;
            if (iDistanceCalculatorDelegate != null) {
                return iDistanceCalculatorDelegate.computeDistanceBetween(latLng, latLng2);
            }
            return 0.0d;
        } catch (RemoteException e) {
            LogM.d("MapUtil", "RemoteException: " + e.toString());
            return 0.0d;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int a(Context context) {
        if (b() && !c()) {
            LogM.d("MapUtil", "isHmsMapAvailable is 2");
            return 2;
        }
        if (new AvailableAdapter(HmsUtil.getMinHmsVersion(context)).isHuaweiMobileServicesAvailable(context) != 0) {
            LogM.d("MapUtil", "isHmsMapAvailable is 1");
            return 1;
        }
        LogM.d("MapUtil", "isHmsMapAvailable is 0");
        return 0;
    }

    private static void a() {
        StringBuilder sb;
        String invocationTargetException;
        try {
            Application application = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            MapClientIdentify mapClientIdentify = new MapClientIdentify();
            int isHmsAvailable = HmsUtil.isHmsAvailable(application);
            if (isHmsAvailable != 0) {
                LogM.e("MapUtil", "hmsState check failed: " + isHmsAvailable);
            }
            ICreator b = com.huawei.hms.maps.internal.mab.b(application);
            mapClientIdentify.regestIdentity(application, b);
            if (b == null) {
                LogM.d("MapUtil", "creator is null");
            } else {
                a = b.newDistanceCalculatorDelegate(ObjectWrapper.wrap(com.huawei.hms.maps.internal.mab.d(application)));
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (ClassNotFoundException e2) {
            sb = new StringBuilder("ClassNotFoundException: ");
            invocationTargetException = e2.toString();
            sb.append(invocationTargetException);
            LogM.e("MapUtil", sb.toString());
        } catch (IllegalAccessException e3) {
            sb = new StringBuilder("IllegalAccessException: ");
            invocationTargetException = e3.toString();
            sb.append(invocationTargetException);
            LogM.e("MapUtil", sb.toString());
        } catch (NoSuchMethodException e4) {
            sb = new StringBuilder("NoSuchMethodException: ");
            invocationTargetException = e4.toString();
            sb.append(invocationTargetException);
            LogM.e("MapUtil", sb.toString());
        } catch (InvocationTargetException e5) {
            sb = new StringBuilder("InvocationTargetException: ");
            invocationTargetException = e5.toString();
            sb.append(invocationTargetException);
            LogM.e("MapUtil", sb.toString());
        }
    }

    private static boolean b() {
        return "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("ro.product.locale.region", "")) || "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("ro.hw.country", "")) || "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("msc.sys.country", ""));
    }

    private static boolean c() {
        StringBuilder sb;
        int length;
        if (!MapClientUtil.getSystemProperties("ro.build.version.magic", "").equals("") || !MapClientUtil.getSystemProperties("ro.build.version.emui", "").contains("EmotionUI_10")) {
            return true;
        }
        String systemProperties = MapClientUtil.getSystemProperties("ro.huawei.build.display.id", "");
        LogM.d("MapUtil", "huaweiSubVersion is " + systemProperties);
        if ("".equals(systemProperties)) {
            systemProperties = MapClientUtil.getSystemProperties("ro.build.display.id", "");
            LogM.d("MapUtil", "emuiSubVersion is " + systemProperties);
        }
        String[] split = systemProperties.split(" ");
        boolean z = false;
        if (1 < split.length) {
            String[] split2 = split[1].split("\\.");
            if (3 < split2.length) {
                String str = split2[3];
                int indexOf = str.indexOf("(");
                if (-1 != indexOf) {
                    str = str.substring(0, indexOf);
                }
                try {
                    int parseInt = Integer.parseInt(split2[0]);
                    int parseInt2 = Integer.parseInt(split2[1]);
                    int parseInt3 = Integer.parseInt(split2[2]);
                    int parseInt4 = Integer.parseInt(str);
                    if (parseInt < 10 || (parseInt == 10 && parseInt2 == 0 && parseInt3 < 1 && parseInt4 < 122)) {
                        z = true;
                    }
                    return true ^ z;
                } catch (NumberFormatException e) {
                    LogM.e("MapUtil", "NumberFormatException" + e.toString());
                    return true;
                }
            }
            sb = new StringBuilder("versionStrs.length <= 3: ");
            length = split2.length;
        } else {
            sb = new StringBuilder("versions.length <= 1: ");
            length = split.length;
        }
        sb.append(length);
        LogM.e("MapUtil", sb.toString());
        return false;
    }
}
