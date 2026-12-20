package com.appsflyer.internal;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.AFa1xSDK;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AFd1rSDK extends AFd1vSDK<String> {
    private static final AFc1fSDK[] getLevel = {AFc1fSDK.DLSDK, AFc1fSDK.ONELINK, AFc1fSDK.MONITORSDK, AFc1fSDK.REGISTER};
    protected final AFd1mSDK AFVersionDeclaration;
    public final AFa1qSDK afDebugLog;

    public AFd1rSDK(AFa1qSDK aFa1qSDK, AFb1aSDK aFb1aSDK) {
        this(aFa1qSDK, aFb1aSDK, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ae  */
    @Override // com.appsflyer.internal.AFd1vSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final AFc1uSDK<String> AFKeystoreWrapper(String str) {
        String str2;
        String str3;
        String str4;
        String str5 = "Unexpected error";
        valueOf(this.afDebugLog);
        AFa1qSDK aFa1qSDK = this.afDebugLog;
        String str6 = aFa1qSDK.AFLogger;
        Map<String, Object> valueOf = aFa1qSDK.valueOf();
        String str7 = null;
        try {
            str2 = new JSONObject(valueOf).toString();
            try {
            } catch (NullPointerException e10) {
                e = e10;
                AFLogger.afErrorLog("JSONObject return null String object. Trying to create AFJsonObject.", e, true);
                try {
                    String str8 = (String) ((Class) AFa1wSDK.values(62 - Color.alpha(0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 31, (char) (39291 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))))).getMethod("AFInAppEventParameterName", Map.class).invoke(null, valueOf);
                    try {
                    } catch (NullPointerException e11) {
                        e = e11;
                        str2 = str8;
                        str5 = "AFJsonObject return null String object.";
                        AFLogger.afErrorLog(str5, e, true);
                        str3 = "";
                        if (str2 != null) {
                        }
                        if (str3.equals(str4)) {
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this);
                        sb2.append(": preparing data: ");
                        sb2.append(str3);
                        AFb1rSDK.AFInAppEventType(sb2.toString());
                        this.afInfoLog.AFInAppEventType(str6, str3);
                        return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
                    } catch (Throwable th) {
                        e = th;
                        str2 = str8;
                        AFLogger.afErrorLog(str5, e, true);
                        str3 = "";
                        if (str2 != null) {
                        }
                        if (str3.equals(str4)) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(this);
                        sb22.append(": preparing data: ");
                        sb22.append(str3);
                        AFb1rSDK.AFInAppEventType(sb22.toString());
                        this.afInfoLog.AFInAppEventType(str6, str3);
                        return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
                    }
                    if (str8 == null) {
                        throw new NullPointerException("JSON toString of eventParams map returns null");
                    }
                    str3 = str8.replaceAll("\\p{C}", "*Non-printing character*");
                    str2 = str8;
                    if (str2 != null) {
                    }
                    if (str3.equals(str4)) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(this);
                    sb222.append(": preparing data: ");
                    sb222.append(str3);
                    AFb1rSDK.AFInAppEventType(sb222.toString());
                    this.afInfoLog.AFInAppEventType(str6, str3);
                    return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
                } catch (Throwable th2) {
                    try {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    } catch (NullPointerException e12) {
                        e = e12;
                        str5 = "AFJsonObject return null String object.";
                        AFLogger.afErrorLog(str5, e, true);
                        str3 = "";
                        if (str2 != null) {
                        }
                        if (str3.equals(str4)) {
                        }
                        StringBuilder sb2222 = new StringBuilder();
                        sb2222.append(this);
                        sb2222.append(": preparing data: ");
                        sb2222.append(str3);
                        AFb1rSDK.AFInAppEventType(sb2222.toString());
                        this.afInfoLog.AFInAppEventType(str6, str3);
                        return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
                    } catch (Throwable th3) {
                        e = th3;
                        AFLogger.afErrorLog(str5, e, true);
                        str3 = "";
                        if (str2 != null) {
                        }
                        if (str3.equals(str4)) {
                        }
                        StringBuilder sb22222 = new StringBuilder();
                        sb22222.append(this);
                        sb22222.append(": preparing data: ");
                        sb22222.append(str3);
                        AFb1rSDK.AFInAppEventType(sb22222.toString());
                        this.afInfoLog.AFInAppEventType(str6, str3);
                        return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str7 = str2;
                AFLogger.afErrorLog("Unexpected error", th, true);
                str3 = "";
                str2 = str7;
                if (str2 != null) {
                }
                if (str3.equals(str4)) {
                }
                StringBuilder sb222222 = new StringBuilder();
                sb222222.append(this);
                sb222222.append(": preparing data: ");
                sb222222.append(str3);
                AFb1rSDK.AFInAppEventType(sb222222.toString());
                this.afInfoLog.AFInAppEventType(str6, str3);
                return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
            }
        } catch (NullPointerException e13) {
            e = e13;
            str2 = null;
        } catch (Throwable th5) {
            th = th5;
        }
        if (str2 == null) {
            throw new NullPointerException("JSON toString of eventParams map returns null");
        }
        str3 = str2.replaceAll("\\p{C}", "*Non-printing character*");
        str4 = str2 != null ? str2 : "";
        if (str3.equals(str4)) {
            str3 = str4;
        } else {
            AFLogger.afWarnLog("Payload contains non-printing characters");
        }
        StringBuilder sb2222222 = new StringBuilder();
        sb2222222.append(this);
        sb2222222.append(": preparing data: ");
        sb2222222.append(str3);
        AFb1rSDK.AFInAppEventType(sb2222222.toString());
        this.afInfoLog.AFInAppEventType(str6, str3);
        return ((AFd1vSDK) this).afErrorLog.AFKeystoreWrapper(this.afDebugLog, str);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected boolean AFLogger() {
        return true;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AppsFlyerRequestListener afInfoLog() {
        return this.afDebugLog.values;
    }

    protected void valueOf(AFa1qSDK aFa1qSDK) {
        if (aFa1qSDK.afDebugLog()) {
            aFa1qSDK.values(new AFa1xSDK.AFa1zSDK(aFa1qSDK.valueOf(), ((AFd1vSDK) this).afRDLog.AFKeystoreWrapper.valueOf));
        }
        if (aFa1qSDK.AFLogger()) {
            aFa1qSDK.values(((AFd1vSDK) this).afRDLog.AFKeystoreWrapper());
        }
        Set<AFc1fSDK> set = this.values;
        boolean z10 = set.contains(AFc1fSDK.LAUNCH) || set.contains(AFc1fSDK.CONVERSION);
        if (afDebugLog() && z10) {
            aFa1qSDK.AFInAppEventParameterName(this.AFVersionDeclaration.AFInAppEventType("appsFlyerCount"));
        }
        try {
            if (aFa1qSDK.valueOf().containsKey("appsflyerKey") && aFa1qSDK.afDebugLog()) {
                new AFb1vSDK();
                aFa1qSDK.valueOf("af_v", AFb1vSDK.AFInAppEventType(aFa1qSDK.valueOf()));
                new AFb1vSDK();
                aFa1qSDK.valueOf("af_v2", AFb1vSDK.values(aFa1qSDK.valueOf()));
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("QUEUE: failed to update the event, is missing DevKey? Error: ".concat(String.valueOf(th)), th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFd1rSDK(AFa1qSDK aFa1qSDK, AFb1aSDK aFb1aSDK, String str) {
        super(aFa1qSDK.AFKeystoreWrapper(), new AFc1fSDK[]{AFc1fSDK.RC_CDN}, aFb1aSDK, str);
        this.afDebugLog = aFa1qSDK;
        this.AFVersionDeclaration = aFb1aSDK.afInfoLog();
        for (AFc1fSDK aFc1fSDK : getLevel) {
            if (this.AFInAppEventParameterName == aFc1fSDK) {
                return;
            }
        }
        int i10 = this.afDebugLog.afInfoLog;
        AFc1fSDK aFc1fSDK2 = this.AFInAppEventParameterName;
        if (i10 > 0) {
            this.AFInAppEventType.add(AFc1fSDK.CONVERSION);
            return;
        }
        AFc1fSDK aFc1fSDK3 = AFc1fSDK.CONVERSION;
        if (aFc1fSDK2 != aFc1fSDK3) {
            this.values.add(aFc1fSDK3);
        }
    }
}
