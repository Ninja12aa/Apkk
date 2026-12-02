package com.huawei.location.lite.common.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.huawei.android.os.BuildEx;
import com.huawei.android.telephony.ServiceStateEx;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;

/* loaded from: classes5.dex */
public class NetworkUtil {
    private static final String NETWORK_2G = "2G";
    private static final String NETWORK_3G = "3G";
    private static final String NETWORK_4G = "4G";
    private static final String NETWORK_5G = "5G";
    private static final String NETWORK_NONE = "";
    private static final String NETWORK_WIFI = "wifi";
    private static final String TAG = "NetworkUtil";

    /* loaded from: classes5.dex */
    public static final class NetType {
        public static final int TYPE_2G = 2;
        public static final int TYPE_3G = 3;
        public static final int TYPE_4G = 4;
        public static final int TYPE_4G_NSA = 7;
        public static final int TYPE_5G = 5;
        public static final int TYPE_5G_SA = 8;
        public static final int TYPE_MOBILE = 6;
        public static final int TYPE_NO_NETWORK = -1;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WIFI = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r3 = r3.getServiceState();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int getHwNetworkType(Context context) {
        String str;
        ServiceState serviceState;
        if (ReflectionUtils.checkCompatible(EmuiUtil.BUILDEX_VERSION) && context != null && (r3 = (TelephonyManager) getSystemService(context, "phone")) != null) {
            try {
                if (BuildEx.VERSION.EMUI_SDK_INT >= 21 && serviceState != null) {
                    return ServiceStateEx.getConfigRadioTechnology(serviceState);
                }
            } catch (NoClassDefFoundError unused) {
                str = "NoClassDefFoundError occur in method getHwNetworkType.";
                LogLocation.d(TAG, str);
                return 0;
            } catch (NoSuchMethodError unused2) {
                str = "NoSuchMethodError occur in method getHwNetworkType.";
                LogLocation.d(TAG, str);
                return 0;
            } catch (SecurityException unused3) {
                str = "requires permission maybe missing.";
                LogLocation.d(TAG, str);
                return 0;
            }
        }
        return 0;
    }

    private static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) getSystemService(context, "connectivity")) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (RuntimeException unused) {
            LogLocation.d(TAG, "getActiveNetworkInfo failed, exception");
            return null;
        }
    }

    public static String getNetworkState() {
        int networkType = getNetworkType(ContextUtil.getContext());
        return networkType != 1 ? networkType != 2 ? networkType != 3 ? networkType != 4 ? networkType != 5 ? "" : NETWORK_5G : NETWORK_4G : NETWORK_3G : NETWORK_2G : NETWORK_WIFI;
    }

    public static int getNetworkType() {
        return getNetworkType(ContextUtil.getContext()) != 1 ? 0 : 1;
    }

    public static int getNetworkType(Context context) {
        int i;
        int i2 = -1;
        try {
            NetworkInfo networkInfo = getNetworkInfo(context);
            if (networkInfo == null || !networkInfo.isConnected()) {
                return -1;
            }
            int type = networkInfo.getType();
            int i3 = 1;
            if (1 != type && 13 != type && (DeviceInfoUtil.getDeviceFeature(context) != 8 || 9 != type)) {
                i3 = 0;
                if (type == 0) {
                    int hwNetworkType = getHwNetworkType(context);
                    LogLocation.d(TAG, "getHwNetworkType return is: " + hwNetworkType);
                    if (hwNetworkType == 0) {
                        hwNetworkType = networkInfo.getSubtype();
                    }
                    if (hwNetworkType != 20) {
                        switch (hwNetworkType) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                                i = 2;
                                break;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                                i = 3;
                                break;
                            case 13:
                                i = 4;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                    } else {
                        i = 5;
                    }
                    if (i == 0) {
                        try {
                            if (Build.VERSION.SDK_INT >= 25) {
                                if (hwNetworkType == 16) {
                                    return 2;
                                }
                                if (hwNetworkType == 17) {
                                    return 3;
                                }
                            }
                        } catch (Exception unused) {
                            i2 = i;
                            LogLocation.e(TAG, "getNetworkType exception");
                            return i2;
                        }
                    }
                    return i;
                }
            }
            return i3;
        } catch (Exception unused2) {
        }
    }

    private static Object getSystemService(Context context, String str) {
        if (context == null) {
            LogLocation.d(TAG, "context is null");
            return null;
        }
        try {
            return context.getSystemService(str);
        } catch (RuntimeException e) {
            LogLocation.e(TAG, "SystemServer error:", e);
            return null;
        }
    }

    public static boolean isCurActiveNetInfoValid(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(context, "connectivity");
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                return networkCapabilities.hasCapability(16);
            }
        } catch (Exception unused) {
            LogLocation.e(TAG, "isNetValida exception");
        }
        return false;
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfo;
        return PermissionUtil.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") && (networkInfo = getNetworkInfo(context)) != null && networkInfo.isConnected();
    }
}
