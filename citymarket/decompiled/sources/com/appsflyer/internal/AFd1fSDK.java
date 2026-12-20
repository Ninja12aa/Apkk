package com.appsflyer.internal;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFd1hSDK;
import com.google.firebase.messaging.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class AFd1fSDK {
    Map<String, Object> AFInAppEventParameterName;
    public volatile String AFInAppEventType;
    public final AFc1xSDK AFKeystoreWrapper;
    private final AFd1hSDK afErrorLog;
    private boolean afInfoLog = false;
    public volatile boolean valueOf = false;
    public volatile String values;

    public AFd1fSDK(AFc1xSDK aFc1xSDK, AFd1hSDK aFd1hSDK) {
        this.AFKeystoreWrapper = aFc1xSDK;
        this.afErrorLog = aFd1hSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String AFInAppEventParameterName(AFd1mSDK aFd1mSDK) {
        String str;
        StringBuilder sb2;
        boolean z10 = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        String AFKeystoreWrapper = aFd1mSDK.AFKeystoreWrapper("imeiCached", (String) null);
        if (z10 && AFb1qSDK.values(this.values)) {
            Context context = this.AFKeystoreWrapper.valueOf;
            if (context != null && AFKeystoreWrapper(context)) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    str = (String) telephonyManager.getClass().getMethod("getDeviceId", new Class[0]).invoke(telephonyManager, new Object[0]);
                } catch (InvocationTargetException e10) {
                    e = e10;
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    sb2 = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                    sb2.append(e.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e);
                    str = AFKeystoreWrapper;
                    if (AFb1qSDK.values(str)) {
                    }
                } catch (Exception e11) {
                    e = e11;
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    sb2 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                    sb2.append(e.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e);
                    str = AFKeystoreWrapper;
                    if (AFb1qSDK.values(str)) {
                    }
                }
                if (str == null) {
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    str = AFKeystoreWrapper;
                }
            }
            str = null;
        } else {
            if (this.values != null) {
                str = this.values;
            }
            str = null;
        }
        if (AFb1qSDK.values(str)) {
            AFLogger.afInfoLog("IMEI was not collected.");
            return null;
        }
        aFd1mSDK.values("imeiCached", str);
        return str;
    }

    public final boolean AFInAppEventType() {
        return this.afInfoLog && !AFInAppEventParameterName();
    }

    public final Map<String, Object> AFKeystoreWrapper() {
        HashMap hashMap = new HashMap();
        if (!AFInAppEventParameterName()) {
            if (this.afInfoLog) {
                HashMap hashMap2 = new HashMap();
                this.AFInAppEventParameterName = hashMap2;
                hashMap2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "operation timed out.");
            }
            return hashMap;
        }
        hashMap.put("lvl", this.AFInAppEventParameterName);
        return hashMap;
    }

    public final boolean valueOf() {
        Class<?> cls;
        try {
            Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
            final long currentTimeMillis = System.currentTimeMillis();
            Context context = this.AFKeystoreWrapper.valueOf;
            AFd1hSDK.AFa1ySDK aFa1ySDK = new AFd1hSDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFd1fSDK.1
                @Override // com.appsflyer.internal.AFd1hSDK.AFa1ySDK
                public final void AFKeystoreWrapper(String str, String str2) {
                    AFd1fSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                    AFd1fSDK.this.AFInAppEventParameterName.put("signedData", str);
                    AFd1fSDK.this.AFInAppEventParameterName.put("signature", str2);
                    AFd1fSDK.this.AFInAppEventParameterName.put("ttr", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                }

                @Override // com.appsflyer.internal.AFd1hSDK.AFa1ySDK
                public final void values(String str, Exception exc) {
                    AFd1fSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    AFd1fSDK.this.AFInAppEventParameterName.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
                    AFLogger.afErrorLog(str, exc, true, true, false);
                }
            };
            try {
                try {
                    Class<?> cls2 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
                    Class<?> cls3 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL$resultListener");
                    cls2.getMethod("checkLicense", Long.TYPE, Context.class, cls3).invoke(null, Long.valueOf(currentTimeMillis), context, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: com.appsflyer.internal.AFd1hSDK.4
                        AnonymousClass4() {
                        }

                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            String str;
                            Exception exc;
                            if (method.getName().equals("onLvlResult")) {
                                Object obj2 = objArr[0];
                                String str2 = obj2 != null ? (String) obj2 : null;
                                Object obj3 = objArr[1];
                                String str3 = obj3 != null ? (String) obj3 : null;
                                AFa1ySDK aFa1ySDK2 = AFa1ySDK.this;
                                if (aFa1ySDK2 == null) {
                                    str = "onLvlResult invocation succeeded, but listener is null";
                                    AFLogger.afDebugLog(str);
                                } else if (str2 == null || str3 == null) {
                                    aFa1ySDK2.values("onLvlResult with error", str3 == null ? new Exception("AFLVL Invalid signature") : new Exception("AFLVL Invalid signedData"));
                                } else {
                                    aFa1ySDK2.AFKeystoreWrapper(str2, str3);
                                }
                            } else {
                                String name = method.getName();
                                String str4 = "onLvlFailure";
                                if (name.equals("onLvlFailure")) {
                                    AFa1ySDK aFa1ySDK3 = AFa1ySDK.this;
                                    if (aFa1ySDK3 != null) {
                                        Object obj4 = objArr[0];
                                        if (obj4 != null) {
                                            exc = (Exception) obj4;
                                            str4 = "onLvlFailure with exception";
                                        } else {
                                            exc = new Exception("unknown");
                                        }
                                        aFa1ySDK3.values(str4, exc);
                                    } else {
                                        str = "onLvlFailure: listener is null";
                                        AFLogger.afDebugLog(str);
                                    }
                                } else {
                                    AFa1ySDK aFa1ySDK4 = AFa1ySDK.this;
                                    if (aFa1ySDK4 != null) {
                                        aFa1ySDK4.values("lvlInvocation failed", new Exception("com.appsflyer.lvl.AppsFlyerLVL$resultListener invocation failed"));
                                    }
                                }
                            }
                            return null;
                        }
                    }));
                } catch (NoSuchMethodException e10) {
                    e = e10;
                    cls = e.getClass();
                    aFa1ySDK.values(cls.getSimpleName(), e);
                    this.afInfoLog = true;
                    return this.afInfoLog;
                } catch (InvocationTargetException e11) {
                    e = e11;
                    cls = e.getClass();
                    aFa1ySDK.values(cls.getSimpleName(), e);
                    this.afInfoLog = true;
                    return this.afInfoLog;
                }
            } catch (ClassNotFoundException e12) {
                e = e12;
                cls = e.getClass();
                aFa1ySDK.values(cls.getSimpleName(), e);
                this.afInfoLog = true;
                return this.afInfoLog;
            } catch (IllegalAccessException e13) {
                e = e13;
                cls = e.getClass();
                aFa1ySDK.values(cls.getSimpleName(), e);
                this.afInfoLog = true;
                return this.afInfoLog;
            }
            this.afInfoLog = true;
        } catch (ClassNotFoundException unused) {
            this.afInfoLog = false;
        }
        return this.afInfoLog;
    }

    public final boolean values() {
        return this.valueOf;
    }

    private boolean AFInAppEventParameterName() {
        Map<String, Object> map = this.AFInAppEventParameterName;
        return (map == null || map.isEmpty()) ? false : true;
    }

    private static boolean AFKeystoreWrapper(Context context) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
            return true;
        }
        AFb1zSDK.AFInAppEventType();
        return !AFb1zSDK.AFInAppEventType(context);
    }
}
