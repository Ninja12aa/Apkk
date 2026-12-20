package com.huawei.hms.framework.common;

import A.N;
import B.l;
import C1.b;
import E0.b0;
import W8.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.UserManager;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.HwTelephonyManager;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.framework.common.hianalytics.InitReport;
import com.medallia.digital.mobilesdk.C2606t1;
import com.medallia.digital.mobilesdk.W0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkUtil {
    public static final int UNAVAILABLE = Integer.MAX_VALUE;
    public static volatile boolean isSupportIpv6Net = true;
    public static volatile int networkTypeByReceiver;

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

    public static final class SignalType {
        public static final String LTE_CQI = "lteCqi";
        public static final String LTE_DBM = "lteDbm";
        public static final String LTE_RSRP = "lteRsrp";
        public static final String LTE_RSRQ = "lteRsrq";
        public static final String LTE_RSSI = "lteRssi";
        public static final String LTE_RSSNR = "lteRssnr";
        public static final String NR_CSIRSRP = "nrCSIRsrp";
        public static final String NR_CSIRSRQ = "nrCSIRsrq";
        public static final String NR_CSISINR = "nrCSISinr";
        public static final String NR_DBM = "nrDbm";
        public static final String NR_SSRSRP = "nrSSRsrp";
        public static final String NR_SSRSRQ = "nrSSRsrq";
        public static final String NR_SSSINR = "nrSSSinr";
    }

    public static int a(Context context) {
        SignalStrength signalStrengthB;
        int dbm = Integer.MAX_VALUE;
        if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
            return Integer.MAX_VALUE;
        }
        int networkType = getNetworkType(context);
        try {
            if (networkType == 3) {
                List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthCdma.class);
                if (cellSignalStrengths.size() > 0) {
                    dbm = ((CellSignalStrengthCdma) cellSignalStrengths.get(0)).getDbm();
                } else {
                    List cellSignalStrengths2 = signalStrengthB.getCellSignalStrengths(b.j());
                    if (cellSignalStrengths2.size() > 0) {
                        dbm = b0.g(cellSignalStrengths2.get(0)).getDbm();
                    } else {
                        List cellSignalStrengths3 = signalStrengthB.getCellSignalStrengths(CellSignalStrengthWcdma.class);
                        if (cellSignalStrengths3.size() > 0) {
                            dbm = ((CellSignalStrengthWcdma) cellSignalStrengths3.get(0)).getDbm();
                        }
                    }
                }
            } else {
                if (networkType != 4) {
                    if (networkType == 5) {
                        List cellSignalStrengths4 = signalStrengthB.getCellSignalStrengths(b0.n());
                        if (cellSignalStrengths4.size() > 0) {
                            dbm = N.k(cellSignalStrengths4.get(0)).getDbm();
                        }
                    }
                    return dbm;
                }
                List cellSignalStrengths5 = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths5.size() > 0) {
                    dbm = ((CellSignalStrengthLte) cellSignalStrengths5.get(0)).getDbm();
                }
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getMobileSingalStrength: throwable:" + th.getClass());
        }
        return dbm;
    }

    public static SignalStrength b(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return getTrafficCardTelephonyManager(context).getSignalStrength();
    }

    public static int c(int i10) {
        if (i10 == -1) {
            return -1;
        }
        if (i10 != 1) {
            return (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? 6 : 0;
        }
        return 1;
    }

    public static int getCurrentNetworkType() {
        return networkTypeByReceiver;
    }

    public static String getDnsServerIps(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo;
        LinkProperties linkProperties;
        LinkedList linkedList = new LinkedList();
        if (context != null && (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    for (Network network : connectivityManager.getAllNetworks()) {
                        if (network != null && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.getType() == activeNetworkInfo.getType() && (linkProperties = connectivityManager.getLinkProperties(network)) != null) {
                            Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                            while (it.hasNext()) {
                                linkedList.add(it.next().getHostAddress());
                            }
                        }
                    }
                }
            } catch (SecurityException e10) {
                Logger.i("NKUtil", "getActiveNetworkInfo failed, exception:".concat(e10.getClass().getSimpleName()));
            } catch (RuntimeException e11) {
                Logger.i("NKUtil", "getActiveNetworkInfo failed, exception:".concat(e11.getClass().getSimpleName()));
            }
        }
        return Arrays.toString(linkedList.isEmpty() ? new String[0] : (String[]) linkedList.toArray(new String[linkedList.size()]));
    }

    public static String getHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            int i10 = a.f9164a;
            if (TextUtils.isEmpty("url is null")) {
                return str;
            }
            Log.i("UriUtil", a.a("url is null"));
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str)) {
                return new URL(str.replaceAll("[\\\\#]", W0.f24417c)).getHost();
            }
            int i11 = a.f9164a;
            if (!TextUtils.isEmpty("url don't starts with http or https")) {
                Log.e("UriUtil", a.a("url don't starts with http or https"));
            }
            return "";
        } catch (MalformedURLException e10) {
            String str2 = "getHostByURI error  MalformedURLException : " + e10.getMessage();
            int i12 = a.f9164a;
            if (!TextUtils.isEmpty(str2)) {
                Log.e("UriUtil", a.a(str2));
            }
        }
    }

    public static int getInfoWithReflect(SignalStrength signalStrength, String str) {
        try {
            if (Build.VERSION.SDK_INT > 28) {
                return Integer.MAX_VALUE;
            }
            final Method declaredMethod = SignalStrength.class.getDeclaredMethod(str, null);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.NetworkUtil.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    declaredMethod.setAccessible(true);
                    return null;
                }
            });
            return ((Integer) declaredMethod.invoke(signalStrength, null)).intValue();
        } catch (IllegalAccessException unused) {
            Logger.i("NKUtil", str + " : cannot access");
            return Integer.MAX_VALUE;
        } catch (NoSuchMethodException unused2) {
            Logger.i("NKUtil", str + " : function not found");
            return Integer.MAX_VALUE;
        } catch (InvocationTargetException unused3) {
            Logger.i("NKUtil", str + " : InvocationTargetException");
            return Integer.MAX_VALUE;
        } catch (Throwable th) {
            StringBuilder sbL = l.l(str, " : throwable:");
            sbL.append(th.getClass());
            Logger.i("NKUtil", sbL.toString());
            return Integer.MAX_VALUE;
        }
    }

    public static int getLteCqi(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                return getInfoWithReflect(signalStrengthB, "getLteCqi");
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi();
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteCqi: throwable:" + th.getClass());
        }
    }

    public static int getLteRsrp(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                return getInfoWithReflect(signalStrengthB, "getLteRsrp");
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp();
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRsrp: throwable:" + th.getClass());
        }
    }

    public static int getLteRsrq(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                return getInfoWithReflect(signalStrengthB, "getLteRsrq");
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq();
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRsrq: throwable:" + th.getClass());
        }
    }

    public static int getLteRssi(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi();
                }
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRssi: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getLteRssnr(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                return getInfoWithReflect(signalStrengthB, "getLteRssnr");
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr();
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRssnr: throwable:" + th.getClass());
        }
    }

    public static Map<String, Integer> getLteSignalInfo(Context context) {
        HashMap map = new HashMap();
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return map;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    map.put(SignalType.LTE_DBM, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getDbm()));
                    map.put(SignalType.LTE_RSRP, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp()));
                    map.put(SignalType.LTE_RSRQ, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq()));
                    map.put(SignalType.LTE_RSSNR, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr()));
                    map.put(SignalType.LTE_CQI, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi()));
                    map.put(SignalType.LTE_RSSI, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi()));
                }
            } else {
                map.put(SignalType.LTE_DBM, Integer.valueOf(getInfoWithReflect(signalStrengthB, "getDbm")));
                map.put(SignalType.LTE_RSRP, Integer.valueOf(getInfoWithReflect(signalStrengthB, "getLteRsrp")));
                map.put(SignalType.LTE_RSRQ, Integer.valueOf(getInfoWithReflect(signalStrengthB, "getLteRsrq")));
                map.put(SignalType.LTE_RSSNR, Integer.valueOf(getInfoWithReflect(signalStrengthB, "getLteRssnr")));
                map.put(SignalType.LTE_CQI, Integer.valueOf(getInfoWithReflect(signalStrengthB, "getLteCqi")));
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRssi: throwable:" + th.getClass());
        }
        return map;
    }

    public static String getMNC(Context context) {
        if (context == null || !isSimReady(context)) {
            return SystemUtils.UNKNOWN;
        }
        Object systemService = ContextCompat.getSystemService(context, "phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            Logger.e("NKUtil", "getSubscriptionOperatorType: other error!");
            return SystemUtils.UNKNOWN;
        }
        String networkOperator = telephonyManager.getNetworkOperator();
        if ("46001".equals(networkOperator) || "46006".equals(networkOperator) || "46009".equals(networkOperator)) {
            return "China_Unicom";
        }
        if ("46000".equals(networkOperator) || "46002".equals(networkOperator) || "46004".equals(networkOperator) || "46007".equals(networkOperator)) {
            return "China_Mobile";
        }
        return ("46003".equals(networkOperator) || "46005".equals(networkOperator) || "46011".equals(networkOperator)) ? "China_Telecom" : "other";
    }

    public static int getMobileRsrp(Context context) {
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return Integer.MAX_VALUE;
        }
        try {
            return Build.VERSION.SDK_INT > 28 ? a(context) : getInfoWithReflect(signalStrengthB, "getDbm");
        } catch (Throwable th) {
            Logger.i("NKUtil", "getDbm: throwable:" + th.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static String getNetWorkNSAorSA() {
        try {
            HwTelephonyManager hwTelephonyManager = HwTelephonyManager.getDefault();
            int default4GSlotId = hwTelephonyManager.getDefault4GSlotId();
            Logger.v("NKUtil", "phoneId " + default4GSlotId);
            boolean zIsNsaState = hwTelephonyManager.isNsaState(default4GSlotId);
            Logger.v("NKUtil", "isNsa " + zIsNsaState);
            return zIsNsaState ? "5G_NSA" : "5G_SA";
        } catch (Throwable unused) {
            Logger.v("NKUtil", "isNsaState error");
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager connectivityManager;
        if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (RuntimeException e10) {
            Logger.i("NKUtil", "getActiveNetworkInfo failed, exception:" + e10.getClass().getSimpleName() + e10.getMessage());
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static NetworkInfo.DetailedState getNetworkStatus(Context context) {
        NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.IDLE;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                try {
                    if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                        return detailedState;
                    }
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        detailedState = activeNetworkInfo.getDetailedState();
                    } else {
                        Logger.i("NKUtil", "getNetworkStatus networkIsConnected netInfo is null!");
                    }
                } catch (RuntimeException e10) {
                    Logger.i("NKUtil", "getNetworkStatus exception" + e10.getClass().getSimpleName() + e10.getMessage());
                }
            } else {
                Logger.i("NKUtil", "getNetworkStatus ConnectivityManager is null!");
            }
        }
        return detailedState;
    }

    public static int getNetworkType(Context context) {
        if (context != null) {
            return getNetworkType(getNetworkInfo(context), context);
        }
        return 0;
    }

    public static int getNetworkType(NetworkInfo networkInfo) {
        return getNetworkType(networkInfo, null);
    }

    public static int getNetworkType(NetworkInfo networkInfo, Context context) {
        int i10;
        if (networkInfo == null || !networkInfo.isConnected()) {
            return -1;
        }
        int type = networkInfo.getType();
        if (1 == type || 13 == type) {
            return 1;
        }
        if (type != 0) {
            return 0;
        }
        int subtype = networkInfo.getSubtype();
        Logger.v("NKUtil", "getHwNetworkType return is: " + subtype);
        if (subtype == 0) {
            subtype = networkInfo.getSubtype();
        }
        if (subtype != 20) {
            switch (subtype) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    i10 = 2;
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
                    i10 = 3;
                    break;
                case 13:
                    i10 = 4;
                    break;
                default:
                    i10 = 0;
                    break;
            }
        } else {
            i10 = 5;
        }
        if (i10 != 0) {
            return i10;
        }
        if (subtype != 16) {
            return subtype != 17 ? 0 : 3;
        }
        return 2;
    }

    public static int getNrCsiRsrp(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getCsiRsrp();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrCsiRsrp: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getNrCsiRsrq(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getCsiRsrq();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrCsiRsrq: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getNrCsiSinr(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getCsiSinr();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrCsiSinr: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static Map<String, Integer> getNrSignalInfo(Context context) {
        HashMap map = new HashMap();
        SignalStrength signalStrengthB = b(context);
        if (signalStrengthB == null) {
            return map;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
                if (cellSignalStrengths.size() > 0) {
                    map.put(SignalType.NR_DBM, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getDbm()));
                    map.put(SignalType.NR_CSIRSRP, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getCsiRsrp()));
                    map.put(SignalType.NR_CSIRSRQ, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getCsiRsrq()));
                    map.put(SignalType.NR_CSISINR, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getCsiSinr()));
                    map.put(SignalType.NR_SSRSRP, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getSsRsrp()));
                    map.put(SignalType.NR_SSRSRQ, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getSsRsrq()));
                    map.put(SignalType.NR_SSSINR, Integer.valueOf(N.k(cellSignalStrengths.get(0)).getSsSinr()));
                }
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getLteRssi: throwable:" + th.getClass());
        }
        return map;
    }

    public static int getNrSsRsrp(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getSsRsrp();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrSsRsrp: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getNrSsRsrq(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getSsRsrq();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrSsRsrq: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getNrSsSinr(Context context) {
        SignalStrength signalStrengthB;
        try {
            if (Build.VERSION.SDK_INT <= 28 || (signalStrengthB = b(context)) == null) {
                return Integer.MAX_VALUE;
            }
            List cellSignalStrengths = signalStrengthB.getCellSignalStrengths(b0.n());
            if (cellSignalStrengths.size() > 0) {
                return N.k(cellSignalStrengths.get(0)).getSsSinr();
            }
        } catch (Throwable th) {
            Logger.i("NKUtil", "getNrSsSinr: throwable:" + th.getClass());
        }
        return Integer.MAX_VALUE;
    }

    public static int getPrimaryNetworkType(Context context) {
        return c(getNetworkType(getNetworkInfo(context), context));
    }

    public static int getPrimaryNetworkType(NetworkInfo networkInfo) {
        return c(getNetworkType(networkInfo));
    }

    public static TelephonyManager getTrafficCardTelephonyManager(Context context) {
        if (context == null) {
            return null;
        }
        Object systemService = ContextCompat.getSystemService(context, "phone");
        if (systemService instanceof TelephonyManager) {
            return ((TelephonyManager) systemService).createForSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId());
        }
        return null;
    }

    public static String getWifiGatewayIp(Context context) {
        if (context == null) {
            return " ";
        }
        Object systemService = ContextCompat.getSystemService(context.getApplicationContext(), "wifi");
        if (!(systemService instanceof WifiManager)) {
            return " ";
        }
        try {
            int i10 = ((WifiManager) systemService).getDhcpInfo().gateway;
            return InetAddress.getByAddress(new byte[]{(byte) (i10 & C2606t1.f25309c), (byte) ((i10 >> 8) & C2606t1.f25309c), (byte) ((i10 >> 16) & C2606t1.f25309c), (byte) ((i10 >> 24) & C2606t1.f25309c)}).getHostAddress();
        } catch (RuntimeException | UnknownHostException e10) {
            Logger.i("NKUtil", "getWifiGatewayIp error!" + e10.getClass().getSimpleName() + e10.getMessage());
            return " ";
        }
    }

    public static int getWifiRssi(Context context) {
        TransportInfo transportInfo;
        int rssi = -127;
        if (context != null && Build.VERSION.SDK_INT >= 31) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                for (Network network : connectivityManager.getAllNetworks()) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (transportInfo = networkCapabilities.getTransportInfo()) != null && (transportInfo instanceof WifiInfo)) {
                        rssi = ((WifiInfo) transportInfo).getRssi();
                    }
                }
            } catch (RuntimeException e10) {
                Logger.i("NKUtil", "getWifiRssiLevel did not has permission!" + e10.getClass().getSimpleName() + e10.getMessage());
            }
        }
        return rssi;
    }

    public static int getWifiRssiLevel(Context context) {
        return WifiManager.calculateSignalLevel(getWifiRssi(context), 5);
    }

    public static boolean isChangeToConnected(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if ((networkInfo != null && networkInfo.isConnected()) || !networkInfo2.isConnected()) {
            return false;
        }
        Logger.v("NKUtil", "Find network state changed to connected");
        return true;
    }

    public static boolean isConnectTypeChange(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if (networkInfo == null || !networkInfo.isConnected() || !networkInfo2.isConnected() || getPrimaryNetworkType(networkInfo) == getPrimaryNetworkType(networkInfo2)) {
            return false;
        }
        Logger.v("NKUtil", "Find activity network changed");
        return true;
    }

    public static boolean isForeground() {
        return ActivityUtil.getInstance().isForeground();
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return ActivityUtil.isForeground(context);
    }

    public static boolean isNetworkAvailable(Context context) {
        if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo networkInfo = getNetworkInfo(context);
        return networkInfo != null && networkInfo.isConnected();
    }

    public static boolean isSimReady(Context context) {
        Object systemService = ContextCompat.getSystemService(context, "phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        return telephonyManager != null && telephonyManager.getSimState() == 5;
    }

    public static boolean isSupportIpv6Net() {
        return isSupportIpv6Net;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isSupportIpv6Net(Context context, int i10) {
        boolean z10 = i10 > 1;
        if (context == null) {
            return z10;
        }
        if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            Logger.v("NKUtil", "has no network state permission");
            return z10;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            Logger.e("NKUtil", "mConnectivityManager is null");
            return z10;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            Logger.e("NKUtil", "network is null");
            return z10;
        }
        LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
        if (linkProperties == null) {
            Logger.e("NKUtil", "ipInfo is null");
            return z10;
        }
        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        for (int i11 = 0; i11 < linkAddresses.size(); i11++) {
            InetAddress address = linkAddresses.get(i11).getAddress();
            if ((address instanceof Inet6Address) && !address.isLinkLocalAddress() && !address.isLoopbackAddress()) {
                Logger.v("NKUtil", "has ipv6 interface");
                return true;
            }
        }
        Logger.v("NKUtil", "has not ipv6 interface");
        return false;
    }

    public static boolean isUserUnlocked(Context context) {
        UserManager userManager = (UserManager) ContextCompat.getSystemService(context, "user");
        if (userManager == null) {
            return true;
        }
        try {
            return userManager.isUserUnlocked();
        } catch (RuntimeException e10) {
            Logger.e("NKUtil", "dealType rethrowFromSystemServer:", e10);
            return true;
        }
    }

    public static int netWork(Context context) {
        int networkType = getNetworkType(context);
        Logger.v("NKUtil", "networkType " + networkType);
        if (networkType == 4) {
            if (TextUtils.equals("5G_NSA", getNetWorkNSAorSA())) {
                return 7;
            }
            return networkType;
        }
        if (networkType == 5 && TextUtils.equals("5G_SA", getNetWorkNSAorSA())) {
            return 8;
        }
        return networkType;
    }

    @Deprecated
    public static NetworkInfo.DetailedState networkStatus(Context context) {
        return getNetworkStatus(context);
    }

    @SuppressLint({"MissingPermission"})
    public static int readDataSaverMode(Context context) {
        int restrictBackgroundStatus = 0;
        if (context != null && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                try {
                    if (connectivityManager.isActiveNetworkMetered()) {
                        restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
                    } else {
                        Logger.v("NKUtil", "ConnectType is not Mobile Network!");
                    }
                } catch (RuntimeException e10) {
                    Logger.e("NKUtil", "SystemServer error:", e10);
                }
            }
        }
        return restrictBackgroundStatus;
    }

    public static void updateCurrentNetworkType() {
        networkTypeByReceiver = netWork(ContextHolder.getResourceContext());
        if (InitReport.isHasConnectNet()) {
            isSupportIpv6Net = isSupportIpv6Net(ContextHolder.getResourceContext(), networkTypeByReceiver);
            Logger.i("NKUtil", "update currentNetworkType: " + networkTypeByReceiver + ", isSupportIpv6Net:" + isSupportIpv6Net);
        }
    }
}
