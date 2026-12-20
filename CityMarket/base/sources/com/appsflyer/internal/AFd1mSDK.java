package com.appsflyer.internal;

import F.E;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1mSDK implements AFd1oSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long component1 = 0;
    private static int copydefault = 1;
    private static final int getMediationNetwork;
    private static int toString;
    private final AFd1zSDK component4;
    private List<String> getRevenue = new ArrayList();
    private boolean AFAdRevenueData = true;

    @NonNull
    private final Map<String, Object> getMonetizationNetwork = new HashMap();
    private SecureRandom areAllFieldsValid = new SecureRandom();
    private boolean component3 = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int getCurrencyIso4217Code = 0;
    private boolean component2 = false;

    static {
        component1();
        getMediationNetwork = 98166;
        int i10 = toString + 23;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 3 / 0;
        }
    }

    public AFd1mSDK(AFd1zSDK aFd1zSDK) {
        this.component4 = aFd1zSDK;
    }

    private void AFInAppEventParameterName() {
        toString = (copydefault + 89) % 128;
        this.component4.getRevenue().getMediationNetwork("participantInProxy");
        copydefault = (toString + 97) % 128;
    }

    private boolean AFInAppEventType() {
        int i10 = toString + 75;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return this.component4.getRevenue().getMonetizationNetwork("participantInProxy");
        }
        this.component4.getRevenue().getMonetizationNetwork("participantInProxy");
        throw null;
    }

    private static void a(String str, int i10, Object[] objArr) {
        int i11;
        Object charArray = str;
        if (str != null) {
            int i12 = $11 + 29;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        aFk1nSDK.AFAdRevenueData = i10;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1nSDK.getRevenue = 0;
        while (true) {
            int i13 = aFk1nSDK.getRevenue;
            if (i13 >= cArr.length) {
                break;
            }
            int i14 = $11 + 97;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                jArr[i13] = (((long) cArr[i13]) / (((long) i13) * ((long) aFk1nSDK.AFAdRevenueData))) ^ (component1 - 7806791664571486981L);
                i11 = i13 << 1;
            } else {
                jArr[i13] = (component1 ^ 7806791664571486981L) ^ (((long) cArr[i13]) ^ (((long) i13) * ((long) aFk1nSDK.AFAdRevenueData)));
                i11 = i13 + 1;
            }
            aFk1nSDK.getRevenue = i11;
        }
        char[] cArr2 = new char[length];
        aFk1nSDK.getRevenue = 0;
        while (true) {
            int i15 = aFk1nSDK.getRevenue;
            if (i15 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            int i16 = $11 + 53;
            $10 = i16 % 128;
            if (i16 % 2 != 0) {
                cArr2[i15] = (char) jArr[i15];
            } else {
                cArr2[i15] = (char) jArr[i15];
            }
            aFk1nSDK.getRevenue = i15 + 1;
        }
    }

    private synchronized void areAllFieldsValid() {
        toString = (copydefault + 61) % 128;
        if (this.component2) {
            return;
        }
        this.component2 = true;
        try {
            getMediationNetwork("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            copydefault = (toString + 63) % 128;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while starting remote debugger", th, true, true, true);
        }
    }

    public static void component1() {
        component1 = -778493939819511172L;
    }

    private static String component2() {
        int i10 = (copydefault + 61) % 128;
        toString = i10;
        int i11 = i10 + 85;
        copydefault = i11 % 128;
        if (i11 % 2 != 0) {
            return "6.18.1";
        }
        throw null;
    }

    private float component3() {
        int i10 = toString + 125;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return this.areAllFieldsValid.nextFloat();
        }
        this.areAllFieldsValid.nextFloat();
        throw null;
    }

    @NonNull
    private synchronized Map<String, Object> copy() {
        int i10 = toString + 85;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            this.getMonetizationNetwork.put("data", this.getRevenue);
            equals();
            throw null;
        }
        this.getMonetizationNetwork.put("data", this.getRevenue);
        equals();
        return this.getMonetizationNetwork;
    }

    private boolean copydefault() {
        if (this.component3) {
            if (this.AFAdRevenueData) {
                return true;
            }
            int i10 = toString + 79;
            copydefault = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 91 / 0;
                if (this.component2) {
                    return true;
                }
            } else if (this.component2) {
                return true;
            }
        }
        int i12 = toString + 81;
        copydefault = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        throw null;
    }

    private synchronized void equals() {
        this.getRevenue = new ArrayList();
        this.getCurrencyIso4217Code = 0;
        toString = (copydefault + 115) % 128;
    }

    private synchronized void getCurrencyIso4217Code(String str, String str2, String str3) {
        try {
            Map<String, Object> map = this.getMonetizationNetwork;
            Object[] objArr = new Object[1];
            a("ᄛ㦊䀚梔댙", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 10368, objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.getMonetizationNetwork.put("model", Build.MODEL);
            this.getMonetizationNetwork.put("platform", "Android");
            this.getMonetizationNetwork.put("platform_version", Build.VERSION.RELEASE);
            if (str != null) {
                try {
                    toString = (copydefault + 43) % 128;
                    if (str.length() > 0) {
                        this.getMonetizationNetwork.put("advertiserId", str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (str2 != null && str2.length() > 0) {
                copydefault = (toString + 15) % 128;
                this.getMonetizationNetwork.put("imei", str2);
            }
            if (str3 != null) {
                int i10 = toString + 19;
                copydefault = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 18 / 0;
                    if (str3.length() > 0) {
                        this.getMonetizationNetwork.put("android_id", str3);
                    }
                } else if (str3.length() > 0) {
                    this.getMonetizationNetwork.put("android_id", str3);
                }
            }
            toString = (copydefault + 107) % 128;
        } catch (Throwable unused) {
        }
    }

    private static boolean getCurrencyIso4217Code(String str) {
        int i10 = toString + 91;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 92 / 0;
            if (AFk1ySDK.AFAdRevenueData(str)) {
                return true;
            }
        } else if (AFk1ySDK.AFAdRevenueData(str)) {
            return true;
        }
        new AFd1tSDK();
        boolean zAFAdRevenueData = AFd1tSDK.AFAdRevenueData(component2(), str);
        copydefault = (toString + 27) % 128;
        return zAFAdRevenueData;
    }

    private static String[] getCurrencyIso4217Code(String str, StackTraceElement[] stackTraceElementArr) {
        int i10 = (copydefault + 91) % 128;
        toString = i10;
        if (stackTraceElementArr == null) {
            int i11 = i10 + 23;
            copydefault = i11 % 128;
            if (i11 % 2 != 0) {
                return new String[]{str};
            }
            String[] strArr = new String[0];
            strArr[0] = str;
            return strArr;
        }
        int i12 = 1;
        String[] strArr2 = new String[stackTraceElementArr.length + 1];
        strArr2[0] = str;
        while (i12 < stackTraceElementArr.length) {
            strArr2[i12] = stackTraceElementArr[i12].toString();
            i12++;
            toString = (copydefault + 23) % 128;
        }
        return strArr2;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFd1mSDK aFd1mSDK = (AFd1mSDK) objArr[0];
        String str = (String) objArr[1];
        int i10 = toString + 119;
        copydefault = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                Map<String, Object> revenue = aFd1mSDK.getRevenue(str);
                String revenue2 = aFd1mSDK.component4.AFInAppEventType().getRevenue();
                AFd1kSDK currencyIso4217Code = aFd1mSDK.component4.getCurrencyIso4217Code();
                throw null;
            }
            Map<String, Object> revenue3 = aFd1mSDK.getRevenue(str);
            String revenue4 = aFd1mSDK.component4.AFInAppEventType().getRevenue();
            AFd1kSDK currencyIso4217Code2 = aFd1mSDK.component4.getCurrencyIso4217Code();
            AFd1nSDK aFd1nSDK = (AFd1nSDK) AFd1kSDK.getRevenue(new Object[]{currencyIso4217Code2, revenue3, revenue4}, -1515957273, 1515957274, System.identityHashCode(currencyIso4217Code2));
            if (aFd1nSDK != null) {
                aFd1mSDK.component4.AFAdRevenueData().execute(new E(aFd1nSDK, 20));
                return null;
            }
            AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
            copydefault = (toString + 109) % 128;
            return null;
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
            return null;
        }
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i10, int i11, int i12) {
        int i13 = (i11 * 591) + (i10 * (-589));
        int i14 = ~i11;
        int i15 = ~i12;
        int i16 = (~(i14 | i10)) | (~(i14 | i15)) | (~(i15 | i10));
        int i17 = ~i10;
        int i18 = (((~(i12 | i17 | i11)) | i16) * 590) + i13;
        int i19 = (((~(i17 | i15)) | (~(i11 | i15))) * 590) + (i16 * (-1180)) + i18;
        if (i19 == 1) {
            AFd1mSDK aFd1mSDK = (AFd1mSDK) objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) objArr[2];
            int i20 = toString + 85;
            copydefault = i20 % 128;
            if (i20 % 2 == 0) {
                String[] strArr = new String[0];
                strArr[1] = str2;
                aFd1mSDK.getMediationNetwork((String) null, str, strArr);
            } else {
                aFd1mSDK.getMediationNetwork((String) null, str, str2);
            }
            copydefault = (toString + 31) % 128;
            return null;
        }
        if (i19 == 2) {
            return getMonetizationNetwork(objArr);
        }
        if (i19 != 3) {
            return getMediationNetwork(objArr);
        }
        AFd1mSDK aFd1mSDK2 = (AFd1mSDK) objArr[0];
        String str3 = (String) objArr[1];
        String str4 = (String) objArr[2];
        int i21 = toString + 43;
        copydefault = i21 % 128;
        if (i21 % 2 == 0) {
            String[] strArr2 = new String[1];
            strArr2[1] = str4;
            aFd1mSDK2.getMediationNetwork("server_request", str3, strArr2);
        } else {
            aFd1mSDK2.getMediationNetwork("server_request", str3, str4);
        }
        copydefault = (toString + 83) % 128;
        return null;
    }

    private synchronized void getMediationNetwork(String str, AFf1jSDK aFf1jSDK, AFc1fSDK aFc1fSDK) {
        copydefault = (toString + 9) % 128;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.getMonetizationNetwork.clear();
        if (string != null) {
            try {
                this.getMonetizationNetwork.putAll(AFg1mSDK.getMonetizationNetwork(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            getCurrencyIso4217Code(this.component4.getMonetizationNetwork().getMediationNetwork(), (String) AFf1jSDK.getCurrencyIso4217Code(new Object[]{aFf1jSDK}, 193238752, -193238751, System.identityHashCode(aFf1jSDK)), aFc1fSDK.getMediationNetwork);
            StringBuilder sb2 = new StringBuilder("6.18.1.");
            sb2.append(AFa1uSDK.getMonetizationNetwork);
            getMonetizationNetwork(sb2.toString(), this.component4.AFInAppEventType().getRevenue(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1mSDK.getMonetizationNetwork(this.component4.getMonetizationNetwork().AFAdRevenueData));
            try {
                int i10 = this.component4.getMonetizationNetwork().n_().versionCode;
                getMediationNetwork(str, String.valueOf(i10), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.getMonetizationNetwork).toString());
            toString = (copydefault + 69) % 128;
        }
        this.getMonetizationNetwork.put("launch_counter", String.valueOf(this.component4.getMonetizationNetwork().AFAdRevenueData.getMonetizationNetwork("appsFlyerCount", 0)));
    }

    private synchronized void getMediationNetwork(String str, String str2, String str3, String str4) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    this.getMonetizationNetwork.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                    try {
                        toString = (copydefault + 105) % 128;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (str2 != null) {
            int i10 = toString + 25;
            copydefault = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            if (str2.length() > 0) {
                this.getMonetizationNetwork.put("app_version", str2);
            }
        }
        if (str3 != null && str3.length() > 0) {
            copydefault = (toString + 57) % 128;
            this.getMonetizationNetwork.put(AppsFlyerProperties.CHANNEL, str3);
        }
        if (str4 != null && str4.length() > 0) {
            this.getMonetizationNetwork.put("preInstall", str4);
        }
    }

    private synchronized void getMediationNetwork(String str, String str2, String... strArr) {
        String string;
        toString = (copydefault + 43) % 128;
        if (copydefault()) {
            toString = (copydefault + 65) % 128;
            if (this.getCurrencyIso4217Code < 98304) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strJoin = TextUtils.join(", ", strArr);
                    if (str != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(" ");
                        sb2.append(Thread.currentThread().getId());
                        sb2.append(" _/AppsFlyer_6.18.1 [");
                        sb2.append(str);
                        sb2.append("] ");
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(strJoin);
                        string = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(" ");
                        sb3.append(Thread.currentThread().getId());
                        sb3.append(" ");
                        sb3.append(str2);
                        sb3.append("/AppsFlyer_6.18.1 ");
                        sb3.append(strJoin);
                        string = sb3.toString();
                    }
                    int length = this.getCurrencyIso4217Code + (string.length() << 1);
                    int i10 = getMediationNetwork;
                    boolean z10 = false;
                    if (length > i10) {
                        string = string.substring(0, (i10 - this.getCurrencyIso4217Code) / 2);
                        toString = (copydefault + 9) % 128;
                        z10 = true;
                    }
                    this.getRevenue.add(string);
                    this.getCurrencyIso4217Code += string.length() << 1;
                    if (z10) {
                        this.getRevenue.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                        this.getCurrencyIso4217Code += 138;
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private boolean getMediationNetwork(float f10) {
        double d10 = f10;
        if (d10 >= 1.0d) {
            return true;
        }
        if (d10 <= 0.0d) {
            copydefault = (toString + 117) % 128;
            return false;
        }
        if (component3() > f10) {
            return false;
        }
        toString = (copydefault + 7) % 128;
        return true;
    }

    private synchronized boolean getMediationNetwork(AFh1dSDK aFh1dSDK, AFh1dSDK aFh1dSDK2) {
        try {
            if (aFh1dSDK == null) {
                AFInAppEventParameterName();
                int i10 = toString + 29;
                copydefault = i10 % 128;
                if (i10 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (!aFh1dSDK.getRevenue()) {
                return false;
            }
            if (this.component4.getMonetizationNetwork().AFAdRevenueData.getMonetizationNetwork("appsFlyerCount", 0) > aFh1dSDK.getMonetizationNetwork) {
                return false;
            }
            if (!getRevenue(aFh1dSDK, aFh1dSDK2)) {
                return false;
            }
            if (!getMediationNetwork(aFh1dSDK.getMediationNetwork)) {
                return false;
            }
            if (getCurrencyIso4217Code(aFh1dSDK.getCurrencyIso4217Code)) {
                return true;
            }
            int i11 = copydefault + 93;
            toString = i11 % 128;
            return i11 % 2 != 0 ? false : false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean getMediationNetwork(String str) {
        toString = (copydefault + 121) % 128;
        if (!AFk1ySDK.AFAdRevenueData(str)) {
            return str.equals(this.component4.getMonetizationNetwork().n_().versionName);
        }
        toString = (copydefault + 103) % 128;
        return true;
    }

    private static AFh1dSDK getMonetizationNetwork(AFi1zSDK aFi1zSDK) {
        AFh1bSDK aFh1bSDK;
        int i10 = toString + 111;
        int i11 = i10 % 128;
        copydefault = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (aFi1zSDK == null || (aFh1bSDK = aFi1zSDK.getMediationNetwork) == null) {
            return null;
        }
        int i12 = i11 + 9;
        toString = i12 % 128;
        if (i12 % 2 == 0) {
            return aFh1bSDK.getCurrencyIso4217Code;
        }
        AFh1dSDK aFh1dSDK = aFh1bSDK.getCurrencyIso4217Code;
        throw null;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1mSDK aFd1mSDK = (AFd1mSDK) objArr[0];
        String str = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        String str2 = (String) objArr[3];
        int i10 = toString + 47;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            String[] strArr = new String[3];
            strArr[1] = String.valueOf(iIntValue);
            strArr[1] = str2;
            aFd1mSDK.getMediationNetwork("server_response", str, strArr);
        } else {
            aFd1mSDK.getMediationNetwork("server_response", str, String.valueOf(iIntValue), str2);
        }
        int i11 = toString + 67;
        copydefault = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 80 / 0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: all -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:12:0x002a, B:18:0x003e), top: B:35:0x0001 }] */
    private synchronized void getMonetizationNetwork(String str, String str2, String str3, String str4) {
        int i10 = toString + 23;
        copydefault = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.getMonetizationNetwork.put(HianalyticsBaseData.SDK_VERSION, str);
                int i11 = 54 / 0;
                if (str2 != null) {
                    if (str2.length() > 0) {
                        toString = (copydefault + 57) % 128;
                        this.getMonetizationNetwork.put("devkey", str2);
                    }
                }
            } else {
                this.getMonetizationNetwork.put(HianalyticsBaseData.SDK_VERSION, str);
                if (str2 != null) {
                    if (str2.length() > 0) {
                        toString = (copydefault + 57) % 128;
                        this.getMonetizationNetwork.put("devkey", str2);
                    }
                }
            }
            if (str3 != null) {
                int i12 = copydefault + 39;
                toString = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
                if (str3.length() > 0) {
                    this.getMonetizationNetwork.put("originalAppsFlyerId", str3);
                }
            }
            if (str4 != null && str4.length() > 0) {
                this.getMonetizationNetwork.put("uid", str4);
            }
        } catch (Throwable unused) {
        }
    }

    private Map<String, Object> getRevenue(String str) {
        int i10 = copydefault + 7;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            getMediationNetwork(str, this.component4.AFInAppEventType(), this.component4.i());
            copy();
            throw null;
        }
        getMediationNetwork(str, this.component4.AFInAppEventType(), this.component4.i());
        Map<String, Object> mapCopy = copy();
        toString = (copydefault + 77) % 128;
        return mapCopy;
    }

    private void getRevenue(boolean z10) {
        toString = (copydefault + 43) % 128;
        this.component4.getRevenue().AFAdRevenueData("participantInProxy", z10);
        copydefault = (toString + 103) % 128;
    }

    private boolean getRevenue(@NonNull AFh1dSDK aFh1dSDK, AFh1dSDK aFh1dSDK2) {
        int i10 = copydefault + 3;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            aFh1dSDK.equals(aFh1dSDK2);
            throw null;
        }
        if (aFh1dSDK.equals(aFh1dSDK2)) {
            boolean zAFInAppEventType = AFInAppEventType();
            copydefault = (toString + 23) % 128;
            return zAFInAppEventType;
        }
        boolean mediationNetwork = getMediationNetwork(aFh1dSDK.AFAdRevenueData);
        getRevenue(mediationNetwork);
        return mediationNetwork;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final boolean AFAdRevenueData() {
        boolean mediationNetwork = getMediationNetwork(getMonetizationNetwork(this.component4.component4().getMonetizationNetwork.getMonetizationNetwork), getMonetizationNetwork(this.component4.component4().getMonetizationNetwork.AFAdRevenueData));
        if (mediationNetwork) {
            copydefault = (toString + 73) % 128;
            areAllFieldsValid();
            toString = (copydefault + 5) % 128;
        } else {
            getMonetizationNetwork();
            getCurrencyIso4217Code();
        }
        return mediationNetwork;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final boolean component4() {
        int i10 = copydefault;
        boolean z10 = this.component2;
        toString = (i10 + 63) % 128;
        return z10;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final synchronized void getCurrencyIso4217Code() {
        toString = (copydefault + 67) % 128;
        if (this.component2 || this.AFAdRevenueData) {
            this.component2 = false;
            this.AFAdRevenueData = false;
            try {
                getMediationNetwork("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
                int i10 = toString + 19;
                copydefault = i10 % 128;
                if (i10 % 2 != 0) {
                } else {
                    throw null;
                }
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while stopping remote debugger", th, true, true, true);
            }
        }
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getCurrencyIso4217Code(Throwable th) {
        String message;
        Throwable cause = th.getCause();
        String simpleName = th.getClass().getSimpleName();
        if (cause == null) {
            toString = (copydefault + 79) % 128;
            message = th.getMessage();
            toString = (copydefault + 43) % 128;
        } else {
            message = cause.getMessage();
        }
        getMediationNetwork(Constants.EXCEPTION, simpleName, getCurrencyIso4217Code(message, cause == null ? th.getStackTrace() : cause.getStackTrace()));
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getMediationNetwork() {
        int i10 = copydefault + 123;
        toString = i10 % 128;
        this.component3 = i10 % 2 != 0;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getMediationNetwork(String str, int i10, String str2) {
        getMediationNetwork(new Object[]{this, str, Integer.valueOf(i10), str2}, 980213098, -980213096, i10);
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final synchronized void getMonetizationNetwork() {
        try {
            int i10 = toString + 79;
            copydefault = i10 % 128;
            if (i10 % 2 == 0) {
                this.AFAdRevenueData = true;
                getRevenue();
            } else {
                this.AFAdRevenueData = false;
                getRevenue();
            }
            equals();
            int i11 = toString + 73;
            copydefault = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 70 / 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getMonetizationNetwork(String str, String str2) {
        getMediationNetwork(new Object[]{this, str, str2}, 434648460, -434648457, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getMonetizationNetwork(String str, String... strArr) {
        int i10 = copydefault + 33;
        toString = i10 % 128;
        if (i10 % 2 == 0) {
            getMediationNetwork("public_api_call", str, strArr);
        } else {
            getMediationNetwork("public_api_call", str, strArr);
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final synchronized void getRevenue() {
        toString = (copydefault + 47) % 128;
        this.getMonetizationNetwork.clear();
        this.getRevenue.clear();
        this.getCurrencyIso4217Code = 0;
        toString = (copydefault + 81) % 128;
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void getRevenue(String str, String str2) {
        getMediationNetwork(new Object[]{this, str, str2}, 1332367871, -1332367870, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1oSDK
    public final void q_(String str, PackageManager packageManager) {
        getMediationNetwork(new Object[]{this, str, packageManager}, -752559118, 752559118, System.identityHashCode(this));
    }
}
