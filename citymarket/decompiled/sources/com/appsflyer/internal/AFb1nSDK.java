package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;
import com.google.android.gms.location.LocationRequest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1nSDK {
    private static AFb1nSDK AFInAppEventParameterName = null;
    private static char AFLogger$LogLevel = 61834;
    private static int AFVersionDeclaration = 1;
    private static char afErrorLog = 29377;
    private static char afErrorLogForExcManagerOnly = 55171;
    private static char afInfoLog = 37170;
    private static int afWarnLog;
    private List<String> values = new ArrayList();
    private boolean AFKeystoreWrapper = true;
    private final Map<String, Object> AFInAppEventType = new HashMap();
    private String afRDLog = "-1";
    private boolean AFLogger = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int valueOf = 0;
    private boolean afDebugLog = false;

    private AFb1nSDK() {
    }

    @Deprecated
    public static AFb1nSDK AFInAppEventType() {
        int i10 = AFVersionDeclaration + 65;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if (AFInAppEventParameterName == null) {
            AFInAppEventParameterName = new AFb1nSDK();
        }
        AFb1nSDK aFb1nSDK = AFInAppEventParameterName;
        int i12 = afWarnLog + 117;
        AFVersionDeclaration = i12 % 128;
        int i13 = i12 % 2;
        return aFb1nSDK;
    }

    private boolean AFLogger() {
        if (!this.AFLogger) {
            return false;
        }
        int i10 = afWarnLog;
        int i11 = i10 + 53;
        AFVersionDeclaration = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        if (!this.AFKeystoreWrapper) {
            int i12 = i10 + 77;
            AFVersionDeclaration = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            if (!this.afDebugLog) {
                return false;
            }
        }
        int i13 = i10 + 91;
        AFVersionDeclaration = i13 % 128;
        int i14 = i13 % 2;
        return true;
    }

    private synchronized Map<String, Object> afInfoLog() {
        int i10 = afWarnLog + 5;
        AFVersionDeclaration = i10 % 128;
        if (i10 % 2 == 0) {
            this.AFInAppEventType.put("data", this.values);
            afRDLog();
            throw null;
        }
        this.AFInAppEventType.put("data", this.values);
        afRDLog();
        Map<String, Object> map = this.AFInAppEventType;
        int i11 = afWarnLog + 85;
        AFVersionDeclaration = i11 % 128;
        if (i11 % 2 != 0) {
            return map;
        }
        int i12 = 0 / 0;
        return map;
    }

    private synchronized void afRDLog() {
        this.values = new ArrayList();
        this.valueOf = 0;
        int i10 = afWarnLog + 107;
        AFVersionDeclaration = i10 % 128;
        int i11 = i10 % 2;
    }

    final synchronized void AFInAppEventParameterName() {
        try {
            int i10 = afWarnLog + 53;
            AFVersionDeclaration = i10 % 128;
            if (i10 % 2 == 0) {
                this.AFInAppEventType.clear();
                AFInAppEventParameterName = null;
                int i11 = 15 / 0;
            } else {
                this.AFInAppEventType.clear();
                AFInAppEventParameterName = null;
            }
            int i12 = AFVersionDeclaration + 5;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void AFKeystoreWrapper() {
        AFInAppEventType("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        this.afDebugLog = false;
        this.AFKeystoreWrapper = false;
        int i10 = AFVersionDeclaration + 109;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
    }

    final boolean afDebugLog() {
        int i10 = AFVersionDeclaration + 45;
        int i11 = i10 % 128;
        afWarnLog = i11;
        int i12 = i10 % 2;
        boolean z10 = this.afDebugLog;
        int i13 = i11 + 51;
        AFVersionDeclaration = i13 % 128;
        if (i13 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    final void afErrorLog() {
        int i10 = afWarnLog + 33;
        int i11 = i10 % 128;
        AFVersionDeclaration = i11;
        int i12 = i10 % 2;
        this.AFLogger = false;
        int i13 = i11 + 123;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
    }

    final synchronized void valueOf() {
        try {
            int i10 = afWarnLog + 7;
            AFVersionDeclaration = i10 % 128;
            if (i10 % 2 == 0) {
                this.AFKeystoreWrapper = false;
            } else {
                this.AFKeystoreWrapper = false;
            }
            afRDLog();
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void values() {
        this.afDebugLog = true;
        AFInAppEventType("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        int i10 = afWarnLog + 35;
        AFVersionDeclaration = i10 % 128;
        int i11 = i10 % 2;
    }

    private static void AFInAppEventParameterName(String str, int i10, Object[] objArr) {
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1jSDK.AFKeystoreWrapper) {
            try {
                char[] cArr3 = new char[cArr2.length];
                AFf1jSDK.AFInAppEventType = 0;
                char[] cArr4 = new char[2];
                while (true) {
                    int i11 = AFf1jSDK.AFInAppEventType;
                    if (i11 < cArr2.length) {
                        cArr4[0] = cArr2[i11];
                        cArr4[1] = cArr2[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr4[1];
                            char c11 = cArr4[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + afErrorLogForExcManagerOnly)) ^ ((c11 >>> 5) + AFLogger$LogLevel)));
                            cArr4[1] = c12;
                            cArr4[0] = (char) (c11 - (((c12 >>> 5) + afErrorLog) ^ ((c12 + i12) ^ ((c12 << 4) + afInfoLog))));
                            i12 -= 40503;
                        }
                        int i14 = AFf1jSDK.AFInAppEventType;
                        cArr3[i14] = cArr4[0];
                        cArr3[i14 + 1] = cArr4[1];
                        AFf1jSDK.AFInAppEventType = i14 + 2;
                    } else {
                        str2 = new String(cArr3, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
    
        r3 = com.appsflyer.internal.AFb1zSDK.AFInAppEventType();
        AFInAppEventType(r0.getString("advertiserId"), r9.values, r3.afRDLog);
        r9 = new java.lang.StringBuilder("6.9.4.");
        r9.append(com.appsflyer.internal.AFb1zSDK.AFInAppEventType);
        valueOf(r9.toString(), r3.valueOf().AFLogger$LogLevel().AFInAppEventType, r0.getString("KSAppsFlyerId"), r0.getString("uid"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
    
        r8 = r8.getPackageInfo(r7, 0).versionCode;
        values(r7, java.lang.String.valueOf(r8), r0.getString(com.appsflyer.AppsFlyerProperties.CHANNEL), r0.getString("preInstallName"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
    
        r6.AFInAppEventType.putAll(com.appsflyer.internal.AFa1mSDK.AFKeystoreWrapper(new org.json.JSONObject(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r7 = com.appsflyer.internal.AFb1nSDK.AFVersionDeclaration + 33;
        com.appsflyer.internal.AFb1nSDK.afWarnLog = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0037, code lost:
    
        if (r3 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r3 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void valueOf(String str, PackageManager packageManager, AFd1fSDK aFd1fSDK) {
        AppsFlyerProperties appsFlyerProperties;
        String str2;
        String string;
        try {
            int i10 = AFVersionDeclaration + 33;
            afWarnLog = i10 % 128;
            if (i10 % 2 != 0) {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                str2 = "remote_debug_static_data";
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.AFInAppEventType.clear();
                int i11 = 43 / 0;
            } else {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                str2 = "remote_debug_static_data";
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.AFInAppEventType.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        this.AFInAppEventType.put("launch_counter", this.afRDLog);
        appsFlyerProperties.set(str2, new JSONObject(this.AFInAppEventType).toString());
        this.AFInAppEventType.put("launch_counter", this.afRDLog);
    }

    public final void AFInAppEventType(String str, String str2) {
        int i10 = afWarnLog + 79;
        AFVersionDeclaration = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType("server_request", str, str2);
        int i12 = afWarnLog + 103;
        AFVersionDeclaration = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    public final void AFKeystoreWrapper(String str, String str2) {
        int i10 = AFVersionDeclaration + 31;
        afWarnLog = i10 % 128;
        String[] strArr = {str2};
        if (i10 % 2 != 0) {
            AFInAppEventType((String) null, str, strArr);
        } else {
            AFInAppEventType((String) null, str, strArr);
        }
    }

    final synchronized void values(String str) {
        int i10 = AFVersionDeclaration;
        int i11 = i10 + 5;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        this.afRDLog = str;
        int i13 = i10 + 77;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
    }

    private synchronized void AFInAppEventType(String str, String str2, String str3) {
        try {
            int i10 = afWarnLog + 7;
            AFVersionDeclaration = i10 % 128;
            int i11 = i10 % 2;
            try {
                Map<String, Object> map = this.AFInAppEventType;
                Object[] objArr = new Object[1];
                AFInAppEventParameterName("㝉硇핊躌漶ഖ", 5 - TextUtils.indexOf("", ""), objArr);
                map.put(((String) objArr[0]).intern(), Build.BRAND);
                this.AFInAppEventType.put("model", Build.MODEL);
                this.AFInAppEventType.put("platform", "Android");
                this.AFInAppEventType.put("platform_version", Build.VERSION.RELEASE);
                if (str != null && str.length() > 0) {
                    this.AFInAppEventType.put("advertiserId", str);
                    int i12 = AFVersionDeclaration + 51;
                    afWarnLog = i12 % 128;
                    int i13 = i12 % 2;
                }
                if (str2 != null) {
                    int i14 = afWarnLog + 15;
                    AFVersionDeclaration = i14 % 128;
                    int i15 = i14 % 2;
                    if (str2.length() > 0) {
                        this.AFInAppEventType.put("imei", str2);
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    int i16 = afWarnLog + 73;
                    AFVersionDeclaration = i16 % 128;
                    if (i16 % 2 == 0) {
                        this.AFInAppEventType.put("android_id", str3);
                        throw null;
                    }
                    this.AFInAppEventType.put("android_id", str3);
                    int i17 = AFVersionDeclaration + 77;
                    afWarnLog = i17 % 128;
                    int i18 = i17 % 2;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void valueOf(String str, String str2, String str3, String str4) {
        try {
            this.AFInAppEventType.put("sdk_version", str);
            if (str2 != null && str2.length() > 0) {
                try {
                    int i10 = AFVersionDeclaration + 37;
                    afWarnLog = i10 % 128;
                    if (i10 % 2 != 0) {
                        this.AFInAppEventType.put("devkey", str2);
                        throw null;
                    }
                    this.AFInAppEventType.put("devkey", str2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (str3 != null && str3.length() > 0) {
                this.AFInAppEventType.put("originalAppsFlyerId", str3);
            }
            if (str4 != null) {
                int i11 = AFVersionDeclaration + 111;
                afWarnLog = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                if (str4.length() > 0) {
                    this.AFInAppEventType.put("uid", str4);
                    int i12 = AFVersionDeclaration + 57;
                    afWarnLog = i12 % 128;
                    int i13 = i12 % 2;
                }
            }
            int i14 = AFVersionDeclaration + 109;
            afWarnLog = i14 % 128;
            if (i14 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    public final void AFInAppEventParameterName(Throwable th) {
        StackTraceElement[] stackTrace;
        int i10 = afWarnLog + 85;
        AFVersionDeclaration = i10 % 128;
        int i11 = i10 % 2;
        Throwable cause = th.getCause();
        String simpleName = th.getClass().getSimpleName();
        String message = cause == null ? th.getMessage() : cause.getMessage();
        if (cause == null) {
            int i12 = AFVersionDeclaration + 11;
            afWarnLog = i12 % 128;
            if (i12 % 2 != 0) {
                th.getStackTrace();
                throw null;
            }
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = cause.getStackTrace();
        }
        AFInAppEventType("exception", simpleName, values(message, stackTrace));
    }

    public final void values(String str, int i10, String str2) {
        int i11 = afWarnLog + 5;
        AFVersionDeclaration = i11 % 128;
        if (i11 % 2 == 0) {
            String[] strArr = new String[4];
            strArr[0] = String.valueOf(i10);
            strArr[0] = str2;
            AFInAppEventType("server_response", str, strArr);
        } else {
            AFInAppEventType("server_response", str, String.valueOf(i10), str2);
        }
        int i12 = afWarnLog + 13;
        AFVersionDeclaration = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    private synchronized void AFInAppEventType(String str, String str2, String... strArr) {
        String obj;
        if (!(!AFLogger())) {
            int i10 = AFVersionDeclaration + 31;
            afWarnLog = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            if (this.valueOf < 98304) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    String join = TextUtils.join(", ", strArr);
                    if (str != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(currentTimeMillis);
                        sb2.append(" ");
                        sb2.append(Thread.currentThread().getId());
                        sb2.append(" _/AppsFlyer_6.9.4 [");
                        sb2.append(str);
                        sb2.append("] ");
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(join);
                        obj = sb2.toString();
                        int i11 = afWarnLog + 111;
                        AFVersionDeclaration = i11 % 128;
                        int i12 = i11 % 2;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(currentTimeMillis);
                        sb3.append(" ");
                        sb3.append(Thread.currentThread().getId());
                        sb3.append(" ");
                        sb3.append(str2);
                        sb3.append("/AppsFlyer_6.9.4 ");
                        sb3.append(join);
                        obj = sb3.toString();
                    }
                    this.values.add(obj);
                    this.valueOf += obj.length() << 1;
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
        }
        int i13 = afWarnLog + 15;
        AFVersionDeclaration = i13 % 128;
        int i14 = i13 % 2;
    }

    final void values(String str, PackageManager packageManager, AFb1aSDK aFb1aSDK) {
        try {
            valueOf(str, packageManager, aFb1aSDK.AFLogger$LogLevel());
            AFd1nSDK aFd1nSDK = new AFd1nSDK(afInfoLog(), aFb1aSDK);
            AFc1gSDK afDebugLog = aFb1aSDK.afDebugLog();
            afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(aFd1nSDK));
            int i10 = afWarnLog + 55;
            AFVersionDeclaration = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r6.length() > 0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void values(String str, String str2, String str3, String str4) {
        int i10 = afWarnLog + 53;
        AFVersionDeclaration = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                throw null;
            }
            if (str != null && str.length() > 0) {
                this.AFInAppEventType.put("app_id", str);
            }
            if (str2 != null) {
                int i11 = AFVersionDeclaration + 15;
                afWarnLog = i11 % 128;
                if (i11 % 2 != 0) {
                    str2.length();
                    throw null;
                }
                if (str2.length() > 0) {
                    this.AFInAppEventType.put("app_version", str2);
                }
            }
            if (str3 != null) {
                int i12 = AFVersionDeclaration + 67;
                afWarnLog = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 32 / 0;
                    if (str3.length() > 0) {
                        this.AFInAppEventType.put(AppsFlyerProperties.CHANNEL, str3);
                    }
                }
            }
            if (str4 != null && str4.length() > 0) {
                this.AFInAppEventType.put("preInstall", str4);
            }
        } catch (Throwable unused) {
        }
    }

    final void values(String str, String... strArr) {
        int i10 = afWarnLog + LocationRequest.PRIORITY_NO_POWER;
        AFVersionDeclaration = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType("public_api_call", str, strArr);
        int i12 = afWarnLog + 53;
        AFVersionDeclaration = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0015, code lost:
    
        r4 = new java.lang.String[]{r4};
        r2 = r2 + 61;
        com.appsflyer.internal.AFb1nSDK.AFVersionDeclaration = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0013, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        r2 = 1;
        r1 = new java.lang.String[r5.length + 1];
        r1[0] = r4;
        r0 = r0 + 53;
        com.appsflyer.internal.AFb1nSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if (r2 >= r5.length) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        r4 = com.appsflyer.internal.AFb1nSDK.AFVersionDeclaration + 99;
        com.appsflyer.internal.AFb1nSDK.afWarnLog = r4 % 128;
        r4 = r4 % 2;
        r1[r2] = r5[r2].toString();
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] values(String str, StackTraceElement[] stackTraceElementArr) {
        int i10 = AFVersionDeclaration;
        int i11 = i10 + 79;
        int i12 = i11 % 128;
        afWarnLog = i12;
        if (i11 % 2 != 0) {
            int i13 = 64 / 0;
        }
    }
}
