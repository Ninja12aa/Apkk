package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1dSDK;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1mSDK extends AFe1sSDK {
    private static String AFVersionDeclaration = "https://%sdlsdk.%s/v1.0/android/";
    public static long getLevel;
    private final CountDownLatch AFLogger$LogLevel;
    private final AFe1vSDK AppsFlyer2dXConversionCallback;
    private final List<AFe1dSDK> afErrorLogForExcManagerOnly;
    private final ExecutorService init;
    private final AFe1aSDK onAppOpenAttributionNative;
    private int onAttributionFailureNative;
    private int onDeepLinkingNative;
    private final AFd1fSDK onInstallConversionDataLoadedNative;
    private final AFc1ySDK onInstallConversionFailureNative;
    private boolean onResponseErrorNative;
    private int onResponseNative;

    /* renamed from: com.appsflyer.internal.AFb1mSDK$4, reason: invalid class name */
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

    public AFb1mSDK(Context context, AFb1aSDK aFb1aSDK) {
        super(null, AFVersionDeclaration, Boolean.FALSE, Boolean.TRUE, null, context);
        this.afErrorLogForExcManagerOnly = new ArrayList();
        this.AFLogger$LogLevel = new CountDownLatch(1);
        this.AppsFlyer2dXConversionCallback = aFb1aSDK.AFLogger();
        this.onInstallConversionFailureNative = aFb1aSDK.values();
        this.onInstallConversionDataLoadedNative = aFb1aSDK.AFLogger$LogLevel();
        this.onAppOpenAttributionNative = aFb1aSDK.AFVersionDeclaration();
        this.init = aFb1aSDK.AFKeystoreWrapper();
    }

    private Map<String, Object> AFInAppEventParameterName(final AFa1rSDK aFa1rSDK) {
        if (aFa1rSDK == null || aFa1rSDK.AFKeystoreWrapper == null) {
            return null;
        }
        Boolean bool = aFa1rSDK.values;
        if (bool == null || !bool.booleanValue()) {
            return new HashMap<String, Object>() { // from class: com.appsflyer.internal.AFb1mSDK.1
                {
                    put("type", "unhashed");
                    put("value", AFa1rSDK.this.AFKeystoreWrapper);
                }
            };
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x016a, code lost:
    
        return new com.appsflyer.deeplink.DeepLinkResult(null, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ DeepLinkResult AFInAppEventType(AFb1mSDK aFb1mSDK, Context context) {
        DeepLink AFInAppEventParameterName;
        while (true) {
            AFe1vSDK aFe1vSDK = aFb1mSDK.AppsFlyer2dXConversionCallback;
            int i10 = aFb1mSDK.onResponseNative;
            if (i10 <= 0 || i10 > 2) {
                AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i10))));
            } else {
                int i11 = i10 - 1;
                aFe1vSDK.afRDLog[i11] = System.currentTimeMillis();
                if (i11 == 0) {
                    long j10 = aFe1vSDK.afInfoLog;
                    if (j10 != 0) {
                        aFe1vSDK.AFInAppEventParameterName.put("from_fg", Long.valueOf(aFe1vSDK.afRDLog[i11] - j10));
                        aFe1vSDK.AFKeystoreWrapper.values("ddl", new JSONObject(aFe1vSDK.AFInAppEventParameterName).toString());
                    } else {
                        AFLogger.afInfoLog("Metrics: fg ts is missing");
                    }
                }
            }
            HttpURLConnection AFInAppEventType = new AFa1lSDK(aFb1mSDK).AFInAppEventType(aFb1mSDK.onInstallConversionDataLoadedNative.AFInAppEventType);
            AFe1vSDK aFe1vSDK2 = aFb1mSDK.AppsFlyer2dXConversionCallback;
            int i12 = aFb1mSDK.onResponseNative;
            if (i12 <= 0 || i12 > 2) {
                AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i12))));
            } else {
                int i13 = i12 - 1;
                aFe1vSDK2.afErrorLog[i13] = System.currentTimeMillis();
                long j11 = aFe1vSDK2.afRDLog[i13];
                if (j11 != 0) {
                    long[] jArr = aFe1vSDK2.afDebugLog;
                    jArr[i13] = aFe1vSDK2.afErrorLog[i13] - j11;
                    aFe1vSDK2.AFInAppEventParameterName.put("net", jArr);
                    aFe1vSDK2.AFKeystoreWrapper.values("ddl", new JSONObject(aFe1vSDK2.AFInAppEventParameterName).toString());
                } else {
                    StringBuilder sb2 = new StringBuilder("Metrics: ddlStart[");
                    sb2.append(i13);
                    sb2.append("] ts is missing");
                    AFLogger.afInfoLog(sb2.toString());
                }
            }
            if (AFInAppEventType.getResponseCode() != 200) {
                StringBuilder sb3 = new StringBuilder("[DDL] Error occurred. Server response code = ");
                sb3.append(AFInAppEventType.getResponseCode());
                AFLogger.afDebugLog(sb3.toString());
                return new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
            }
            JSONObject jSONObject = new JSONObject(AFb1zSDK.AFKeystoreWrapper(AFInAppEventType));
            aFb1mSDK.onResponseErrorNative = jSONObject.optBoolean("is_second_ping", true);
            if (jSONObject.optBoolean("found")) {
                AFInAppEventParameterName = DeepLink.AFInAppEventParameterName(jSONObject.optJSONObject("click_event"));
                AFInAppEventParameterName.AFKeystoreWrapper.put("is_deferred", true);
            } else {
                AFInAppEventParameterName = null;
            }
            if (AFInAppEventParameterName != null) {
                return new DeepLinkResult(AFInAppEventParameterName, null);
            }
            if (aFb1mSDK.onResponseNative > 1 || !aFb1mSDK.afWarnLog() || !aFb1mSDK.onResponseErrorNative) {
                break;
            }
            AFLogger.afDebugLog("[DDL] Waiting for referrers...");
            aFb1mSDK.AFLogger$LogLevel.await();
            AFe1vSDK aFe1vSDK3 = aFb1mSDK.AppsFlyer2dXConversionCallback;
            long currentTimeMillis = System.currentTimeMillis();
            long j12 = aFe1vSDK3.afErrorLog[0];
            if (j12 != 0) {
                aFe1vSDK3.AFInAppEventParameterName.put("rfr_wait", Long.valueOf(currentTimeMillis - j12));
                aFe1vSDK3.AFKeystoreWrapper.values("ddl", new JSONObject(aFe1vSDK3.AFInAppEventParameterName).toString());
            } else {
                AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
            }
            if (aFb1mSDK.onAttributionFailureNative == aFb1mSDK.onDeepLinkingNative) {
                return new DeepLinkResult(null, null);
            }
            aFb1mSDK.AFLogger$LogLevel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AFLogger$LogLevel() {
        HashMap hashMap;
        String[] strArr;
        this.onResponseNative++;
        StringBuilder sb2 = new StringBuilder("[DDL] Preparing request ");
        sb2.append(this.onResponseNative);
        AFLogger.afDebugLog(sb2.toString());
        if (this.onResponseNative == 1) {
            AFb1zSDK AFInAppEventType = AFb1zSDK.AFInAppEventType();
            this.AFInAppEventType.put("is_first", Boolean.valueOf(this.onInstallConversionFailureNative.valueOf.AFInAppEventType("appsFlyerCount") == 0));
            Map<String, Object> map = this.AFInAppEventType;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Locale.getDefault().getLanguage());
            sb3.append("-");
            sb3.append(Locale.getDefault().getCountry());
            map.put("lang", sb3.toString());
            this.AFInAppEventType.put("os", Build.VERSION.RELEASE);
            this.AFInAppEventType.put("type", Build.MODEL);
            this.AFInAppEventType.put("request_id", AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(this.onInstallConversionFailureNative.AFInAppEventParameterName.valueOf)));
            AFa1dSDK aFa1dSDK = AFInAppEventType.afErrorLog;
            if (aFa1dSDK != null && (strArr = aFa1dSDK.AFInAppEventType) != null) {
                this.AFInAppEventType.put("sharing_filter", strArr);
            }
            Map<String, Object> AFInAppEventParameterName = AFInAppEventParameterName(AFb1ySDK.values(this.onInstallConversionFailureNative.AFInAppEventParameterName.valueOf, new HashMap()));
            Map<String, Object> AFInAppEventParameterName2 = AFInAppEventParameterName(AFb1ySDK.AFInAppEventParameterName(this.onInstallConversionFailureNative.AFInAppEventParameterName.valueOf));
            if (AFInAppEventParameterName != null) {
                this.AFInAppEventType.put("gaid", AFInAppEventParameterName);
            }
            if (AFInAppEventParameterName2 != null) {
                this.AFInAppEventType.put("oaid", AFInAppEventParameterName2);
            }
        }
        Map<String, Object> map2 = this.AFInAppEventType;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long currentTimeMillis = System.currentTimeMillis();
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map2.put("timestamp", simpleDateFormat.format(new Date(currentTimeMillis)));
        this.AFInAppEventType.put("request_count", Integer.valueOf(this.onResponseNative));
        ArrayList arrayList = new ArrayList();
        for (AFe1dSDK aFe1dSDK : this.afErrorLogForExcManagerOnly) {
            if (aFe1dSDK.afErrorLog == AFe1dSDK.AFa1zSDK.FINISHED) {
                hashMap = new HashMap();
                String str = (String) aFe1dSDK.AFKeystoreWrapper.get("referrer");
                if (str != null) {
                    hashMap.put("source", (String) aFe1dSDK.AFKeystoreWrapper.get("source"));
                    hashMap.put("value", str);
                    if (hashMap == null) {
                        arrayList.add(hashMap);
                    }
                }
            }
            hashMap = null;
            if (hashMap == null) {
            }
        }
        if (!arrayList.isEmpty()) {
            this.AFInAppEventType.put("referrers", arrayList);
        }
        String str2 = this.onInstallConversionDataLoadedNative.AFInAppEventType;
        String packageName = this.onInstallConversionFailureNative.AFInAppEventParameterName.valueOf.getPackageName();
        String AFInAppEventParameterName3 = this.onInstallConversionFailureNative.AFInAppEventParameterName();
        String concat = (AFInAppEventParameterName3 == null || AFInAppEventParameterName3.trim().isEmpty()) ? "" : "-".concat(AFInAppEventParameterName3);
        Uri.Builder buildUpon = Uri.parse(String.format(AFVersionDeclaration, AppsFlyerLib.getInstance().getHostPrefix(), AFb1zSDK.AFInAppEventType().getHostName())).buildUpon();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(packageName);
        sb4.append(concat);
        Uri.Builder appendPath = buildUpon.appendPath(sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.AFInAppEventType.get("timestamp"));
        sb5.append(str2);
        AFInAppEventType(appendPath.appendQueryParameter("af_sig", AFb1vSDK.AFInAppEventType(sb5.toString(), str2)).appendQueryParameter("sdk_version", AFb1zSDK.values).build().toString());
    }

    private boolean afWarnLog() {
        List list = (List) this.AFInAppEventType.get("referrers");
        return (list != null ? list.size() : 0) < this.onDeepLinkingNative && !this.AFInAppEventType.containsKey("referrers");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DeepLinkResult afErrorLog() {
        AFLogger.afDebugLog("[DDL] start");
        FutureTask futureTask = new FutureTask(new Callable<DeepLinkResult>() { // from class: com.appsflyer.internal.AFb1mSDK.5
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ DeepLinkResult call() {
                Application application = AFb1mSDK.this.valueOf;
                AFb1mSDK.AFInAppEventType(AFb1mSDK.this);
                AFb1mSDK.this.AFLogger$LogLevel();
                return AFb1mSDK.AFInAppEventType(AFb1mSDK.this, application);
            }
        });
        this.init.execute(futureTask);
        try {
            DeepLinkResult deepLinkResult = (DeepLinkResult) futureTask.get(getLevel, TimeUnit.MILLISECONDS);
            this.AppsFlyer2dXConversionCallback.AFInAppEventParameterName(deepLinkResult, getLevel);
            AFb1kSDK.AFInAppEventParameterName(deepLinkResult);
            return deepLinkResult;
        } catch (InterruptedException e10) {
            e = e10;
            AFLogger.afErrorLog("[DDL] Error occurred", e, true);
            DeepLinkResult deepLinkResult2 = new DeepLinkResult(null, !(e.getCause() instanceof IOException) ? DeepLinkResult.Error.NETWORK : DeepLinkResult.Error.UNEXPECTED);
            this.AppsFlyer2dXConversionCallback.AFInAppEventParameterName(deepLinkResult2, getLevel);
            AFb1kSDK.AFInAppEventParameterName(deepLinkResult2);
            return deepLinkResult2;
        } catch (ExecutionException e11) {
            e = e11;
            AFLogger.afErrorLog("[DDL] Error occurred", e, true);
            DeepLinkResult deepLinkResult22 = new DeepLinkResult(null, !(e.getCause() instanceof IOException) ? DeepLinkResult.Error.NETWORK : DeepLinkResult.Error.UNEXPECTED);
            this.AppsFlyer2dXConversionCallback.AFInAppEventParameterName(deepLinkResult22, getLevel);
            AFb1kSDK.AFInAppEventParameterName(deepLinkResult22);
            return deepLinkResult22;
        } catch (TimeoutException e12) {
            AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", e12);
            StringBuilder sb2 = new StringBuilder("[DDL] Timeout, didn't manage to find deferred deep link after ");
            sb2.append(this.onResponseNative);
            sb2.append(" attempt(s) within ");
            sb2.append(getLevel);
            sb2.append(" milliseconds");
            AFLogger.afDebugLog(sb2.toString());
            DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
            this.AppsFlyer2dXConversionCallback.AFInAppEventParameterName(deepLinkResult3, getLevel);
            AFb1kSDK.AFInAppEventParameterName(deepLinkResult3);
            return deepLinkResult3;
        }
    }

    static /* synthetic */ void AFInAppEventType(AFb1mSDK aFb1mSDK) {
        ArrayList<AFe1dSDK> arrayList = new ArrayList();
        for (AFe1dSDK aFe1dSDK : aFb1mSDK.onAppOpenAttributionNative.valueOf()) {
            if (aFe1dSDK != null && aFe1dSDK.afErrorLog != AFe1dSDK.AFa1zSDK.NOT_STARTED) {
                arrayList.add(aFe1dSDK);
            }
        }
        aFb1mSDK.onDeepLinkingNative = arrayList.size();
        for (final AFe1dSDK aFe1dSDK2 : arrayList) {
            int i10 = AnonymousClass4.AFInAppEventParameterName[aFe1dSDK2.afErrorLog.ordinal()];
            if (i10 == 1) {
                StringBuilder sb2 = new StringBuilder("[DDL] ");
                sb2.append(aFe1dSDK2.AFKeystoreWrapper.get("source"));
                sb2.append(" referrer collected earlier");
                AFLogger.afDebugLog(sb2.toString());
                aFb1mSDK.AFKeystoreWrapper(aFe1dSDK2);
            } else if (i10 == 2) {
                aFe1dSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.AFb1mSDK.2
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        StringBuilder sb3 = new StringBuilder("[DDL] ");
                        sb3.append(aFe1dSDK2.AFKeystoreWrapper.get("source"));
                        sb3.append(" referrer collected via observer");
                        AFLogger.afDebugLog(sb3.toString());
                        AFb1mSDK.this.AFKeystoreWrapper((AFe1dSDK) observable);
                    }
                });
            }
        }
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFc1fSDK AFKeystoreWrapper() {
        return AFc1fSDK.DLSDK;
    }

    private static boolean AFInAppEventType(AFe1dSDK aFe1dSDK) {
        Long l10 = (Long) aFe1dSDK.AFKeystoreWrapper.get("click_ts");
        return l10 != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l10.longValue()) < TimeUnit.DAYS.toMillis(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AFKeystoreWrapper(AFe1dSDK aFe1dSDK) {
        if (AFInAppEventType(aFe1dSDK)) {
            this.afErrorLogForExcManagerOnly.add(aFe1dSDK);
            this.AFLogger$LogLevel.countDown();
            StringBuilder sb2 = new StringBuilder("[DDL] Added non-organic ");
            sb2.append(aFe1dSDK.getClass().getSimpleName());
            AFLogger.afDebugLog(sb2.toString());
            return;
        }
        int i10 = this.onAttributionFailureNative + 1;
        this.onAttributionFailureNative = i10;
        if (i10 == this.onDeepLinkingNative) {
            this.AFLogger$LogLevel.countDown();
        }
    }
}
