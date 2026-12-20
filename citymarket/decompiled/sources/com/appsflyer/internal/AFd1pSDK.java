package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFe1dSDK;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFd1pSDK extends AFd1rSDK {
    private final AFe1aSDK AFLogger$LogLevel;
    private final AFe1vSDK afErrorLogForExcManagerOnly;
    public Map<String, Object> afWarnLog;
    private final AFd1mSDK getLevel;
    private final AppsFlyerProperties init;
    private final CreateOneLinkHttpTask onInstallConversionDataLoadedNative;

    /* renamed from: com.appsflyer.internal.AFd1pSDK$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] AFInAppEventParameterName;

        static {
            int[] iArr = new int[AFe1dSDK.AFa1zSDK.values().length];
            AFInAppEventParameterName = iArr;
            try {
                iArr[AFe1dSDK.AFa1zSDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFInAppEventParameterName[AFe1dSDK.AFa1zSDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AFd1pSDK(AFa1qSDK aFa1qSDK, AFb1aSDK aFb1aSDK) {
        super(aFa1qSDK, aFb1aSDK);
        this.AFLogger$LogLevel = aFb1aSDK.AFVersionDeclaration();
        this.getLevel = aFb1aSDK.afInfoLog();
        this.afErrorLogForExcManagerOnly = aFb1aSDK.AFLogger();
        this.onInstallConversionDataLoadedNative = aFb1aSDK.afRDLog();
        this.init = AppsFlyerProperties.getInstance();
        this.AFInAppEventType.add(AFc1fSDK.RESOLVE_ESP);
        this.AFInAppEventType.add(AFc1fSDK.DLSDK);
    }

    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        AFe1vSDK aFe1vSDK = this.afErrorLogForExcManagerOnly;
        int i10 = ((AFd1rSDK) this).afDebugLog.afInfoLog;
        long currentTimeMillis = System.currentTimeMillis();
        if (i10 == 1) {
            long j10 = aFe1vSDK.AFLogger;
            if (j10 == 0) {
                AFLogger.afInfoLog("Metrics: launch start ts is missing");
                return;
            }
            aFe1vSDK.valueOf.put("net", Long.valueOf(currentTimeMillis - j10));
            aFe1vSDK.AFKeystoreWrapper.values("first_launch", new JSONObject(aFe1vSDK.valueOf).toString());
        }
    }

    @Override // com.appsflyer.internal.AFd1rSDK
    protected final void valueOf(AFa1qSDK aFa1qSDK) {
        super.valueOf(aFa1qSDK);
        int i10 = aFa1qSDK.afInfoLog;
        this.afErrorLogForExcManagerOnly.values(i10);
        Map map = (Map) aFa1qSDK.valueOf().get("meta");
        if (map == null) {
            map = new HashMap();
            aFa1qSDK.valueOf().put("meta", map);
        }
        AFb1qSDK AFInAppEventType = this.onInstallConversionDataLoadedNative.AFInAppEventType();
        if (AFInAppEventType != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("cdn_token", AFInAppEventType.AFInAppEventType);
            String str = AFInAppEventType.AFKeystoreWrapper;
            if (str != null) {
                hashMap.put("c_ver", str);
            }
            long j10 = AFInAppEventType.AFInAppEventParameterName;
            if (j10 > 0) {
                hashMap.put("latency", Long.valueOf(j10));
            }
            long j11 = AFInAppEventType.valueOf;
            if (j11 > 0) {
                hashMap.put("delay", Long.valueOf(j11));
            }
            int i11 = AFInAppEventType.values;
            if (i11 > 0) {
                hashMap.put("res_code", Integer.valueOf(i11));
            }
            if (AFInAppEventType.afInfoLog != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFInAppEventType.afInfoLog.getClass().getSimpleName());
                sb2.append(": ");
                sb2.append(AFInAppEventType.afInfoLog.getMessage());
                hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb2.toString());
            }
            AFe1gSDK aFe1gSDK = AFInAppEventType.afDebugLog;
            if (aFe1gSDK != null) {
                hashMap.put("sig", aFe1gSDK.toString());
            }
            String str2 = AFInAppEventType.afRDLog;
            if (str2 != null) {
                hashMap.put("cdn_cache_status", str2);
            }
            map.put("rc", hashMap);
        }
        if (i10 == 1) {
            if (this.init.getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
                aFa1qSDK.valueOf().put("wait_cid", Boolean.toString(true));
            }
            HashMap hashMap2 = new HashMap(this.afErrorLogForExcManagerOnly.AFInAppEventParameterName);
            this.afErrorLogForExcManagerOnly.AFKeystoreWrapper.AFInAppEventParameterName("ddl");
            if (!hashMap2.isEmpty()) {
                map.put("ddl", hashMap2);
            }
            HashMap hashMap3 = new HashMap(this.afErrorLogForExcManagerOnly.valueOf);
            if (!hashMap3.isEmpty()) {
                map.put("first_launch", hashMap3);
            }
        } else if (i10 == 2) {
            HashMap hashMap4 = new HashMap(this.afErrorLogForExcManagerOnly.valueOf);
            if (!hashMap4.isEmpty()) {
                map.put("first_launch", hashMap4);
            }
            this.afErrorLogForExcManagerOnly.AFKeystoreWrapper.AFInAppEventParameterName("first_launch");
        }
        if (map.isEmpty()) {
            aFa1qSDK.valueOf().remove("meta");
        }
        if (i10 <= 2) {
            ArrayList arrayList = new ArrayList();
            for (AFe1dSDK aFe1dSDK : this.AFLogger$LogLevel.valueOf()) {
                boolean z10 = aFe1dSDK instanceof AFe1fSDK;
                int i12 = AnonymousClass4.AFInAppEventParameterName[aFe1dSDK.afErrorLog.ordinal()];
                if (i12 == 1) {
                    if (z10) {
                        aFa1qSDK.valueOf("rfr", ((AFe1fSDK) aFe1dSDK).AFInAppEventType);
                        this.getLevel.AFInAppEventParameterName(AppsFlyerProperties.NEW_REFERRER_SENT, true);
                    }
                    arrayList.add(aFe1dSDK.AFKeystoreWrapper);
                } else if (i12 == 2 && i10 == 2 && !z10) {
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("source", aFe1dSDK.valueOf);
                    hashMap5.put("response", "TIMEOUT");
                    hashMap5.put("type", aFe1dSDK.afInfoLog);
                    arrayList.add(hashMap5);
                }
            }
            if (!arrayList.isEmpty()) {
                aFa1qSDK.valueOf("referrers", arrayList);
            }
            Object obj = this.afWarnLog;
            if (obj != null) {
                aFa1qSDK.valueOf("fb_ddl", obj);
            }
        }
    }
}
